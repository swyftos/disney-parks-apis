package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentPinResetViewBinding implements a {
    public final GlueTextHyperionButton buttonResetPin;
    public final TextInputLayout confirmPinWrapper;
    public final LinearLayout containerSelectedGuest;
    public final TextInputEditText editNewPin;
    public final TextInputEditText editNewPinConfirmation;
    public final GlueTextView fragmentPinResetDescription;
    public final ImageView imgAvatar;
    public final TextInputLayout newPinWrapper;
    public final LinearLayout pinLayoutConfirm;
    private final ScrollView rootView;
    public final TextView txtFirstName;
    public final TextView txtLastName;

    private FragmentPinResetViewBinding(ScrollView scrollView, GlueTextHyperionButton glueTextHyperionButton, TextInputLayout textInputLayout, LinearLayout linearLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, GlueTextView glueTextView, ImageView imageView, TextInputLayout textInputLayout2, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = scrollView;
        this.buttonResetPin = glueTextHyperionButton;
        this.confirmPinWrapper = textInputLayout;
        this.containerSelectedGuest = linearLayout;
        this.editNewPin = textInputEditText;
        this.editNewPinConfirmation = textInputEditText2;
        this.fragmentPinResetDescription = glueTextView;
        this.imgAvatar = imageView;
        this.newPinWrapper = textInputLayout2;
        this.pinLayoutConfirm = linearLayout2;
        this.txtFirstName = textView;
        this.txtLastName = textView2;
    }

    public static FragmentPinResetViewBinding bind(View view) {
        TextInputLayout textInputLayoutA;
        TextInputEditText textInputEditTextA;
        TextInputEditText textInputEditTextA2;
        TextInputLayout textInputLayoutA2;
        int i = R.id.button_reset_pin;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null && (textInputLayoutA = b.a(view, (i = R.id.confirmPinWrapper))) != null) {
            i = R.id.container_selected_guest;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (textInputEditTextA = b.a(view, (i = R.id.editNewPin))) != null && (textInputEditTextA2 = b.a(view, (i = R.id.editNewPinConfirmation))) != null) {
                i = R.id.fragment_pin_reset_description;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    i = R.id.imgAvatar;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null && (textInputLayoutA2 = b.a(view, (i = R.id.newPinWrapper))) != null) {
                        i = R.id.pin_layout_confirm;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.txtFirstName;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null) {
                                i = R.id.txtLastName;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    return new FragmentPinResetViewBinding((ScrollView) view, glueTextHyperionButton, textInputLayoutA, linearLayout, textInputEditTextA, textInputEditTextA2, glueTextView, imageView, textInputLayoutA2, linearLayout2, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPinResetViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPinResetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pin_reset_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
