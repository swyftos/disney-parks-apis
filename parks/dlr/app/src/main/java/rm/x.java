package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.helper.widget.Flow;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.support.input.DisneyEditText;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class x implements z9.a {
    public final Button adjustStoredValueAmountButton;
    public final TextView appliedAmountErrorLabel;
    public final DpayHyperionContentAwareTextField appliedAmountInputTxt;
    public final LinearLayout appliedAmountLayout;
    public final ImageButton cardSummaryDeleteButton;
    public final LinearLayout cardSummaryLayout;
    public final TextView currentBalanceLabel;
    public final LinearLayout currentBalanceLayout;
    public final TextView currentBalanceNumberField;
    public final TextView cvvErrorMessage;
    public final AbstractFloatLabelInput cvvInputLabel;
    public final DisneyEditText cvvInputTxt;
    public final LinearLayout cvvLayout;
    public final LinearLayout declineErrorLayout;
    public final LinearLayout declineErrorLine;
    public final TextView declineErrorMessage;
    public final DpayHyperionCheckBox giftCardSelectCardChkBx;
    public final TextView giftCardTokenLabel;
    public final TextView rewardsCardTokenLabel;
    private final RelativeLayout rootView;
    public final AppCompatImageView storedValueImageHolder;
    public final LinearLayout storedValueSummaryInfo;
    public final TextView storedValueTokenTxtView;
    public final Flow totalBalanceFlowLayout;
    public final TextView totalBalanceLabel;
    public final LinearLayout totalBalanceLayout;
    public final TextView totalBalanceNumberField;
    public final TextView totalBalanceNumberFieldOverflow;

    private x(RelativeLayout relativeLayout, Button button, TextView textView, DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField, LinearLayout linearLayout, ImageButton imageButton, LinearLayout linearLayout2, TextView textView2, LinearLayout linearLayout3, TextView textView3, TextView textView4, AbstractFloatLabelInput abstractFloatLabelInput, DisneyEditText disneyEditText, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView5, DpayHyperionCheckBox dpayHyperionCheckBox, TextView textView6, TextView textView7, AppCompatImageView appCompatImageView, LinearLayout linearLayout7, TextView textView8, Flow flow, TextView textView9, LinearLayout linearLayout8, TextView textView10, TextView textView11) {
        this.rootView = relativeLayout;
        this.adjustStoredValueAmountButton = button;
        this.appliedAmountErrorLabel = textView;
        this.appliedAmountInputTxt = dpayHyperionContentAwareTextField;
        this.appliedAmountLayout = linearLayout;
        this.cardSummaryDeleteButton = imageButton;
        this.cardSummaryLayout = linearLayout2;
        this.currentBalanceLabel = textView2;
        this.currentBalanceLayout = linearLayout3;
        this.currentBalanceNumberField = textView3;
        this.cvvErrorMessage = textView4;
        this.cvvInputLabel = abstractFloatLabelInput;
        this.cvvInputTxt = disneyEditText;
        this.cvvLayout = linearLayout4;
        this.declineErrorLayout = linearLayout5;
        this.declineErrorLine = linearLayout6;
        this.declineErrorMessage = textView5;
        this.giftCardSelectCardChkBx = dpayHyperionCheckBox;
        this.giftCardTokenLabel = textView6;
        this.rewardsCardTokenLabel = textView7;
        this.storedValueImageHolder = appCompatImageView;
        this.storedValueSummaryInfo = linearLayout7;
        this.storedValueTokenTxtView = textView8;
        this.totalBalanceFlowLayout = flow;
        this.totalBalanceLabel = textView9;
        this.totalBalanceLayout = linearLayout8;
        this.totalBalanceNumberField = textView10;
        this.totalBalanceNumberFieldOverflow = textView11;
    }

    public static x a(View view) {
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextFieldA;
        AbstractFloatLabelInput abstractFloatLabelInputA;
        DisneyEditText disneyEditTextA;
        DpayHyperionCheckBox dpayHyperionCheckBoxA;
        AppCompatImageView appCompatImageViewA;
        Flow flowA;
        int i = com.disney.wdpro.f.adjustStoredValueAmountButton;
        Button button = (Button) z9.b.a(view, i);
        if (button != null) {
            i = com.disney.wdpro.f.appliedAmountErrorLabel;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (dpayHyperionContentAwareTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.appliedAmountInputTxt))) != null) {
                i = com.disney.wdpro.f.appliedAmountLayout;
                LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                if (linearLayout != null) {
                    i = com.disney.wdpro.f.cardSummaryDeleteButton;
                    ImageButton imageButton = (ImageButton) z9.b.a(view, i);
                    if (imageButton != null) {
                        i = com.disney.wdpro.f.cardSummaryLayout;
                        LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                        if (linearLayout2 != null) {
                            i = com.disney.wdpro.f.currentBalanceLabel;
                            TextView textView2 = (TextView) z9.b.a(view, i);
                            if (textView2 != null) {
                                i = com.disney.wdpro.f.currentBalanceLayout;
                                LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                if (linearLayout3 != null) {
                                    i = com.disney.wdpro.f.currentBalanceNumberField;
                                    TextView textView3 = (TextView) z9.b.a(view, i);
                                    if (textView3 != null) {
                                        i = com.disney.wdpro.f.cvvErrorMessage;
                                        TextView textView4 = (TextView) z9.b.a(view, i);
                                        if (textView4 != null && (abstractFloatLabelInputA = z9.b.a(view, (i = com.disney.wdpro.f.cvvInputLabel))) != null && (disneyEditTextA = z9.b.a(view, (i = com.disney.wdpro.f.cvvInputTxt))) != null) {
                                            i = com.disney.wdpro.f.cvvLayout;
                                            LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                            if (linearLayout4 != null) {
                                                i = com.disney.wdpro.f.declineErrorLayout;
                                                LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                if (linearLayout5 != null) {
                                                    i = com.disney.wdpro.f.declineErrorLine;
                                                    LinearLayout linearLayout6 = (LinearLayout) z9.b.a(view, i);
                                                    if (linearLayout6 != null) {
                                                        i = com.disney.wdpro.f.declineErrorMessage;
                                                        TextView textView5 = (TextView) z9.b.a(view, i);
                                                        if (textView5 != null && (dpayHyperionCheckBoxA = z9.b.a(view, (i = com.disney.wdpro.f.giftCardSelectCardChkBx))) != null) {
                                                            i = com.disney.wdpro.f.giftCardTokenLabel;
                                                            TextView textView6 = (TextView) z9.b.a(view, i);
                                                            if (textView6 != null) {
                                                                i = com.disney.wdpro.f.rewardsCardTokenLabel;
                                                                TextView textView7 = (TextView) z9.b.a(view, i);
                                                                if (textView7 != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.storedValueImageHolder))) != null) {
                                                                    i = com.disney.wdpro.f.storedValueSummaryInfo;
                                                                    LinearLayout linearLayout7 = (LinearLayout) z9.b.a(view, i);
                                                                    if (linearLayout7 != null) {
                                                                        i = com.disney.wdpro.f.storedValueTokenTxtView;
                                                                        TextView textView8 = (TextView) z9.b.a(view, i);
                                                                        if (textView8 != null && (flowA = z9.b.a(view, (i = com.disney.wdpro.f.totalBalanceFlowLayout))) != null) {
                                                                            i = com.disney.wdpro.f.totalBalanceLabel;
                                                                            TextView textView9 = (TextView) z9.b.a(view, i);
                                                                            if (textView9 != null) {
                                                                                i = com.disney.wdpro.f.totalBalanceLayout;
                                                                                LinearLayout linearLayout8 = (LinearLayout) z9.b.a(view, i);
                                                                                if (linearLayout8 != null) {
                                                                                    i = com.disney.wdpro.f.totalBalanceNumberField;
                                                                                    TextView textView10 = (TextView) z9.b.a(view, i);
                                                                                    if (textView10 != null) {
                                                                                        i = com.disney.wdpro.f.totalBalanceNumberFieldOverflow;
                                                                                        TextView textView11 = (TextView) z9.b.a(view, i);
                                                                                        if (textView11 != null) {
                                                                                            return new x((RelativeLayout) view, button, textView, dpayHyperionContentAwareTextFieldA, linearLayout, imageButton, linearLayout2, textView2, linearLayout3, textView3, textView4, abstractFloatLabelInputA, disneyEditTextA, linearLayout4, linearLayout5, linearLayout6, textView5, dpayHyperionCheckBoxA, textView6, textView7, appCompatImageViewA, linearLayout7, textView8, flowA, textView9, linearLayout8, textView10, textView11);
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

    public static x c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static x d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_stored_value_card_summary, viewGroup, false);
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
