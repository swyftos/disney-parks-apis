package cf0;

import androidx.recyclerview.widget.RecyclerView;
import xe0.g;
import xe0.h;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class d {
    public static boolean a(RecyclerView.h hVar, RecyclerView.f0 f0Var, int i) {
        return hVar instanceof g ? ((g) hVar).i(f0Var, i) : hVar.onFailedToRecycleView(f0Var);
    }

    public static void b(RecyclerView.h hVar, RecyclerView.f0 f0Var, int i) {
        if (hVar instanceof g) {
            ((g) hVar).G(f0Var, i);
        } else {
            hVar.onViewAttachedToWindow(f0Var);
        }
    }

    public static void c(RecyclerView.h hVar, RecyclerView.f0 f0Var, int i) {
        if (hVar instanceof g) {
            ((g) hVar).m(f0Var, i);
        } else {
            hVar.onViewDetachedFromWindow(f0Var);
        }
    }

    public static void d(RecyclerView.h hVar, RecyclerView.f0 f0Var, int i) {
        if (hVar instanceof h) {
            ((h) hVar).B(f0Var, i);
        } else {
            hVar.onViewRecycled(f0Var);
        }
    }
}
