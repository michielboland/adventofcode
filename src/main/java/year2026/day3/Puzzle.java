package year2026.day3;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

public class Puzzle {

    private final Set<Coordinate> trees = new HashSet<>();
    private final int maxx;
    private final int maxy;

    Puzzle() throws Exception {
        var input = Files.readString(Path.of(Objects.requireNonNull(getClass().getResource("day3_input")).toURI()));
        var maxx = -1;
        var maxy = -1;
        var y = 0;
        for (var line : input.split("\n")) {
            for (var x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    trees.add(new Coordinate(x, y));
                    if (x > maxx) {
                        maxx = x;
                    }
                    if (y > maxy) {
                        maxy = y;
                    }
                }
            }
            y++;
        }
        this.maxx = maxx;
        this.maxy = maxy;
    }

    public static void main(String[] args) throws Exception {
        new Puzzle().solve();
    }

    private void solve() {
        System.out.println(part1());
    }

    int part1() {
        var total = 0;
        for (var tree : trees) {
            total += squaresAt(tree);
        }
        return total;
    }

    int squaresAt(Coordinate tree) {
        var m = Math.min(maxx - tree.x(), maxy - tree.y());
        int squares = 0;
        for (int i = 0; i < m; i++) {
            if (tree.corners(i + 1).allMatch(trees::contains)) {
                ++squares;
            }
        }
        return squares;
    }
}

record Coordinate(int x, int y) {

    Coordinate east(int d) {
        return new Coordinate(x + d, y);
    }

    Coordinate south(int d) {
        return new Coordinate(x, y + d);
    }

    Stream<Coordinate> corners(int distance) {
        return Stream.of(east(distance), south(distance), east(distance).south(distance));
    }
}
