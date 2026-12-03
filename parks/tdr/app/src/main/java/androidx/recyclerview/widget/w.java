package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ScrollbarHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class w {
    static int a(RecyclerView.B b5, t tVar, View view, View view2, RecyclerView.p pVar, boolean z4) {
        if (pVar.U() == 0 || b5.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return Math.abs(pVar.o0(view) - pVar.o0(view2)) + 1;
        }
        return Math.min(tVar.n(), tVar.d(view2) - tVar.g(view));
    }

    static int b(RecyclerView.B b5, t tVar, View view, View view2, RecyclerView.p pVar, boolean z4, boolean z5) {
        if (pVar.U() == 0 || b5.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z5 ? Math.max(0, (b5.b() - Math.max(pVar.o0(view), pVar.o0(view2))) - 1) : Math.max(0, Math.min(pVar.o0(view), pVar.o0(view2)));
        if (z4) {
            return Math.round((iMax * (Math.abs(tVar.d(view2) - tVar.g(view)) / (Math.abs(pVar.o0(view) - pVar.o0(view2)) + 1))) + (tVar.m() - tVar.g(view)));
        }
        return iMax;
    }

    static int c(RecyclerView.B b5, t tVar, View view, View view2, RecyclerView.p pVar, boolean z4) {
        if (pVar.U() == 0 || b5.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return b5.b();
        }
        return (int) (((tVar.d(view2) - tVar.g(view)) / (Math.abs(pVar.o0(view) - pVar.o0(view2)) + 1)) * b5.b());
    }
}
