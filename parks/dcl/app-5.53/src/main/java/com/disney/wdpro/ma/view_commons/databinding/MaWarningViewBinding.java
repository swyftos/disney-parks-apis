package com.disney.wdpro.ma.view_commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.view_commons.R$id;
import com.disney.wdpro.ma.view_commons.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaWarningViewBinding implements ViewBinding {
    public final Flow flow;
    public final CardView iconContainerCardView;
    public final MAAssetView iconImageView;
    public final TextView retryText;
    private final View rootView;
    public final View warningAccessibilityView;
    public final TextView warningTextView;

    private MaWarningViewBinding(View view, Flow flow, CardView cardView, MAAssetView mAAssetView, TextView textView, View view2, TextView textView2) {
        this.rootView = view;
        this.flow = flow;
        this.iconContainerCardView = cardView;
        this.iconImageView = mAAssetView;
        this.retryText = textView;
        this.warningAccessibilityView = view2;
        this.warningTextView = textView2;
    }

    public static MaWarningViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.ma_warning_view, viewGroup);
        return bind(viewGroup);
    }

    public static MaWarningViewBinding bind(View view) {
        CardView cardViewFindChildViewById;
        View viewFindChildViewById;
        int i = R$id.flow;
        Flow flowFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (flowFindChildViewById != null && (cardViewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.iconContainerCardView))) != null) {
            i = R$id.iconImageView;
            MAAssetView mAAssetView = (MAAssetView) ViewBindings.findChildViewById(view, i);
            if (mAAssetView != null) {
                i = R$id.retryText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.warningAccessibilityView))) != null) {
                    i = R$id.warningTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new MaWarningViewBinding(view, flowFindChildViewById, cardViewFindChildViewById, mAAssetView, textView, viewFindChildViewById, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
