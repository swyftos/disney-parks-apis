package cf0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b extends RecyclerView.f0 implements bf0.c {
    private final bf0.b mExpandState;

    public b(View view) {
        super(view);
        this.mExpandState = new bf0.b();
    }

    @Override // bf0.c
    public void a(int i) {
        this.mExpandState.b(i);
    }

    @Override // bf0.c
    public int d() {
        return this.mExpandState.a();
    }
}
