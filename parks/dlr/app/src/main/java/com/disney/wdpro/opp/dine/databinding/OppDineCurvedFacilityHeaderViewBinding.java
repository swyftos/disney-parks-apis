package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.CurvedHeaderView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCurvedFacilityHeaderViewBinding implements a {
    public final CurvedHeaderView oppDineCurvedHeader;
    public final LinearLayout oppDineFacilityContainer;
    public final TextView oppDineFacilityLocation;
    public final TextView oppDineFacilityName;
    private final ConstraintLayout rootView;

    private OppDineCurvedFacilityHeaderViewBinding(ConstraintLayout constraintLayout, CurvedHeaderView curvedHeaderView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.oppDineCurvedHeader = curvedHeaderView;
        this.oppDineFacilityContainer = linearLayout;
        this.oppDineFacilityLocation = textView;
        this.oppDineFacilityName = textView2;
    }

    public static OppDineCurvedFacilityHeaderViewBinding bind(View view) {
        int i = R.id.opp_dine_curved_header;
        CurvedHeaderView curvedHeaderViewA = b.a(view, i);
        if (curvedHeaderViewA != null) {
            i = R.id.opp_dine_facility_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.opp_dine_facility_location;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.opp_dine_facility_name;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new OppDineCurvedFacilityHeaderViewBinding((ConstraintLayout) view, curvedHeaderViewA, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineCurvedFacilityHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCurvedFacilityHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_curved_facility_header_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
