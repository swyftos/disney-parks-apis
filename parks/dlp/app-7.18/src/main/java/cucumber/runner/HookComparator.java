package cucumber.runner;

import cucumber.runtime.HookDefinition;
import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class HookComparator implements Comparator {
    private final boolean ascending;

    HookComparator(boolean z) {
        this.ascending = z;
    }

    @Override // java.util.Comparator
    public int compare(HookDefinition hookDefinition, HookDefinition hookDefinition2) {
        int order = hookDefinition.getOrder();
        int order2 = hookDefinition2.getOrder();
        return this.ascending ? Integer.compare(order, order2) : Integer.compare(order2, order);
    }
}
