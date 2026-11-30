package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements z9.a {
    public final Loader loadingSvCardSpinner;
    public final Loader loadingSvNicknameSpinner;
    private final RelativeLayout rootView;
    public final LinearLayout saveToProfileLayout;
    public final Button scanStoredValueCardButton;
    public final TextView storedValueInputErrorLabel;
    public final TextView storedValueNicknameErrorLabel;
    public final TextView storedValueSecCodeErrorLabel;
    public final LinearLayout svCardDisplayLayout;
    public final RelativeLayout svCardInputLayout;
    public final DpayHyperionContentAwareTextField svCardNumberField;
    public final TextView svCardPostUsage;
    public final DpayHyperionContentAwareTextField svNicknameField;
    public final RelativeLayout svNicknameInputLayout;
    public final DpayHyperionCheckBox svSaveCardToProfile;
    public final TextView svSaveCardToProfileDisclaimer;
    public final TextView svSaveCardToProfileHint;
    public final DpayHyperionContentAwareTextField svSecurityCodeField;
    public final TextView walletLimitPrompt;

    private i(RelativeLayout relativeLayout, Loader loader, Loader loader2, LinearLayout linearLayout, Button button, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout2, RelativeLayout relativeLayout2, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField, TextView textView4, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2, RelativeLayout relativeLayout3, DpayHyperionCheckBox dpayHyperionCheckBox, TextView textView5, TextView textView6, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3, TextView textView7) {
        this.rootView = relativeLayout;
        this.loadingSvCardSpinner = loader;
        this.loadingSvNicknameSpinner = loader2;
        this.saveToProfileLayout = linearLayout;
        this.scanStoredValueCardButton = button;
        this.storedValueInputErrorLabel = textView;
        this.storedValueNicknameErrorLabel = textView2;
        this.storedValueSecCodeErrorLabel = textView3;
        this.svCardDisplayLayout = linearLayout2;
        this.svCardInputLayout = relativeLayout2;
        this.svCardNumberField = dpayHyperionContentAwareTextField;
        this.svCardPostUsage = textView4;
        this.svNicknameField = dpayHyperionContentAwareTextField2;
        this.svNicknameInputLayout = relativeLayout3;
        this.svSaveCardToProfile = dpayHyperionCheckBox;
        this.svSaveCardToProfileDisclaimer = textView5;
        this.svSaveCardToProfileHint = textView6;
        this.svSecurityCodeField = dpayHyperionContentAwareTextField3;
        this.walletLimitPrompt = textView7;
    }

    public static i a(View view) {
        Loader loaderA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA2;
        DpayHyperionCheckBox dpayHyperionCheckBoxA;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA3;
        int i = com.disney.wdpro.f.loadingSvCardSpinner;
        Loader loaderA2 = z9.b.a(view, i);
        if (loaderA2 != null && (loaderA = z9.b.a(view, (i = com.disney.wdpro.f.loadingSvNicknameSpinner))) != null) {
            i = com.disney.wdpro.f.saveToProfileLayout;
            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
            if (linearLayout != null) {
                i = com.disney.wdpro.f.scanStoredValueCardButton;
                Button button = (Button) z9.b.a(view, i);
                if (button != null) {
                    i = com.disney.wdpro.f.storedValueInputErrorLabel;
                    TextView textView = (TextView) z9.b.a(view, i);
                    if (textView != null) {
                        i = com.disney.wdpro.f.storedValueNicknameErrorLabel;
                        TextView textView2 = (TextView) z9.b.a(view, i);
                        if (textView2 != null) {
                            i = com.disney.wdpro.f.storedValueSecCodeErrorLabel;
                            TextView textView3 = (TextView) z9.b.a(view, i);
                            if (textView3 != null) {
                                i = com.disney.wdpro.f.svCardDisplayLayout;
                                LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = com.disney.wdpro.f.svCardInputLayout;
                                    RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
                                    if (relativeLayout != null && (dpayHyperionContentAwareTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.svCardNumberField))) != null) {
                                        i = com.disney.wdpro.f.svCardPostUsage;
                                        TextView textView4 = (TextView) z9.b.a(view, i);
                                        if (textView4 != null && (dpayHyperionContentAwareTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.svNicknameField))) != null) {
                                            i = com.disney.wdpro.f.svNicknameInputLayout;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) z9.b.a(view, i);
                                            if (relativeLayout2 != null && (dpayHyperionCheckBoxA = z9.b.a(view, (i = com.disney.wdpro.f.svSaveCardToProfile))) != null) {
                                                i = com.disney.wdpro.f.svSaveCardToProfileDisclaimer;
                                                TextView textView5 = (TextView) z9.b.a(view, i);
                                                if (textView5 != null) {
                                                    i = com.disney.wdpro.f.svSaveCardToProfileHint;
                                                    TextView textView6 = (TextView) z9.b.a(view, i);
                                                    if (textView6 != null && (dpayHyperionContentAwareTextFieldA3 = z9.b.a(view, (i = com.disney.wdpro.f.svSecurityCodeField))) != null) {
                                                        i = com.disney.wdpro.f.walletLimitPrompt;
                                                        TextView textView7 = (TextView) z9.b.a(view, i);
                                                        if (textView7 != null) {
                                                            return new i((RelativeLayout) view, loaderA2, loaderA, linearLayout, button, textView, textView2, textView3, linearLayout2, relativeLayout, dpayHyperionContentAwareTextFieldA, textView4, dpayHyperionContentAwareTextFieldA2, relativeLayout2, dpayHyperionCheckBoxA, textView5, textView6, dpayHyperionContentAwareTextFieldA3, textView7);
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

    public static i c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_add_edit_sv_card, viewGroup, false);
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
