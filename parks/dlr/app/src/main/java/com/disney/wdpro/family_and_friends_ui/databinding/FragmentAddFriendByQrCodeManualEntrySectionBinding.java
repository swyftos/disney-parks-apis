package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextInputLayout;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import com.google.android.material.textfield.TextInputEditText;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAddFriendByQrCodeManualEntrySectionBinding implements a {
    public final GlueTextHyperionButton manualQrCodeEnterBtn;
    public final GlueTextView manualQrCodeMsg;
    public final TextInputEditText qrCodeInput;
    public final GlueTextInputLayout qrCodeInputLayout;
    private final ScrollView rootView;
    public final LinearLayout scanQrCodeBtn;
    public final TextView textviewQrCode;

    private FragmentAddFriendByQrCodeManualEntrySectionBinding(ScrollView scrollView, GlueTextHyperionButton glueTextHyperionButton, GlueTextView glueTextView, TextInputEditText textInputEditText, GlueTextInputLayout glueTextInputLayout, LinearLayout linearLayout, TextView textView) {
        this.rootView = scrollView;
        this.manualQrCodeEnterBtn = glueTextHyperionButton;
        this.manualQrCodeMsg = glueTextView;
        this.qrCodeInput = textInputEditText;
        this.qrCodeInputLayout = glueTextInputLayout;
        this.scanQrCodeBtn = linearLayout;
        this.textviewQrCode = textView;
    }

    public static FragmentAddFriendByQrCodeManualEntrySectionBinding bind(View view) {
        TextInputEditText textInputEditTextA;
        int i = R.id.manual_qr_code_enter_btn;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.manual_qr_code_msg;
            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
            if (glueTextView != null && (textInputEditTextA = b.a(view, (i = R.id.qr_code_input))) != null) {
                i = R.id.qr_code_input_layout;
                GlueTextInputLayout glueTextInputLayout = (GlueTextInputLayout) b.a(view, i);
                if (glueTextInputLayout != null) {
                    i = R.id.scan_qr_code_btn;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.textview_qr_code;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            return new FragmentAddFriendByQrCodeManualEntrySectionBinding((ScrollView) view, glueTextHyperionButton, glueTextView, textInputEditTextA, glueTextInputLayout, linearLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAddFriendByQrCodeManualEntrySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddFriendByQrCodeManualEntrySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_add_friend_by_qr_code_manual_entry_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
