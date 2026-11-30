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
public final class IncludePassportItemHeaderBinding implements a {
    public final TextView groupHeaderArrow;
    private final LinearLayout rootView;
    public final TextView txtPassportInfoHeader;

    private IncludePassportItemHeaderBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.groupHeaderArrow = textView;
        this.txtPassportInfoHeader = textView2;
    }

    public static IncludePassportItemHeaderBinding bind(View view) {
        int i = R.id.group_header_arrow;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_passport_info_header;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new IncludePassportItemHeaderBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePassportItemHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePassportItemHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_passport_item_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
