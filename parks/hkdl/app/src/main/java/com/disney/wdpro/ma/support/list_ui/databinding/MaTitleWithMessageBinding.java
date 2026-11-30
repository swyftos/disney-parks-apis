package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.support.list_ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MaTitleWithMessageBinding implements a {
    public final TextView maMessage;
    public final LinearLayout maNoGuestsContainer;
    public final TextView maTitle;
    private final LinearLayout rootView;

    private MaTitleWithMessageBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2) {
        this.rootView = linearLayout;
        this.maMessage = textView;
        this.maNoGuestsContainer = linearLayout2;
        this.maTitle = textView2;
    }

    public static MaTitleWithMessageBinding bind(View view) {
        int i = R.id.ma_message;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.ma_title;
            TextView textView2 = (TextView) b.a(view, i2);
            if (textView2 != null) {
                return new MaTitleWithMessageBinding(linearLayout, textView, linearLayout, textView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaTitleWithMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaTitleWithMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_title_with_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
