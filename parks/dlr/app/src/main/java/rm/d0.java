package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d0 implements z9.a {
    private final LinearLayout rootView;
    public final LinearLayout walletConsentLayout;
    public final LinearLayout walletConsentOuterLayout;
    public final TextView walletConsentSummaryDescription;
    public final TextView walletConsentSummaryHeader;
    public final TextView walletConsentSummaryText;
    public final TextView walletHyperionConsentRejectCardsButton;
    public final Button walletHyperionConsentReviewCardsButton;
    public final ImageView walletLogo;
    public final TextView walletShopDisneyConsentRejectCardsButton;
    public final Button walletShopDisneyConsentReviewCardsButton;

    private d0(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, Button button, ImageView imageView, TextView textView5, Button button2) {
        this.rootView = linearLayout;
        this.walletConsentLayout = linearLayout2;
        this.walletConsentOuterLayout = linearLayout3;
        this.walletConsentSummaryDescription = textView;
        this.walletConsentSummaryHeader = textView2;
        this.walletConsentSummaryText = textView3;
        this.walletHyperionConsentRejectCardsButton = textView4;
        this.walletHyperionConsentReviewCardsButton = button;
        this.walletLogo = imageView;
        this.walletShopDisneyConsentRejectCardsButton = textView5;
        this.walletShopDisneyConsentReviewCardsButton = button2;
    }

    public static d0 a(View view) {
        int i = com.disney.wdpro.f.walletConsentLayout;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = com.disney.wdpro.f.walletConsentOuterLayout;
            LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
            if (linearLayout2 != null) {
                i = com.disney.wdpro.f.walletConsentSummaryDescription;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    i = com.disney.wdpro.f.walletConsentSummaryHeader;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        i = com.disney.wdpro.f.walletConsentSummaryText;
                        TextView textView3 = (TextView) z9.b.a(view, i);
                        if (textView3 != null) {
                            i = com.disney.wdpro.f.walletHyperionConsentRejectCardsButton;
                            TextView textView4 = (TextView) z9.b.a(view, i);
                            if (textView4 != null) {
                                i = com.disney.wdpro.f.walletHyperionConsentReviewCardsButton;
                                Button button = (Button) z9.b.a(view, i);
                                if (button != null) {
                                    i = com.disney.wdpro.f.walletLogo;
                                    ImageView imageView = (ImageView) z9.b.a(view, i);
                                    if (imageView != null) {
                                        i = com.disney.wdpro.f.walletShopDisneyConsentRejectCardsButton;
                                        TextView textView5 = (TextView) z9.b.a(view, i);
                                        if (textView5 != null) {
                                            i = com.disney.wdpro.f.walletShopDisneyConsentReviewCardsButton;
                                            Button button2 = (Button) z9.b.a(view, i);
                                            if (button2 != null) {
                                                return new d0((LinearLayout) view, linearLayout, linearLayout2, textView, textView2, textView3, textView4, button, imageView, textView5, button2);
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

    public static d0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.wallet_consent_fragment, viewGroup, false);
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
