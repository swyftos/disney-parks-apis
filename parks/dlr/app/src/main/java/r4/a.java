package r4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class a {
    public static double a(double d6, double d7, double d8) {
        if (d6 < d7) {
            return d7;
        }
        return d6 > d8 ? d8 : d6;
    }

    public static float b(float f6, float f7, float f8) {
        if (f6 < f7) {
            return f7;
        }
        return f6 > f8 ? f8 : f6;
    }

    public static int c(int i6, int i7, int i8) {
        if (i6 < i7) {
            return i7;
        }
        return i6 > i8 ? i8 : i6;
    }

    public static long d(long j6, long j7, long j8) {
        if (j6 < j7) {
            return j7;
        }
        return j6 > j8 ? j8 : j6;
    }
}
