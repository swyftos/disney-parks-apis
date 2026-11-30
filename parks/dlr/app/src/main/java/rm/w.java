package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class w implements z9.a {
    public final TextView appliedAmount;
    public final TextView backupPaymentLabel;
    public final TextView cardHolderNmTxtView;
    public final AppCompatImageView cardImageHolder;
    public final LinearLayout cardTileErrorLayout;
    public final TextView cardTileErrorText;
    public final TextView creditCardIssuerTitle;
    public final ImageButton creditCardSlideRightButton;
    public final LinearLayout creditCardTileLayout;
    public final LinearLayout creditDisplayOuterLayout;
    private final LinearLayout rootView;
    public final View separatorLine;
    public final TextView tokenTxtView;
    public final TextView tokenTxtViewPrefix;
    public final TextView valueLabelTextView;

    private w(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, AppCompatImageView appCompatImageView, LinearLayout linearLayout2, TextView textView4, TextView textView5, ImageButton imageButton, LinearLayout linearLayout3, LinearLayout linearLayout4, View view, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = linearLayout;
        this.appliedAmount = textView;
        this.backupPaymentLabel = textView2;
        this.cardHolderNmTxtView = textView3;
        this.cardImageHolder = appCompatImageView;
        this.cardTileErrorLayout = linearLayout2;
        this.cardTileErrorText = textView4;
        this.creditCardIssuerTitle = textView5;
        this.creditCardSlideRightButton = imageButton;
        this.creditCardTileLayout = linearLayout3;
        this.creditDisplayOuterLayout = linearLayout4;
        this.separatorLine = view;
        this.tokenTxtView = textView6;
        this.tokenTxtViewPrefix = textView7;
        this.valueLabelTextView = textView8;
    }

    public static w a(View view) {
        AppCompatImageView appCompatImageViewA;
        View viewA;
        int i = com.disney.wdpro.f.appliedAmount;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = com.disney.wdpro.f.backupPaymentLabel;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = com.disney.wdpro.f.cardHolderNmTxtView;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.cardImageHolder))) != null) {
                    i = com.disney.wdpro.f.cardTileErrorLayout;
                    LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                    if (linearLayout != null) {
                        i = com.disney.wdpro.f.cardTileErrorText;
                        TextView textView4 = (TextView) z9.b.a(view, i);
                        if (textView4 != null) {
                            i = com.disney.wdpro.f.creditCardIssuerTitle;
                            TextView textView5 = (TextView) z9.b.a(view, i);
                            if (textView5 != null) {
                                i = com.disney.wdpro.f.creditCardSlideRightButton;
                                ImageButton imageButton = (ImageButton) z9.b.a(view, i);
                                if (imageButton != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) view;
                                    i = com.disney.wdpro.f.creditDisplayOuterLayout;
                                    LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                    if (linearLayout3 != null && (viewA = z9.b.a(view, (i = com.disney.wdpro.f.separatorLine))) != null) {
                                        i = com.disney.wdpro.f.tokenTxtView;
                                        TextView textView6 = (TextView) z9.b.a(view, i);
                                        if (textView6 != null) {
                                            i = com.disney.wdpro.f.tokenTxtViewPrefix;
                                            TextView textView7 = (TextView) z9.b.a(view, i);
                                            if (textView7 != null) {
                                                i = com.disney.wdpro.f.valueLabelTextView;
                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                if (textView8 != null) {
                                                    return new w(linearLayout2, textView, textView2, textView3, appCompatImageViewA, linearLayout, textView4, textView5, imageButton, linearLayout2, linearLayout3, viewA, textView6, textView7, textView8);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static w c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static w d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_credit_card_tile, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
