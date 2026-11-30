package ze0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a extends e {
    public RecyclerView.f0 a;

    public a(RecyclerView.f0 f0Var) {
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
        return "AddAnimationInfo{holder=" + this.a + '}';
    }
}
