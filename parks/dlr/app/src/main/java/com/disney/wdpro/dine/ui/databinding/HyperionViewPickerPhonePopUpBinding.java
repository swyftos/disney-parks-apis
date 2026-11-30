package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class HyperionViewPickerPhonePopUpBinding implements a {
    private final RelativeLayout rootView;
    public final TextView tvSpinnerCountryCode;
    public final TextView tvSpinnerCountryName;

    private HyperionViewPickerPhonePopUpBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.tvSpinnerCountryCode = textView;
        this.tvSpinnerCountryName = textView2;
    }

    public static HyperionViewPickerPhonePopUpBinding bind(View view) {
        int i = R.id.tv_spinner_country_code;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_spinner_country_name;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new HyperionViewPickerPhonePopUpBinding((RelativeLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HyperionViewPickerPhonePopUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HyperionViewPickerPhonePopUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hyperion_view_picker_phone_pop_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
