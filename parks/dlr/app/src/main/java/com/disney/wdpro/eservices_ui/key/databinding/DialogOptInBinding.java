package com.disney.wdpro.eservices_ui.key.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.key.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class DialogOptInBinding implements a {
    public final TextView optInMessage;
    public final TextView optInNo;
    public final TextView optInYes;
    private final LinearLayout rootView;
    public final View shadow;

    private DialogOptInBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view) {
        this.rootView = linearLayout;
        this.optInMessage = textView;
        this.optInNo = textView2;
        this.optInYes = textView3;
        this.shadow = view;
    }

    public static DialogOptInBinding bind(View view) {
        View viewA;
        int i = R.id.opt_in_message;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opt_in_no;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opt_in_yes;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (viewA = b.a(view, (i = R.id.shadow))) != null) {
                    return new DialogOptInBinding((LinearLayout) view, textView, textView2, textView3, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DialogOptInBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogOptInBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_opt_in, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
