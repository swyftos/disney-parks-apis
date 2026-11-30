package nf0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes36.dex */
public class i extends e {
    public RecyclerView.g0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public i(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
        this.a = g0Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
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
        return "MoveAnimationInfo{holder=" + this.a + ", fromX=" + this.b + ", fromY=" + this.c + ", toX=" + this.d + ", toY=" + this.e + '}';
    }
}
