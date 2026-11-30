package androidx.core.view;

import android.graphics.Point;
import android.view.RoundedCorner;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class RoundedCornerCompat {
    public static final int POSITION_BOTTOM_LEFT = 3;
    public static final int POSITION_BOTTOM_RIGHT = 2;
    public static final int POSITION_TOP_LEFT = 0;
    public static final int POSITION_TOP_RIGHT = 1;
    private final Point mCenter;
    private final int mPosition;
    private final int mRadius;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    public RoundedCornerCompat(int r1, int r2, int r3, int r4) {
        this.mPosition = r1;
        this.mRadius = r2;
        this.mCenter = new Point(r3, r4);
    }

    private RoundedCornerCompat(int r2, int r3, Point r4) {
        this(r2, r3, r4.x, r4.y);
    }

    private static int toCompatPosition(int r3) {
        if (r3 == 0) goto L13;
        int r0 = 1;
        if (r3 == 1) goto L12;
        r0 = 2;
        if (r3 == 2) goto L12;
        if (r3 != 3) goto L11;
        return 3;
    L11:
        throw new IllegalArgumentException("Invalid position: " + r3);
    L12:
        return r0;
    L13:
        return 0;
    }

    static RoundedCornerCompat toRoundedCornerCompat(RoundedCorner r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new RoundedCornerCompat(toCompatPosition(r3.getPosition()), r3.getRadius(), r3.getCenter());
    }

    static int toPlatformPosition(int r3) {
        if (r3 == 0) goto L13;
        int r0 = 1;
        if (r3 == 1) goto L12;
        r0 = 2;
        if (r3 == 2) goto L12;
        if (r3 != 3) goto L11;
        return 3;
    L11:
        throw new IllegalArgumentException("Invalid position: " + r3);
    L12:
        return r0;
    L13:
        return 0;
    }

    static RoundedCorner toPlatformRoundedCorner(RoundedCornerCompat r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        return new RoundedCorner(toPlatformPosition(r4.getPosition()), r4.getRadius(), r4.getCenterX(), r4.getCenterY());
    }

    public int getPosition() {
        return this.mPosition;
    }

    public int getRadius() {
        return this.mRadius;
    }

    public Point getCenter() {
        return new Point(this.mCenter);
    }

    public int getCenterX() {
        return this.mCenter.x;
    }

    public int getCenterY() {
        return this.mCenter.y;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoundedCornerCompat) == false) goto L14;
        RoundedCornerCompat r6 = (RoundedCornerCompat) r5;
        if (this.mPosition != r6.mPosition) goto L14;
        if (this.mRadius != r6.mRadius) goto L14;
        if (this.mCenter.equals(r6.mCenter) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return (((this.mPosition * 31) + this.mRadius) * 31) + this.mCenter.hashCode();
    }

    private String getPositionString(int r1) {
        if (r1 != 0) goto L4;
        return "TopLeft";
    L4:
        if (r1 != 1) goto L6;
        return "TopRight";
    L6:
        if (r1 != 2) goto L8;
        return "BottomRight";
    L8:
        if (r1 == 3) goto L11;
        return "Invalid";
    L11:
        return "BottomLeft";
    }

    public String toString() {
        return "RoundedCornerCompat{position=" + getPositionString(this.mPosition) + ", radius=" + this.mRadius + ", center=" + this.mCenter + '}';
    }
}
