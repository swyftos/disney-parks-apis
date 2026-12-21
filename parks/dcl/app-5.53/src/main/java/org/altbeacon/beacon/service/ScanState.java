package org.altbeacon.beacon.service;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Instrumented
public class ScanState implements Serializable {
    public static int MIN_SCAN_JOB_INTERVAL_MILLIS = 300000;
    private static final String TAG = "ScanState";
    private long mBackgroundBetweenScanPeriod;
    private boolean mBackgroundMode;
    private long mBackgroundScanPeriod;
    private transient Context mContext;
    private long mForegroundBetweenScanPeriod;
    private long mForegroundScanPeriod;
    private transient MonitoringStatus mMonitoringStatus;
    private Map<Region, RangeState> mRangedRegionState = new HashMap();
    private Set<BeaconParser> mBeaconParsers = new HashSet();
    private ExtraDataBeaconTracker mExtraBeaconDataTracker = new ExtraDataBeaconTracker();
    private long mLastScanStartTimeMillis = 0;

    public Boolean getBackgroundMode() {
        return Boolean.valueOf(this.mBackgroundMode);
    }

    public Long getBackgroundBetweenScanPeriod() {
        return Long.valueOf(this.mBackgroundBetweenScanPeriod);
    }

    public Long getBackgroundScanPeriod() {
        return Long.valueOf(this.mBackgroundScanPeriod);
    }

    public Long getForegroundBetweenScanPeriod() {
        return Long.valueOf(this.mForegroundBetweenScanPeriod);
    }

    public Long getForegroundScanPeriod() {
        return Long.valueOf(this.mForegroundScanPeriod);
    }

    public ScanState(Context context) {
        this.mContext = context;
    }

    public MonitoringStatus getMonitoringStatus() {
        return this.mMonitoringStatus;
    }

    public Map<Region, RangeState> getRangedRegionState() {
        return this.mRangedRegionState;
    }

    public ExtraDataBeaconTracker getExtraBeaconDataTracker() {
        return this.mExtraBeaconDataTracker;
    }

    public Set<BeaconParser> getBeaconParsers() {
        return this.mBeaconParsers;
    }

    public void setLastScanStartTimeMillis(long j) {
        this.mLastScanStartTimeMillis = j;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0084 A[Catch: all -> 0x001e, TRY_ENTER, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[Catch: all -> 0x001e, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[Catch: all -> 0x001e, SYNTHETIC, TRY_ENTER, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    public static ScanState restore(Context context) {
        ObjectInputStream objectInputStream;
        ScanState scanState;
        Throwable e;
        FileInputStream fileInputStreamOpenFileInput;
        synchronized (ScanState.class) {
            FileInputStream fileInputStream = null;
            try {
                try {
                    try {
                        fileInputStreamOpenFileInput = context.openFileInput("android-beacon-library-scan-state");
                        try {
                            objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                            try {
                                scanState = (ScanState) objectInputStream.readObject();
                                try {
                                    scanState.mContext = context;
                                    if (fileInputStreamOpenFileInput != null) {
                                        try {
                                            fileInputStreamOpenFileInput.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (FileNotFoundException unused2) {
                                    fileInputStream = fileInputStreamOpenFileInput;
                                    try {
                                        LogManager.w(TAG, "Serialized ScanState does not exist.  This may be normal on first run.", new Object[0]);
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        if (objectInputStream != null) {
                                        }
                                        if (scanState == null) {
                                            scanState = new ScanState(context);
                                        }
                                        if (scanState.mExtraBeaconDataTracker == null) {
                                            scanState.mExtraBeaconDataTracker = new ExtraDataBeaconTracker();
                                        }
                                        scanState.mMonitoringStatus = MonitoringStatus.getInstanceForApplication(context);
                                        LogManager.d(TAG, "Scan state restore regions: monitored=" + scanState.getMonitoringStatus().regions().size() + " ranged=" + scanState.getRangedRegionState().keySet().size(), new Object[0]);
                                        return scanState;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        if (objectInputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            objectInputStream.close();
                                            throw th;
                                        } catch (IOException unused5) {
                                            throw th;
                                        }
                                    }
                                } catch (IOException | ClassCastException | ClassNotFoundException e2) {
                                    e = e2;
                                    if (e instanceof InvalidClassException) {
                                        LogManager.d(TAG, "Serialized ScanState has wrong class. Just ignoring saved state...", new Object[0]);
                                    } else {
                                        String str = TAG;
                                        LogManager.e(str, "Deserialization exception", new Object[0]);
                                        LogInstrumentation.e(str, "error: ", e);
                                    }
                                    if (fileInputStreamOpenFileInput != null) {
                                        try {
                                            fileInputStreamOpenFileInput.close();
                                        } catch (IOException unused6) {
                                        }
                                    }
                                    if (objectInputStream != null) {
                                    }
                                    if (scanState == null) {
                                        scanState = new ScanState(context);
                                    }
                                    if (scanState.mExtraBeaconDataTracker == null) {
                                        scanState.mExtraBeaconDataTracker = new ExtraDataBeaconTracker();
                                    }
                                    scanState.mMonitoringStatus = MonitoringStatus.getInstanceForApplication(context);
                                    LogManager.d(TAG, "Scan state restore regions: monitored=" + scanState.getMonitoringStatus().regions().size() + " ranged=" + scanState.getRangedRegionState().keySet().size(), new Object[0]);
                                    return scanState;
                                }
                            } catch (FileNotFoundException unused7) {
                                scanState = null;
                            } catch (IOException | ClassCastException | ClassNotFoundException e3) {
                                scanState = null;
                                e = e3;
                            }
                        } catch (FileNotFoundException unused8) {
                            objectInputStream = null;
                            scanState = null;
                        } catch (IOException | ClassCastException | ClassNotFoundException e4) {
                            scanState = null;
                            e = e4;
                            objectInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            objectInputStream = null;
                            fileInputStream = fileInputStreamOpenFileInput;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (objectInputStream == null) {
                                throw th;
                            }
                            objectInputStream.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (FileNotFoundException unused9) {
                    objectInputStream = null;
                    scanState = null;
                } catch (IOException | ClassCastException | ClassNotFoundException e5) {
                    objectInputStream = null;
                    scanState = null;
                    e = e5;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th4) {
                    th = th4;
                    objectInputStream = null;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (objectInputStream == null) {
                        throw th;
                    }
                    objectInputStream.close();
                    throw th;
                }
                try {
                    objectInputStream.close();
                } catch (IOException unused10) {
                }
                if (scanState == null) {
                    scanState = new ScanState(context);
                }
                if (scanState.mExtraBeaconDataTracker == null) {
                    scanState.mExtraBeaconDataTracker = new ExtraDataBeaconTracker();
                }
                scanState.mMonitoringStatus = MonitoringStatus.getInstanceForApplication(context);
                LogManager.d(TAG, "Scan state restore regions: monitored=" + scanState.getMonitoringStatus().regions().size() + " ranged=" + scanState.getRangedRegionState().keySet().size(), new Object[0]);
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return scanState;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[Catch: all -> 0x001b, SYNTHETIC, TRY_ENTER, TryCatch #8 {all -> 0x001b, blocks: (B:9:0x0017, B:13:0x001e, B:32:0x004f, B:34:0x00a5, B:35:0x00ac, B:37:0x00b2, B:38:0x00b9, B:39:0x00be, B:42:0x00c2, B:44:0x00c7, B:45:0x00ca, B:29:0x0049), top: B:64:0x0005 }] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        if (r4 != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void save() {
        ObjectOutputStream objectOutputStream;
        IOException e;
        FileOutputStream fileOutputStreamOpenFileOutput;
        synchronized (ScanState.class) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        fileOutputStreamOpenFileOutput = this.mContext.openFileOutput("android-beacon-library-scan-state-temp", 0);
                        try {
                            objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                            try {
                                objectOutputStream.writeObject(this);
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (IOException e2) {
                                e = e2;
                                LogManager.e(TAG, "Error while saving scan status to file: ", e.getMessage());
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                            }
                        } catch (IOException e3) {
                            objectOutputStream = null;
                            e = e3;
                        } catch (Throwable th) {
                            th = th;
                            objectOutputStream = null;
                            fileOutputStream = fileOutputStreamOpenFileOutput;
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
                    }
                } catch (IOException e4) {
                    objectOutputStream = null;
                    e = e4;
                    fileOutputStreamOpenFileOutput = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (objectOutputStream != null) {
                        objectOutputStream.close();
                        throw th;
                    }
                    throw th;
                }
                try {
                    objectOutputStream.close();
                } catch (IOException unused5) {
                }
                File file = new File(this.mContext.getFilesDir(), "android-beacon-library-scan-state");
                File file2 = new File(this.mContext.getFilesDir(), "android-beacon-library-scan-state-temp");
                String str = TAG;
                LogManager.d(str, "Temp file is " + file2.getAbsolutePath(), new Object[0]);
                LogManager.d(str, "Perm file is " + file.getAbsolutePath(), new Object[0]);
                if (!file.delete()) {
                    LogManager.e(str, "Error while saving scan status to file: Cannot delete existing file.", new Object[0]);
                }
                if (!file2.renameTo(file)) {
                    LogManager.e(str, "Error while saving scan status to file: Cannot rename temp file.", new Object[0]);
                }
                this.mMonitoringStatus.saveMonitoringStatusIfOn();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public int getScanJobIntervalMillis() {
        long jLongValue;
        long jLongValue2;
        if (getBackgroundMode().booleanValue()) {
            jLongValue = getBackgroundScanPeriod().longValue();
            jLongValue2 = getBackgroundBetweenScanPeriod().longValue();
        } else {
            jLongValue = getForegroundScanPeriod().longValue();
            jLongValue2 = getForegroundBetweenScanPeriod().longValue();
        }
        long j = jLongValue + jLongValue2;
        int i = MIN_SCAN_JOB_INTERVAL_MILLIS;
        return j > ((long) i) ? (int) j : i;
    }

    public int getScanJobRuntimeMillis() {
        long jLongValue;
        LogManager.d(TAG, "ScanState says background mode for ScanJob is " + getBackgroundMode(), new Object[0]);
        if (getBackgroundMode().booleanValue()) {
            jLongValue = getBackgroundScanPeriod().longValue();
        } else {
            jLongValue = getForegroundScanPeriod().longValue();
        }
        if (!getBackgroundMode().booleanValue()) {
            int i = MIN_SCAN_JOB_INTERVAL_MILLIS;
            if (jLongValue < i) {
                return i;
            }
        }
        return (int) jLongValue;
    }

    public void applyChanges(BeaconManager beaconManager) {
        this.mBeaconParsers = new HashSet(beaconManager.getBeaconParsers());
        this.mForegroundScanPeriod = beaconManager.getForegroundScanPeriod();
        this.mForegroundBetweenScanPeriod = beaconManager.getForegroundBetweenScanPeriod();
        this.mBackgroundScanPeriod = beaconManager.getBackgroundScanPeriod();
        this.mBackgroundBetweenScanPeriod = beaconManager.getBackgroundBetweenScanPeriod();
        this.mBackgroundMode = beaconManager.getBackgroundMode();
        ArrayList arrayList = new ArrayList(this.mMonitoringStatus.regions());
        ArrayList<Region> arrayList2 = new ArrayList(this.mRangedRegionState.keySet());
        ArrayList arrayList3 = new ArrayList(beaconManager.getMonitoredRegions());
        ArrayList<Region> arrayList4 = new ArrayList(beaconManager.getRangedRegions());
        String str = TAG;
        LogManager.d(str, "ranged regions: old=" + arrayList2.size() + " new=" + arrayList4.size(), new Object[0]);
        LogManager.d(str, "monitored regions: old=" + arrayList.size() + " new=" + arrayList3.size(), new Object[0]);
        for (Region region : arrayList4) {
            if (!arrayList2.contains(region)) {
                LogManager.d(TAG, "Starting ranging region: " + region, new Object[0]);
                this.mRangedRegionState.put(region, new RangeState(new Callback(this.mContext.getPackageName())));
            } else {
                Region region2 = (Region) arrayList2.get(arrayList2.indexOf(region));
                if (region.hasSameIdentifiers(region2)) {
                    this.mRangedRegionState.remove(region2);
                    this.mRangedRegionState.put(region, new RangeState(new Callback(this.mContext.getPackageName())));
                }
            }
        }
        for (Region region3 : arrayList2) {
            if (!arrayList4.contains(region3)) {
                LogManager.d(TAG, "Stopping ranging region: " + region3, new Object[0]);
                this.mRangedRegionState.remove(region3);
            }
        }
        LogManager.d(TAG, "Updated state with " + arrayList4.size() + " ranging regions and " + arrayList3.size() + " monitoring regions.", new Object[0]);
        save();
    }
}
