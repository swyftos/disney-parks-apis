package com.disney.wdpro.ma.view_commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.helper.widget.Flow;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.view_commons.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class MaWarningViewBinding implements a {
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

    public static MaWarningViewBinding bind(View view) {
        CardView cardViewA;
        MAAssetView mAAssetViewA;
        View viewA;
        int i = R.id.flow;
        Flow flowA = b.a(view, i);
        if (flowA != null && (cardViewA = b.a(view, (i = R.id.iconContainerCardView))) != null && (mAAssetViewA = b.a(view, (i = R.id.iconImageView))) != null) {
            i = R.id.retryText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA = b.a(view, (i = R.id.warningAccessibilityView))) != null) {
                i = R.id.warningTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new MaWarningViewBinding(view, flowA, cardViewA, mAAssetViewA, textView, viewA, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaWarningViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ma_warning_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
