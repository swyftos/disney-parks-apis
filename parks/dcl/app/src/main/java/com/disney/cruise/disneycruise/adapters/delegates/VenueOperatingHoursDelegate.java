package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import com.disney.cruise.disneycruise.adapters.delegates.viewholder.VenueOperatingHourViewHolder;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class VenueOperatingHoursDelegate implements Delegate<VenueOperatingHourViewHolder, List<VenueOperatingHours>> {
    public VenueOperatingHourViewHolder onCreateViewHolder(ViewGroup parent) {
        return new VenueOperatingHourViewHolder(parent);
    }

    public void onBindViewHolder(VenueOperatingHourViewHolder holder, List<VenueOperatingHours> venueOperatingHoursList) {
        holder.bind(venueOperatingHoursList);
    }
}
