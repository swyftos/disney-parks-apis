package com.disney.wdpro.beaconservices.manager;

import java.util.Collection;
import java.util.List;
import org.altbeacon.beacon.Region;
import pn0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface BeaconMonitor {

    public interface Notifier extends i {
        void didEnterRegion(Region region);

        void didExitRegion(Region region);

        /* synthetic */ void didRangeBeaconsInRegion(Collection collection, Region region);

        long getRangingDuration(Region region);

        List<Region> getRegions();
    }

    Notifier registerNotifier(String str, Notifier notifier);

    Notifier unregisterNotifier(String str);
}
