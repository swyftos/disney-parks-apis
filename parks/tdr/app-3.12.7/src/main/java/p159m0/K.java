package p159m0;

import android.content.Context;
import android.view.PointerIcon;

/* JADX INFO: compiled from: PointerIconCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointerIcon f47677a;

    /* JADX INFO: compiled from: PointerIconCompat.java */
    static class a {
        static PointerIcon a(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }
    }

    private K(PointerIcon pointerIcon) {
        this.f47677a = pointerIcon;
    }

    public static K b(Context context, int i10) {
        return new K(a.a(context, i10));
    }

    public Object a() {
        return this.f47677a;
    }
}
