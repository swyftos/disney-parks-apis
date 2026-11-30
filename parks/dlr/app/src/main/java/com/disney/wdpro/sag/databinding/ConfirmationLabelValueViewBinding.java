package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ConfirmationLabelValueViewBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView textLabelConfirmation;
    public final TextView textValueConfirmation;

    private ConfirmationLabelValueViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.textLabelConfirmation = textView;
        this.textValueConfirmation = textView2;
    }

    public static ConfirmationLabelValueViewBinding bind(View view) {
        int i = R.id.textLabelConfirmation;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.textValueConfirmation;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ConfirmationLabelValueViewBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ConfirmationLabelValueViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ConfirmationLabelValueViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.confirmation_label_value_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
