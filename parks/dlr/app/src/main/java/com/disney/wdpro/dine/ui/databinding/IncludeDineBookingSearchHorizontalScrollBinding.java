package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class IncludeDineBookingSearchHorizontalScrollBinding implements a {
    public final FrameLayout dineBookingSearchHorizontalScrollBottomSpace;
    public final View hrDineSearchRecyclerTimeViewBottom;
    public final LinearLayout llTimeContainer;
    private final LinearLayout rootView;
    public final RecyclerView rvDineSearchTimeView;
    public final TextView searchByTimeTitle;

    private IncludeDineBookingSearchHorizontalScrollBinding(LinearLayout linearLayout, FrameLayout frameLayout, View view, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView) {
        this.rootView = linearLayout;
        this.dineBookingSearchHorizontalScrollBottomSpace = frameLayout;
        this.hrDineSearchRecyclerTimeViewBottom = view;
        this.llTimeContainer = linearLayout2;
        this.rvDineSearchTimeView = recyclerView;
        this.searchByTimeTitle = textView;
    }

    public static IncludeDineBookingSearchHorizontalScrollBinding bind(View view) {
        View viewA;
        int i = R.id.dine_booking_search_horizontal_scroll_bottom_space;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (viewA = b.a(view, (i = R.id.hr_dine_search_recycler_time_view_bottom))) != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.rv_dine_search_time_view;
            RecyclerView recyclerViewA = b.a(view, i);
            if (recyclerViewA != null) {
                i = R.id.search_by_time_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new IncludeDineBookingSearchHorizontalScrollBinding(linearLayout, frameLayout, viewA, linearLayout, recyclerViewA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeDineBookingSearchHorizontalScrollBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeDineBookingSearchHorizontalScrollBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_dine_booking_search_horizontal_scroll, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
