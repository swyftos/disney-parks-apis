package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements z9.a {
    public final ImageView amxCardIconView;
    public final TextView cardHolderNameErrorLabel;
    public final DpayHyperionContentAwareTextField cardHolderNameField;
    public final LinearLayout cardLogoLayout;
    public final TextView cardMergeErrorLabel;
    public final ImageView chnaUnPyCardIconView;
    public final TextView creditAddressLineOneErrorLabel;
    public final DpayHyperionContentAwareTextField creditAddressLineOneField;
    public final TextView creditAddressLineTwoErrorLabel;
    public final DpayHyperionContentAwareTextField creditAddressLineTwoField;
    public final TextView creditAddressSectionLabel;
    public final TextView creditCardNumberErrorLabel;
    public final DpayHyperionContentAwareTextField creditCardNumberField;
    public final TextView creditCardUsage;
    public final TextView creditCardUsageExtra;
    public final TextView creditCityErrorLabel;
    public final DpayHyperionContentAwareTextField creditCityField;
    public final LinearLayout creditContainerHomePhoneNumber;
    public final DpayHyperionInternationalPhoneNumberPicker creditCountryCodePicker;
    public final TextView creditCountryErrorLabel;
    public final DpayHyperionPickerTextField creditCountryPickerField;
    public final TextView creditPhoneNumberErrorLabel;
    public final DpayHyperionContentAwareTextField creditPhoneNumberField;
    public final TextView creditPostalCodeErrorLabel;
    public final DpayHyperionContentAwareTextField creditPostalCodeField;
    public final DpayHyperionCheckBox creditSaveCardToProfile;
    public final TextView creditSaveCardToProfileDisclaimer;
    public final TextView creditSaveCardToProfileHint;
    public final TextView creditSaveCardToProfileTnC;
    public final Button creditSavePaymentCard;
    public final TextView creditSecurityCodeErrorLabel;
    public final DpayHyperionContentAwareTextField creditSecurityCodeField;
    public final TextView creditStateErrorLabel;
    public final DpayHyperionContentAwareTextField creditStateField;
    public final DpayHyperionPickerTextField creditStatePickerField;
    public final LinearLayout cvvCardImage;
    public final ImageView dinersCardIconView;
    public final ImageView disVisaCardIconView;
    public final ImageView discoverCardIconView;
    public final TextView expDateErrorLabel;
    public final DpayHyperionContentAwareTextField expDateField;
    public final ImageView jpCtyBnkCardIconView;
    public final ImageView masCardIconView;
    public final TextView removeCardButton;
    public final TextView requiredHint;
    private final ScrollView rootView;
    public final LinearLayout saveToProfileLayout;
    public final LinearLayout scanCardImage;
    public final ImageView visaCardIconView;
    public final TextView walletDeletePrompt;
    public final TextView walletLimitPrompt;
    public final ImageView walletLogo;

    private g(ScrollView scrollView, ImageView imageView, TextView textView, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField, LinearLayout linearLayout, TextView textView2, ImageView imageView2, TextView textView3, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2, TextView textView4, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3, TextView textView5, TextView textView6, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4, TextView textView7, TextView textView8, TextView textView9, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5, LinearLayout linearLayout2, DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker, TextView textView10, DpayHyperionPickerTextField dpayHyperionPickerTextField, TextView textView11, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField6, TextView textView12, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField7, DpayHyperionCheckBox dpayHyperionCheckBox, TextView textView13, TextView textView14, TextView textView15, Button button, TextView textView16, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField8, TextView textView17, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField9, DpayHyperionPickerTextField dpayHyperionPickerTextField2, LinearLayout linearLayout3, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView18, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField10, ImageView imageView6, ImageView imageView7, TextView textView19, TextView textView20, LinearLayout linearLayout4, LinearLayout linearLayout5, ImageView imageView8, TextView textView21, TextView textView22, ImageView imageView9) {
        this.rootView = scrollView;
        this.amxCardIconView = imageView;
        this.cardHolderNameErrorLabel = textView;
        this.cardHolderNameField = dpayHyperionContentAwareTextField;
        this.cardLogoLayout = linearLayout;
        this.cardMergeErrorLabel = textView2;
        this.chnaUnPyCardIconView = imageView2;
        this.creditAddressLineOneErrorLabel = textView3;
        this.creditAddressLineOneField = dpayHyperionContentAwareTextField2;
        this.creditAddressLineTwoErrorLabel = textView4;
        this.creditAddressLineTwoField = dpayHyperionContentAwareTextField3;
        this.creditAddressSectionLabel = textView5;
        this.creditCardNumberErrorLabel = textView6;
        this.creditCardNumberField = dpayHyperionContentAwareTextField4;
        this.creditCardUsage = textView7;
        this.creditCardUsageExtra = textView8;
        this.creditCityErrorLabel = textView9;
        this.creditCityField = dpayHyperionContentAwareTextField5;
        this.creditContainerHomePhoneNumber = linearLayout2;
        this.creditCountryCodePicker = dpayHyperionInternationalPhoneNumberPicker;
        this.creditCountryErrorLabel = textView10;
        this.creditCountryPickerField = dpayHyperionPickerTextField;
        this.creditPhoneNumberErrorLabel = textView11;
        this.creditPhoneNumberField = dpayHyperionContentAwareTextField6;
        this.creditPostalCodeErrorLabel = textView12;
        this.creditPostalCodeField = dpayHyperionContentAwareTextField7;
        this.creditSaveCardToProfile = dpayHyperionCheckBox;
        this.creditSaveCardToProfileDisclaimer = textView13;
        this.creditSaveCardToProfileHint = textView14;
        this.creditSaveCardToProfileTnC = textView15;
        this.creditSavePaymentCard = button;
        this.creditSecurityCodeErrorLabel = textView16;
        this.creditSecurityCodeField = dpayHyperionContentAwareTextField8;
        this.creditStateErrorLabel = textView17;
        this.creditStateField = dpayHyperionContentAwareTextField9;
        this.creditStatePickerField = dpayHyperionPickerTextField2;
        this.cvvCardImage = linearLayout3;
        this.dinersCardIconView = imageView3;
        this.disVisaCardIconView = imageView4;
        this.discoverCardIconView = imageView5;
        this.expDateErrorLabel = textView18;
        this.expDateField = dpayHyperionContentAwareTextField10;
        this.jpCtyBnkCardIconView = imageView6;
        this.masCardIconView = imageView7;
        this.removeCardButton = textView19;
        this.requiredHint = textView20;
        this.saveToProfileLayout = linearLayout4;
        this.scanCardImage = linearLayout5;
        this.visaCardIconView = imageView8;
        this.walletDeletePrompt = textView21;
        this.walletLimitPrompt = textView22;
        this.walletLogo = imageView9;
    }

    public static g a(View view) {
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA2;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA3;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA4;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA5;
        DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPickerA;
        DpayHyperionPickerTextField dpayHyperionPickerTextFieldA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA6;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA7;
        DpayHyperionCheckBox dpayHyperionCheckBoxA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA8;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA9;
        DpayHyperionPickerTextField dpayHyperionPickerTextFieldA2;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA10;
        int i = com.disney.wdpro.f.amxCardIconView;
        ImageView imageView = (ImageView) z9.b.a(view, i);
        if (imageView != null) {
            i = com.disney.wdpro.f.cardHolderNameErrorLabel;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (dpayHyperionContentAwareTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.cardHolderNameField))) != null) {
                i = com.disney.wdpro.f.cardLogoLayout;
                LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                if (linearLayout != null) {
                    i = com.disney.wdpro.f.cardMergeErrorLabel;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        i = com.disney.wdpro.f.chnaUnPyCardIconView;
                        ImageView imageView2 = (ImageView) z9.b.a(view, i);
                        if (imageView2 != null) {
                            i = com.disney.wdpro.f.creditAddressLineOneErrorLabel;
                            TextView textView3 = (TextView) z9.b.a(view, i);
                            if (textView3 != null && (dpayHyperionContentAwareTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.creditAddressLineOneField))) != null) {
                                i = com.disney.wdpro.f.creditAddressLineTwoErrorLabel;
                                TextView textView4 = (TextView) z9.b.a(view, i);
                                if (textView4 != null && (dpayHyperionContentAwareTextFieldA3 = z9.b.a(view, (i = com.disney.wdpro.f.creditAddressLineTwoField))) != null) {
                                    i = com.disney.wdpro.f.creditAddressSectionLabel;
                                    TextView textView5 = (TextView) z9.b.a(view, i);
                                    if (textView5 != null) {
                                        i = com.disney.wdpro.f.creditCardNumberErrorLabel;
                                        TextView textView6 = (TextView) z9.b.a(view, i);
                                        if (textView6 != null && (dpayHyperionContentAwareTextFieldA4 = z9.b.a(view, (i = com.disney.wdpro.f.creditCardNumberField))) != null) {
                                            i = com.disney.wdpro.f.creditCardUsage;
                                            TextView textView7 = (TextView) z9.b.a(view, i);
                                            if (textView7 != null) {
                                                i = com.disney.wdpro.f.creditCardUsageExtra;
                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                if (textView8 != null) {
                                                    i = com.disney.wdpro.f.creditCityErrorLabel;
                                                    TextView textView9 = (TextView) z9.b.a(view, i);
                                                    if (textView9 != null && (dpayHyperionContentAwareTextFieldA5 = z9.b.a(view, (i = com.disney.wdpro.f.creditCityField))) != null) {
                                                        i = com.disney.wdpro.f.creditContainerHomePhoneNumber;
                                                        LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                                        if (linearLayout2 != null && (dpayHyperionInternationalPhoneNumberPickerA = z9.b.a(view, (i = com.disney.wdpro.f.creditCountryCodePicker))) != null) {
                                                            i = com.disney.wdpro.f.creditCountryErrorLabel;
                                                            TextView textView10 = (TextView) z9.b.a(view, i);
                                                            if (textView10 != null && (dpayHyperionPickerTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.creditCountryPickerField))) != null) {
                                                                i = com.disney.wdpro.f.creditPhoneNumberErrorLabel;
                                                                TextView textView11 = (TextView) z9.b.a(view, i);
                                                                if (textView11 != null && (dpayHyperionContentAwareTextFieldA6 = z9.b.a(view, (i = com.disney.wdpro.f.creditPhoneNumberField))) != null) {
                                                                    i = com.disney.wdpro.f.creditPostalCodeErrorLabel;
                                                                    TextView textView12 = (TextView) z9.b.a(view, i);
                                                                    if (textView12 != null && (dpayHyperionContentAwareTextFieldA7 = z9.b.a(view, (i = com.disney.wdpro.f.creditPostalCodeField))) != null && (dpayHyperionCheckBoxA = z9.b.a(view, (i = com.disney.wdpro.f.creditSaveCardToProfile))) != null) {
                                                                        i = com.disney.wdpro.f.creditSaveCardToProfileDisclaimer;
                                                                        TextView textView13 = (TextView) z9.b.a(view, i);
                                                                        if (textView13 != null) {
                                                                            i = com.disney.wdpro.f.creditSaveCardToProfileHint;
                                                                            TextView textView14 = (TextView) z9.b.a(view, i);
                                                                            if (textView14 != null) {
                                                                                i = com.disney.wdpro.f.creditSaveCardToProfileTnC;
                                                                                TextView textView15 = (TextView) z9.b.a(view, i);
                                                                                if (textView15 != null) {
                                                                                    i = com.disney.wdpro.f.creditSavePaymentCard;
                                                                                    Button button = (Button) z9.b.a(view, i);
                                                                                    if (button != null) {
                                                                                        i = com.disney.wdpro.f.creditSecurityCodeErrorLabel;
                                                                                        TextView textView16 = (TextView) z9.b.a(view, i);
                                                                                        if (textView16 != null && (dpayHyperionContentAwareTextFieldA8 = z9.b.a(view, (i = com.disney.wdpro.f.creditSecurityCodeField))) != null) {
                                                                                            i = com.disney.wdpro.f.creditStateErrorLabel;
                                                                                            TextView textView17 = (TextView) z9.b.a(view, i);
                                                                                            if (textView17 != null && (dpayHyperionContentAwareTextFieldA9 = z9.b.a(view, (i = com.disney.wdpro.f.creditStateField))) != null && (dpayHyperionPickerTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.creditStatePickerField))) != null) {
                                                                                                i = com.disney.wdpro.f.cvvCardImage;
                                                                                                LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                                                                                if (linearLayout3 != null) {
                                                                                                    i = com.disney.wdpro.f.dinersCardIconView;
                                                                                                    ImageView imageView3 = (ImageView) z9.b.a(view, i);
                                                                                                    if (imageView3 != null) {
                                                                                                        i = com.disney.wdpro.f.disVisaCardIconView;
                                                                                                        ImageView imageView4 = (ImageView) z9.b.a(view, i);
                                                                                                        if (imageView4 != null) {
                                                                                                            i = com.disney.wdpro.f.discoverCardIconView;
                                                                                                            ImageView imageView5 = (ImageView) z9.b.a(view, i);
                                                                                                            if (imageView5 != null) {
                                                                                                                i = com.disney.wdpro.f.expDateErrorLabel;
                                                                                                                TextView textView18 = (TextView) z9.b.a(view, i);
                                                                                                                if (textView18 != null && (dpayHyperionContentAwareTextFieldA10 = z9.b.a(view, (i = com.disney.wdpro.f.expDateField))) != null) {
                                                                                                                    i = com.disney.wdpro.f.jpCtyBnkCardIconView;
                                                                                                                    ImageView imageView6 = (ImageView) z9.b.a(view, i);
                                                                                                                    if (imageView6 != null) {
                                                                                                                        i = com.disney.wdpro.f.masCardIconView;
                                                                                                                        ImageView imageView7 = (ImageView) z9.b.a(view, i);
                                                                                                                        if (imageView7 != null) {
                                                                                                                            i = com.disney.wdpro.f.removeCardButton;
                                                                                                                            TextView textView19 = (TextView) z9.b.a(view, i);
                                                                                                                            if (textView19 != null) {
                                                                                                                                i = com.disney.wdpro.f.requiredHint;
                                                                                                                                TextView textView20 = (TextView) z9.b.a(view, i);
                                                                                                                                if (textView20 != null) {
                                                                                                                                    i = com.disney.wdpro.f.saveToProfileLayout;
                                                                                                                                    LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                    if (linearLayout4 != null) {
                                                                                                                                        i = com.disney.wdpro.f.scanCardImage;
                                                                                                                                        LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                        if (linearLayout5 != null) {
                                                                                                                                            i = com.disney.wdpro.f.visaCardIconView;
                                                                                                                                            ImageView imageView8 = (ImageView) z9.b.a(view, i);
                                                                                                                                            if (imageView8 != null) {
                                                                                                                                                i = com.disney.wdpro.f.walletDeletePrompt;
                                                                                                                                                TextView textView21 = (TextView) z9.b.a(view, i);
                                                                                                                                                if (textView21 != null) {
                                                                                                                                                    i = com.disney.wdpro.f.walletLimitPrompt;
                                                                                                                                                    TextView textView22 = (TextView) z9.b.a(view, i);
                                                                                                                                                    if (textView22 != null) {
                                                                                                                                                        i = com.disney.wdpro.f.walletLogo;
                                                                                                                                                        ImageView imageView9 = (ImageView) z9.b.a(view, i);
                                                                                                                                                        if (imageView9 != null) {
                                                                                                                                                            return new g((ScrollView) view, imageView, textView, dpayHyperionContentAwareTextFieldA, linearLayout, textView2, imageView2, textView3, dpayHyperionContentAwareTextFieldA2, textView4, dpayHyperionContentAwareTextFieldA3, textView5, textView6, dpayHyperionContentAwareTextFieldA4, textView7, textView8, textView9, dpayHyperionContentAwareTextFieldA5, linearLayout2, dpayHyperionInternationalPhoneNumberPickerA, textView10, dpayHyperionPickerTextFieldA, textView11, dpayHyperionContentAwareTextFieldA6, textView12, dpayHyperionContentAwareTextFieldA7, dpayHyperionCheckBoxA, textView13, textView14, textView15, button, textView16, dpayHyperionContentAwareTextFieldA8, textView17, dpayHyperionContentAwareTextFieldA9, dpayHyperionPickerTextFieldA2, linearLayout3, imageView3, imageView4, imageView5, textView18, dpayHyperionContentAwareTextFieldA10, imageView6, imageView7, textView19, textView20, linearLayout4, linearLayout5, imageView8, textView21, textView22, imageView9);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_add_edit_credit_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.rootView;
    }
}
