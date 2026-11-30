package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements s9.a {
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
        int i = pm.f.billingAddressInputLayout;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            i = pm.f.billingAddressLabelTextView;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (shopDisneyFloatLabelTextFieldA = s9.b.a(view, (i = pm.f.creditAddressLineOneField))) != null && (shopDisneyFloatLabelTextFieldA2 = s9.b.a(view, (i = pm.f.creditAddressLineTwoField))) != null && (shopDisneyFloatLabelTextFieldA3 = s9.b.a(view, (i = pm.f.creditCityField))) != null) {
                i = pm.f.creditCountryPickerField;
                Spinner spinner = (Spinner) s9.b.a(view, i);
                if (spinner != null && (shopDisneyFloatLabelTextFieldA4 = s9.b.a(view, (i = pm.f.creditPostalCodeField))) != null) {
                    i = pm.f.creditStateCompactField;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null && (shopDisneyFloatLabelTextFieldA5 = s9.b.a(view, (i = pm.f.creditStateField))) != null) {
                        i = pm.f.creditStatePickerField;
                        Spinner spinner2 = (Spinner) s9.b.a(view, i);
                        if (spinner2 != null) {
                            i = pm.f.creditStatePickerLayout;
                            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                            if (linearLayout2 != null) {
                                i = pm.f.saveBillingAddress;
                                Button button = (Button) s9.b.a(view, i);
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
        View viewInflate = layoutInflater.inflate(pm.h.fragment_add_edit_address_compact, viewGroup, false);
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
