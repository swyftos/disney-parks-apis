package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationDetailsRecyclerItemBinding implements a {
    public final LinearLayout llDineConfirmationNumber;
    public final LinearLayout llDineExperienceType;
    public final LinearLayout llDinePartySize;
    public final LinearLayout llDineReservationTime;
    private final ConstraintLayout rootView;
    public final TextView tvConfirmationNumber;
    public final TextView tvConfirmationNumberHeader;
    public final TextView tvDineLunchMembersSize;
    public final TextView tvDineLunchTime;
    public final TextView tvDineMealPeriodDetailHeader;
    public final TextView tvDineReservationAt;
    public final TextView tvExperienceTypeDetail;
    public final TextView tvExperienceTypeHeader;

    private DineUiReservationDetailsRecyclerItemBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = constraintLayout;
        this.llDineConfirmationNumber = linearLayout;
        this.llDineExperienceType = linearLayout2;
        this.llDinePartySize = linearLayout3;
        this.llDineReservationTime = linearLayout4;
        this.tvConfirmationNumber = textView;
        this.tvConfirmationNumberHeader = textView2;
        this.tvDineLunchMembersSize = textView3;
        this.tvDineLunchTime = textView4;
        this.tvDineMealPeriodDetailHeader = textView5;
        this.tvDineReservationAt = textView6;
        this.tvExperienceTypeDetail = textView7;
        this.tvExperienceTypeHeader = textView8;
    }

    public static DineUiReservationDetailsRecyclerItemBinding bind(View view) {
        int i = R.id.ll_dine_confirmation_number;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.ll_dine_experience_type;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null) {
                i = R.id.ll_dine_party_size;
                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                if (linearLayout3 != null) {
                    i = R.id.ll_dine_reservation_time;
                    LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                    if (linearLayout4 != null) {
                        i = R.id.tv_confirmation_number;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.tv_confirmation_number_header;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.tv_dine_lunch_members_size;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.tv_dine_lunch_time;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.tv_dine_meal_period_detail_header;
                                        TextView textView5 = (TextView) b.a(view, i);
                                        if (textView5 != null) {
                                            i = R.id.tv_dine_reservation_at;
                                            TextView textView6 = (TextView) b.a(view, i);
                                            if (textView6 != null) {
                                                i = R.id.tv_experience_type_detail;
                                                TextView textView7 = (TextView) b.a(view, i);
                                                if (textView7 != null) {
                                                    i = R.id.tv_experience_type_header;
                                                    TextView textView8 = (TextView) b.a(view, i);
                                                    if (textView8 != null) {
                                                        return new DineUiReservationDetailsRecyclerItemBinding((ConstraintLayout) view, linearLayout, linearLayout2, linearLayout3, linearLayout4, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiReservationDetailsRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationDetailsRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_details_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
