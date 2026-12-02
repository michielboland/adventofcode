package year2026.day2;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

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
    }

    private int part1() {
        WayPoint current = WayPoint.R;
        var distance = 0;
        for (WayPoint next : program) {
            distance += current.distance(next);
            current = next;
        }
        return distance;
    }
}

enum WayPoint {
    R, O, Y, G, B, V;

    static WayPoint parse(String s) {
        for (WayPoint value : values()) {
            if (s.equalsIgnoreCase(value.toString())) {
                return value;
            }
        }
        return null;
    }

    int distance(WayPoint next) {
        var diff = next.ordinal() - ordinal();
        return diff > 0 ? diff : diff + 6;
    }
}
