package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.support.list_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaSimpleMessageViewBinding implements a {
    public final TextView maMessageTextView;
    private final TextView rootView;

    private MaSimpleMessageViewBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.maMessageTextView = textView2;
    }

    public static MaSimpleMessageViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new MaSimpleMessageViewBinding(textView, textView);
    }

    public static MaSimpleMessageViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaSimpleMessageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_simple_message_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
