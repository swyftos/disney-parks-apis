package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements z9.a {
    public final TextView appliedBalanceStatusButton;
    public final TextView appliedBalanceStatusLabel;
    public final TextView creditSaveCardToProfileDisclaimer;
    public final TextView creditSaveCardToProfileHint;
    public final TextView removeCardButton;
    private final LinearLayout rootView;
    public final CheckBox storedValueCardSaveToProfile;
    public final LinearLayout storedValueCardSaveToProfileLayout;
    public final LinearLayout svCardDisplayLayout;
    public final LinearLayout svCardInputLayout;
    public final ShopDisneyContentAwareTextField svCardNumberField;
    public final Button svSavePaymentCard;
    public final ShopDisneyContentAwareTextField svSecurityCodeField;

    private j(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CheckBox checkBox, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ShopDisneyContentAwareTextField shopDisneyContentAwareTextField, Button button, ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2) {
        this.rootView = linearLayout;
        this.appliedBalanceStatusButton = textView;
        this.appliedBalanceStatusLabel = textView2;
        this.creditSaveCardToProfileDisclaimer = textView3;
        this.creditSaveCardToProfileHint = textView4;
        this.removeCardButton = textView5;
        this.storedValueCardSaveToProfile = checkBox;
        this.storedValueCardSaveToProfileLayout = linearLayout2;
        this.svCardDisplayLayout = linearLayout3;
        this.svCardInputLayout = linearLayout4;
        this.svCardNumberField = shopDisneyContentAwareTextField;
        this.svSavePaymentCard = button;
        this.svSecurityCodeField = shopDisneyContentAwareTextField2;
    }

    public static j a(View view) {
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextFieldA;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextFieldA2;
        int i = com.disney.wdpro.f.appliedBalanceStatusButton;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = com.disney.wdpro.f.appliedBalanceStatusLabel;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = com.disney.wdpro.f.creditSaveCardToProfileDisclaimer;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = com.disney.wdpro.f.creditSaveCardToProfileHint;
                    TextView textView4 = (TextView) z9.b.a(view, i);
                    if (textView4 != null) {
                        i = com.disney.wdpro.f.removeCardButton;
                        TextView textView5 = (TextView) z9.b.a(view, i);
                        if (textView5 != null) {
                            i = com.disney.wdpro.f.storedValueCardSaveToProfile;
                            CheckBox checkBox = (CheckBox) z9.b.a(view, i);
                            if (checkBox != null) {
                                i = com.disney.wdpro.f.storedValueCardSaveToProfileLayout;
                                LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                                if (linearLayout != null) {
                                    i = com.disney.wdpro.f.svCardDisplayLayout;
                                    LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                    if (linearLayout2 != null) {
                                        i = com.disney.wdpro.f.svCardInputLayout;
                                        LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                        if (linearLayout3 != null && (shopDisneyContentAwareTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.svCardNumberField))) != null) {
                                            i = com.disney.wdpro.f.svSavePaymentCard;
                                            Button button = (Button) z9.b.a(view, i);
                                            if (button != null && (shopDisneyContentAwareTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.svSecurityCodeField))) != null) {
                                                return new j((LinearLayout) view, textView, textView2, textView3, textView4, textView5, checkBox, linearLayout, linearLayout2, linearLayout3, shopDisneyContentAwareTextFieldA, button, shopDisneyContentAwareTextFieldA2);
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

    public static j c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_add_edit_sv_compact_card, viewGroup, false);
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
