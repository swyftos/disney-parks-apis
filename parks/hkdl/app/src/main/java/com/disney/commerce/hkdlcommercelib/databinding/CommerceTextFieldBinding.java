package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HyperionTextField;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceTextFieldBinding implements a {
    private final LinearLayout rootView;
    public final HyperionTextField tvInput;

    private CommerceTextFieldBinding(LinearLayout linearLayout, HyperionTextField hyperionTextField) {
        this.rootView = linearLayout;
        this.tvInput = hyperionTextField;
    }

    public static CommerceTextFieldBinding bind(View view) {
        int i = R.id.tvInput;
        HyperionTextField hyperionTextField = (HyperionTextField) b.a(view, i);
        if (hyperionTextField != null) {
            return new CommerceTextFieldBinding((LinearLayout) view, hyperionTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceTextFieldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceTextFieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_text_field, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
