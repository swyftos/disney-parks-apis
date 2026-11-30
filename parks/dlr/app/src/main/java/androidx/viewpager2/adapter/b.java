package androidx.viewpager2.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b extends RecyclerView.g0 {
    private b(FrameLayout frameLayout) {
        super(frameLayout);
    }

    static b c(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(r0.k());
        frameLayout.setSaveEnabled(false);
        return new b(frameLayout);
    }

    FrameLayout d() {
        return (FrameLayout) this.itemView;
    }
}
