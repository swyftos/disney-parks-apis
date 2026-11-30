package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuDisclaimerWithIconBinding implements a {
    public final Barrier barrier;
    public final View divider;
    public final ImageView iconImageView;
    public final TextView iconPeptasia;
    public final TextView oppDisclaimerText;
    public final TextView oppDisclaimerTitle;
    private final ConstraintLayout rootView;

    private OppDineMenuDisclaimerWithIconBinding(ConstraintLayout constraintLayout, Barrier barrier, View view, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.barrier = barrier;
        this.divider = view;
        this.iconImageView = imageView;
        this.iconPeptasia = textView;
        this.oppDisclaimerText = textView2;
        this.oppDisclaimerTitle = textView3;
    }

    public static OppDineMenuDisclaimerWithIconBinding bind(View view) {
        View viewA;
        int i = R.id.barrier;
        Barrier barrierA = b.a(view, i);
        if (barrierA != null && (viewA = b.a(view, (i = R.id.divider))) != null) {
            i = R.id.icon_image_view;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.icon_peptasia;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.opp_disclaimer_text;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.opp_disclaimer_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new OppDineMenuDisclaimerWithIconBinding((ConstraintLayout) view, barrierA, viewA, imageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuDisclaimerWithIconBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuDisclaimerWithIconBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_disclaimer_with_icon, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
