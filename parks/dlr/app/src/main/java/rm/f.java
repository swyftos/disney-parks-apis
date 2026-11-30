package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements z9.a {
    public final LinearLayout billingAddressInputLayout;
    public final TextView billingAddressLabelTextView;
    public final ShopDisneyFloatLabelTextField creditAddressLineOneField;
    public final ShopDisneyFloatLabelTextField creditAddressLineTwoField;
    public final ShopDisneyFloatLabelTextField creditCityField;
    public final Spinner creditCountryPickerField;
    public final ShopDisneyFloatLabelTextField creditPostalCodeField;
    public final TextView creditStateCompactField;
    public final ShopDisneyFloatLabelTextField creditStateField;
    public final Spinner creditStatePickerField;
    public final LinearLayout creditStatePickerLayout;
    private final ScrollView rootView;
    public final Button saveBillingAddress;

    private f(ScrollView scrollView, LinearLayout linearLayout, TextView textView, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3, Spinner spinner, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4, TextView textView2, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5, Spinner spinner2, LinearLayout linearLayout2, Button button) {
        this.rootView = scrollView;
        this.billingAddressInputLayout = linearLayout;
        this.billingAddressLabelTextView = textView;
        this.creditAddressLineOneField = shopDisneyFloatLabelTextField;
        this.creditAddressLineTwoField = shopDisneyFloatLabelTextField2;
        this.creditCityField = shopDisneyFloatLabelTextField3;
        this.creditCountryPickerField = spinner;
        this.creditPostalCodeField = shopDisneyFloatLabelTextField4;
        this.creditStateCompactField = textView2;
        this.creditStateField = shopDisneyFloatLabelTextField5;
        this.creditStatePickerField = spinner2;
        this.creditStatePickerLayout = linearLayout2;
        this.saveBillingAddress = button;
    }

    public static f a(View view) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA5;
        int i = com.disney.wdpro.f.billingAddressInputLayout;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = com.disney.wdpro.f.billingAddressLabelTextView;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (shopDisneyFloatLabelTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.creditAddressLineOneField))) != null && (shopDisneyFloatLabelTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.creditAddressLineTwoField))) != null && (shopDisneyFloatLabelTextFieldA3 = z9.b.a(view, (i = com.disney.wdpro.f.creditCityField))) != null) {
                i = com.disney.wdpro.f.creditCountryPickerField;
                Spinner spinner = (Spinner) z9.b.a(view, i);
                if (spinner != null && (shopDisneyFloatLabelTextFieldA4 = z9.b.a(view, (i = com.disney.wdpro.f.creditPostalCodeField))) != null) {
                    i = com.disney.wdpro.f.creditStateCompactField;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null && (shopDisneyFloatLabelTextFieldA5 = z9.b.a(view, (i = com.disney.wdpro.f.creditStateField))) != null) {
                        i = com.disney.wdpro.f.creditStatePickerField;
                        Spinner spinner2 = (Spinner) z9.b.a(view, i);
                        if (spinner2 != null) {
                            i = com.disney.wdpro.f.creditStatePickerLayout;
                            LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                            if (linearLayout2 != null) {
                                i = com.disney.wdpro.f.saveBillingAddress;
                                Button button = (Button) z9.b.a(view, i);
                                if (button != null) {
                                    return new f((ScrollView) view, linearLayout, textView, shopDisneyFloatLabelTextFieldA, shopDisneyFloatLabelTextFieldA2, shopDisneyFloatLabelTextFieldA3, spinner, shopDisneyFloatLabelTextFieldA4, textView2, shopDisneyFloatLabelTextFieldA5, spinner2, linearLayout2, button);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_add_edit_address_compact, viewGroup, false);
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
