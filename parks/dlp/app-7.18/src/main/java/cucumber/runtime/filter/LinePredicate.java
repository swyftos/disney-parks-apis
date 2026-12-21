package cucumber.runtime.filter;

import gherkin.events.PickleEvent;
import gherkin.pickles.PickleLocation;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class LinePredicate implements PicklePredicate {
    private Map lineFilters;

    LinePredicate(Map map) {
        this.lineFilters = map;
    }

    @Override // cucumber.runtime.filter.PicklePredicate
    public boolean apply(PickleEvent pickleEvent) {
        URI uriCreate = URI.create(pickleEvent.uri);
        if (!this.lineFilters.containsKey(uriCreate)) {
            return true;
        }
        for (Integer num : (Collection) this.lineFilters.get(uriCreate)) {
            Iterator<PickleLocation> it = pickleEvent.pickle.getLocations().iterator();
            while (it.hasNext()) {
                if (num.intValue() == it.next().getLine()) {
                    return true;
                }
            }
        }
        return false;
    }
}
