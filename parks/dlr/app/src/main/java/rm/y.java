package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.support.input.DisneyEditText;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class y implements z9.a {
    public final AbstractFloatLabelInput appliedAmountErrorLabel;
    public final DisneyEditText appliedAmountInputTxt;
    public final TextView currentBalanceLabel;
    public final TextView currentBalanceNumberField;
    private final RelativeLayout rootView;
    public final TextView storedValueCardTokenLabel;
    public final AppCompatImageView storedValueImageHolder;
    public final TextView storedValueTokenTxtView;
    public final LinearLayout svCardDisplayLayout;

    private y(RelativeLayout relativeLayout, AbstractFloatLabelInput abstractFloatLabelInput, DisneyEditText disneyEditText, TextView textView, TextView textView2, TextView textView3, AppCompatImageView appCompatImageView, TextView textView4, LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.appliedAmountErrorLabel = abstractFloatLabelInput;
        this.appliedAmountInputTxt = disneyEditText;
        this.currentBalanceLabel = textView;
        this.currentBalanceNumberField = textView2;
        this.storedValueCardTokenLabel = textView3;
        this.storedValueImageHolder = appCompatImageView;
        this.storedValueTokenTxtView = textView4;
        this.svCardDisplayLayout = linearLayout;
    }

    public static y a(View view) {
        DisneyEditText disneyEditTextA;
        AppCompatImageView appCompatImageViewA;
        int i = com.disney.wdpro.f.appliedAmountErrorLabel;
        AbstractFloatLabelInput abstractFloatLabelInputA = z9.b.a(view, i);
        if (abstractFloatLabelInputA != null && (disneyEditTextA = z9.b.a(view, (i = com.disney.wdpro.f.appliedAmountInputTxt))) != null) {
            i = com.disney.wdpro.f.currentBalanceLabel;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = com.disney.wdpro.f.currentBalanceNumberField;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = com.disney.wdpro.f.storedValueCardTokenLabel;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.storedValueImageHolder))) != null) {
                        i = com.disney.wdpro.f.storedValueTokenTxtView;
                        TextView textView4 = (TextView) z9.b.a(view, i);
                        if (textView4 != null) {
                            i = com.disney.wdpro.f.svCardDisplayLayout;
                            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                            if (linearLayout != null) {
                                return new y((RelativeLayout) view, abstractFloatLabelInputA, disneyEditTextA, textView, textView2, textView3, appCompatImageViewA, textView4, linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static y c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static y d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_stored_value_card_tile, viewGroup, false);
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
