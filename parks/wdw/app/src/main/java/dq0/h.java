package dq0;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes10.dex */
public final class h {
    public static int a(long j) {
        e(j, "Request body size is negative");
        double d = j / 1024.0d;
        if (d == 0.0d) {
            return 1;
        }
        if (d > 0.0d && d < 10.0d) {
            return 2;
        }
        if (f(d, 10, 50)) {
            return 3;
        }
        if (f(d, 50, 200)) {
            return 4;
        }
        if (f(d, 200, 500)) {
            return 5;
        }
        if (f(d, 500, 1000)) {
            return 6;
        }
        return f(d, 1000, RecyclerViewConstants.ITINERARY_VIEW_TYPE) ? 7 : 8;
    }

    public static int b(long j) {
        e(j, "Request header size is negative");
        double d = j / 1024.0d;
        if (f(d, 0, 1)) {
            return 1;
        }
        if (f(d, 1, 10)) {
            return 2;
        }
        if (f(d, 10, 25)) {
            return 3;
        }
        if (f(d, 25, 50)) {
            return 4;
        }
        return f(d, 50, 100) ? 5 : 6;
    }

    public static int c(long j) {
        e(j, "Response body size is negative");
        double d = j / 1024.0d;
        if (d == 0.0d) {
            return 1;
        }
        if (d > 0.0d && d < 10.0d) {
            return 2;
        }
        if (f(d, 10, 50)) {
            return 3;
        }
        if (f(d, 50, 200)) {
            return 4;
        }
        if (f(d, 200, 500)) {
            return 5;
        }
        if (f(d, 500, 1000)) {
            return 6;
        }
        return f(d, 1000, RecyclerViewConstants.ITINERARY_VIEW_TYPE) ? 7 : 8;
    }

    public static int d(long j) {
        e(j, "Response header size is negative");
        double d = j / 1024.0d;
        if (f(d, 0, 1)) {
            return 1;
        }
        if (f(d, 1, 10)) {
            return 2;
        }
        if (f(d, 10, 25)) {
            return 3;
        }
        if (f(d, 25, 50)) {
            return 4;
        }
        return f(d, 50, 100) ? 5 : 6;
    }

    private static void e(long j, String str) {
        if (j < 0) {
            throw new IllegalArgumentException(str);
        }
    }

    private static boolean f(double d, int i, int i2) {
        return d >= ((double) i) && d < ((double) i2);
    }
}
