package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAInlineTooltipView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TnpCtaSectionLayoutBinding implements a {
    public final RecyclerView ctaSectionRecyclerview;
    public final CTAInlineTooltipView ctaTooltipView;
    private final View rootView;

    private TnpCtaSectionLayoutBinding(View view, RecyclerView recyclerView, CTAInlineTooltipView cTAInlineTooltipView) {
        this.rootView = view;
        this.ctaSectionRecyclerview = recyclerView;
        this.ctaTooltipView = cTAInlineTooltipView;
    }

    public static TnpCtaSectionLayoutBinding bind(View view) {
        int i = R.id.cta_section_recyclerview;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.cta_tooltip_view;
            CTAInlineTooltipView cTAInlineTooltipView = (CTAInlineTooltipView) b.a(view, i);
            if (cTAInlineTooltipView != null) {
                return new TnpCtaSectionLayoutBinding(view, recyclerViewA, cTAInlineTooltipView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TnpCtaSectionLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.tnp_cta_section_layout, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
