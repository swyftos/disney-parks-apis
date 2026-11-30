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
public final class CommerceShowMoreTextBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvContent;
    public final TextView tvShowMore;

    private CommerceShowMoreTextBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.tvContent = textView;
        this.tvShowMore = textView2;
    }

    public static CommerceShowMoreTextBinding bind(View view) {
        int i = R.id.tvContent;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tvShowMore;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new CommerceShowMoreTextBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceShowMoreTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceShowMoreTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_show_more_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
