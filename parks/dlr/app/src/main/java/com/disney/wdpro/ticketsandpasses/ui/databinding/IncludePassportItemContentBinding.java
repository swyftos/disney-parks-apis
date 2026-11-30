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
public final class IncludePassportItemContentBinding implements a {
    public final View passportInfoBottomGrayLine;
    private final LinearLayout rootView;
    public final TextView txtPassportInfoContent;

    private IncludePassportItemContentBinding(LinearLayout linearLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.passportInfoBottomGrayLine = view;
        this.txtPassportInfoContent = textView;
    }

    public static IncludePassportItemContentBinding bind(View view) {
        int i = R.id.passport_info_bottom_gray_line;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.txt_passport_info_content;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new IncludePassportItemContentBinding((LinearLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePassportItemContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePassportItemContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_passport_item_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
