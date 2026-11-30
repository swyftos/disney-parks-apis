package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassActivationFailureFragmentBinding implements ViewBinding {
    public final ActivationHeaderLayoutBinding activationFailureDetailTitle;
    public final Button activationFooterNextStepButton;
    private final RelativeLayout rootView;

    private PassActivationFailureFragmentBinding(RelativeLayout relativeLayout, ActivationHeaderLayoutBinding activationHeaderLayoutBinding, Button button) {
        this.rootView = relativeLayout;
        this.activationFailureDetailTitle = activationHeaderLayoutBinding;
        this.activationFooterNextStepButton = button;
    }

    public static PassActivationFailureFragmentBinding bind(View view) {
        int i = R.id.activation_failure_detail_title;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            ActivationHeaderLayoutBinding activationHeaderLayoutBindingBind = ActivationHeaderLayoutBinding.bind(viewFindChildViewById);
            int i2 = R.id.activation_footer_next_step_button;
            Button button = (Button) ViewBindings.findChildViewById(view, i2);
            if (button != null) {
                return new PassActivationFailureFragmentBinding((RelativeLayout) view, activationHeaderLayoutBindingBind, button);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassActivationFailureFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassActivationFailureFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_activation_failure_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
