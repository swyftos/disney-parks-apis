package yj;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i0 implements m6 {
    public static final le c = new le(new ze());
    public final String a;
    public final String b;

    public i0(View view) {
        String strA;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() != 0) {
            strA = wi.a(view, "null");
        } else {
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            strA = view2 != null ? wi.a(view2, null) : null;
        }
        this.a = strA;
        this.b = c.a(view);
    }

    @Override // yj.m6
    public final String a() {
        return this.b;
    }
}
