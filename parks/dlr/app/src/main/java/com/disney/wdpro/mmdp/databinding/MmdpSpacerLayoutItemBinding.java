package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpSpacerLayoutItemBinding implements a {
    private final Space rootView;

    private MmdpSpacerLayoutItemBinding(Space space) {
        this.rootView = space;
    }

    public static MmdpSpacerLayoutItemBinding bind(View view) {
        if (view != null) {
            return new MmdpSpacerLayoutItemBinding((Space) view);
        }
        throw new NullPointerException("rootView");
    }

    public static MmdpSpacerLayoutItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpSpacerLayoutItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_spacer_layout_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Space getRoot() {
        return this.rootView;
    }
}
