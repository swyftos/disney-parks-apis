package qf0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes36.dex */
public abstract class b extends RecyclerView.g0 implements pf0.c {
    private final pf0.b mExpandState;

    public b(View view) {
        super(view);
        this.mExpandState = new pf0.b();
    }

    @Override // pf0.c
    public void a(int i) {
        this.mExpandState.b(i);
    }

    @Override // pf0.c
    public int b() {
        return this.mExpandState.a();
    }
}
