package p066n;

/* JADX INFO: renamed from: n.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LensFacingUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1273t1 {
    public static int a(int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (i5 == 1) {
            return 1;
        }
        if (i5 == 2) {
            return 2;
        }
        throw new IllegalArgumentException("The given lens facing integer: " + i5 + " can not be recognized.");
    }
}
