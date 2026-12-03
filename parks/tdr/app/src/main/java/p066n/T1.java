package p066n;

import androidx.camera.core.impl.E;

/* JADX INFO: compiled from: TemplateTypeUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class T1 {

    /* JADX INFO: compiled from: TemplateTypeUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18568a;

        static {
            int[] iArr = new int[E.b.values().length];
            f18568a = iArr;
            try {
                iArr[E.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18568a[E.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18568a[E.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18568a[E.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18568a[E.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(E.b bVar, int i5) {
        int i6 = a.f18568a[bVar.ordinal()];
        if (i6 != 1) {
            return i6 != 2 ? 1 : 3;
        }
        return i5 == 2 ? 5 : 2;
    }

    public static int b(E.b bVar, int i5) {
        int i6 = a.f18568a[bVar.ordinal()];
        if (i6 != 1) {
            return i6 != 2 ? 1 : 3;
        }
        return i5 == 2 ? 5 : 1;
    }
}
