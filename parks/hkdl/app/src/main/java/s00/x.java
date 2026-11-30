package s00;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class x implements com.disney.wdpro.commons.adapter.c<a, t00.l> {

    public class a extends RecyclerView.f0 {
        private final View clock;
        private final TextView facilityLocation;
        private final TextView facilityName;
        private final TextView mealPeriod;
        private final String pickUpMealPeriodFormat;

        public void f(t00.l lVar) {
            this.facilityName.setText(lVar.getFacilityName());
            this.facilityLocation.setText(lVar.getFormattedLocationText());
            this.clock.setVisibility(lVar.getIsHideClock() ? 8 : 0);
            String mealPeriodName = lVar.getMealPeriodName();
            if (com.google.common.base.v.b(mealPeriodName)) {
                this.mealPeriod.setVisibility(8);
            } else {
                this.mealPeriod.setText(String.format(Locale.getDefault(), this.pickUpMealPeriodFormat, mealPeriodName));
                this.mealPeriod.setVisibility(0);
            }
        }

        void g(CharSequence charSequence) {
            this.facilityName.setContentDescription(charSequence);
        }

        void h(CharSequence charSequence) {
            this.facilityLocation.setContentDescription(charSequence);
        }

        private a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(rx.h.opp_dine_facility_with_clock, viewGroup, false));
            Context context = ((RecyclerView.f0) this).itemView.getContext();
            this.facilityName = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_facility_name);
            this.facilityLocation = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_facility_location);
            this.mealPeriod = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_facility_meal_period);
            this.clock = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_facility_clock_container);
            this.pickUpMealPeriodFormat = context.getString(rx.j.opp_dine_menu_header_pick_up_time_meal_period);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.l lVar) {
        aVar.f(lVar);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
