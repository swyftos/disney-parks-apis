package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ItemOrionIntroDisclaimerBinding implements a {
    public final TextView legalDisclaimerTextView;
    private final TextView rootView;

    private ItemOrionIntroDisclaimerBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.legalDisclaimerTextView = textView2;
    }

    public static ItemOrionIntroDisclaimerBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new ItemOrionIntroDisclaimerBinding(textView, textView);
    }

    public static ItemOrionIntroDisclaimerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemOrionIntroDisclaimerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_orion_intro_disclaimer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
