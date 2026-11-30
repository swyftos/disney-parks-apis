package mf0;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;

/* JADX INFO: loaded from: classes36.dex */
public abstract class a extends y {
    public abstract boolean a();

    public boolean b() {
        if (isRunning()) {
            return false;
        }
        dispatchAnimationsFinished();
        return true;
    }

    protected void c(RecyclerView.g0 g0Var) {
    }

    protected void d(RecyclerView.g0 g0Var) {
    }

    protected void e(RecyclerView.g0 g0Var, boolean z) {
    }

    protected void f(RecyclerView.g0 g0Var, boolean z) {
    }

    protected void g(RecyclerView.g0 g0Var) {
    }

    protected void h(RecyclerView.g0 g0Var) {
    }

    protected void i(RecyclerView.g0 g0Var) {
    }

    protected void j(RecyclerView.g0 g0Var) {
    }

    public final void onAddFinished(RecyclerView.g0 g0Var) {
        c(g0Var);
    }

    public final void onAddStarting(RecyclerView.g0 g0Var) {
        d(g0Var);
    }

    public final void onChangeFinished(RecyclerView.g0 g0Var, boolean z) {
        e(g0Var, z);
    }

    public final void onChangeStarting(RecyclerView.g0 g0Var, boolean z) {
        f(g0Var, z);
    }

    public final void onMoveFinished(RecyclerView.g0 g0Var) {
        g(g0Var);
    }

    public final void onMoveStarting(RecyclerView.g0 g0Var) {
        h(g0Var);
    }

    public final void onRemoveFinished(RecyclerView.g0 g0Var) {
        i(g0Var);
    }

    public final void onRemoveStarting(RecyclerView.g0 g0Var) {
        j(g0Var);
    }
}
