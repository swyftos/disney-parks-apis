package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ScrollbarHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class w {
    static int a(RecyclerView.B b10, t tVar, View view, View view2, RecyclerView.p pVar, boolean z10) {
        if (pVar.U() == 0 || b10.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(pVar.o0(view) - pVar.o0(view2)) + 1;
        }
        return Math.min(tVar.n(), tVar.d(view2) - tVar.g(view));
    }

    static int b(RecyclerView.B b10, t tVar, View view, View view2, RecyclerView.p pVar, boolean z10, boolean z11) {
        if (pVar.U() == 0 || b10.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (b10.b() - Math.max(pVar.o0(view), pVar.o0(view2))) - 1) : Math.max(0, Math.min(pVar.o0(view), pVar.o0(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(tVar.d(view2) - tVar.g(view)) / (Math.abs(pVar.o0(view) - pVar.o0(view2)) + 1))) + (tVar.m() - tVar.g(view)));
        }
        return iMax;
    }

    static int c(RecyclerView.B b10, t tVar, View view, View view2, RecyclerView.p pVar, boolean z10) {
        if (pVar.U() == 0 || b10.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return b10.b();
        }
        return (int) (((tVar.d(view2) - tVar.g(view)) / (Math.abs(pVar.o0(view) - pVar.o0(view2)) + 1)) * b10.b());
    }
}
