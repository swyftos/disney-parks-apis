package ie0;

import androidx.recyclerview.widget.RecyclerView;
import de0.g;
import de0.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class d {
    public static boolean a(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        return hVar instanceof g ? ((g) hVar).l(g0Var, i) : hVar.onFailedToRecycleView(g0Var);
    }

    public static void b(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        if (hVar instanceof g) {
            ((g) hVar).G(g0Var, i);
        } else {
            hVar.onViewAttachedToWindow(g0Var);
        }
    }

    public static void c(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        if (hVar instanceof g) {
            ((g) hVar).p(g0Var, i);
        } else {
            hVar.onViewDetachedFromWindow(g0Var);
        }
    }

    public static void d(RecyclerView.h hVar, RecyclerView.g0 g0Var, int i) {
        if (hVar instanceof h) {
            ((h) hVar).B(g0Var, i);
        } else {
            hVar.onViewRecycled(g0Var);
        }
    }
}
