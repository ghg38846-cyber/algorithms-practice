"""
Преобразует results/task03_measurements.csv (его создаёт task03.Main) в Excel-файл
с таблицей по каждому заданию и графиками, а также в PNG-графики.

Запуск (из корня проекта):
    pip install openpyxl matplotlib
    python scripts/csv_to_xlsx.py
"""
import csv
from collections import OrderedDict
from pathlib import Path

import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt
from openpyxl import Workbook
from openpyxl.chart import ScatterChart, Reference, Series
from openpyxl.styles import Font, PatternFill, Alignment

ROOT = Path(__file__).resolve().parent.parent
CSV_FILE = ROOT / "results" / "task03_measurements.csv"
XLSX_FILE = ROOT / "results" / "task03_measurements.xlsx"
CHARTS_DIR = ROOT / "results" / "charts"

HEADER = ["N", "run1_ns", "run2_ns", "run3_ns", "run4_ns", "run5_ns", "average_ns", "median_ns"]


def load():
    """experiment -> case -> список строк (N, run1..run5, average, median)."""
    data = OrderedDict()
    with open(CSV_FILE, encoding="utf-8", newline="") as f:
        for row in csv.DictReader(f):
            values = [int(row["N"])] + [float(row[h]) for h in HEADER[1:]]
            data.setdefault(row["experiment"], OrderedDict()).setdefault(row["case"], []).append(values)
    return data


def safe_sheet_name(text):
    return text.split(":")[0].replace(" ", "_")[:31]


def build_xlsx(data):
    wb = Workbook()
    wb.remove(wb.active)
    bold = Font(bold=True)
    fill = PatternFill("solid", fgColor="DDEBF7")

    for experiment, cases in data.items():
        ws = wb.create_sheet(safe_sheet_name(experiment))
        ws["A1"] = experiment + "  (time in nanoseconds per one operation)"
        ws["A1"].font = Font(bold=True, size=12)
        row = 3
        chart = ScatterChart()
        chart.title = experiment
        chart.style = 13
        chart.x_axis.title = "N"
        chart.y_axis.title = "average time, ns"
        chart.height = 10
        chart.width = 20
        chart.x_axis.delete = False
        chart.y_axis.delete = False
        for case, rows in cases.items():
            ws.cell(row=row, column=1, value=case).font = bold
            row += 1
            for col, h in enumerate(HEADER, start=1):
                c = ws.cell(row=row, column=col, value=h)
                c.font = bold
                c.fill = fill
                c.alignment = Alignment(horizontal="center")
            first = row + 1
            for values in rows:
                row += 1
                for col, v in enumerate(values, start=1):
                    ws.cell(row=row, column=col, value=v)
            last = row
            xs = Reference(ws, min_col=1, min_row=first, max_row=last)
            ys = Reference(ws, min_col=7, min_row=first, max_row=last)
            series = Series(ys, xs, title=case)
            series.marker.symbol = "circle"
            chart.series.append(series)
            row += 2
        ws.add_chart(chart, "K3")
        for col in "ABCDEFGH":
            ws.column_dimensions[col].width = 14
        ws.column_dimensions["A"].width = 18

    wb.save(XLSX_FILE)


def build_png(data):
    CHARTS_DIR.mkdir(parents=True, exist_ok=True)
    for experiment, cases in data.items():
        fig, ax = plt.subplots(figsize=(8, 5))
        for case, rows in cases.items():
            ax.plot([r[0] for r in rows], [r[6] for r in rows], marker="o", label=case)
        ax.set_title(experiment)
        ax.set_xlabel("N")
        ax.set_ylabel("average time per operation, ns")
        ax.grid(True, alpha=0.3)
        ax.legend()
        fig.tight_layout()
        name = safe_sheet_name(experiment).lower() + ".png"
        fig.savefig(CHARTS_DIR / name, dpi=130)
        plt.close(fig)


if __name__ == "__main__":
    measurements = load()
    build_xlsx(measurements)
    build_png(measurements)
    print("Saved:", XLSX_FILE)
    print("Saved charts to:", CHARTS_DIR)
