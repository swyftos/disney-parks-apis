package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortArrivalSectionBinding implements a {
    public final ConstraintLayout arrivalTimeSection;
    public final Group requiredArrivalAdapterHeader;
    private final ConstraintLayout rootView;
    public final RecyclerView timeSelectorRecyclerview;
    public final TextView txtArrivalTimeSectionTitle;
    public final TextView txtExpectedArrivalDate;
    public final TextView txtStandardCheckinTime;

    private ResortArrivalSectionBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Group group, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.arrivalTimeSection = constraintLayout2;
        this.requiredArrivalAdapterHeader = group;
        this.timeSelectorRecyclerview = recyclerView;
        this.txtArrivalTimeSectionTitle = textView;
        this.txtExpectedArrivalDate = textView2;
        this.txtStandardCheckinTime = textView3;
    }

    public static ResortArrivalSectionBinding bind(View view) {
        RecyclerView recyclerViewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.required_arrival_adapter_header;
        Group groupA = b.a(view, i);
        if (groupA != null && (recyclerViewA = b.a(view, (i = R.id.time_selector_recyclerview))) != null) {
            i = R.id.txt_arrival_time_section_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_expected_arrival_date;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.txt_standard_checkin_time;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new ResortArrivalSectionBinding(constraintLayout, constraintLayout, groupA, recyclerViewA, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortArrivalSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortArrivalSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_arrival_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
