package cucumber.runtime.filter;

import gherkin.events.PickleEvent;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class NamePredicate implements PicklePredicate {
    private List patterns;

    NamePredicate(List list) {
        this.patterns = list;
    }

    @Override // cucumber.runtime.filter.PicklePredicate
    public boolean apply(PickleEvent pickleEvent) {
        String name = pickleEvent.pickle.getName();
        Iterator it = this.patterns.iterator();
        while (it.hasNext()) {
            if (((Pattern) it.next()).matcher(name).find()) {
                return true;
            }
        }
        return false;
    }
}
