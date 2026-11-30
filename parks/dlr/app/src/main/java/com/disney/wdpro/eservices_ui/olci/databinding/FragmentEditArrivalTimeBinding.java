package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentEditArrivalTimeBinding implements a {
    public final ConstraintLayout arrivalTimeFragment;
    public final Button btnContinue;
    public final RecyclerView recyclerTimeSlider;
    private final ConstraintLayout rootView;
    public final TextView txtExpectedArrivalDate;
    public final TextView txtStandardCheckinTime;

    private FragmentEditArrivalTimeBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.arrivalTimeFragment = constraintLayout2;
        this.btnContinue = button;
        this.recyclerTimeSlider = recyclerView;
        this.txtExpectedArrivalDate = textView;
        this.txtStandardCheckinTime = textView2;
    }

    public static FragmentEditArrivalTimeBinding bind(View view) {
        RecyclerView recyclerViewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.btn_continue;
        Button button = (Button) b.a(view, i);
        if (button != null && (recyclerViewA = b.a(view, (i = R.id.recycler_time_slider))) != null) {
            i = R.id.txt_expected_arrival_date;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_standard_checkin_time;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentEditArrivalTimeBinding(constraintLayout, constraintLayout, button, recyclerViewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentEditArrivalTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEditArrivalTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_arrival_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
