package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsWhatsThisItemViewBinding implements a {
    public final Group ctaGroup;
    public final View findOutWhereYouCanGoAccessibilityView;
    public final TextView findOutWhereYouCanGoText;
    public final Barrier iconBarrier;
    public final CardView iconContainerCardView;
    public final MAAssetView iconImageView;
    public final MAAssetView iconWithoutContainer;
    private final ConstraintLayout rootView;
    public final View whatsThisAccessibilityView;
    public final TextView whatsThisDescriptionView;
    public final TextView whatsThisTitle;
    public final TextView whereYouCanGoIconView;

    private PassDetailsWhatsThisItemViewBinding(ConstraintLayout constraintLayout, Group group, View view, TextView textView, Barrier barrier, CardView cardView, MAAssetView mAAssetView, MAAssetView mAAssetView2, View view2, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.ctaGroup = group;
        this.findOutWhereYouCanGoAccessibilityView = view;
        this.findOutWhereYouCanGoText = textView;
        this.iconBarrier = barrier;
        this.iconContainerCardView = cardView;
        this.iconImageView = mAAssetView;
        this.iconWithoutContainer = mAAssetView2;
        this.whatsThisAccessibilityView = view2;
        this.whatsThisDescriptionView = textView2;
        this.whatsThisTitle = textView3;
        this.whereYouCanGoIconView = textView4;
    }

    public static PassDetailsWhatsThisItemViewBinding bind(View view) {
        View viewA;
        Barrier barrierA;
        CardView cardViewA;
        MAAssetView mAAssetViewA;
        MAAssetView mAAssetViewA2;
        View viewA2;
        int i = R.id.ctaGroup;
        Group groupA = b.a(view, i);
        if (groupA != null && (viewA = b.a(view, (i = R.id.findOutWhereYouCanGoAccessibilityView))) != null) {
            i = R.id.findOutWhereYouCanGoText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (barrierA = b.a(view, (i = R.id.iconBarrier))) != null && (cardViewA = b.a(view, (i = R.id.iconContainerCardView))) != null && (mAAssetViewA = b.a(view, (i = R.id.iconImageView))) != null && (mAAssetViewA2 = b.a(view, (i = R.id.iconWithoutContainer))) != null && (viewA2 = b.a(view, (i = R.id.whatsThisAccessibilityView))) != null) {
                i = R.id.whatsThisDescriptionView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.whatsThisTitle;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.whereYouCanGoIconView;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            return new PassDetailsWhatsThisItemViewBinding((ConstraintLayout) view, groupA, viewA, textView, barrierA, cardViewA, mAAssetViewA, mAAssetViewA2, viewA2, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsWhatsThisItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsWhatsThisItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_whats_this_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
