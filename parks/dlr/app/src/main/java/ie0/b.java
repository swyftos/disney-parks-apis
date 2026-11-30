package ie0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class b extends RecyclerView.g0 implements he0.c {
    private final he0.b mExpandState;

    public b(View view) {
        super(view);
        this.mExpandState = new he0.b();
    }

    @Override // he0.c
    public void a(int i) {
        this.mExpandState.b(i);
    }

    @Override // he0.c
    public int b() {
        return this.mExpandState.a();
    }
}
