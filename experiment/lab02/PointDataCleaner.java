package Java.experiment.lab02;



import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashSet;
import java.util.Set;

public class PointDataCleaner {

    public static final double LIMIT = 1000.0;

    private PointDataCleaner() { }

    public static Set<Point> cleanAndLoad(String path) throws IOException {
        Set<Point> validPoints = new LinkedHashSet<>();
        Path file = Paths.get(path);
        int lineNum = 0;
        int skipped = 0;

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                try {
                    Point p = parseLine(lineNum, trimmed);
                    validPoints.add(p);
                } catch (CorruptedDataException e) {
                    skipped++;
                    String kind = (e instanceof OutOfRangeException) ? "[越界]" : "[格式]";
                    System.err.println("[警告]" + kind + " " + e.getMessage() + " -> 已自动隔离跳过");
                }
            }
        }

        System.out.printf("[清洗完成] 文件=%s, 总行数=%d, 跳过脏行=%d, 有效独立点=%d%n",
                file.getFileName(), lineNum, skipped, validPoints.size());
        return validPoints;
    }

    public static Point parseLine(int lineNum, String line) throws CorruptedDataException {
        String[] parts = line.split("\\s+");
        if (parts.length != 2) {
            throw new CorruptedDataException(lineNum,
                    String.format("期望 2 个坐标分量，实际得到 %d 个: \"%s\"", parts.length, line));
        }
        double x = parseComponent(lineNum, "X", parts[0]);
        double y = parseComponent(lineNum, "Y", parts[1]);
        checkRange(lineNum, "X", x);
        checkRange(lineNum, "Y", y);
        return new Point(x, y);
    }

    private static double parseComponent(int lineNum, String axis, String token)
            throws CorruptedDataException {
        try {
            double v = Double.parseDouble(token);
            if (Double.isNaN(v) || Double.isInfinite(v)) {
                throw new NumberFormatException("非有限浮点数");
            }
            return v;
        } catch (NumberFormatException e) {
            throw new CorruptedDataException(lineNum, axis + " 分量不是合法值: \"" + token + "\"", e);
        }
    }

    private static void checkRange(int lineNum, String axis, double value)
            throws OutOfRangeException {
        if (value < -LIMIT || value > LIMIT) {
            throw new OutOfRangeException(lineNum, axis, value, LIMIT);
        }
    }
}