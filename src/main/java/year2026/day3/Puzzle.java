package year2026.day3;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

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
        System.out.println(part2());
    }

    int part1() {
        var total = 0;
        for (var tree : trees) {
            total += squaresAt(tree);
        }
        return total;
    }

    int part2() {
        var total = 0;
        for (var tree : trees) {
            total += rotatedSquaresAt(tree);
        }
        return total;
    }

    int squaresAt(Coordinate tree) {
        var m = Math.min(maxx - tree.x(), maxy - tree.y());
        int squares = 0;
        for (int i = 0; i < m; i++) {
            if (tree.corners(i + 1).in(trees)) {
                ++squares;
            }
        }
        return squares;
    }

    int rotatedSquaresAt(Coordinate tree) {
        int squares = 0;
        for (int dx = 1; dx <= maxx - tree.x(); dx++) {
            for (int dy = 0; dy < maxy - tree.y(); dy++) {
                if (tree.corners(dx, dy).in(trees)) {
                    ++squares;
                }
            }
        }
        return squares;
    }
}

record Coordinate(int x, int y) {

    Coordinate east(int d) {
        return new Coordinate(x + d, y);
    }

    Coordinate west(int d) {
        return new Coordinate(x - d, y);
    }

    Coordinate south(int d) {
        return new Coordinate(x, y + d);
    }

    Coordinate north(int d) {
        return new Coordinate(x, y - d);
    }

    Corners corners(int distance) {
        var a = east(distance);
        var b = a.south(distance);
        var c = b.west(distance);
        return new Corners(a, b, c);
    }

    Corners corners(int dx, int dy) {
        var a = east(dx).south(dy);
        var b = a.south(dx).west(dy);
        var c = b.west(dx).north(dy);
        return new Corners(a, b, c);
    }
}

record Corners(Coordinate a, Coordinate b, Coordinate c) {
    boolean in(Set<Coordinate> set) {
        return set.contains(a) && set.contains(b) && set.contains(c);
    }
}
