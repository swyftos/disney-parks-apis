package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class a0 implements z9.a {
    public final TextView addressCityTextView;
    public final TextView addressComaSeparator;
    public final TextView addressCountryTextView;
    public final TextView addressLine1TextView;
    public final TextView addressLine2TextView;
    public final TextView addressStateTextView;
    public final TextView addressZipTextView;
    public final TextView billingAddressLabelTextView;
    public final LinearLayout billingAddressLayout;
    public final AppCompatImageView cardImageHolder;
    public final TextView cardNameTxtView;
    public final LinearLayout cardSummaryInfo;
    public final RelativeLayout cardSummaryInfoTopBar;
    public final Button chooseWalletCardButton;
    public final LinearLayout deleteCardWarningLabel;
    public final AppCompatImageView deleteImageHolder;
    public final Button editWalletCardButton;
    public final LinearLayout expireCardErrorLabel;
    public final TextView expireTextView;
    public final LinearLayout graySpace3;
    public final LinearLayout graySpace4;
    public final LinearLayout invalidAddressErrorLabel;
    public final TextView issuerTxtViewLabel;
    private final LinearLayout rootView;
    public final LinearLayout starImageHolder;
    public final TextView tokenTxtView;
    public final TextView tokenTxtViewLabel;
    public final TextView tokenTxtViewPrefix;
    public final TextView walletDeletePrompt;
    public final TextView walletSummaryAddressErrorPrimary;
    public final TextView walletSummaryAddressErrorSuggestion;
    public final TextView walletSummaryDefaultBadgeLabel;
    public final TextView walletSummaryExpireErrorPrimary;
    public final TextView walletSummaryExpireErrorSuggestion;

    private a0(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, LinearLayout linearLayout2, AppCompatImageView appCompatImageView, TextView textView9, LinearLayout linearLayout3, RelativeLayout relativeLayout, Button button, LinearLayout linearLayout4, AppCompatImageView appCompatImageView2, Button button2, LinearLayout linearLayout5, TextView textView10, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, TextView textView11, LinearLayout linearLayout9, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20) {
        this.rootView = linearLayout;
        this.addressCityTextView = textView;
        this.addressComaSeparator = textView2;
        this.addressCountryTextView = textView3;
        this.addressLine1TextView = textView4;
        this.addressLine2TextView = textView5;
        this.addressStateTextView = textView6;
        this.addressZipTextView = textView7;
        this.billingAddressLabelTextView = textView8;
        this.billingAddressLayout = linearLayout2;
        this.cardImageHolder = appCompatImageView;
        this.cardNameTxtView = textView9;
        this.cardSummaryInfo = linearLayout3;
        this.cardSummaryInfoTopBar = relativeLayout;
        this.chooseWalletCardButton = button;
        this.deleteCardWarningLabel = linearLayout4;
        this.deleteImageHolder = appCompatImageView2;
        this.editWalletCardButton = button2;
        this.expireCardErrorLabel = linearLayout5;
        this.expireTextView = textView10;
        this.graySpace3 = linearLayout6;
        this.graySpace4 = linearLayout7;
        this.invalidAddressErrorLabel = linearLayout8;
        this.issuerTxtViewLabel = textView11;
        this.starImageHolder = linearLayout9;
        this.tokenTxtView = textView12;
        this.tokenTxtViewLabel = textView13;
        this.tokenTxtViewPrefix = textView14;
        this.walletDeletePrompt = textView15;
        this.walletSummaryAddressErrorPrimary = textView16;
        this.walletSummaryAddressErrorSuggestion = textView17;
        this.walletSummaryDefaultBadgeLabel = textView18;
        this.walletSummaryExpireErrorPrimary = textView19;
        this.walletSummaryExpireErrorSuggestion = textView20;
    }

    public static a0 a(View view) {
        AppCompatImageView appCompatImageViewA;
        AppCompatImageView appCompatImageViewA2;
        int i = com.disney.wdpro.f.addressCityTextView;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = com.disney.wdpro.f.addressComaSeparator;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = com.disney.wdpro.f.addressCountryTextView;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = com.disney.wdpro.f.addressLine1TextView;
                    TextView textView4 = (TextView) z9.b.a(view, i);
                    if (textView4 != null) {
                        i = com.disney.wdpro.f.addressLine2TextView;
                        TextView textView5 = (TextView) z9.b.a(view, i);
                        if (textView5 != null) {
                            i = com.disney.wdpro.f.addressStateTextView;
                            TextView textView6 = (TextView) z9.b.a(view, i);
                            if (textView6 != null) {
                                i = com.disney.wdpro.f.addressZipTextView;
                                TextView textView7 = (TextView) z9.b.a(view, i);
                                if (textView7 != null) {
                                    i = com.disney.wdpro.f.billingAddressLabelTextView;
                                    TextView textView8 = (TextView) z9.b.a(view, i);
                                    if (textView8 != null) {
                                        i = com.disney.wdpro.f.billingAddressLayout;
                                        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                                        if (linearLayout != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.cardImageHolder))) != null) {
                                            i = com.disney.wdpro.f.cardNameTxtView;
                                            TextView textView9 = (TextView) z9.b.a(view, i);
                                            if (textView9 != null) {
                                                i = com.disney.wdpro.f.cardSummaryInfo;
                                                LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                                if (linearLayout2 != null) {
                                                    i = com.disney.wdpro.f.cardSummaryInfoTopBar;
                                                    RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
                                                    if (relativeLayout != null) {
                                                        i = com.disney.wdpro.f.chooseWalletCardButton;
                                                        Button button = (Button) z9.b.a(view, i);
                                                        if (button != null) {
                                                            i = com.disney.wdpro.f.deleteCardWarningLabel;
                                                            LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                                            if (linearLayout3 != null && (appCompatImageViewA2 = z9.b.a(view, (i = com.disney.wdpro.f.deleteImageHolder))) != null) {
                                                                i = com.disney.wdpro.f.editWalletCardButton;
                                                                Button button2 = (Button) z9.b.a(view, i);
                                                                if (button2 != null) {
                                                                    i = com.disney.wdpro.f.expireCardErrorLabel;
                                                                    LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                                                    if (linearLayout4 != null) {
                                                                        i = com.disney.wdpro.f.expireTextView;
                                                                        TextView textView10 = (TextView) z9.b.a(view, i);
                                                                        if (textView10 != null) {
                                                                            i = com.disney.wdpro.f.graySpace3;
                                                                            LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                                            if (linearLayout5 != null) {
                                                                                i = com.disney.wdpro.f.graySpace4;
                                                                                LinearLayout linearLayout6 = (LinearLayout) z9.b.a(view, i);
                                                                                if (linearLayout6 != null) {
                                                                                    i = com.disney.wdpro.f.invalidAddressErrorLabel;
                                                                                    LinearLayout linearLayout7 = (LinearLayout) z9.b.a(view, i);
                                                                                    if (linearLayout7 != null) {
                                                                                        i = com.disney.wdpro.f.issuerTxtViewLabel;
                                                                                        TextView textView11 = (TextView) z9.b.a(view, i);
                                                                                        if (textView11 != null) {
                                                                                            i = com.disney.wdpro.f.starImageHolder;
                                                                                            LinearLayout linearLayout8 = (LinearLayout) z9.b.a(view, i);
                                                                                            if (linearLayout8 != null) {
                                                                                                i = com.disney.wdpro.f.tokenTxtView;
                                                                                                TextView textView12 = (TextView) z9.b.a(view, i);
                                                                                                if (textView12 != null) {
                                                                                                    i = com.disney.wdpro.f.tokenTxtViewLabel;
                                                                                                    TextView textView13 = (TextView) z9.b.a(view, i);
                                                                                                    if (textView13 != null) {
                                                                                                        i = com.disney.wdpro.f.tokenTxtViewPrefix;
                                                                                                        TextView textView14 = (TextView) z9.b.a(view, i);
                                                                                                        if (textView14 != null) {
                                                                                                            i = com.disney.wdpro.f.walletDeletePrompt;
                                                                                                            TextView textView15 = (TextView) z9.b.a(view, i);
                                                                                                            if (textView15 != null) {
                                                                                                                i = com.disney.wdpro.f.walletSummaryAddressErrorPrimary;
                                                                                                                TextView textView16 = (TextView) z9.b.a(view, i);
                                                                                                                if (textView16 != null) {
                                                                                                                    i = com.disney.wdpro.f.walletSummaryAddressErrorSuggestion;
                                                                                                                    TextView textView17 = (TextView) z9.b.a(view, i);
                                                                                                                    if (textView17 != null) {
                                                                                                                        i = com.disney.wdpro.f.walletSummaryDefaultBadgeLabel;
                                                                                                                        TextView textView18 = (TextView) z9.b.a(view, i);
                                                                                                                        if (textView18 != null) {
                                                                                                                            i = com.disney.wdpro.f.walletSummaryExpireErrorPrimary;
                                                                                                                            TextView textView19 = (TextView) z9.b.a(view, i);
                                                                                                                            if (textView19 != null) {
                                                                                                                                i = com.disney.wdpro.f.walletSummaryExpireErrorSuggestion;
                                                                                                                                TextView textView20 = (TextView) z9.b.a(view, i);
                                                                                                                                if (textView20 != null) {
                                                                                                                                    return new a0((LinearLayout) view, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, linearLayout, appCompatImageViewA, textView9, linearLayout2, relativeLayout, button, linearLayout3, appCompatImageViewA2, button2, linearLayout4, textView10, linearLayout5, linearLayout6, linearLayout7, textView11, linearLayout8, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20);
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

    public static a0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_wallet_card_summary, viewGroup, false);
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
