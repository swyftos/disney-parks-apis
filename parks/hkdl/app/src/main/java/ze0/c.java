package ze0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c extends e {
    public RecyclerView.f0 a;
    public RecyclerView.f0 b;
    public int c;
    public int d;
    public int e;
    public int f;

    public c(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
        this.b = f0Var;
        this.a = f0Var2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    @Override // ze0.e
    public void a(RecyclerView.f0 f0Var) {
        if (this.b == f0Var) {
            this.b = null;
        }
        if (this.a == f0Var) {
            this.a = null;
        }
        if (this.b == null && this.a == null) {
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // ze0.e
    public RecyclerView.f0 b() {
        RecyclerView.f0 f0Var = this.b;
        return f0Var != null ? f0Var : this.a;
    }

    public String toString() {
        return "ChangeInfo{, oldHolder=" + this.b + ", newHolder=" + this.a + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
    }
}
