package org.altbeacon.beacon.service;

import java.io.Serializable;
import java.util.HashMap;
import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ExtraDataBeaconTracker implements Serializable {
    private final HashMap<String, HashMap<Integer, Beacon>> mBeaconsByKey;
    private final boolean matchBeaconsByServiceUUID;

    public ExtraDataBeaconTracker() {
        this(true);
    }

    public ExtraDataBeaconTracker(boolean z) {
        this.mBeaconsByKey = new HashMap<>();
        this.matchBeaconsByServiceUUID = z;
    }

    public synchronized Beacon track(Beacon beacon) {
        try {
            if (beacon.isMultiFrameBeacon() || beacon.getServiceUuid() != -1) {
                beacon = trackGattBeacon(beacon);
            }
        } catch (Throwable th) {
            throw th;
        }
        return beacon;
    }

    private Beacon trackGattBeacon(Beacon beacon) {
        if (beacon.isExtraBeaconData()) {
            updateTrackedBeacons(beacon);
            return null;
        }
        String beaconKey = getBeaconKey(beacon);
        HashMap<Integer, Beacon> map = this.mBeaconsByKey.get(beaconKey);
        if (map == null) {
            map = new HashMap<>();
        } else {
            beacon.setExtraDataFields(map.values().iterator().next().getExtraDataFields());
        }
        map.put(Integer.valueOf(beacon.hashCode()), beacon);
        this.mBeaconsByKey.put(beaconKey, map);
        return beacon;
    }

    private void updateTrackedBeacons(Beacon beacon) {
        HashMap<Integer, Beacon> map = this.mBeaconsByKey.get(getBeaconKey(beacon));
        if (map != null) {
            for (Beacon beacon2 : map.values()) {
                beacon2.setRssi(beacon.getRssi());
                beacon2.setExtraDataFields(beacon.getDataFields());
            }
        }
    }

    private String getBeaconKey(Beacon beacon) {
        if (this.matchBeaconsByServiceUUID) {
            return beacon.getBluetoothAddress() + beacon.getServiceUuid();
        }
        return beacon.getBluetoothAddress();
    }
}
