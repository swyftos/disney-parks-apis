package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentBlockoutCalendarBinding implements a {
    public final TextView blockoutCalendarApNumber;
    public final TextView blockoutCalendarDisclaimer;
    private final ScrollView rootView;

    private FragmentBlockoutCalendarBinding(ScrollView scrollView, TextView textView, TextView textView2) {
        this.rootView = scrollView;
        this.blockoutCalendarApNumber = textView;
        this.blockoutCalendarDisclaimer = textView2;
    }

    public static FragmentBlockoutCalendarBinding bind(View view) {
        int i = R.id.blockout_calendar_ap_number;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.blockout_calendar_disclaimer;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new FragmentBlockoutCalendarBinding((ScrollView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentBlockoutCalendarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentBlockoutCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_blockout_calendar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
