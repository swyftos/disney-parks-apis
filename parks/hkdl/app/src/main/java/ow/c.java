package ow;

import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class c {
    private final DestinationCode destinationCode;
    private final ItineraryServiceCallSource itineraryServiceCallSource;
    private final ItineraryType itineraryType;
    private final boolean mockEnabled;
    private final int mockItemIndex;
    private final String planId;

    public static class a {
        private DestinationCode destinationCode;
        private ItineraryServiceCallSource itineraryServiceCallSource;
        private ItineraryType itineraryType;
        private boolean mockEnabled;
        private int mockItemIndex;
        private final String planId;

        public a(String str) {
            this.planId = str;
        }

        public c g() {
            i.c(this.itineraryServiceCallSource, "itineraryServiceCallSource id cannot be null. If your team's name is not present on ItineraryServiceCallSource please contact Itinerary Team to add it.");
            return new c(this);
        }

        public a h(DestinationCode destinationCode) {
            this.destinationCode = destinationCode;
            return this;
        }

        public a i(ItineraryServiceCallSource itineraryServiceCallSource) {
            this.itineraryServiceCallSource = itineraryServiceCallSource;
            return this;
        }
    }

    private c(a aVar) {
        this.planId = aVar.planId;
        this.itineraryType = aVar.itineraryType;
        this.itineraryServiceCallSource = aVar.itineraryServiceCallSource;
        this.destinationCode = aVar.destinationCode;
        this.mockEnabled = aVar.mockEnabled;
        this.mockItemIndex = aVar.mockItemIndex;
    }
}
