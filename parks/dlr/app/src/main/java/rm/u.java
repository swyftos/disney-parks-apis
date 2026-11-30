package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class u implements z9.a {
    public final TextView appliedAmount;
    public final LinearLayout appliedAmountContainer;
    public final TextView backupPaymentLabel;
    public final TextView cardHolderName;
    public final AppCompatImageView cardImageHolder;
    public final LinearLayout cardTileAddressErrorLayout;
    public final TextView cardTileErrorText;
    public final TextView creditCardIssuerTitle;
    public final RelativeLayout creditCardItemContainer;
    public final TextView cvvErrorMessage;
    public final EditText cvvInput;
    public final LinearLayout cvvInputContainer;
    private final LinearLayout rootView;
    public final TextView tokenTxtView;
    public final TextView valueLabelTextView;
    public final TextView visaTokenTxtView;

    private u(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, AppCompatImageView appCompatImageView, LinearLayout linearLayout3, TextView textView4, TextView textView5, RelativeLayout relativeLayout, TextView textView6, EditText editText, LinearLayout linearLayout4, TextView textView7, TextView textView8, TextView textView9) {
        this.rootView = linearLayout;
        this.appliedAmount = textView;
        this.appliedAmountContainer = linearLayout2;
        this.backupPaymentLabel = textView2;
        this.cardHolderName = textView3;
        this.cardImageHolder = appCompatImageView;
        this.cardTileAddressErrorLayout = linearLayout3;
        this.cardTileErrorText = textView4;
        this.creditCardIssuerTitle = textView5;
        this.creditCardItemContainer = relativeLayout;
        this.cvvErrorMessage = textView6;
        this.cvvInput = editText;
        this.cvvInputContainer = linearLayout4;
        this.tokenTxtView = textView7;
        this.valueLabelTextView = textView8;
        this.visaTokenTxtView = textView9;
    }

    public static u a(View view) {
        AppCompatImageView appCompatImageViewA;
        int i = com.disney.wdpro.f.appliedAmount;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = com.disney.wdpro.f.appliedAmountContainer;
            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
            if (linearLayout != null) {
                i = com.disney.wdpro.f.backupPaymentLabel;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = com.disney.wdpro.f.cardHolderName;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.cardImageHolder))) != null) {
                        LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, com.disney.wdpro.f.cardTileAddressErrorLayout);
                        TextView textView4 = (TextView) z9.b.a(view, com.disney.wdpro.f.cardTileErrorText);
                        i = com.disney.wdpro.f.creditCardIssuerTitle;
                        TextView textView5 = (TextView) z9.b.a(view, i);
                        if (textView5 != null) {
                            i = com.disney.wdpro.f.creditCardItemContainer;
                            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
                            if (relativeLayout != null) {
                                i = com.disney.wdpro.f.cvvErrorMessage;
                                TextView textView6 = (TextView) z9.b.a(view, i);
                                if (textView6 != null) {
                                    i = com.disney.wdpro.f.cvvInput;
                                    EditText editText = (EditText) z9.b.a(view, i);
                                    if (editText != null) {
                                        i = com.disney.wdpro.f.cvvInputContainer;
                                        LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                        if (linearLayout3 != null) {
                                            i = com.disney.wdpro.f.tokenTxtView;
                                            TextView textView7 = (TextView) z9.b.a(view, i);
                                            if (textView7 != null) {
                                                i = com.disney.wdpro.f.valueLabelTextView;
                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                if (textView8 != null) {
                                                    i = com.disney.wdpro.f.visaTokenTxtView;
                                                    TextView textView9 = (TextView) z9.b.a(view, i);
                                                    if (textView9 != null) {
                                                        return new u((LinearLayout) view, textView, linearLayout, textView2, textView3, appCompatImageViewA, linearLayout2, textView4, textView5, relativeLayout, textView6, editText, linearLayout3, textView7, textView8, textView9);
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

    public static u c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static u d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_card_line, viewGroup, false);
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
