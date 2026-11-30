package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDisclaimerTextItemBinding implements a {
    public final TextView itemTitle;
    private final TextView rootView;

    private MmdpDisclaimerTextItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.itemTitle = textView2;
    }

    public static MmdpDisclaimerTextItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new MmdpDisclaimerTextItemBinding(textView, textView);
    }

    public static MmdpDisclaimerTextItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpDisclaimerTextItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_disclaimer_text_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
