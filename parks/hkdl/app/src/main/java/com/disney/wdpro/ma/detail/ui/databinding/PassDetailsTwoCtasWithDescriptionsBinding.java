package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsTwoCtasWithDescriptionsBinding implements a {
    public final ConstraintLayout ctasContainer;
    public final View endCtaContainerView;
    public final TextView endCtaDescription;
    public final TextView endIconCta;
    private final ConstraintLayout rootView;
    public final View startCtaContainerView;
    public final TextView startCtaDescription;
    public final TextView startIconCta;
    public final View verticalSeparatorView;

    private PassDetailsTwoCtasWithDescriptionsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, TextView textView, TextView textView2, View view2, TextView textView3, TextView textView4, View view3) {
        this.rootView = constraintLayout;
        this.ctasContainer = constraintLayout2;
        this.endCtaContainerView = view;
        this.endCtaDescription = textView;
        this.endIconCta = textView2;
        this.startCtaContainerView = view2;
        this.startCtaDescription = textView3;
        this.startIconCta = textView4;
        this.verticalSeparatorView = view3;
    }

    public static PassDetailsTwoCtasWithDescriptionsBinding bind(View view) {
        View viewA;
        View viewA2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.endCtaContainerView;
        View viewA3 = b.a(view, i);
        if (viewA3 != null) {
            i = R.id.endCtaDescription;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.endIconCta;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (viewA = b.a(view, (i = R.id.startCtaContainerView))) != null) {
                    i = R.id.startCtaDescription;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.startIconCta;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null && (viewA2 = b.a(view, (i = R.id.verticalSeparatorView))) != null) {
                            return new PassDetailsTwoCtasWithDescriptionsBinding(constraintLayout, constraintLayout, viewA3, textView, textView2, viewA, textView3, textView4, viewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsTwoCtasWithDescriptionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsTwoCtasWithDescriptionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_two_ctas_with_descriptions, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
