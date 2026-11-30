package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsShowtimeInfoBinding implements a {
    private final LinearLayout rootView;
    public final TextView showtimeNextShowHeader;
    public final TextView showtimeNextShowValue;
    public final TextView showtimeShowsHeader;
    public final TextView showtimeShowsValue;

    private PassDetailsShowtimeInfoBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.showtimeNextShowHeader = textView;
        this.showtimeNextShowValue = textView2;
        this.showtimeShowsHeader = textView3;
        this.showtimeShowsValue = textView4;
    }

    public static PassDetailsShowtimeInfoBinding bind(View view) {
        int i = R.id.showtime_next_show_header;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.showtime_next_show_value;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.showtime_shows_header;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.showtime_shows_value;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        return new PassDetailsShowtimeInfoBinding((LinearLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsShowtimeInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsShowtimeInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_showtime_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
