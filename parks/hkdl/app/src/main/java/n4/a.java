package n4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {
    public static double a(double d7, double d8, double d9) {
        if (d7 < d8) {
            return d8;
        }
        return d7 > d9 ? d9 : d7;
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
