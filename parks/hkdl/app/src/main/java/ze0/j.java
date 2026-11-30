package ze0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class j extends e {
    public RecyclerView.f0 a;

    public j(RecyclerView.f0 f0Var) {
        this.a = f0Var;
    }

    @Override // ze0.e
    public void a(RecyclerView.f0 f0Var) {
        if (this.a == f0Var) {
            this.a = null;
        }
    }

    @Override // ze0.e
    public RecyclerView.f0 b() {
        return this.a;
    }

    public String toString() {
        return "RemoveAnimationInfo{holder=" + this.a + '}';
    }
}
