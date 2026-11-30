package org.altbeacon.beacon;

import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public interface RangeNotifier {
    void didRangeBeaconsInRegion(Collection<Beacon> collection, Region region);
}
