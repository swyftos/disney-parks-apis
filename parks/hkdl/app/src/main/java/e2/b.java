package e2;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "", "digits", "", "a", "(FI)Ljava/lang/String;", "ui-geometry"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final String a(float f6, int i6) {
        if (Float.isNaN(f6)) {
            return "NaN";
        }
        if (Float.isInfinite(f6)) {
            return f6 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(i6, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f7 = f6 * fPow;
        int i7 = (int) f7;
        if (f7 - i7 >= 0.5f) {
            i7++;
        }
        float f8 = i7 / fPow;
        return iMax > 0 ? String.valueOf(f8) : String.valueOf((int) f8);
    }
}
