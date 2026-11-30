package androidx.core.view;

import android.content.Context;
import android.view.PointerIcon;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointerIcon f7464a;

    static class a {
        static PointerIcon a(Context context, int i6) {
            return PointerIcon.getSystemIcon(context, i6);
        }
    }

    private g0(PointerIcon pointerIcon) {
        this.f7464a = pointerIcon;
    }

    public static g0 b(Context context, int i6) {
        return new g0(a.a(context, i6));
    }

    public Object a() {
        return this.f7464a;
    }
}
