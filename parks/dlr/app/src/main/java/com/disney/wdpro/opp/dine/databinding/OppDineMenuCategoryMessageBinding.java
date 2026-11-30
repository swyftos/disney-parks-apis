package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuCategoryMessageBinding implements a {
    public final TextView oppDineCategoryMsgDesc;
    public final TextView oppDineCategoryMsgTitle;
    private final LinearLayout rootView;

    private OppDineMenuCategoryMessageBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineCategoryMsgDesc = textView;
        this.oppDineCategoryMsgTitle = textView2;
    }

    public static OppDineMenuCategoryMessageBinding bind(View view) {
        int i = R.id.opp_dine_category_msg_desc;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_category_msg_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineMenuCategoryMessageBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuCategoryMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuCategoryMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_category_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
