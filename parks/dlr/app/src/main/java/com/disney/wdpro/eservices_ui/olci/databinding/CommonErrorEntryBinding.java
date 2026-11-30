package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CommonErrorEntryBinding implements a {
    public final TextView olciMessageError;
    private final LinearLayout rootView;

    private CommonErrorEntryBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.olciMessageError = textView;
    }

    public static CommonErrorEntryBinding bind(View view) {
        int i = R.id.olci_message_error;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new CommonErrorEntryBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommonErrorEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonErrorEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_error_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
