package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.google.common.base.y;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class FacilityDetailsDA implements com.disney.wdpro.commons.adapter.c<FacilityDetailsViewHolder, FacilityDetailRecyclerModel> {
    public static final int VIEW_TYPE = 2008;

    public class FacilityDetailsViewHolder extends RecyclerView.g0 {
        private final View clock;
        private final TextView facilityLocation;
        private final TextView facilityName;
        private final TextView mealPeriod;
        private final String pickUpMealPeriodFormat;

        public void bind(FacilityDetailRecyclerModel facilityDetailRecyclerModel) {
            this.facilityName.setText(facilityDetailRecyclerModel.getFacilityName());
            this.facilityLocation.setText(facilityDetailRecyclerModel.getFormattedLocationText());
            this.clock.setVisibility(facilityDetailRecyclerModel.getIsHideClock() ? 8 : 0);
            String mealPeriodName = facilityDetailRecyclerModel.getMealPeriodName();
            if (y.b(mealPeriodName)) {
                this.mealPeriod.setVisibility(8);
            } else {
                this.mealPeriod.setText(String.format(Locale.getDefault(), this.pickUpMealPeriodFormat, mealPeriodName));
                this.mealPeriod.setVisibility(0);
            }
        }

        void setFacilityNameContentDescription(CharSequence charSequence) {
            this.facilityName.setContentDescription(charSequence);
        }

        void setLocationContentDescription(CharSequence charSequence) {
            this.facilityLocation.setContentDescription(charSequence);
        }

        private FacilityDetailsViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_facility_with_clock, viewGroup, false));
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            this.facilityName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_facility_name);
            this.facilityLocation = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_facility_location);
            this.mealPeriod = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_facility_meal_period);
            this.clock = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_facility_clock_container);
            this.pickUpMealPeriodFormat = context.getString(R.string.opp_dine_menu_header_pick_up_time_meal_period);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public FacilityDetailsViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FacilityDetailsViewHolder(viewGroup);
    }

    public void onBindViewHolder(FacilityDetailsViewHolder facilityDetailsViewHolder, FacilityDetailRecyclerModel facilityDetailRecyclerModel) {
        facilityDetailsViewHolder.bind(facilityDetailRecyclerModel);
    }
}
