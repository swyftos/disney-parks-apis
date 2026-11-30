package ze0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class i extends e {
    public RecyclerView.f0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public i(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
        this.a = f0Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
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
        return "MoveAnimationInfo{holder=" + this.a + ", fromX=" + this.b + ", fromY=" + this.c + ", toX=" + this.d + ", toY=" + this.e + '}';
    }
}
