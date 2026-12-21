package org.altbeacon.beacon.service;

import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SettingsData implements Serializable {
    private static final String TAG = "SettingsData";
    Boolean mAndroidLScanningDisabled;
    ArrayList<BeaconParser> mBeaconParsers;
    Boolean mHardwareEqualityEnforced;
    Long mRegionExitPeriod;
    Boolean mRegionStatePersistenceEnabled;
    Boolean mUseTrackingCache;

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("SettingsData", this);
        return bundle;
    }

    public static SettingsData fromBundle(Bundle bundle) {
        bundle.setClassLoader(Region.class.getClassLoader());
        if (bundle.get("SettingsData") != null) {
            return (SettingsData) bundle.getSerializable("SettingsData");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bb  */
    public void apply(BeaconService beaconService) {
        MonitoringStatus instanceForApplication;
        BeaconManager instanceForApplication2 = BeaconManager.getInstanceForApplication(beaconService);
        if (instanceForApplication2.isMainProcess()) {
            LogManager.d(TAG, "API Applying settings changes to scanner service", new Object[0]);
            beaconService.reloadParsers();
            return;
        }
        String str = TAG;
        LogManager.d(str, "API Applying settings changes to scanner in other process", new Object[0]);
        List<BeaconParser> beaconParsers = instanceForApplication2.getBeaconParsers();
        if (beaconParsers.size() != this.mBeaconParsers.size()) {
            LogManager.d(str, "Beacon parsers have been added or removed.", new Object[0]);
        } else {
            int i = 0;
            while (true) {
                if (i < beaconParsers.size()) {
                    if (beaconParsers.get(i).equals(this.mBeaconParsers.get(i))) {
                        i++;
                    } else {
                        LogManager.d(TAG, "Beacon parsers have changed to: " + this.mBeaconParsers.get(i).getLayout(), new Object[0]);
                    }
                } else {
                    LogManager.d(TAG, "Beacon parsers unchanged.", new Object[0]);
                    break;
                }
            }
            instanceForApplication = MonitoringStatus.getInstanceForApplication(beaconService);
            if (!instanceForApplication.isStatePreservationOn() && !this.mRegionStatePersistenceEnabled.booleanValue()) {
                instanceForApplication.stopStatusPreservation();
            } else if (!instanceForApplication.isStatePreservationOn() && this.mRegionStatePersistenceEnabled.booleanValue()) {
                instanceForApplication.startStatusPreservation();
            }
            BeaconManager.setAndroidLScanningDisabled(this.mAndroidLScanningDisabled.booleanValue());
            BeaconManager.setRegionExitPeriod(this.mRegionExitPeriod.longValue());
            RangeState.setUseTrackingCache(this.mUseTrackingCache.booleanValue());
            Beacon.setHardwareEqualityEnforced(this.mHardwareEqualityEnforced.booleanValue());
        }
        LogManager.d(TAG, "Updating beacon parsers", new Object[0]);
        instanceForApplication2.getBeaconParsers().clear();
        instanceForApplication2.getBeaconParsers().addAll(this.mBeaconParsers);
        beaconService.reloadParsers();
        instanceForApplication = MonitoringStatus.getInstanceForApplication(beaconService);
        if (!instanceForApplication.isStatePreservationOn()) {
            if (!instanceForApplication.isStatePreservationOn()) {
                instanceForApplication.startStatusPreservation();
            }
        } else if (!instanceForApplication.isStatePreservationOn()) {
            instanceForApplication.startStatusPreservation();
        }
        BeaconManager.setAndroidLScanningDisabled(this.mAndroidLScanningDisabled.booleanValue());
        BeaconManager.setRegionExitPeriod(this.mRegionExitPeriod.longValue());
        RangeState.setUseTrackingCache(this.mUseTrackingCache.booleanValue());
        Beacon.setHardwareEqualityEnforced(this.mHardwareEqualityEnforced.booleanValue());
    }

    public SettingsData collect(Context context) {
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(context);
        this.mBeaconParsers = new ArrayList<>(instanceForApplication.getBeaconParsers());
        this.mRegionStatePersistenceEnabled = Boolean.valueOf(instanceForApplication.isRegionStatePersistenceEnabled());
        this.mAndroidLScanningDisabled = Boolean.valueOf(BeaconManager.isAndroidLScanningDisabled());
        this.mRegionExitPeriod = Long.valueOf(BeaconManager.getRegionExitPeriod());
        this.mUseTrackingCache = Boolean.valueOf(RangeState.getUseTrackingCache());
        this.mHardwareEqualityEnforced = Boolean.valueOf(Beacon.getHardwareEqualityEnforced());
        return this;
    }
}
