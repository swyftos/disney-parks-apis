package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker;
import com.disney.wdpro.support.input.DisneyEditText;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v implements s9.a {
    public final TextView addressCityTextView;
    public final TextView addressComaSeparator;
    public final TextView addressCountryTextView;
    public final LinearLayout addressInvalidErrorLabel;
    public final TextView addressLine1TextView;
    public final TextView addressLine2TextView;
    public final TextView addressStateTextView;
    public final TextView addressZipTextView;
    public final TextView billingAddressLabelTextView;
    public final LinearLayout billingAddressLayout;
    public final AppCompatImageView cardImageHolder;
    public final LinearLayout cardSummaryInfo;
    public final DpayHyperionInternationalPhoneNumberPicker countryCodeInput;
    public final TextView creditSummaryAddressErrorPrimary;
    public final TextView creditSummaryAddressErrorSuggestion;
    public final TextView creditSummaryExpireErrorPrimary;
    public final TextView creditSummaryExpireErrorSuggestion;
    public final TextView cvvErrorMessage;
    public final AbstractFloatLabelInput cvvInputLabel;
    public final DisneyEditText cvvInputTxt;
    public final LinearLayout cvvLayout;
    public final LinearLayout expireCardErrorLabel;
    public final TextView expireTextView;
    public final TextView issuerTxtViewLabel;
    public final LinearLayout phoneNumberContainer;
    public final DpayHyperionContentAwareTextField phoneNumberInput;
    public final TextView phoneNumberInputErrorLabel;
    private final LinearLayout rootView;
    public final TextView tokenTxtView;
    public final TextView tokenTxtViewLabel;
    public final TextView tokenTxtViewPrefix;
    public final Button useDiffCreditCardButton;

    private v(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout2, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, LinearLayout linearLayout3, AppCompatImageView appCompatImageView, LinearLayout linearLayout4, DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, AbstractFloatLabelInput abstractFloatLabelInput, DisneyEditText disneyEditText, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView14, TextView textView15, LinearLayout linearLayout7, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField, TextView textView16, TextView textView17, TextView textView18, TextView textView19, Button button) {
        this.rootView = linearLayout;
        this.addressCityTextView = textView;
        this.addressComaSeparator = textView2;
        this.addressCountryTextView = textView3;
        this.addressInvalidErrorLabel = linearLayout2;
        this.addressLine1TextView = textView4;
        this.addressLine2TextView = textView5;
        this.addressStateTextView = textView6;
        this.addressZipTextView = textView7;
        this.billingAddressLabelTextView = textView8;
        this.billingAddressLayout = linearLayout3;
        this.cardImageHolder = appCompatImageView;
        this.cardSummaryInfo = linearLayout4;
        this.countryCodeInput = dpayHyperionInternationalPhoneNumberPicker;
        this.creditSummaryAddressErrorPrimary = textView9;
        this.creditSummaryAddressErrorSuggestion = textView10;
        this.creditSummaryExpireErrorPrimary = textView11;
        this.creditSummaryExpireErrorSuggestion = textView12;
        this.cvvErrorMessage = textView13;
        this.cvvInputLabel = abstractFloatLabelInput;
        this.cvvInputTxt = disneyEditText;
        this.cvvLayout = linearLayout5;
        this.expireCardErrorLabel = linearLayout6;
        this.expireTextView = textView14;
        this.issuerTxtViewLabel = textView15;
        this.phoneNumberContainer = linearLayout7;
        this.phoneNumberInput = dpayHyperionContentAwareTextField;
        this.phoneNumberInputErrorLabel = textView16;
        this.tokenTxtView = textView17;
        this.tokenTxtViewLabel = textView18;
        this.tokenTxtViewPrefix = textView19;
        this.useDiffCreditCardButton = button;
    }

    public static v a(View view) {
        AppCompatImageView appCompatImageViewA;
        DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPickerA;
        AbstractFloatLabelInput abstractFloatLabelInputA;
        DisneyEditText disneyEditTextA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA;
        int i = pm.f.addressCityTextView;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = pm.f.addressComaSeparator;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = pm.f.addressCountryTextView;
                TextView textView3 = (TextView) s9.b.a(view, i);
                if (textView3 != null) {
                    i = pm.f.addressInvalidErrorLabel;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null) {
                        i = pm.f.addressLine1TextView;
                        TextView textView4 = (TextView) s9.b.a(view, i);
                        if (textView4 != null) {
                            i = pm.f.addressLine2TextView;
                            TextView textView5 = (TextView) s9.b.a(view, i);
                            if (textView5 != null) {
                                i = pm.f.addressStateTextView;
                                TextView textView6 = (TextView) s9.b.a(view, i);
                                if (textView6 != null) {
                                    i = pm.f.addressZipTextView;
                                    TextView textView7 = (TextView) s9.b.a(view, i);
                                    if (textView7 != null) {
                                        i = pm.f.billingAddressLabelTextView;
                                        TextView textView8 = (TextView) s9.b.a(view, i);
                                        if (textView8 != null) {
                                            i = pm.f.billingAddressLayout;
                                            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                                            if (linearLayout2 != null && (appCompatImageViewA = s9.b.a(view, (i = pm.f.cardImageHolder))) != null) {
                                                i = pm.f.cardSummaryInfo;
                                                LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                                if (linearLayout3 != null && (dpayHyperionInternationalPhoneNumberPickerA = s9.b.a(view, (i = pm.f.countryCodeInput))) != null) {
                                                    i = pm.f.creditSummaryAddressErrorPrimary;
                                                    TextView textView9 = (TextView) s9.b.a(view, i);
                                                    if (textView9 != null) {
                                                        i = pm.f.creditSummaryAddressErrorSuggestion;
                                                        TextView textView10 = (TextView) s9.b.a(view, i);
                                                        if (textView10 != null) {
                                                            i = pm.f.creditSummaryExpireErrorPrimary;
                                                            TextView textView11 = (TextView) s9.b.a(view, i);
                                                            if (textView11 != null) {
                                                                i = pm.f.creditSummaryExpireErrorSuggestion;
                                                                TextView textView12 = (TextView) s9.b.a(view, i);
                                                                if (textView12 != null) {
                                                                    i = pm.f.cvvErrorMessage;
                                                                    TextView textView13 = (TextView) s9.b.a(view, i);
                                                                    if (textView13 != null && (abstractFloatLabelInputA = s9.b.a(view, (i = pm.f.cvvInputLabel))) != null && (disneyEditTextA = s9.b.a(view, (i = pm.f.cvvInputTxt))) != null) {
                                                                        i = pm.f.cvvLayout;
                                                                        LinearLayout linearLayout4 = (LinearLayout) s9.b.a(view, i);
                                                                        if (linearLayout4 != null) {
                                                                            i = pm.f.expireCardErrorLabel;
                                                                            LinearLayout linearLayout5 = (LinearLayout) s9.b.a(view, i);
                                                                            if (linearLayout5 != null) {
                                                                                i = pm.f.expireTextView;
                                                                                TextView textView14 = (TextView) s9.b.a(view, i);
                                                                                if (textView14 != null) {
                                                                                    i = pm.f.issuerTxtViewLabel;
                                                                                    TextView textView15 = (TextView) s9.b.a(view, i);
                                                                                    if (textView15 != null) {
                                                                                        i = pm.f.phoneNumberContainer;
                                                                                        LinearLayout linearLayout6 = (LinearLayout) s9.b.a(view, i);
                                                                                        if (linearLayout6 != null && (dpayHyperionContentAwareTextFieldA = s9.b.a(view, (i = pm.f.phoneNumberInput))) != null) {
                                                                                            i = pm.f.phoneNumberInputErrorLabel;
                                                                                            TextView textView16 = (TextView) s9.b.a(view, i);
                                                                                            if (textView16 != null) {
                                                                                                i = pm.f.tokenTxtView;
                                                                                                TextView textView17 = (TextView) s9.b.a(view, i);
                                                                                                if (textView17 != null) {
                                                                                                    i = pm.f.tokenTxtViewLabel;
                                                                                                    TextView textView18 = (TextView) s9.b.a(view, i);
                                                                                                    if (textView18 != null) {
                                                                                                        i = pm.f.tokenTxtViewPrefix;
                                                                                                        TextView textView19 = (TextView) s9.b.a(view, i);
                                                                                                        if (textView19 != null) {
                                                                                                            i = pm.f.useDiffCreditCardButton;
                                                                                                            Button button = (Button) s9.b.a(view, i);
                                                                                                            if (button != null) {
                                                                                                                return new v((LinearLayout) view, textView, textView2, textView3, linearLayout, textView4, textView5, textView6, textView7, textView8, linearLayout2, appCompatImageViewA, linearLayout3, dpayHyperionInternationalPhoneNumberPickerA, textView9, textView10, textView11, textView12, textView13, abstractFloatLabelInputA, disneyEditTextA, linearLayout4, linearLayout5, textView14, textView15, linearLayout6, dpayHyperionContentAwareTextFieldA, textView16, textView17, textView18, textView19, button);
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

    public static v c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static v d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(pm.h.item_credit_card_summary, viewGroup, false);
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
