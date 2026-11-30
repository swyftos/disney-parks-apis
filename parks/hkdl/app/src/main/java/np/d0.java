package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d0 implements s9.a {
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
        int i = pm.f.walletConsentLayout;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            i = pm.f.walletConsentOuterLayout;
            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
            if (linearLayout2 != null) {
                i = pm.f.walletConsentSummaryDescription;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = pm.f.walletConsentSummaryHeader;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = pm.f.walletConsentSummaryText;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = pm.f.walletHyperionConsentRejectCardsButton;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null) {
                                i = pm.f.walletHyperionConsentReviewCardsButton;
                                Button button = (Button) s9.b.a(view, i);
                                if (button != null) {
                                    i = pm.f.walletLogo;
                                    ImageView imageView = (ImageView) s9.b.a(view, i);
                                    if (imageView != null) {
                                        i = pm.f.walletShopDisneyConsentRejectCardsButton;
                                        TextView textView5 = (TextView) s9.b.a(view, i);
                                        if (textView5 != null) {
                                            i = pm.f.walletShopDisneyConsentReviewCardsButton;
                                            Button button2 = (Button) s9.b.a(view, i);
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
        View viewInflate = layoutInflater.inflate(pm.h.wallet_consent_fragment, viewGroup, false);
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
