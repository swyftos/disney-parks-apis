package org.altbeacon.beacon.service;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MonitoringStatus {
    private static final Object SINGLETON_LOCK = new Object();
    private static final String TAG = "MonitoringStatus";
    private static volatile MonitoringStatus sInstance;
    private Context mContext;
    private Map<Region, RegionMonitoringState> mRegionsStatesMap;
    private boolean inactiveRegionsExist = false;
    private boolean mStatePreservationIsOn = true;

    public static MonitoringStatus getInstanceForApplication(Context context) {
        MonitoringStatus monitoringStatus;
        MonitoringStatus monitoringStatus2 = sInstance;
        if (monitoringStatus2 != null) {
            return monitoringStatus2;
        }
        synchronized (SINGLETON_LOCK) {
            try {
                monitoringStatus = sInstance;
                if (monitoringStatus == null) {
                    monitoringStatus = new MonitoringStatus(context.getApplicationContext());
                    sInstance = monitoringStatus;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return monitoringStatus;
    }

    public MonitoringStatus(Context context) {
        this.mContext = context;
    }

    public synchronized void addRegion(Region region, Callback callback) {
        addLocalRegion(region, callback);
        saveMonitoringStatusIfOn();
    }

    public synchronized void removeRegion(Region region) {
        removeLocalRegion(region);
        saveMonitoringStatusIfOn();
    }

    public synchronized Set<Region> regions() {
        return getRegionsStateMap().keySet();
    }

    public synchronized Set<Region> getActiveRegions() {
        HashSet hashSet;
        hashSet = new HashSet();
        for (Region region : getRegionsStateMap().keySet()) {
            if (getRegionsStateMap().get(region).getActiveSinceAppLaunch()) {
                hashSet.add(region);
            }
        }
        return hashSet;
    }

    public synchronized void purgeInactiveRegions() {
        try {
            if (this.inactiveRegionsExist) {
                LogManager.d(TAG, "Time to purge inactive regions.", new Object[0]);
                HashMap map = new HashMap();
                boolean z = false;
                for (Region region : getRegionsStateMap().keySet()) {
                    RegionMonitoringState regionMonitoringState = getRegionsStateMap().get(region);
                    if (regionMonitoringState.getActiveSinceAppLaunch()) {
                        map.put(region, regionMonitoringState);
                    } else {
                        LogManager.d(TAG, "We will purge this inactive region: " + region, new Object[0]);
                        z = true;
                    }
                }
                if (z) {
                    this.mRegionsStatesMap = map;
                    saveMonitoringStatusIfOn();
                }
                this.inactiveRegionsExist = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int regionsCount() {
        return regions().size();
    }

    public synchronized RegionMonitoringState stateOf(Region region) {
        return getRegionsStateMap().get(region);
    }

    public synchronized void updateNewlyOutside() {
        try {
            if (this.inactiveRegionsExist) {
                purgeInactiveRegions();
            }
            boolean z = false;
            for (Region region : regions()) {
                RegionMonitoringState regionMonitoringStateStateOf = stateOf(region);
                if (regionMonitoringStateStateOf.markOutsideIfExpired()) {
                    LogManager.d(TAG, "found a monitor that expired: %s", region);
                    regionMonitoringStateStateOf.getCallback().call(this.mContext, "monitoringData", new MonitoringData(regionMonitoringStateStateOf.getInside(), region).toBundle());
                    z = true;
                }
            }
            if (z) {
                saveMonitoringStatusIfOn();
            } else {
                updateMonitoringStatusTime(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean insideAnyRegion() {
        Iterator<Region> it = regions().iterator();
        while (it.hasNext()) {
            RegionMonitoringState regionMonitoringStateStateOf = stateOf(it.next());
            if (regionMonitoringStateStateOf != null && regionMonitoringStateStateOf.getInside()) {
                return true;
            }
        }
        return false;
    }

    public synchronized void updateNewlyInsideInRegionsContaining(Beacon beacon) {
        try {
            boolean z = false;
            for (Region region : regionsMatchingTo(beacon)) {
                RegionMonitoringState regionMonitoringState = getRegionsStateMap().get(region);
                if (regionMonitoringState != null && regionMonitoringState.markInside()) {
                    if (regionMonitoringState.getActiveSinceAppLaunch()) {
                        regionMonitoringState.getCallback().call(this.mContext, "monitoringData", new MonitoringData(regionMonitoringState.getInside(), region).toBundle());
                    } else {
                        LogManager.d(TAG, "Not sending region update for region not active since last launch.", new Object[0]);
                    }
                    z = true;
                }
            }
            if (z) {
                saveMonitoringStatusIfOn();
            } else {
                updateMonitoringStatusTime(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Map<Region, RegionMonitoringState> getRegionsStateMap() throws Throwable {
        if (this.mRegionsStatesMap == null) {
            restoreOrInitializeMonitoringStatus();
        }
        return this.mRegionsStatesMap;
    }

    private void restoreOrInitializeMonitoringStatus() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis() - getLastMonitoringStatusUpdateTime();
        this.mRegionsStatesMap = new ConcurrentHashMap();
        if (!this.mStatePreservationIsOn) {
            LogManager.d(TAG, "Not restoring monitoring state because persistence is disabled", new Object[0]);
            return;
        }
        if (jCurrentTimeMillis > 900000) {
            LogManager.d(TAG, "Not restoring monitoring state because it was recorded too many milliseconds ago: " + jCurrentTimeMillis, new Object[0]);
            return;
        }
        restoreMonitoringStatus();
        LogManager.d(TAG, "Done restoring monitoring status", new Object[0]);
    }

    private List<Region> regionsMatchingTo(Beacon beacon) {
        ArrayList arrayList = new ArrayList();
        for (Region region : regions()) {
            if (region.matchesBeacon(beacon)) {
                arrayList.add(region);
            } else {
                LogManager.d(TAG, "This region (%s) does not match beacon: %s", region, beacon);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    protected void saveMonitoringStatusIfOn() throws Throwable {
        ObjectOutputStream objectOutputStream;
        if (this.mStatePreservationIsOn) {
            String str = TAG;
            LogManager.d(str, "saveMonitoringStatusIfOn()", new Object[0]);
            if (getRegionsStateMap().size() > 50) {
                LogManager.w(str, "Too many regions being monitored.  Will not persist region state", new Object[0]);
                this.mContext.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = this.mContext.openFileOutput("org.altbeacon.beacon.service.monitoring_status_state", 0);
                try {
                    objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                    try {
                        Map<Region, RegionMonitoringState> regionsStateMap = getRegionsStateMap();
                        HashMap map = new HashMap();
                        for (Region region : regionsStateMap.keySet()) {
                            map.put(region, regionsStateMap.get(region));
                        }
                        objectOutputStream.writeObject(map);
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStreamOpenFileOutput;
                        try {
                            LogManager.e(TAG, "Error while saving monitored region states to file ", e);
                            e.printStackTrace(System.err);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (objectOutputStream == null) {
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                    throw th;
                                } catch (IOException unused4) {
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStreamOpenFileOutput;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                            throw th;
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    objectOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                }
            } catch (IOException e3) {
                e = e3;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                objectOutputStream = null;
            }
            try {
                objectOutputStream.close();
            } catch (IOException unused5) {
            }
        }
    }

    protected void updateMonitoringStatusTime(long j) {
        this.mContext.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").setLastModified(j);
    }

    protected long getLastMonitoringStatusUpdateTime() {
        return this.mContext.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").lastModified();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[SYNTHETIC] */
    protected void restoreMonitoringStatus() throws Throwable {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = this.mContext.openFileInput("org.altbeacon.beacon.service.monitoring_status_state");
            try {
                objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                try {
                    Map<? extends Region, ? extends RegionMonitoringState> map = (Map) objectInputStream.readObject();
                    LogManager.d(TAG, "Restored region monitoring state for " + map.size() + " regions.", new Object[0]);
                    for (Region region : map.keySet()) {
                        LogManager.d(TAG, "Region  " + region + " uniqueId: " + region.getUniqueId() + " state: " + map.get(region), new Object[0]);
                    }
                    for (RegionMonitoringState regionMonitoringState : map.values()) {
                        this.inactiveRegionsExist = true;
                        if (regionMonitoringState.getInside()) {
                            regionMonitoringState.markInside();
                        }
                    }
                    this.mRegionsStatesMap.putAll(map);
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException | ClassCastException | ClassNotFoundException e) {
                    e = e;
                    fileInputStream = fileInputStreamOpenFileInput;
                    try {
                        if (e instanceof InvalidClassException) {
                            LogManager.d(TAG, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                        } else {
                            LogManager.e(TAG, "Deserialization exception, message: %s", e.getMessage());
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (objectInputStream == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                                throw th;
                            } catch (IOException unused4) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStreamOpenFileInput;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (objectInputStream != null) {
                        objectInputStream.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (IOException | ClassCastException | ClassNotFoundException e2) {
                e = e2;
                objectInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (IOException | ClassCastException | ClassNotFoundException e3) {
            e = e3;
            objectInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
        }
        try {
            objectInputStream.close();
        } catch (IOException unused5) {
        }
    }

    public synchronized void stopStatusPreservation() {
        this.mContext.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
        this.mStatePreservationIsOn = false;
    }

    public synchronized void startStatusPreservation() {
        if (!this.mStatePreservationIsOn) {
            this.mStatePreservationIsOn = true;
            saveMonitoringStatusIfOn();
        }
    }

    public boolean isStatePreservationOn() {
        return this.mStatePreservationIsOn;
    }

    public void updateLocalState(Region region, Integer num) {
        RegionMonitoringState regionMonitoringStateAddLocalRegion = getRegionsStateMap().get(region);
        if (regionMonitoringStateAddLocalRegion == null) {
            regionMonitoringStateAddLocalRegion = addLocalRegion(region);
        }
        if (num != null) {
            if (num.intValue() == 0) {
                regionMonitoringStateAddLocalRegion.markOutside();
            }
            if (num.intValue() == 1) {
                regionMonitoringStateAddLocalRegion.markInside();
            }
        }
    }

    public void removeLocalRegion(Region region) {
        getRegionsStateMap().remove(region);
    }

    public RegionMonitoringState addLocalRegion(Region region) {
        return addLocalRegion(region, new Callback(null));
    }

    private RegionMonitoringState addLocalRegion(Region region, Callback callback) {
        if (getRegionsStateMap().containsKey(region)) {
            for (Region region2 : getRegionsStateMap().keySet()) {
                if (region2.equals(region)) {
                    if (region2.hasSameIdentifiers(region)) {
                        if (this.inactiveRegionsExist) {
                            break;
                        }
                        return getRegionsStateMap().get(region2);
                    }
                    String str = TAG;
                    LogManager.d(str, "Replacing region with unique identifier " + region.getUniqueId(), new Object[0]);
                    LogManager.d(str, "Old definition: " + region2, new Object[0]);
                    LogManager.d(str, "New definition: " + region, new Object[0]);
                    LogManager.d(str, "clearing state", new Object[0]);
                    getRegionsStateMap().remove(region);
                    break;
                }
            }
        }
        RegionMonitoringState regionMonitoringState = new RegionMonitoringState(callback);
        LogManager.d(TAG, "Region marked as active: " + region, new Object[0]);
        regionMonitoringState.setActiveSinceAppLaunch(true);
        getRegionsStateMap().put(region, regionMonitoringState);
        return regionMonitoringState;
    }
}
