package nf0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes36.dex */
public class j extends e {
    public RecyclerView.g0 a;

    public j(RecyclerView.g0 g0Var) {
        this.a = g0Var;
    }

    @Override // nf0.e
    public void a(RecyclerView.g0 g0Var) {
        if (this.a == g0Var) {
            this.a = null;
        }
    }

    @Override // nf0.e
    public RecyclerView.g0 b() {
        return this.a;
    }

    public String toString() {
        return "RemoveAnimationInfo{holder=" + this.a + '}';
    }
}
