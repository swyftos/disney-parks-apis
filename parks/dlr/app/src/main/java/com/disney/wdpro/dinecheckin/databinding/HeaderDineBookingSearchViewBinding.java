package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class HeaderDineBookingSearchViewBinding implements a {
    public final TextView diningSearchResultTitle;
    private final TextView rootView;

    private HeaderDineBookingSearchViewBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.diningSearchResultTitle = textView2;
    }

    public static HeaderDineBookingSearchViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new HeaderDineBookingSearchViewBinding(textView, textView);
    }

    public static HeaderDineBookingSearchViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HeaderDineBookingSearchViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.header_dine_booking_search_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
