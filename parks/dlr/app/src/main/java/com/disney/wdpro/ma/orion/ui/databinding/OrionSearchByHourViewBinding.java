package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSearchByHourViewBinding implements a {
    public final RecyclerView hoursListRecyclerView;
    private final ConstraintLayout rootView;
    public final TextView searchByHourTitleTextView;
    public final MAWarningView timeOptionsWarningView;
    public final LinearLayout timeOptionsWarningViewContainer;

    private OrionSearchByHourViewBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, MAWarningView mAWarningView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.hoursListRecyclerView = recyclerView;
        this.searchByHourTitleTextView = textView;
        this.timeOptionsWarningView = mAWarningView;
        this.timeOptionsWarningViewContainer = linearLayout;
    }

    public static OrionSearchByHourViewBinding bind(View view) {
        MAWarningView mAWarningViewA;
        int i = R.id.hoursListRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.searchByHourTitleTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (mAWarningViewA = b.a(view, (i = R.id.timeOptionsWarningView))) != null) {
                i = R.id.timeOptionsWarningViewContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    return new OrionSearchByHourViewBinding((ConstraintLayout) view, recyclerViewA, textView, mAWarningViewA, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionSearchByHourViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionSearchByHourViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_search_by_hour_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
