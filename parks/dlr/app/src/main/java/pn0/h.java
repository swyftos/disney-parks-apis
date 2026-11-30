package pn0;

import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public interface h {
    void didDetermineStateForRegion(int i, Region region);

    void didEnterRegion(Region region);

    void didExitRegion(Region region);
}
