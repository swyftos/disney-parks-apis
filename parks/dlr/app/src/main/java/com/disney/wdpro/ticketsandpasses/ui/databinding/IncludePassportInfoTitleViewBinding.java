package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludePassportInfoTitleViewBinding implements a {
    private final LinearLayout rootView;
    public final TextView txtMyPassportInfo;

    private IncludePassportInfoTitleViewBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.txtMyPassportInfo = textView;
    }

    public static IncludePassportInfoTitleViewBinding bind(View view) {
        int i = R.id.txt_my_passport_info;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new IncludePassportInfoTitleViewBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePassportInfoTitleViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePassportInfoTitleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_passport_info_title_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
