package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.custom_views.MmdpButton;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpCtaItemBinding implements a {
    public final MmdpButton ctaView;
    private final MmdpButton rootView;

    private MmdpCtaItemBinding(MmdpButton mmdpButton, MmdpButton mmdpButton2) {
        this.rootView = mmdpButton;
        this.ctaView = mmdpButton2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MmdpCtaItemBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        MmdpButton mmdpButton = (MmdpButton) view;
        return new MmdpCtaItemBinding(mmdpButton, mmdpButton);
    }

    public static MmdpCtaItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpCtaItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_cta_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MmdpButton getRoot() {
        return this.rootView;
    }
}
