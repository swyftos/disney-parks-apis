package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentEditServiceYourWayBinding implements a {
    public final Button btnContinue;
    public final LinearLayout editServiceYourWayFragment;
    private final LinearLayout rootView;
    public final ServiceYourWayRequiredSectionBinding selectSyw;

    private FragmentEditServiceYourWayBinding(LinearLayout linearLayout, Button button, LinearLayout linearLayout2, ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding) {
        this.rootView = linearLayout;
        this.btnContinue = button;
        this.editServiceYourWayFragment = linearLayout2;
        this.selectSyw = serviceYourWayRequiredSectionBinding;
    }

    public static FragmentEditServiceYourWayBinding bind(View view) {
        int i = R.id.btn_continue;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.select_syw;
            View viewA = b.a(view, i2);
            if (viewA != null) {
                return new FragmentEditServiceYourWayBinding(linearLayout, button, linearLayout, ServiceYourWayRequiredSectionBinding.bind(viewA));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentEditServiceYourWayBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEditServiceYourWayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_service_your_way, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
