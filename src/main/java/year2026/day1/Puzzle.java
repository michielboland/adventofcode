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
        System.out.println(part1());
    }

    private long part1() {
        Map<Integer, Integer> map = new HashMap<>();
        for (var i : input) {
            map.compute(i, (k, v) -> v == null ? 1 : v + 1);
        }
        var sorted = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toList();
        long product = 1;
        for (var i = 1; i <= 3; i++) {
            product *= sorted.get(sorted.size() - i);
        }
        return product;
    }
}
