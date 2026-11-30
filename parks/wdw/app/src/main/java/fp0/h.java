package fp0;

import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: classes7.dex */
public interface h {
    void didDetermineStateForRegion(int i, Region region);

    void didEnterRegion(Region region);

    void didExitRegion(Region region);
}
