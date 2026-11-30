package com.snap.camerakit.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rh implements zq4 {
    public final int a;
    public final Class b;
    public final boolean c;
    public final hx d;
    public final y22 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public rh(int i, Class cls, boolean z, hx hxVar, y22 y22Var, boolean z2, boolean z3, boolean z4) {
        vc0.j(hxVar, "asyncLayoutInflaterFactory");
        this.a = i;
        this.b = cls;
        this.c = z;
        this.d = hxVar;
        this.e = y22Var;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    public static final void c(int i, ViewStub viewStub, rh rhVar, oj5 oj5Var, View view, int i2, ViewGroup viewGroup) {
        vc0.j(viewStub, "$viewStub");
        vc0.j(rhVar, "this$0");
        vc0.j(oj5Var, "$emitter");
        vc0.j(view, "inflatedView");
        if (viewGroup == null) {
            return;
        }
        if (i != -1) {
            view.setId(i);
        }
        int iIndexOfChild = viewGroup.indexOfChild(viewStub);
        if (rhVar.h || viewStub.getLayoutParams() == null) {
            viewGroup.addView(view, iIndexOfChild);
        } else {
            viewGroup.removeViewInLayout(viewStub);
            viewGroup.addView(view, iIndexOfChild, viewStub.getLayoutParams());
            viewGroup.addView(viewStub, iIndexOfChild);
        }
        f(rhVar, oj5Var, view);
    }

    public static final void d(View view) {
        vc0.j(view, "$view");
        view.setVisibility(8);
    }

    public static final void e(final ViewStub viewStub, final rh rhVar, final oj5 oj5Var) {
        View viewFindViewById;
        vc0.j(viewStub, "$viewStub");
        vc0.j(rhVar, "this$0");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        final int inflatedId = viewStub.getInflatedId();
        ViewParent parent = viewStub.getParent();
        View view = null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Expected ViewStub [" + viewStub + "] to have a non-null parent view!");
            if (bs3Var.b(illegalStateException)) {
                return;
            }
            ud0.g(illegalStateException);
            return;
        }
        try {
            viewFindViewById = viewGroup.findViewById(inflatedId);
        } catch (Exception unused) {
            viewFindViewById = null;
        }
        if (viewFindViewById == null || viewStub.getLayoutResource() == rhVar.a) {
            view = viewFindViewById;
        } else {
            viewGroup.removeView(viewFindViewById);
        }
        if (view != null) {
            f(rhVar, oj5Var, view);
            return;
        }
        viewStub.setLayoutResource(rhVar.a);
        if (rhVar.c) {
            hx hxVar = rhVar.d;
            Context context = viewGroup.getContext();
            vc0.i(context, "viewParent.context");
            ((r.a) hxVar.a(context)).a(rhVar.a, viewGroup, new r.a.e() { // from class: com.snap.camerakit.internal.ph
                public final void a(View view2, int i, ViewGroup viewGroup2) {
                    rh.c(inflatedId, viewStub, rhVar, oj5Var, view2, i, viewGroup2);
                }
            });
            return;
        }
        View viewInflate = viewStub.inflate();
        ViewStub viewStub2 = new ViewStub(viewInflate.getContext());
        viewStub2.setId(viewStub.getId());
        viewStub2.setInflatedId(inflatedId);
        viewStub2.setLayoutResource(rhVar.a);
        viewStub2.setLayoutParams(viewStub.getLayoutParams());
        viewGroup.addView(viewStub2);
        f(rhVar, oj5Var, viewInflate);
    }

    public static final void f(rh rhVar, oj5 oj5Var, final View view) {
        if (rhVar.f) {
            view.setVisibility(0);
        }
        if (rhVar.g) {
            bs3 bs3Var = (bs3) oj5Var;
            if (!d04.a((gc0) bs3Var.get())) {
                d04.b(bs3Var, new lq5(new pg5() { // from class: com.snap.camerakit.internal.qh
                    @Override // com.snap.camerakit.internal.pg5
                    public final void b() {
                        rh.d(view);
                    }
                }));
            }
        }
        bs3 bs3Var2 = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var2.get())) {
            return;
        }
        Object objCast = rhVar.b.cast(view);
        vc0.d(objCast);
        bs3Var2.a(objCast);
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        y22 y22Var = this.e;
        if (y22Var != null) {
            bd4Var = bd4Var.I(new qz0(y22Var, u20.b));
        }
        return bd4Var.v0(new o7(this));
    }

    public final e34 b(final ViewStub viewStub) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.oh
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                rh.e(viewStub, this, oj5Var);
            }
        });
    }
}
