package com.disney.wdpro.support.section;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import h80.g;

/* JADX INFO: loaded from: classes12.dex */
public class b extends com.disney.wdpro.commons.adapter.f.a {
    private final View fadeView;

    public b(ViewGroup viewGroup, int i) {
        this(viewGroup, i, null);
    }

    public void changeFade(boolean z) {
        View view = this.fadeView;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public b(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        super(viewGroup, i, onClickListener);
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(g.fade_view);
        this.fadeView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(onClickListener);
        }
    }
}
