package wf0;

import com.microblink.blinkcard.uisettings.options.OcrResultDisplayMode;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class f {

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OcrResultDisplayMode.values().length];
            a = iArr;
            try {
                iArr[OcrResultDisplayMode.STATIC_CHARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[OcrResultDisplayMode.ANIMATED_DOTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[OcrResultDisplayMode.NOTHING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static e a(OcrResultDisplayMode ocrResultDisplayMode) {
        int i = a.a[ocrResultDisplayMode.ordinal()];
        if (i != 1) {
            return i != 2 ? e.a : new d();
        }
        return new b();
    }
}
