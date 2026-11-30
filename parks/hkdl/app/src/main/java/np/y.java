package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.support.input.DisneyEditText;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y implements s9.a {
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
        int i = pm.f.appliedAmountErrorLabel;
        AbstractFloatLabelInput abstractFloatLabelInputA = s9.b.a(view, i);
        if (abstractFloatLabelInputA != null && (disneyEditTextA = s9.b.a(view, (i = pm.f.appliedAmountInputTxt))) != null) {
            i = pm.f.currentBalanceLabel;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = pm.f.currentBalanceNumberField;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = pm.f.storedValueCardTokenLabel;
                    TextView textView3 = (TextView) s9.b.a(view, i);
                    if (textView3 != null && (appCompatImageViewA = s9.b.a(view, (i = pm.f.storedValueImageHolder))) != null) {
                        i = pm.f.storedValueTokenTxtView;
                        TextView textView4 = (TextView) s9.b.a(view, i);
                        if (textView4 != null) {
                            i = pm.f.svCardDisplayLayout;
                            LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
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
        View viewInflate = layoutInflater.inflate(pm.h.item_stored_value_card_tile, viewGroup, false);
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
