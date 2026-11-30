package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class x {
    static int a(RecyclerView.c0 c0Var, u uVar, View view, View view2, RecyclerView.q qVar, boolean z) {
        if (qVar.getChildCount() == 0 || c0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(qVar.getPosition(view) - qVar.getPosition(view2)) + 1;
        }
        return Math.min(uVar.o(), uVar.d(view2) - uVar.g(view));
    }

    static int b(RecyclerView.c0 c0Var, u uVar, View view, View view2, RecyclerView.q qVar, boolean z, boolean z2) {
        if (qVar.getChildCount() == 0 || c0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (c0Var.b() - Math.max(qVar.getPosition(view), qVar.getPosition(view2))) - 1) : Math.max(0, Math.min(qVar.getPosition(view), qVar.getPosition(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(uVar.d(view2) - uVar.g(view)) / (Math.abs(qVar.getPosition(view) - qVar.getPosition(view2)) + 1))) + (uVar.n() - uVar.g(view)));
        }
        return iMax;
    }

    static int c(RecyclerView.c0 c0Var, u uVar, View view, View view2, RecyclerView.q qVar, boolean z) {
        if (qVar.getChildCount() == 0 || c0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c0Var.b();
        }
        return (int) (((uVar.d(view2) - uVar.g(view)) / (Math.abs(qVar.getPosition(view) - qVar.getPosition(view2)) + 1)) * c0Var.b());
    }
}
