package qf0;

import androidx.recyclerview.widget.RecyclerView;
import lf0.g;
import lf0.h;

/* JADX INFO: loaded from: classes36.dex */
public class d {
    public static boolean a(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        return hVar instanceof g ? ((g) hVar).u(g0Var, i) : hVar.onFailedToRecycleView(g0Var);
    }

    public static void b(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        if (hVar instanceof g) {
            ((g) hVar).X(g0Var, i);
        } else {
            hVar.onViewAttachedToWindow(g0Var);
        }
    }

    public static void c(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        if (hVar instanceof g) {
            ((g) hVar).z(g0Var, i);
        } else {
            hVar.onViewDetachedFromWindow(g0Var);
        }
    }

    public static void d(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        if (hVar instanceof h) {
            ((h) hVar).Q(g0Var, i);
        } else {
            hVar.onViewRecycled(g0Var);
        }
    }
}
