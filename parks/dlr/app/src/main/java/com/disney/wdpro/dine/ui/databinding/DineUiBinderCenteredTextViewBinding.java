package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiBinderCenteredTextViewBinding implements a {
    private final TextView rootView;
    public final TextView tvDineModifyReservationFetchingMsg;

    private DineUiBinderCenteredTextViewBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.tvDineModifyReservationFetchingMsg = textView2;
    }

    public static DineUiBinderCenteredTextViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new DineUiBinderCenteredTextViewBinding(textView, textView);
    }

    public static DineUiBinderCenteredTextViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiBinderCenteredTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_binder_centered_text_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
