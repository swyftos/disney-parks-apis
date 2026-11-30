package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArplusExploreLensesCtaBinding implements a {
    public final ImageView arPlusExploreLensesIcon;
    public final GlueTextView expandComponentText;
    public final LinearLayout exploreLensesCta;
    private final LinearLayout rootView;

    private ArplusExploreLensesCtaBinding(LinearLayout linearLayout, ImageView imageView, GlueTextView glueTextView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.arPlusExploreLensesIcon = imageView;
        this.expandComponentText = glueTextView;
        this.exploreLensesCta = linearLayout2;
    }

    public static ArplusExploreLensesCtaBinding bind(View view) {
        GlueTextView glueTextViewA;
        int i = R.id.ar_plus_explore_lenses_icon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null || (glueTextViewA = b.a(view, (i = R.id.expand_component_text))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new ArplusExploreLensesCtaBinding(linearLayout, imageView, glueTextViewA, linearLayout);
    }

    public static ArplusExploreLensesCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArplusExploreLensesCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.arplus_explore_lenses_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
