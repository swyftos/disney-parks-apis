package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import com.disney.cruise.disneycruise.adapters.delegates.viewholder.VenueOperatingHourViewHolder;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VenueOperatingHoursDelegate implements Delegate<VenueOperatingHourViewHolder, List<VenueOperatingHours>> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public VenueOperatingHourViewHolder onCreateViewHolder(ViewGroup parent) {
        return new VenueOperatingHourViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(VenueOperatingHourViewHolder holder, List<VenueOperatingHours> venueOperatingHoursList) {
        holder.bind(venueOperatingHoursList);
    }
}
