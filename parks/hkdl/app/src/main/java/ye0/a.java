package ye0;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class a extends y {
    public abstract boolean a();

    public boolean b() {
        if (isRunning()) {
            return false;
        }
        dispatchAnimationsFinished();
        return true;
    }

    protected void c(RecyclerView.f0 f0Var) {
    }

    protected void d(RecyclerView.f0 f0Var) {
    }

    protected void e(RecyclerView.f0 f0Var, boolean z) {
    }

    protected void f(RecyclerView.f0 f0Var, boolean z) {
    }

    protected void g(RecyclerView.f0 f0Var) {
    }

    protected void h(RecyclerView.f0 f0Var) {
    }

    protected void i(RecyclerView.f0 f0Var) {
    }

    protected void j(RecyclerView.f0 f0Var) {
    }

    public final void onAddFinished(RecyclerView.f0 f0Var) {
        c(f0Var);
    }

    public final void onAddStarting(RecyclerView.f0 f0Var) {
        d(f0Var);
    }

    public final void onChangeFinished(RecyclerView.f0 f0Var, boolean z) {
        e(f0Var, z);
    }

    public final void onChangeStarting(RecyclerView.f0 f0Var, boolean z) {
        f(f0Var, z);
    }

    public final void onMoveFinished(RecyclerView.f0 f0Var) {
        g(f0Var);
    }

    public final void onMoveStarting(RecyclerView.f0 f0Var) {
        h(f0Var);
    }

    public final void onRemoveFinished(RecyclerView.f0 f0Var) {
        i(f0Var);
    }

    public final void onRemoveStarting(RecyclerView.f0 f0Var) {
        j(f0Var);
    }
}
