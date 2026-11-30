package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FinderListLocationLayout;
import com.disney.wdpro.facilityui.views.TodayPlanTagView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellFinderListBinding implements ViewBinding {
    public final LinearLayout couponTag;
    public final View dividerView;
    public final LinearLayout dpaTag;
    public final LinearLayout finderItemLinearLayout;
    public final CardView itemCardView;
    public final FinderListLocationLayout normalFacetLayout;
    public final TodayPlanTagView planTagView;
    private final CardView rootView;
    public final LinearLayout showTimeLayout;
    public final TextView txtDistance;
    public final TextView txtLocation;
    public final TextView txtStatus;
    public final TextView txtTitle;

    private CellFinderListBinding(CardView cardView, LinearLayout linearLayout, View view, LinearLayout linearLayout2, LinearLayout linearLayout3, CardView cardView2, FinderListLocationLayout finderListLocationLayout, TodayPlanTagView todayPlanTagView, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = cardView;
        this.couponTag = linearLayout;
        this.dividerView = view;
        this.dpaTag = linearLayout2;
        this.finderItemLinearLayout = linearLayout3;
        this.itemCardView = cardView2;
        this.normalFacetLayout = finderListLocationLayout;
        this.planTagView = todayPlanTagView;
        this.showTimeLayout = linearLayout4;
        this.txtDistance = textView;
        this.txtLocation = textView2;
        this.txtStatus = textView3;
        this.txtTitle = textView4;
    }

    public static CellFinderListBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.coupon_tag;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider_view))) != null) {
            i = R.id.dpa_tag;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.finderItemLinearLayout;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout3 != null) {
                    CardView cardView = (CardView) view;
                    i = R.id.normal_facet_layout;
                    FinderListLocationLayout finderListLocationLayout = (FinderListLocationLayout) ViewBindings.findChildViewById(view, i);
                    if (finderListLocationLayout != null) {
                        i = R.id.plan_tag_view;
                        TodayPlanTagView todayPlanTagView = (TodayPlanTagView) ViewBindings.findChildViewById(view, i);
                        if (todayPlanTagView != null) {
                            i = R.id.show_time_layout;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout4 != null) {
                                i = R.id.txt_distance;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.txt_location;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.txt_status;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.txt_title;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                return new CellFinderListBinding(cardView, linearLayout, viewFindChildViewById, linearLayout2, linearLayout3, cardView, finderListLocationLayout, todayPlanTagView, linearLayout4, textView, textView2, textView3, textView4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellFinderListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellFinderListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_finder_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }
}
