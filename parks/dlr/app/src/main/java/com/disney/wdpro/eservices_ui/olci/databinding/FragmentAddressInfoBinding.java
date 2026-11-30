package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.views.OlciAddressFormView;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentAddressInfoBinding implements a {
    public final TextView billingAddressDescription;
    public final OlciAddressFormView billingAddressForm;
    public final TextView billingAddressRequired;
    public final LinearLayout chkUpdateProfileAddressLayout;
    public final Loader deliveryLoader;
    private final ConstraintLayout rootView;
    public final Button saveProfileButton;
    public final ScrollView scrollAddress;

    private FragmentAddressInfoBinding(ConstraintLayout constraintLayout, TextView textView, OlciAddressFormView olciAddressFormView, TextView textView2, LinearLayout linearLayout, Loader loader, Button button, ScrollView scrollView) {
        this.rootView = constraintLayout;
        this.billingAddressDescription = textView;
        this.billingAddressForm = olciAddressFormView;
        this.billingAddressRequired = textView2;
        this.chkUpdateProfileAddressLayout = linearLayout;
        this.deliveryLoader = loader;
        this.saveProfileButton = button;
        this.scrollAddress = scrollView;
    }

    public static FragmentAddressInfoBinding bind(View view) {
        Loader loaderA;
        int i = R.id.billing_address_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.billing_address_form;
            OlciAddressFormView olciAddressFormView = (OlciAddressFormView) b.a(view, i);
            if (olciAddressFormView != null) {
                i = R.id.billing_address_required;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.chk_update_profile_address_layout;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (loaderA = b.a(view, (i = R.id.delivery_loader))) != null) {
                        i = R.id.saveProfileButton;
                        Button button = (Button) b.a(view, i);
                        if (button != null) {
                            i = R.id.scroll_address;
                            ScrollView scrollView = (ScrollView) b.a(view, i);
                            if (scrollView != null) {
                                return new FragmentAddressInfoBinding((ConstraintLayout) view, textView, olciAddressFormView, textView2, linearLayout, loaderA, button, scrollView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAddressInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddressInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_address_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
