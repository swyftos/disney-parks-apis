package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class z implements z9.a {
    public final TextView cardAddressCity;
    public final TextView cardAddressComma;
    public final TextView cardAddressCountry;
    public final TextView cardAddressLine1;
    public final TextView cardAddressLine2;
    public final TextView cardAddressLineState;
    public final TextView cardAddressLineZip;
    public final ImageView cardEditCarrot;
    public final TextView cardHolderName;
    public final TextView cardIssuerName;
    public final TextView cardSecondaryInformation;
    public final LinearLayout defaultCardImageView;
    public final FrameLayout errorMessageContainer;
    public final LinearLayout expiryDateErrorMessage;
    public final LinearLayout invalidAddressErrorMessage;
    public final ImageView issuerImageView;
    public final TextView rewardsCardErrorBoldText;
    public final LinearLayout rewardsCardErrorMessage;
    public final TextView rewardsCardErrorNormalText;
    private final RelativeLayout rootView;
    public final AppCompatImageView starImageHolder;
    public final TextView walletCardAddressErrorPrimary;
    public final TextView walletCardAddressErrorSuggestion;
    public final RelativeLayout walletCardContainer;
    public final TextView walletCardExpiryErrorPrimary;
    public final TextView walletCardExpiryErrorSuggestion;
    public final RadioButton walletCardRadioButton;
    public final TextView walletDefaultBadgeLabel;
    public final CheckBox walletGiftCardCheckBox;
    public final RelativeLayout walletItemContainer;
    public final LinearLayout walletItemSelectorContainer;

    private z(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ImageView imageView, TextView textView8, TextView textView9, TextView textView10, LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView2, TextView textView11, LinearLayout linearLayout4, TextView textView12, AppCompatImageView appCompatImageView, TextView textView13, TextView textView14, RelativeLayout relativeLayout2, TextView textView15, TextView textView16, RadioButton radioButton, TextView textView17, CheckBox checkBox, RelativeLayout relativeLayout3, LinearLayout linearLayout5) {
        this.rootView = relativeLayout;
        this.cardAddressCity = textView;
        this.cardAddressComma = textView2;
        this.cardAddressCountry = textView3;
        this.cardAddressLine1 = textView4;
        this.cardAddressLine2 = textView5;
        this.cardAddressLineState = textView6;
        this.cardAddressLineZip = textView7;
        this.cardEditCarrot = imageView;
        this.cardHolderName = textView8;
        this.cardIssuerName = textView9;
        this.cardSecondaryInformation = textView10;
        this.defaultCardImageView = linearLayout;
        this.errorMessageContainer = frameLayout;
        this.expiryDateErrorMessage = linearLayout2;
        this.invalidAddressErrorMessage = linearLayout3;
        this.issuerImageView = imageView2;
        this.rewardsCardErrorBoldText = textView11;
        this.rewardsCardErrorMessage = linearLayout4;
        this.rewardsCardErrorNormalText = textView12;
        this.starImageHolder = appCompatImageView;
        this.walletCardAddressErrorPrimary = textView13;
        this.walletCardAddressErrorSuggestion = textView14;
        this.walletCardContainer = relativeLayout2;
        this.walletCardExpiryErrorPrimary = textView15;
        this.walletCardExpiryErrorSuggestion = textView16;
        this.walletCardRadioButton = radioButton;
        this.walletDefaultBadgeLabel = textView17;
        this.walletGiftCardCheckBox = checkBox;
        this.walletItemContainer = relativeLayout3;
        this.walletItemSelectorContainer = linearLayout5;
    }

    public static z a(View view) {
        AppCompatImageView appCompatImageViewA;
        int i = com.disney.wdpro.f.cardAddressCity;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = com.disney.wdpro.f.cardAddressComma;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = com.disney.wdpro.f.cardAddressCountry;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = com.disney.wdpro.f.cardAddressLine1;
                    TextView textView4 = (TextView) z9.b.a(view, i);
                    if (textView4 != null) {
                        i = com.disney.wdpro.f.cardAddressLine2;
                        TextView textView5 = (TextView) z9.b.a(view, i);
                        if (textView5 != null) {
                            i = com.disney.wdpro.f.cardAddressLineState;
                            TextView textView6 = (TextView) z9.b.a(view, i);
                            if (textView6 != null) {
                                i = com.disney.wdpro.f.cardAddressLineZip;
                                TextView textView7 = (TextView) z9.b.a(view, i);
                                if (textView7 != null) {
                                    i = com.disney.wdpro.f.cardEditCarrot;
                                    ImageView imageView = (ImageView) z9.b.a(view, i);
                                    if (imageView != null) {
                                        i = com.disney.wdpro.f.cardHolderName;
                                        TextView textView8 = (TextView) z9.b.a(view, i);
                                        if (textView8 != null) {
                                            i = com.disney.wdpro.f.cardIssuerName;
                                            TextView textView9 = (TextView) z9.b.a(view, i);
                                            if (textView9 != null) {
                                                i = com.disney.wdpro.f.cardSecondaryInformation;
                                                TextView textView10 = (TextView) z9.b.a(view, i);
                                                if (textView10 != null) {
                                                    i = com.disney.wdpro.f.defaultCardImageView;
                                                    LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                                                    if (linearLayout != null) {
                                                        i = com.disney.wdpro.f.errorMessageContainer;
                                                        FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
                                                        if (frameLayout != null) {
                                                            i = com.disney.wdpro.f.expiryDateErrorMessage;
                                                            LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                                            if (linearLayout2 != null) {
                                                                i = com.disney.wdpro.f.invalidAddressErrorMessage;
                                                                LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                                                if (linearLayout3 != null) {
                                                                    i = com.disney.wdpro.f.issuerImageView;
                                                                    ImageView imageView2 = (ImageView) z9.b.a(view, i);
                                                                    if (imageView2 != null) {
                                                                        i = com.disney.wdpro.f.rewardsCardErrorBoldText;
                                                                        TextView textView11 = (TextView) z9.b.a(view, i);
                                                                        if (textView11 != null) {
                                                                            i = com.disney.wdpro.f.rewardsCardErrorMessage;
                                                                            LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                                                            if (linearLayout4 != null) {
                                                                                i = com.disney.wdpro.f.rewardsCardErrorNormalText;
                                                                                TextView textView12 = (TextView) z9.b.a(view, i);
                                                                                if (textView12 != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.starImageHolder))) != null) {
                                                                                    i = com.disney.wdpro.f.walletCardAddressErrorPrimary;
                                                                                    TextView textView13 = (TextView) z9.b.a(view, i);
                                                                                    if (textView13 != null) {
                                                                                        i = com.disney.wdpro.f.walletCardAddressErrorSuggestion;
                                                                                        TextView textView14 = (TextView) z9.b.a(view, i);
                                                                                        if (textView14 != null) {
                                                                                            i = com.disney.wdpro.f.walletCardContainer;
                                                                                            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
                                                                                            if (relativeLayout != null) {
                                                                                                i = com.disney.wdpro.f.walletCardExpiryErrorPrimary;
                                                                                                TextView textView15 = (TextView) z9.b.a(view, i);
                                                                                                if (textView15 != null) {
                                                                                                    i = com.disney.wdpro.f.walletCardExpiryErrorSuggestion;
                                                                                                    TextView textView16 = (TextView) z9.b.a(view, i);
                                                                                                    if (textView16 != null) {
                                                                                                        i = com.disney.wdpro.f.walletCardRadioButton;
                                                                                                        RadioButton radioButton = (RadioButton) z9.b.a(view, i);
                                                                                                        if (radioButton != null) {
                                                                                                            i = com.disney.wdpro.f.walletDefaultBadgeLabel;
                                                                                                            TextView textView17 = (TextView) z9.b.a(view, i);
                                                                                                            if (textView17 != null) {
                                                                                                                i = com.disney.wdpro.f.walletGiftCardCheckBox;
                                                                                                                CheckBox checkBox = (CheckBox) z9.b.a(view, i);
                                                                                                                if (checkBox != null) {
                                                                                                                    RelativeLayout relativeLayout2 = (RelativeLayout) view;
                                                                                                                    i = com.disney.wdpro.f.walletItemSelectorContainer;
                                                                                                                    LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                                                                                    if (linearLayout5 != null) {
                                                                                                                        return new z(relativeLayout2, textView, textView2, textView3, textView4, textView5, textView6, textView7, imageView, textView8, textView9, textView10, linearLayout, frameLayout, linearLayout2, linearLayout3, imageView2, textView11, linearLayout4, textView12, appCompatImageViewA, textView13, textView14, relativeLayout, textView15, textView16, radioButton, textView17, checkBox, relativeLayout2, linearLayout5);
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

    public static z c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static z d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_wallet_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
