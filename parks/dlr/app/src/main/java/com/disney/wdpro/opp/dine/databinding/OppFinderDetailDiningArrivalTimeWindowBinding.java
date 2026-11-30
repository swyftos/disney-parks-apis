package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppFinderDetailDiningArrivalTimeWindowBinding implements a {
    public final ProgressWheel arrivalWindowsLoader;
    public final LinearLayout availableArrivalWindowsContainer;
    public final RecyclerView finderDetailDiningArrivalTimeWindowRecyclerView;
    private final LinearLayout rootView;
    public final TextView textSelectAnArrivalWindow;

    private OppFinderDetailDiningArrivalTimeWindowBinding(LinearLayout linearLayout, ProgressWheel progressWheel, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView) {
        this.rootView = linearLayout;
        this.arrivalWindowsLoader = progressWheel;
        this.availableArrivalWindowsContainer = linearLayout2;
        this.finderDetailDiningArrivalTimeWindowRecyclerView = recyclerView;
        this.textSelectAnArrivalWindow = textView;
    }

    public static OppFinderDetailDiningArrivalTimeWindowBinding bind(View view) {
        int i = R.id.arrival_windows_loader;
        ProgressWheel progressWheelA = b.a(view, i);
        if (progressWheelA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.finder_detail_dining_arrival_time_window_recycler_view;
            RecyclerView recyclerViewA = b.a(view, i);
            if (recyclerViewA != null) {
                i = R.id.textSelectAnArrivalWindow;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new OppFinderDetailDiningArrivalTimeWindowBinding(linearLayout, progressWheelA, linearLayout, recyclerViewA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppFinderDetailDiningArrivalTimeWindowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFinderDetailDiningArrivalTimeWindowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_finder_detail_dining_arrival_time_window, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
