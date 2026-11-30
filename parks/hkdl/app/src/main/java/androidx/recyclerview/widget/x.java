package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class x {
    static int a(RecyclerView.b0 b0Var, u uVar, View view, View view2, RecyclerView.q qVar, boolean z) {
        if (qVar.getChildCount() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(qVar.getPosition(view) - qVar.getPosition(view2)) + 1;
        }
        return Math.min(uVar.o(), uVar.d(view2) - uVar.g(view));
    }

    static int b(RecyclerView.b0 b0Var, u uVar, View view, View view2, RecyclerView.q qVar, boolean z, boolean z2) {
        if (qVar.getChildCount() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (b0Var.b() - Math.max(qVar.getPosition(view), qVar.getPosition(view2))) - 1) : Math.max(0, Math.min(qVar.getPosition(view), qVar.getPosition(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(uVar.d(view2) - uVar.g(view)) / (Math.abs(qVar.getPosition(view) - qVar.getPosition(view2)) + 1))) + (uVar.n() - uVar.g(view)));
        }
        return iMax;
    }

    static int c(RecyclerView.b0 b0Var, u uVar, View view, View view2, RecyclerView.q qVar, boolean z) {
        if (qVar.getChildCount() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return b0Var.b();
        }
        return (int) (((uVar.d(view2) - uVar.g(view)) / (Math.abs(qVar.getPosition(view) - qVar.getPosition(view2)) + 1)) * b0Var.b());
    }
}
