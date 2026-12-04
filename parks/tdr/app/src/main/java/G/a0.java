package G;

import java.util.ArrayList;

/* JADX INFO: compiled from: TargetUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a0 {
    public static String a(int i5) {
        ArrayList arrayList = new ArrayList();
        if ((i5 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i5 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i5 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    public static int b(int i5) {
        int i6 = 0;
        while (i5 != 0) {
            i6 += i5 & 1;
            i5 >>= 1;
        }
        return i6;
    }

    public static boolean c(int i5, int i6) {
        return (i5 & i6) == i6;
    }
}
