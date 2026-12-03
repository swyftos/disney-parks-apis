package N0;

/* JADX INFO: compiled from: RepeatModeUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w {
    public static int a(int i5, int i6) {
        for (int i7 = 1; i7 <= 2; i7++) {
            int i8 = (i5 + i7) % 3;
            if (b(i8, i6)) {
                return i8;
            }
        }
        return i5;
    }

    public static boolean b(int i5, int i6) {
        if (i5 == 0) {
            return true;
        }
        if (i5 != 1) {
            return i5 == 2 && (i6 & 2) != 0;
        }
        return (i6 & 1) != 0;
    }
}
