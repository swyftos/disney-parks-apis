package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlcore.views.components.EmailMobileTextField;
import com.disney.hkdlcore.views.components.HyperionTextField;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FragmentLoginBinding implements a {
    public final HyperionButton biometricButton;
    public final TextView createAccButton;
    public final EmailMobileTextField emailPhoneTextField;
    public final ProfileEmptyViewBinding emptyView;
    public final TextView forgotPasswordButton;
    public final HyperionTextField passwordTextField;
    private final ConstraintLayout rootView;
    public final HyperionButton signInButton;
    public final TextView tvCreateAccDesc;

    private FragmentLoginBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, TextView textView, EmailMobileTextField emailMobileTextField, ProfileEmptyViewBinding profileEmptyViewBinding, TextView textView2, HyperionTextField hyperionTextField, HyperionButton hyperionButton2, TextView textView3) {
        this.rootView = constraintLayout;
        this.biometricButton = hyperionButton;
        this.createAccButton = textView;
        this.emailPhoneTextField = emailMobileTextField;
        this.emptyView = profileEmptyViewBinding;
        this.forgotPasswordButton = textView2;
        this.passwordTextField = hyperionTextField;
        this.signInButton = hyperionButton2;
        this.tvCreateAccDesc = textView3;
    }

    public static FragmentLoginBinding bind(View view) {
        EmailMobileTextField emailMobileTextFieldA;
        View viewA;
        HyperionTextField hyperionTextFieldA;
        HyperionButton hyperionButtonA;
        int i = R.id.biometric_button;
        HyperionButton hyperionButtonA2 = b.a(view, i);
        if (hyperionButtonA2 != null) {
            i = R.id.create_acc_button;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (emailMobileTextFieldA = b.a(view, (i = R.id.email_phone_text_field))) != null && (viewA = b.a(view, (i = R.id.emptyView))) != null) {
                ProfileEmptyViewBinding profileEmptyViewBindingBind = ProfileEmptyViewBinding.bind(viewA);
                i = R.id.forgot_password_button;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (hyperionTextFieldA = b.a(view, (i = R.id.password_text_field))) != null && (hyperionButtonA = b.a(view, (i = R.id.sign_in_button))) != null) {
                    i = R.id.tvCreateAccDesc;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new FragmentLoginBinding((ConstraintLayout) view, hyperionButtonA2, textView, emailMobileTextFieldA, profileEmptyViewBindingBind, textView2, hyperionTextFieldA, hyperionButtonA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_login, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
