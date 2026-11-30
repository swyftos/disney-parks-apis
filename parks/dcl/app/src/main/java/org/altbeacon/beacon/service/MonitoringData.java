package org.altbeacon.beacon.service;

import android.os.Bundle;
import com.twilio.voice.EventKeys;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: classes7.dex */
public class MonitoringData {
    private final boolean mInside;
    private final Region mRegion;

    public MonitoringData(boolean z, Region region) {
        this.mInside = z;
        this.mRegion = region;
    }

    public boolean isInside() {
        return this.mInside;
    }

    public Region getRegion() {
        return this.mRegion;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(EventKeys.REGION, this.mRegion);
        bundle.putBoolean("inside", this.mInside);
        return bundle;
    }

    public static MonitoringData fromBundle(Bundle bundle) {
        bundle.setClassLoader(Region.class.getClassLoader());
        return new MonitoringData(bundle.getBoolean("inside"), bundle.get(EventKeys.REGION) != null ? (Region) bundle.getSerializable(EventKeys.REGION) : null);
    }
}
