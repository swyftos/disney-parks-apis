package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpItemLearnMoreBinding implements a {
    public final TextView learnMoreCardMessageTv;
    public final TextView learnMoreCardTitleTv;
    public final CardView learnMoreContainerCard;
    public final MAAssetView learnMoreImage;
    private final CardView rootView;
    public final TextView viewAllLearnMoreCta;

    private MmdpItemLearnMoreBinding(CardView cardView, TextView textView, TextView textView2, CardView cardView2, MAAssetView mAAssetView, TextView textView3) {
        this.rootView = cardView;
        this.learnMoreCardMessageTv = textView;
        this.learnMoreCardTitleTv = textView2;
        this.learnMoreContainerCard = cardView2;
        this.learnMoreImage = mAAssetView;
        this.viewAllLearnMoreCta = textView3;
    }

    public static MmdpItemLearnMoreBinding bind(View view) {
        int i = R.id.learnMoreCardMessageTv;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.learnMoreCardTitleTv;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                CardView cardView = (CardView) view;
                i = R.id.learnMoreImage;
                MAAssetView mAAssetViewA = b.a(view, i);
                if (mAAssetViewA != null) {
                    i = R.id.viewAllLearnMoreCta;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new MmdpItemLearnMoreBinding(cardView, textView, textView2, cardView, mAAssetViewA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpItemLearnMoreBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemLearnMoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_learn_more, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
