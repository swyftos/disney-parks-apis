package A2;

/* JADX INFO: compiled from: GammaEvaluator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {
    private static float a(float f5) {
        return f5 <= 0.04045f ? f5 / 12.92f : (float) Math.pow((f5 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float b(float f5) {
        return f5 <= 0.0031308f ? f5 * 12.92f : (float) ((Math.pow(f5, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int c(float f5, int i5, int i6) {
        if (i5 == i6) {
            return i5;
        }
        float f6 = ((i5 >> 24) & 255) / 255.0f;
        float fA = a(((i5 >> 16) & 255) / 255.0f);
        float fA2 = a(((i5 >> 8) & 255) / 255.0f);
        float fA3 = a((i5 & 255) / 255.0f);
        float fA4 = a(((i6 >> 16) & 255) / 255.0f);
        float f7 = f6 + (((((i6 >> 24) & 255) / 255.0f) - f6) * f5);
        float fA5 = fA2 + ((a(((i6 >> 8) & 255) / 255.0f) - fA2) * f5);
        float fA6 = fA3 + (f5 * (a((i6 & 255) / 255.0f) - fA3));
        return (Math.round(b(fA + ((fA4 - fA) * f5)) * 255.0f) << 16) | (Math.round(f7 * 255.0f) << 24) | (Math.round(b(fA5) * 255.0f) << 8) | Math.round(b(fA6) * 255.0f);
    }
}
