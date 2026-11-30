package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDotInstructionBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvDescription;

    private CommerceDotInstructionBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.tvDescription = textView;
    }

    public static CommerceDotInstructionBinding bind(View view) {
        int i = R.id.tvDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new CommerceDotInstructionBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceDotInstructionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDotInstructionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dot_instruction, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
