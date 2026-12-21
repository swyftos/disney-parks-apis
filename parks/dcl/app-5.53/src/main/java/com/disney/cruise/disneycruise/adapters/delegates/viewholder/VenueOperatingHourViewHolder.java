package com.disney.cruise.disneycruise.adapters.delegates.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VenueOperatingHourViewHolder extends RecyclerView.ViewHolder {
    private TextView displayHours;
    private TextView periodName;

    public VenueOperatingHourViewHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_venue_operating_hours, parent, false));
        this.periodName = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.period_name);
        this.displayHours = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.display_hour);
    }

    public void bind(List<VenueOperatingHours> venueOperatingHoursList) {
        String displayHours;
        String string;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        VenueOperatingHours venueOperatingHours = venueOperatingHoursList.get(0);
        if (venueOperatingHoursList.size() > 1) {
            displayHours = joinSchedulesList(venueOperatingHoursList);
        } else {
            displayHours = venueOperatingHours.getDisplayHours();
        }
        if (venueOperatingHours.isDiningVenue()) {
            string = venueOperatingHours.getMealPeriodName();
        } else if (venueOperatingHours.isTheatre()) {
            string = context.getString(R$string.finder_details_theater_showtimes);
        } else {
            string = context.getString(R$string.finder_details_no_dining_venue_period_name);
        }
        String strReplace = displayHours.replace(context.getString(R$string.finder_details_theater_showtimes_label), "");
        String strReplaceAll = (string + " " + strReplace).replaceAll("-", "to");
        this.periodName.setText(string);
        this.displayHours.setText(strReplace);
        ((RecyclerView.ViewHolder) this).itemView.setContentDescription(strReplaceAll);
    }

    private String joinSchedulesList(List<VenueOperatingHours> venueOperatingHoursList) {
        ArrayList arrayList = new ArrayList();
        Iterator<VenueOperatingHours> it = venueOperatingHoursList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDisplayHours());
        }
        return TextUtils.join("\n", arrayList);
    }
}
