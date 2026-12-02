package year2026.day2;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.IntStream;

public class Puzzle {

    private final List<WayPoint> program;

    Puzzle() throws Exception {
        var input = Files.readString(Path.of(Objects.requireNonNull(getClass().getResource("day2_input")).toURI())).trim();
        program = Arrays.stream(input.split("")).map(WayPoint::parse).toList();
    }

    public static void main(String[] args) throws Exception {
        new Puzzle().solve();
    }

    private void solve() {
        System.out.println(part1());
        System.out.println(part2());
    }

    private int part1() {
        var current = WayPoint.R;
        var distance = 0;
        for (var next : program) {
            distance += current.distance(next);
            current = next;
        }
        return distance;
    }

    private int part2() {
        Map<WayPoint, Integer> map = new HashMap<>();
        for (var wayPoint : program) {
            map.compute(wayPoint, (k, v) -> v == null ? 1 : v + 1);
        }
        var current = WayPoint.R;
        var distance = 0;
        for (var i = 0; i < program.size(); i++) {
            for (var next : current.best()) {
                var n = map.get(next);
                if (n != null && n > 0) {
                    map.put(next, n - 1);
                    distance += current.distance(next);
                    current = next;
                    break;
                }
            }
        }
        return distance;
    }
}

enum WayPoint {
    R, O, Y, G, B, V;

    static WayPoint parse(String s) {
        for (var value : values()) {
            if (s.equalsIgnoreCase(value.toString())) {
                return value;
            }
        }
        return null;
    }

    int sanitze(int i) {
        return i < 0 ? i + 6 : i;
    }

    List<WayPoint> best() {
        return IntStream.range(0, 6).map(i -> sanitze(ordinal() - i)).mapToObj(i -> values()[i]).toList();
    }

    int distance(WayPoint next) {
        var diff = next.ordinal() - ordinal();
        return diff > 0 ? diff : diff + 6;
    }
}
