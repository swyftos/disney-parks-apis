package cucumber.api.event;

import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface Event {
    public static final Comparator<Event> CANONICAL_ORDER = new CanonicalEventOrder();

    @Deprecated
    Long getTimeStamp();
}
