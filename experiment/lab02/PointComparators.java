package Java.experiment.lab02;

import java.util.Comparator;
public class PointComparators {
    private PointComparators(){ }

    public static final Comparator<Point>BY_X_DESC_THEN_Y_DESC=
        Comparator.<Point>comparingDouble(Point::getX).reversed()
            .thenComparing(Comparator.<Point>comparingDouble(Point::getY).reversed());

    public static final Comparator<Point> BY_DIST_TO_ORIGIN=Comparator.comparingDouble(Point::distanceSqToOrigin);       
}
