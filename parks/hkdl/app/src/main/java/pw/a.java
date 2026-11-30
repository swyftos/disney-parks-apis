package pw;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class a {
    private List<ItineraryItem> itineraryItems;

    /* JADX INFO: renamed from: pw.a$a, reason: collision with other inner class name */
    public static class C0152a {
        private List<ItineraryItem> itineraryItems;

        public C0152a(List<ItineraryItem> list) {
            this.itineraryItems = list;
        }

        public a b() {
            return new a(this);
        }
    }

    public a(C0152a c0152a) {
        this.itineraryItems = c0152a.itineraryItems;
    }

    public List<ItineraryItem> a() {
        return this.itineraryItems;
    }
}
