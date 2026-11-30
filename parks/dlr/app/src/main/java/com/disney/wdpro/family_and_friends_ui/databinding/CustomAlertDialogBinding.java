package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class CustomAlertDialogBinding implements a {
    public final GlueTextHyperionButton btnNegative;
    public final GlueTextHyperionButton btnPositive;
    private final LinearLayout rootView;
    public final TextView textBarColor;
    public final TextView textMessage;
    public final TextView textTitle;

    private CustomAlertDialogBinding(LinearLayout linearLayout, GlueTextHyperionButton glueTextHyperionButton, GlueTextHyperionButton glueTextHyperionButton2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.btnNegative = glueTextHyperionButton;
        this.btnPositive = glueTextHyperionButton2;
        this.textBarColor = textView;
        this.textMessage = textView2;
        this.textTitle = textView3;
    }

    public static CustomAlertDialogBinding bind(View view) {
        int i = R.id.btnNegative;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.btnPositive;
            GlueTextHyperionButton glueTextHyperionButton2 = (GlueTextHyperionButton) b.a(view, i);
            if (glueTextHyperionButton2 != null) {
                i = R.id.textBarColor;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.textMessage;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.textTitle;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new CustomAlertDialogBinding((LinearLayout) view, glueTextHyperionButton, glueTextHyperionButton2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomAlertDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomAlertDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_alert_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
