package org.altbeacon.beacon.service;

import android.os.Bundle;
import com.twilio.voice.EventKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: classes7.dex */
public class RangingData {
    private final Collection<Beacon> mBeacons;
    private final Region mRegion;

    public RangingData(Collection<Beacon> collection, Region region) {
        synchronized (collection) {
            this.mBeacons = collection;
        }
        this.mRegion = region;
    }

    public Collection<Beacon> getBeacons() {
        return this.mBeacons;
    }

    public Region getRegion() {
        return this.mRegion;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(EventKeys.REGION, this.mRegion);
        ArrayList arrayList = new ArrayList();
        Iterator<Beacon> it = this.mBeacons.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        bundle.putSerializable("beacons", arrayList);
        return bundle;
    }

    public static RangingData fromBundle(Bundle bundle) {
        bundle.setClassLoader(Region.class.getClassLoader());
        return new RangingData(bundle.get("beacons") != null ? (Collection) bundle.getSerializable("beacons") : null, bundle.get(EventKeys.REGION) != null ? (Region) bundle.getSerializable(EventKeys.REGION) : null);
    }
}
