package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortAddressInfoBinding implements a {
    public final TextView resortAddress;
    public final ConstraintLayout resortAddressContainer;
    public final GlueTextView resortAddressLabel;
    private final ConstraintLayout rootView;

    private ResortAddressInfoBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, GlueTextView glueTextView) {
        this.rootView = constraintLayout;
        this.resortAddress = textView;
        this.resortAddressContainer = constraintLayout2;
        this.resortAddressLabel = glueTextView;
    }

    public static ResortAddressInfoBinding bind(View view) {
        int i = R.id.resort_address;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.resort_address_label;
            GlueTextView glueTextViewA = b.a(view, i2);
            if (glueTextViewA != null) {
                return new ResortAddressInfoBinding(constraintLayout, textView, constraintLayout, glueTextViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortAddressInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortAddressInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_address_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
