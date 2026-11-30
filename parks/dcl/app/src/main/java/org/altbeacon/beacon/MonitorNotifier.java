package org.altbeacon.beacon;

/* JADX INFO: loaded from: classes7.dex */
public interface MonitorNotifier {
    void didDetermineStateForRegion(int i, Region region);

    void didEnterRegion(Region region);

    void didExitRegion(Region region);
}
