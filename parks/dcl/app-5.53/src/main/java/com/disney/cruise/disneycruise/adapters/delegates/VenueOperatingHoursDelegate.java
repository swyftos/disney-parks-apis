package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import com.disney.cruise.disneycruise.adapters.delegates.viewholder.VenueOperatingHourViewHolder;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VenueOperatingHoursDelegate implements Delegate<VenueOperatingHourViewHolder, List<VenueOperatingHours>> {
    public VenueOperatingHourViewHolder onCreateViewHolder(ViewGroup parent) {
        return new VenueOperatingHourViewHolder(parent);
    }

    public void onBindViewHolder(VenueOperatingHourViewHolder holder, List<VenueOperatingHours> venueOperatingHoursList) {
        holder.bind(venueOperatingHoursList);
    }
}
