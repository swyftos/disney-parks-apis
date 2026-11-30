package com.snap.camerakit.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class va6 implements zq4 {
    public final int a;
    public final int b;
    public final hx c;

    public va6(int i, int i2, hx hxVar) {
        vc0.j(hxVar, "asyncLayoutInflaterFactory");
        this.a = i;
        this.b = i2;
        this.c = hxVar;
    }

    public static final void c(View view) {
        vc0.j(view, "$view");
        view.setVisibility(8);
    }

    public static final void d(final ViewGroup viewGroup, final va6 va6Var, final oj5 oj5Var) {
        View viewFindViewById;
        vc0.j(viewGroup, "$viewParent");
        vc0.j(va6Var, "this$0");
        vc0.j(oj5Var, "emitter");
        if (d04.a((gc0) ((bs3) oj5Var).get())) {
            return;
        }
        try {
            viewFindViewById = viewGroup.findViewById(va6Var.b);
        } catch (Exception unused) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            f(va6Var, oj5Var, viewFindViewById);
            return;
        }
        hx hxVar = va6Var.c;
        Context context = viewGroup.getContext();
        vc0.i(context, "viewParent.context");
        ((r.a) hxVar.a(context)).a(va6Var.a, viewGroup, new r.a.e() { // from class: com.snap.camerakit.internal.ta6
            public final void a(View view, int i, ViewGroup viewGroup2) {
                va6.e(this.a, viewGroup, oj5Var, view, i, viewGroup2);
            }
        });
    }

    public static final void e(va6 va6Var, ViewGroup viewGroup, oj5 oj5Var, View view, int i, ViewGroup viewGroup2) {
        vc0.j(va6Var, "this$0");
        vc0.j(viewGroup, "$viewParent");
        vc0.j(oj5Var, "$emitter");
        vc0.j(view, "inflatedView");
        int i2 = va6Var.b;
        if (i2 != -1) {
            view.setId(i2);
        }
        viewGroup.addView(view);
        f(va6Var, oj5Var, view);
    }

    public static final void f(va6 va6Var, oj5 oj5Var, final View view) {
        va6Var.getClass();
        view.setVisibility(0);
        bs3 bs3Var = (bs3) oj5Var;
        if (!d04.a((gc0) bs3Var.get())) {
            d04.b(bs3Var, new lq5(new pg5() { // from class: com.snap.camerakit.internal.ua6
                @Override // com.snap.camerakit.internal.pg5
                public final void b() {
                    va6.c(view);
                }
            }));
        }
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        Object objCast = hi1.class.cast(view);
        vc0.d(objCast);
        bs3Var.a(objCast);
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        return bd4Var.v0(new c16(this));
    }

    public final e34 b(final ViewGroup viewGroup) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.sa6
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                va6.d(viewGroup, this, oj5Var);
            }
        });
    }
}
