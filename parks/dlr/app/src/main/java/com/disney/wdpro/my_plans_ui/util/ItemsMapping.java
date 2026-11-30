package com.disney.wdpro.my_plans_ui.util;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.my_plans_ui.model.TimeTracker;
import com.disney.wdpro.my_plans_ui.model.UIItineraryResponse;
import com.disney.wdpro.service.model.commons.ItineraryResponse;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public interface ItemsMapping {

    public static class ItemsEvent extends t<UIItineraryResponse> {
        private TimeTracker timeTracker;

        public TimeTracker getTimeTracker() {
            return this.timeTracker;
        }

        public void setTimeTracker(TimeTracker timeTracker) {
            this.timeTracker = timeTracker;
        }
    }

    @UIEvent
    ItemsEvent createMapFromItems(ItineraryResponse itineraryResponse, TimeTracker timeTracker);
}
