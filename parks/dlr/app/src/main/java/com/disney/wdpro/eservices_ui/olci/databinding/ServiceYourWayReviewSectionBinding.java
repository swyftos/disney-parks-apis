package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ServiceYourWayReviewSectionBinding implements a {
    public final ExpandableView additionalDetailsHeader;
    public final Button btnEditServiceYourWay;
    private final LinearLayout rootView;
    public final TextView txtSelectedServiceDescription;
    public final TextView txtSelectedServiceTitle;
    public final TextView txtServiceYourWayHeader;

    private ServiceYourWayReviewSectionBinding(LinearLayout linearLayout, ExpandableView expandableView, Button button, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.additionalDetailsHeader = expandableView;
        this.btnEditServiceYourWay = button;
        this.txtSelectedServiceDescription = textView;
        this.txtSelectedServiceTitle = textView2;
        this.txtServiceYourWayHeader = textView3;
    }

    public static ServiceYourWayReviewSectionBinding bind(View view) {
        int i = R.id.additional_details_header;
        ExpandableView expandableViewA = b.a(view, i);
        if (expandableViewA != null) {
            i = R.id.btn_edit_service_your_way;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.txt_selected_service_description;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.txt_selected_service_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.txt_service_your_way_header;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new ServiceYourWayReviewSectionBinding((LinearLayout) view, expandableViewA, button, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ServiceYourWayReviewSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ServiceYourWayReviewSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.service_your_way_review_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
