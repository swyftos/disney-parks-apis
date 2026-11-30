package androidx.core.view;

import android.content.Context;
import android.view.PointerIcon;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointerIcon f7362a;

    static class a {
        static PointerIcon a(Context context, int i6) {
            return PointerIcon.getSystemIcon(context, i6);
        }
    }

    private h0(PointerIcon pointerIcon) {
        this.f7362a = pointerIcon;
    }

    public static h0 b(Context context, int i6) {
        return new h0(a.a(context, i6));
    }

    public Object a() {
        return this.f7362a;
    }
}
