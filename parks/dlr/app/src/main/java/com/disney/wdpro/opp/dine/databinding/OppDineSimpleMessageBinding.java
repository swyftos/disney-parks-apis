package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineSimpleMessageBinding implements a {
    private final TextView rootView;
    public final TextView simpleMessageText;

    private OppDineSimpleMessageBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.simpleMessageText = textView2;
    }

    public static OppDineSimpleMessageBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new OppDineSimpleMessageBinding(textView, textView);
    }

    public static OppDineSimpleMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineSimpleMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_simple_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
