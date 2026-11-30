package com.disney.wdpro.android.mdx.views.anim;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes33.dex */
public abstract class a extends RecyclerView.g0 {
    private boolean animate;

    public a(View view) {
        super(view);
    }

    public boolean isAnimate() {
        return this.animate;
    }

    public void setAnimate(boolean z) {
        this.animate = z;
    }
}
