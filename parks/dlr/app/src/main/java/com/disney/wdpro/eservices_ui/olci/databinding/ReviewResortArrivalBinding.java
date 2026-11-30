package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewResortArrivalBinding implements a {
    public final Button btnEditArrivalTime;
    private final ConstraintLayout rootView;
    public final TextView txtResortArrivalDetail;
    public final TextView txtResortArrivalTime;
    public final TextView txtResortArrivalTitle;

    private ReviewResortArrivalBinding(ConstraintLayout constraintLayout, Button button, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.btnEditArrivalTime = button;
        this.txtResortArrivalDetail = textView;
        this.txtResortArrivalTime = textView2;
        this.txtResortArrivalTitle = textView3;
    }

    public static ReviewResortArrivalBinding bind(View view) {
        int i = R.id.btn_edit_arrival_time;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.txt_resort_arrival_detail;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_resort_arrival_time;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.txt_resort_arrival_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new ReviewResortArrivalBinding((ConstraintLayout) view, button, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReviewResortArrivalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReviewResortArrivalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.review_resort_arrival, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
