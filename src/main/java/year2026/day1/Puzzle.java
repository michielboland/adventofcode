package year2026.day1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Puzzle {

    private final List<Integer> input = new ArrayList<>();

    Puzzle() {
        new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("day1_input")))).lines().map(Integer::valueOf).forEach(input::add);
    }

    public static void main(String[] args) {
        new Puzzle().solve();
    }

    private void solve() {
        System.out.println(product(false));
        System.out.println(product(true));
    }

    private long product(boolean smallestFirst) {
        Map<Integer, Integer> map = new HashMap<>();
        for (var i : input) {
            map.compute(i, (k, v) -> v == null ? 1 : v + 1);
        }
        Comparator<Map.Entry<Integer, Integer>> comparator = Map.Entry.comparingByValue();
        var sorted = map.entrySet().stream().sorted(smallestFirst ? comparator : comparator.reversed()).map(Map.Entry::getKey).toList();
        long product = 1;
        for (var i = 0; i < 3; i++) {
            product *= sorted.get(i);
        }
        return product;
    }
}
