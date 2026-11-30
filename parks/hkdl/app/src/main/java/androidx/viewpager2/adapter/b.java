package androidx.viewpager2.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends RecyclerView.f0 {
    private b(FrameLayout frameLayout) {
        super(frameLayout);
    }

    static b f(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(q0.j());
        frameLayout.setSaveEnabled(false);
        return new b(frameLayout);
    }

    FrameLayout g() {
        return (FrameLayout) this.itemView;
    }
}
