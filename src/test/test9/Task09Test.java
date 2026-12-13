package task09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class Task09Test {
    private static List<Item> items(int... costValuePairs) {
        List<Item> list = new ArrayList<>();
        for (int i = 0; i < costValuePairs.length; i += 2) {
            list.add(new Item(i / 2, costValuePairs[i], costValuePairs[i + 1]));
        }
        return list;
    }

    private static final List<Item> A = items(6, 30, 5, 24, 4, 20, 3, 14);   // W = 10
    private static final List<Item> B = items(7, 13, 6, 12, 5, 10, 4, 8);    // W = 12
    private static final List<Item> C = items(6, 11, 5, 10, 4, 8, 3, 6);     // W = 9

    private static long[] greedyValues(List<Item> items, int w) {
        return new long[]{
                GreedyKnapsack.solve(items, w, GreedyKnapsack.Strategy.MIN_COST).totalValue(),
                GreedyKnapsack.solve(items, w, GreedyKnapsack.Strategy.MAX_VALUE).totalValue(),
                GreedyKnapsack.solve(items, w, GreedyKnapsack.Strategy.BEST_RATIO).totalValue()};
    }

    @Test
    void threeGreedyStrategiesOnStatementTests() {
        assertEquals(List.of(34L, 50L, 50L), java.util.Arrays.stream(greedyValues(A, 10)).boxed().toList());
        assertEquals(List.of(18L, 23L, 18L), java.util.Arrays.stream(greedyValues(B, 12)).boxed().toList());
        assertEquals(List.of(14L, 17L, 14L), java.util.Arrays.stream(greedyValues(C, 9)).boxed().toList());
    }

    @Test
    void greedyOutputFormatAndIndexes() {
        assertEquals("7 34 2 3", GreedyKnapsack.solve(A, 10, GreedyKnapsack.Strategy.MIN_COST).toString());
        assertEquals("10 50 0 2", GreedyKnapsack.solve(A, 10, GreedyKnapsack.Strategy.MAX_VALUE).toString());
        // отношение у idx0 и idx2 равно 5; при равенстве берём меньший расход (idx2), потом idx0
        assertEquals("10 50 0 2", GreedyKnapsack.solve(A, 10, GreedyKnapsack.Strategy.BEST_RATIO).toString());
    }

    @Test
    void greedyEdgeCases() {
        assertEquals("0 0", GreedyKnapsack.solve(A, 0, GreedyKnapsack.Strategy.BEST_RATIO).toString());
        assertEquals("0 0", GreedyKnapsack.solve(List.of(), 10, GreedyKnapsack.Strategy.MIN_COST).toString());
        assertEquals("0 0", GreedyKnapsack.solve(items(5, 10), 4, GreedyKnapsack.Strategy.MAX_VALUE).toString());
    }

    @Test
    void ratioTiesUseSmallerCostThenIndex() {
        // Одинаковые объекты: порядок определяется индексом
        List<Item> same = items(2, 4, 2, 4, 2, 4);
        assertEquals("2 4 0", GreedyKnapsack.solve(same, 2, GreedyKnapsack.Strategy.BEST_RATIO).toString());
    }

    @Test
    void dpOnStatementTests() {
        assertEquals("10 50 0 2", KnapsackDp.solve(A, 10).toString());
        assertEquals("12 23 0 2", KnapsackDp.solve(B, 12).toString());
        assertEquals("9 18 1 2", KnapsackDp.solve(C, 9).toString());
    }

    @Test
    void greedyVsDpValuesFromStatement() {
        assertEquals(50, GreedyKnapsack.solve(A, 10, GreedyKnapsack.Strategy.BEST_RATIO).totalValue());
        assertEquals(50, KnapsackDp.solve(A, 10).totalValue());
        assertEquals(18, GreedyKnapsack.solve(B, 12, GreedyKnapsack.Strategy.BEST_RATIO).totalValue());
        assertEquals(23, KnapsackDp.solve(B, 12).totalValue());
        assertEquals(14, GreedyKnapsack.solve(C, 9, GreedyKnapsack.Strategy.BEST_RATIO).totalValue());
        assertEquals(18, KnapsackDp.solve(C, 9).totalValue());
    }

    @Test
    void dpEdgeCases() {
        assertEquals("0 0", KnapsackDp.solve(A, 0).toString());
        assertEquals("0 0", KnapsackDp.solve(List.of(), 5).toString());
        assertEquals("5 10 0", KnapsackDp.solve(items(5, 10), 5).toString());
        assertEquals("0 0", KnapsackDp.solve(items(5, 10), 4).toString());
    }

    @Test
    void dpMatchesBruteForceAndNeverLosesToGreedy() {
        Random random = new Random(10);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(8);
            List<Item> list = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                list.add(new Item(i, 1 + random.nextInt(9), random.nextInt(20)));
            }
            int w = random.nextInt(25);
            long best = 0;
            for (int mask = 0; mask < (1 << n); mask++) {
                long cost = 0;
                long value = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        cost += list.get(i).cost();
                        value += list.get(i).value();
                    }
                }
                if (cost <= w) {
                    best = Math.max(best, value);
                }
            }
            Selection dp = KnapsackDp.solve(list, w);
            assertEquals(best, dp.totalValue());
            long recomputed = 0;
            long recomputedCost = 0;
            for (int index : dp.indexes()) {
                recomputed += list.get(index).value();
                recomputedCost += list.get(index).cost();
            }
            assertEquals(dp.totalValue(), recomputed);       // индексы согласованы с ответом
            assertEquals(dp.totalCost(), recomputedCost);
            assertEquals(true, recomputedCost <= w);
            for (GreedyKnapsack.Strategy s : GreedyKnapsack.Strategy.values()) {
                assertEquals(true, GreedyKnapsack.solve(list, w, s).totalValue() <= best);
            }
        }
    }

    @Test
    void gridPathsExamples() {
        assertEquals(4, GridPaths.countPaths(new String[]{"....", ".#..", "...."}));
        assertEquals(6, GridPaths.countPaths(new String[]{"...", "...", "..."}));
        assertEquals(0, GridPaths.countPaths(new String[]{"...", "###", "..."}));
        assertEquals(1, GridPaths.countPaths(new String[]{"."}));
    }

    @Test
    void gridPathsEdgeCases() {
        assertEquals(1, GridPaths.countPaths(new String[]{"....."}));            // одна строка
        assertEquals(1, GridPaths.countPaths(new String[]{".", ".", "."}));      // один столбец
        assertEquals(0, GridPaths.countPaths(new String[]{"..#"}));              // финиш не достижим
        assertEquals(2, GridPaths.countPaths(new String[]{"..", ".."}));
        assertEquals(0, GridPaths.countPaths(new String[]{".#", "#."}));
    }

    @Test
    void gridPathsLargeFitsInLong() {
        String row = ".".repeat(30);
        String[] grid = new String[30];
        java.util.Arrays.fill(grid, row);
        assertEquals(30067266499541040L, GridPaths.countPaths(grid));            // C(58, 29)
    }
}
