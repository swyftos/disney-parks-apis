package fe0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public class j extends e {
    public RecyclerView.g0 a;

    public j(RecyclerView.g0 g0Var) {
        this.a = g0Var;
    }

    @Override // fe0.e
    public void a(RecyclerView.g0 g0Var) {
        if (this.a == g0Var) {
            this.a = null;
        }
    }

    @Override // fe0.e
    public RecyclerView.g0 b() {
        return this.a;
    }

    public String toString() {
        return "RemoveAnimationInfo{holder=" + this.a + '}';
    }
}
