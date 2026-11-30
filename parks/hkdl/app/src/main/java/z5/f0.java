package z5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f0 {
    public static int a(int i6, int i7) {
        for (int i8 = 1; i8 <= 2; i8++) {
            int i9 = (i6 + i8) % 3;
            if (b(i9, i7)) {
                return i9;
            }
        }
        return i6;
    }

    public static boolean b(int i6, int i7) {
        if (i6 == 0) {
            return true;
        }
        if (i6 != 1) {
            return i6 == 2 && (i7 & 2) != 0;
        }
        return (i7 & 1) != 0;
    }
}
