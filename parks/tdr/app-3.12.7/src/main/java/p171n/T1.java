package p171n;

import androidx.camera.core.impl.E;

/* JADX INFO: compiled from: TemplateTypeUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class T1 {

    /* JADX INFO: compiled from: TemplateTypeUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f48316a;

        static {
            int[] iArr = new int[E.b.values().length];
            f48316a = iArr;
            try {
                iArr[E.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48316a[E.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48316a[E.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48316a[E.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48316a[E.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(E.b bVar, int i10) {
        int i11 = a.f48316a[bVar.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? 1 : 3;
        }
        return i10 == 2 ? 5 : 2;
    }

    public static int b(E.b bVar, int i10) {
        int i11 = a.f48316a[bVar.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? 1 : 3;
        }
        return i10 == 2 ? 5 : 1;
    }
}
