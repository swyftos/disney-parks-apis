package com.cyberfend.cyfsecurity;

import Onw.Kxg;
import YU.AX;
import YU.Ah;
import YU.B;
import YU.FT;
import YU.FU;
import YU.FX;
import YU.Fl;
import YU.Fq;
import YU.K;
import YU.M;
import YU.O;
import YU.Q;
import YU.R;
import YU.S;
import YU.U;
import YU.UA;
import YU.UB;
import YU.UK;
import YU.UR;
import YU.UY;
import YU.Ue;
import YU.Ui;
import YU.Um;
import YU.Us;
import YU.Z;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class CYFManager implements AX {
    public static int Ixx = 7263;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private int XteGlN;
    private static final ArrayList AadVzY = new ArrayList();
    private static boolean xDNeCV = false;
    private static boolean eTNlSN = false;
    private static boolean XDKspl = false;

    /* JADX INFO: Incorrect field signature: Llong; */
    private static boolean FBwxaH = false;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private UY eYHHPF = null;
    private FU efmKdF = null;
    private FX nDkLMH = null;
    private K vzCwMk = null;
    private Ui ACrvvJ = null;
    private B ibLwJT = null;
    private Fl nAGRJK = null;
    private Us AApmHd = null;
    private Fq qGdIlv = null;
    private Kxg qWrjGA = new AtomicBoolean(false);
    private Handler lflqZ = null;
    private String xuHLdS = null;
    private int wLhcdh = -1;
    private Date haIWuw = null;
    private boolean eZZgcb = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void AHvCDt() {
        int i = this.wLhcdh + 1;
        this.wLhcdh = i;
        if (i % 5 != 0) {
            return;
        }
        encryptString();
    }

    private static long UJCltw(int i, int i2, int i3) {
        return UR.encode((((long) i2) & 4294967295L) | (((long) i) << 32), i3);
    }

    private void UntmEd() {
        this.lflqZ.post(new Runnable() { // from class: com.cyberfend.cyfsecurity.CYFManager.4
            @Override // java.lang.Runnable
            public void run() {
                if (CYFMonitor.isActivityVisible()) {
                    CYFManager.this.stopMotionListener();
                    CYFManager.this.stopOrientationListener();
                    CYFManager.this.AHvCDt();
                    CYFManager.this.startMotionListener();
                    CYFManager.this.startOrientationListener();
                }
            }
        });
    }

    private synchronized void XDvnIY(Application application, String str, String str2) {
        if (application != null) {
            try {
                if (this.AApmHd != null) {
                    this.haIWuw = new Date();
                    this.AApmHd.configure(application, str, str2);
                }
            } catch (Exception e) {
                UB.logException(e);
            }
        }
    }

    static synchronized boolean checkRep(Window window) {
        int iHashCode = window.hashCode();
        int i = 0;
        while (true) {
            ArrayList arrayList = AadVzY;
            if (i >= arrayList.size()) {
                arrayList.add(Integer.valueOf(iHashCode));
                return false;
            }
            if (iHashCode == ((Integer) arrayList.get(i)).intValue()) {
                return true;
            }
            i++;
        }
    }

    private void eiFsPM() {
        try {
            this.vzCwMk.reset();
            this.nDkLMH.reset();
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    private void qRcvVX() {
        try {
            Ui ui = this.ACrvvJ;
            if (ui != null) {
                ui.reset();
            }
            UY uy = this.eYHHPF;
            if (uy != null) {
                uy.reset();
            }
            FU fu = this.efmKdF;
            if (fu != null) {
                fu.reset();
            }
            UK.reset();
            Q.reset();
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    String buildSensorData() {
        String newDeviceInfo;
        String str;
        boolean zIsFingerprintAvailableAndEnrolled;
        boolean zIsBiometricEnabled;
        String serverSideSignal;
        int i;
        String str2;
        O.i(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("[pvcI@BL\u0002REquKP\u0003NXLV\u0014\u001d") + Thread.currentThread(), new Throwable[0]);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (UK.eUBbOT.equals(CircleProgressBar.zw("}`ynXEXtRDRyiVOBDZ]"))) {
            UK.eUBbOT = FT.measurePerformance();
        }
        if (this.lflqZ == null) {
            this.lflqZ = new Handler(Looper.getMainLooper());
        }
        String strZw = CircleProgressBar.zw("44");
        String strZw2 = CircleProgressBar.zw("44");
        String strZw3 = CircleProgressBar.zw("44");
        String strZw4 = CircleProgressBar.zw("44");
        int i2 = CYFMonitor.$r8$clinit;
        if (this.nDkLMH.getTotalEventsCount() < 16 && this.vzCwMk.getTotalEventsCount() < 16 && UA.getInstance().isValid()) {
            String str3 = UA.getInstance().get();
            if (this.qWrjGA.compareAndSet(false, true)) {
                new Timer().schedule(new TimerTask() { // from class: com.cyberfend.cyfsecurity.CYFManager.3
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        CYFManager.this.getSensorData();
                        CYFManager.this.qWrjGA.compareAndSet(true, false);
                    }
                }, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS);
            }
            String str4 = str3 + "$" + U.getInstance().getSensorData() + "$" + Um.getInstance().getToken() + "$" + UA.getInstance().getServerSignal();
            UntmEd();
            return str4;
        }
        Fq fq = this.qGdIlv;
        if (fq != null) {
            strZw = fq.getSensorData();
            strZw2 = this.qGdIlv.getDeviceInfo();
            newDeviceInfo = this.qGdIlv.getNewDeviceInfo();
        } else {
            newDeviceInfo = "";
        }
        Fl fl = this.nAGRJK;
        if (fl != null) {
            try {
                strZw3 = fl.getCommonDeviceInfo() != null ? this.nAGRJK.getCommonDeviceInfo() : "";
            } catch (Exception unused) {
            }
            try {
                Fl fl2 = this.nAGRJK;
                str = "}h@zC[";
                try {
                    Boolean bool = Boolean.TRUE;
                    strZw4 = fl2.getAndroidSpecificDeviceInfo(bool) != null ? this.nAGRJK.getAndroidSpecificDeviceInfo(bool) : "";
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                str = "}h@zC[";
            }
        } else {
            str = "}h@zC[";
        }
        String str5 = strZw + AnalyticsConstants.ANALYTICS_DELIMITER + M.stringToInt(strZw) + AnalyticsConstants.ANALYTICS_DELIMITER + String.valueOf(new Random().nextInt()) + AnalyticsConstants.ANALYTICS_DELIMITER + String.valueOf(Q.ndjFZg / 2);
        Z<Pair<String, String>, Long, Long> sensorData = this.vzCwMk.getSensorData();
        Z<Pair<String, String>, Long, Long> sensorData2 = this.nDkLMH.getSensorData();
        String backgroundEvent = this.vzCwMk.getBackgroundEvent();
        String backgroundEvent2 = this.nDkLMH.getBackgroundEvent();
        Pair<String, Long> pair = new Pair<>("", 0L);
        Ui ui = this.ACrvvJ;
        Pair<String, Long> sensorData3 = ui != null ? ui.getSensorData() : pair;
        Pair<String, Long> pair2 = new Pair<>("", 0L);
        UY uy = this.eYHHPF;
        if (uy != null) {
            pair2 = uy.getSensorData();
        }
        String str6 = (String) pair2.first;
        String str7 = (String) sensorData3.first;
        String strZw5 = CircleProgressBar.zw("44");
        String str8 = strZw4;
        FU fu = this.efmKdF;
        if (fu != null) {
            strZw5 = fu.getEditFieldMetaData();
        }
        String str9 = strZw5;
        String str10 = strZw3;
        B b = this.ibLwJT;
        String eventString = b != null ? b.getEventString() : "";
        String strZw6 = CircleProgressBar.zw("}j@jC");
        String str11 = strZw2;
        try {
            if (this.vzCwMk.isDataUnreliable()) {
                strZw6 = CircleProgressBar.zw("}j@zC[");
            } else if (!this.vzCwMk.isDataAvailable()) {
                strZw6 = CircleProgressBar.zw("}j@kDZ");
            }
        } catch (Exception unused4) {
            strZw6 = CircleProgressBar.zw("}j@zC[");
        }
        String str12 = strZw6;
        String strZw7 = CircleProgressBar.zw("}h@jC");
        try {
            if (this.nDkLMH.isDataUnreliable()) {
                strZw7 = CircleProgressBar.zw(str);
            } else if (!this.nDkLMH.isDataAvailable()) {
                strZw7 = CircleProgressBar.zw("}h@kDZ");
            }
        } catch (Exception unused5) {
            strZw7 = CircleProgressBar.zw(str);
        }
        String str13 = strZw7;
        String strZw8 = CircleProgressBar.zw("mZza");
        String strZw9 = CircleProgressBar.zw("\u007fZza");
        String strZw10 = CircleProgressBar.zw("iZza");
        String str14 = newDeviceInfo;
        Fq fq2 = this.qGdIlv;
        if (fq2 != null) {
            zIsBiometricEnabled = fq2.isBiometricEnabled();
            zIsFingerprintAvailableAndEnrolled = this.qGdIlv.isFingerprintAvailableAndEnrolled();
        } else {
            zIsFingerprintAvailableAndEnrolled = false;
            zIsBiometricEnabled = false;
        }
        String str15 = str12 + AnalyticsConstants.ANALYTICS_DELIMITER + str13 + AnalyticsConstants.ANALYTICS_DELIMITER + strZw8;
        if (zIsBiometricEnabled) {
            str15 = str15 + AnalyticsConstants.ANALYTICS_DELIMITER + strZw9;
        }
        if (zIsFingerprintAvailableAndEnrolled) {
            str15 = str15 + AnalyticsConstants.ANALYTICS_DELIMITER + strZw10;
        }
        long jUptimeMillis2 = (SystemClock.uptimeMillis() - jUptimeMillis) * 1000;
        int i3 = Looper.myLooper() != Looper.getMainLooper() ? 1 : 0;
        boolean zIsBackgroundProcess = R.isBackgroundProcess();
        String str16 = eventString;
        long jLongValue = ((Long) pair2.second).longValue() + ((Long) sensorData3.second).longValue() + sensorData.second.longValue() + sensorData2.second.longValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - Q.ndjFZg;
        UY uy2 = this.eYHHPF;
        long totalEventsCount = uy2 != null ? uy2.getTotalEventsCount() : 0L;
        Ui ui2 = this.ACrvvJ;
        long totalTouchEventsCount = ui2 != null ? ui2.getTotalTouchEventsCount() : 0L;
        String str17 = str15;
        String str18 = pair2.second + AnalyticsConstants.ANALYTICS_DELIMITER + sensorData3.second + AnalyticsConstants.ANALYTICS_DELIMITER + sensorData.second + AnalyticsConstants.ANALYTICS_DELIMITER + sensorData2.second + AnalyticsConstants.ANALYTICS_DELIMITER + jLongValue + AnalyticsConstants.ANALYTICS_DELIMITER + jCurrentTimeMillis + AnalyticsConstants.ANALYTICS_DELIMITER + totalEventsCount + AnalyticsConstants.ANALYTICS_DELIMITER + totalTouchEventsCount + AnalyticsConstants.ANALYTICS_DELIMITER + sensorData.third + AnalyticsConstants.ANALYTICS_DELIMITER + sensorData2.third + AnalyticsConstants.ANALYTICS_DELIMITER + (Q.FbGfvi * 1000) + AnalyticsConstants.ANALYTICS_DELIMITER + jUptimeMillis2 + AnalyticsConstants.ANALYTICS_DELIMITER + Q.hCBufp + AnalyticsConstants.ANALYTICS_DELIMITER + UJCltw((int) jLongValue, (int) (totalEventsCount + totalTouchEventsCount + sensorData.third.longValue() + sensorData2.third.longValue()), (int) jCurrentTimeMillis) + AnalyticsConstants.ANALYTICS_DELIMITER + Q.ndjFZg + AnalyticsConstants.ANALYTICS_DELIMITER + getDciStatus();
        String str19 = str18 + CircleProgressBar.zw("55");
        String str20 = str18 + CircleProgressBar.zw("54");
        String str21 = i3 + AnalyticsConstants.ANALYTICS_DELIMITER + (zIsBackgroundProcess ? 1 : 0);
        Pair<String, String> pair3 = sensorData.first;
        String str22 = (String) pair3.first;
        String str23 = (String) pair3.second;
        Pair<String, String> pair4 = sensorData2.first;
        String str24 = (String) pair4.first;
        String str25 = (String) pair4.second;
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair<>("", CircleProgressBar.zw("-+/!\u0019")));
        Us us = this.AApmHd;
        if (us != null && us.getJsSignals() != null) {
            arrayList.add(new Pair<>(CircleProgressBar.zw("4</"), this.AApmHd.getJsSignals()));
        }
        if (getDciManager() == null || getDciManager().getServerSideSignal() == null) {
            serverSideSignal = "";
        } else {
            serverSideSignal = getDciManager().getServerSideSignal();
            if (!M.hashStringSHA256(serverSideSignal).equals(UA.getInstance().getLastSSHash())) {
                setDciStatus(12);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str26 = serverSideSignal;
        linkedHashMap.put(CircleProgressBar.zw("42/"), new Pair(CircleProgressBar.zw("42/"), ""));
        linkedHashMap.put(CircleProgressBar.zw("4=/"), new Pair(CircleProgressBar.zw("4=/"), ""));
        linkedHashMap.put(CircleProgressBar.zw("44->"), new Pair(CircleProgressBar.zw("44->"), ""));
        linkedHashMap.put(CircleProgressBar.zw("44/?"), new Pair(CircleProgressBar.zw("44/?"), str5));
        linkedHashMap.put(CircleProgressBar.zw("44/>"), new Pair(CircleProgressBar.zw("44/>"), str17));
        linkedHashMap.put(CircleProgressBar.zw("44/="), new Pair(CircleProgressBar.zw("44/="), str9));
        linkedHashMap.put(CircleProgressBar.zw("44/<"), new Pair(CircleProgressBar.zw("44/<"), str16));
        linkedHashMap.put(CircleProgressBar.zw("44/;"), new Pair(CircleProgressBar.zw("44/;"), str14));
        linkedHashMap.put(CircleProgressBar.zw("44/7"), new Pair(CircleProgressBar.zw("44/7"), str6));
        linkedHashMap.put(CircleProgressBar.zw("44.="), new Pair(CircleProgressBar.zw("44.="), UK.eUBbOT));
        linkedHashMap.put(CircleProgressBar.zw("44.:"), new Pair(CircleProgressBar.zw("44.:"), str19));
        linkedHashMap.put(CircleProgressBar.zw("44.8"), new Pair(CircleProgressBar.zw("44.8"), str7));
        linkedHashMap.put(CircleProgressBar.zw("44-?"), new Pair(CircleProgressBar.zw("44-?"), UK.njjkDX));
        linkedHashMap.put(CircleProgressBar.zw("44+;"), new Pair(CircleProgressBar.zw("44+;"), str23));
        linkedHashMap.put(CircleProgressBar.zw("44)?"), new Pair(CircleProgressBar.zw("44)?"), backgroundEvent));
        linkedHashMap.put(CircleProgressBar.zw("44+="), new Pair(CircleProgressBar.zw("44+="), str22));
        linkedHashMap.put(CircleProgressBar.zw("44+:"), new Pair(CircleProgressBar.zw("44+:"), str25));
        linkedHashMap.put(CircleProgressBar.zw("44)>"), new Pair(CircleProgressBar.zw("44)>"), backgroundEvent2));
        linkedHashMap.put(CircleProgressBar.zw("44+<"), new Pair(CircleProgressBar.zw("44+<"), str24));
        linkedHashMap.put(CircleProgressBar.zw("44*?"), new Pair(CircleProgressBar.zw("44*?"), str21));
        linkedHashMap.put(CircleProgressBar.zw("44)<"), new Pair(CircleProgressBar.zw("44)<"), str11));
        linkedHashMap.put(CircleProgressBar.zw("44):"), new Pair(CircleProgressBar.zw("44):"), str10));
        linkedHashMap.put(CircleProgressBar.zw("44)9"), new Pair(CircleProgressBar.zw("44)9"), str8));
        String strZw11 = CircleProgressBar.zw("44(>");
        String strZw12 = CircleProgressBar.zw("44(>");
        String str27 = this.xuHLdS;
        if (str27 == null) {
            str27 = "";
        }
        linkedHashMap.put(strZw11, new Pair(strZw12, str27));
        linkedHashMap.put(CircleProgressBar.zw("47+?"), new Pair(CircleProgressBar.zw("47+?"), "0"));
        linkedHashMap.put(CircleProgressBar.zw("44(="), new Pair(CircleProgressBar.zw("44(="), S.getInstance().getSensorData()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
        linkedHashMap3.put(CircleProgressBar.zw("44.:"), new Pair(CircleProgressBar.zw("44.:"), str20));
        Us us2 = this.AApmHd;
        String[] order = (us2 == null || us2.getOrder() == null) ? null : this.AApmHd.getOrder();
        if (order != null) {
            for (String str28 : order) {
                if (linkedHashMap2.containsKey(str28) && linkedHashMap2.get(str28) != null) {
                    arrayList.add((Pair) linkedHashMap2.get(str28));
                }
            }
        } else {
            Iterator it = linkedHashMap2.values().iterator();
            while (it.hasNext()) {
                arrayList.add((Pair) it.next());
            }
        }
        O.i(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("Ii~fC\u0004n^KMDLcJQLX}YCO\u0010hR_T\n\u000f") + (SystemClock.uptimeMillis() - jUptimeMillis) + CircleProgressBar.zw("tv"), new Throwable[0]);
        if (SensorDataBuilder.isLoadLibraryFailure) {
            return CircleProgressBar.zw("}`ynXEX\u0006ONBvjA");
        }
        String strBuildN = SensorDataBuilder.getInstance().buildN(arrayList);
        if (sensorData.third.longValue() >= 16 || sensorData2.third.longValue() >= 16) {
            ArrayList<Pair<String, String>> arrayList2 = new ArrayList<>();
            arrayList2.add(new Pair<>("", CircleProgressBar.zw("-+/!\u0019")));
            Us us3 = this.AApmHd;
            if (us3 != null && us3.getJsSignals() != null) {
                arrayList2.add(new Pair<>(CircleProgressBar.zw("4</"), this.AApmHd.getJsSignals()));
            }
            if (order != null) {
                for (String str29 : order) {
                    if (linkedHashMap3.containsKey(str29) && linkedHashMap3.get(str29) != null) {
                        arrayList2.add((Pair) linkedHashMap3.get(str29));
                    }
                }
            } else {
                Iterator it2 = linkedHashMap3.values().iterator();
                while (it2.hasNext()) {
                    arrayList2.add((Pair) it2.next());
                    if (Ixx <= 7262) {
                        while (true) {
                            i = Ixx;
                            int i4 = i + 650;
                            if (i4 != 31) {
                                if (i4 == 139) {
                                    break;
                                }
                                if (i4 == 204) {
                                    Ixx = ((Ixx + i) * 27) >> 93;
                                    break;
                                }
                            } else {
                                while (true) {
                                    Ixx = ((Ixx * 125) + i) ^ 3042;
                                }
                            }
                        }
                        while (true) {
                            Ixx *= 14375;
                            Ixx = ((Ixx + i) * 27) >> 93;
                        }
                    }
                }
            }
            str2 = str26;
            UA.getInstance().put(SensorDataBuilder.isLoadLibraryFailure ? null : SensorDataBuilder.getInstance().buildN(arrayList2), str2);
        } else {
            str2 = str26;
        }
        String str30 = strBuildN + "$" + U.getInstance().getSensorData() + "$" + Um.getInstance().getToken() + "$" + str2;
        qRcvVX();
        if (sensorData.third.longValue() >= 128 || sensorData2.third.longValue() >= 128) {
            eiFsPM();
        }
        UntmEd();
        return str30;
    }

    public synchronized Boolean canRefreshDSC() {
        if (this.haIWuw == null) {
            return Boolean.FALSE;
        }
        Date date = new Date();
        Us us = this.AApmHd;
        return Boolean.valueOf((date.getTime() - this.haIWuw.getTime()) / 1000 > ((long) ((us == null || us.getRefreshInterval().intValue() <= 0) ? 3600 : this.AApmHd.getRefreshInterval().intValue())));
    }

    public synchronized void createMotionListener(Application application) {
        if (this.nDkLMH != null) {
            return;
        }
        this.nDkLMH = new FX(application, this);
    }

    public synchronized void createOrientationListener(Application application) {
        if (this.vzCwMk != null) {
            return;
        }
        this.vzCwMk = new K(application, this);
    }

    public void decryptString() {
        try {
            new Thread(new Runnable() { // from class: com.cyberfend.cyfsecurity.CYFManager.2
                @Override // java.lang.Runnable
                public void run() {
                    SensorDataBuilder.getInstance().decryptN();
                }
            }).start();
        } catch (Exception unused) {
        }
    }

    public void encryptString() {
        try {
            new Thread(new Runnable() { // from class: com.cyberfend.cyfsecurity.CYFManager.1
                @Override // java.lang.Runnable
                public void run() {
                    SensorDataBuilder.getInstance().encryptKeyN();
                }
            }).start();
        } catch (Exception unused) {
        }
    }

    Us getDciManager() {
        return this.AApmHd;
    }

    public synchronized int getDciStatus() {
        return this.XteGlN;
    }

    synchronized String getSensorData() {
        try {
            O.i(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("^`k{DGK\u000bQDNliV\u0002GKMY"), new Throwable[0]);
            String strZw = CircleProgressBar.zw("}`ynXEX\u0006ONBvjA");
            try {
                if (this.nDkLMH != null && this.vzCwMk != null) {
                    strZw = buildSensorData();
                    Ue.getInstance().checkForFinalIntegrity();
                    O.i(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("J`q|B[\foCUA%&") + strZw, new Throwable[0]);
                    return strZw;
                }
                O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("Xn~bL@nfr\u0001s[M\u0004KP\nWWC\u000eTRRFXQC_OQW"), new Throwable[0]);
                return strZw;
            } catch (Exception e) {
                O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004QFDJWE\u000eY]OS"), e);
                UB.logException(e);
                Ue.getInstance().checkForSensorDataIntegrity(Boolean.FALSE);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void initializeAdditionalManager(Application application) {
        try {
            if (!XDKspl && application != null) {
                this.nAGRJK = new Fl(application);
                XDKspl = true;
                onInitSuccess();
            }
        } catch (Exception e) {
            Ue.getInstance().checkForEventListenerIntegrity(Boolean.FALSE);
            UB.logException(e);
            onInitFailure(e.getMessage(), SDKInitFailure.COMMON_ADDITIONAL_DEVICE_INFO_FAILURE);
        }
    }

    public synchronized void initializeBackgroundEventManager(Application application) {
        if (!eTNlSN) {
            B b = new B();
            this.ibLwJT = b;
            application.registerActivityLifecycleCallbacks(b);
            eTNlSN = true;
            onInitSuccess();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x000d, B:13:0x0024, B:15:0x0028), top: B:20:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x000d, B:13:0x0024, B:15:0x0028), top: B:20:0x0003 }] */
    public synchronized void initializeDCIManager(Application application, String str, String str2) {
        if (application != null) {
            try {
                if (FBwxaH) {
                    if (FBwxaH) {
                        XDvnIY(application, str, str2);
                    }
                } else {
                    if (this.AApmHd != null) {
                        return;
                    }
                    this.haIWuw = new Date();
                    this.AApmHd = new Us(application, str, str2);
                    FBwxaH = true;
                    onInitSuccess();
                }
            } catch (Throwable th) {
                throw th;
            }
        } else if (FBwxaH) {
            XDvnIY(application, str, str2);
        }
    }

    public synchronized void initializeSystemInfoManager(Application application) {
        if (!xDNeCV && application != null) {
            try {
                Fq fq = new Fq();
                this.qGdIlv = fq;
                fq.setAll(application);
                xDNeCV = true;
                onInitSuccess();
            } catch (Exception e) {
                UB.logException(e);
                onInitFailure(e.getMessage(), SDKInitFailure.SYSTEM_INFO_FAILURE);
                Ue.getInstance().checkForEventListenerIntegrity(Boolean.FALSE);
            }
        }
    }

    public synchronized Boolean isDCIAvailable() {
        Us us;
        try {
            us = this.AApmHd;
        } catch (Throwable th) {
            throw th;
        }
        return Boolean.valueOf(us != null ? us.isDCISignalAvailable().booleanValue() : false);
    }

    @Override // YU.AX
    public void onInitFailure(String str, SDKInitFailure sDKInitFailure) {
        int i = CYFMonitor.$r8$clinit;
    }

    @Override // YU.AX
    public void onInitSuccess() {
        int i = CYFMonitor.$r8$clinit;
    }

    public void setBaseUrl(String str) {
        this.xuHLdS = str;
    }

    public synchronized void setDciStatus(int i) {
        this.XteGlN = i;
    }

    public void setFocusListener(Activity activity) {
        try {
            if (this.eYHHPF != null) {
                if (this.efmKdF == null) {
                    this.efmKdF = new FU();
                }
                activity.getWindow().getDecorView().getRootView().getViewTreeObserver().addOnGlobalFocusChangeListener(this.efmKdF.getFocusListener());
                this.eYHHPF.setFocusListenerObserver(this.efmKdF.getFocusListener());
            }
        } catch (Exception e) {
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&GPFKMQYI\u001dZTQDC\u000fZ\\GG\u007fGmu"), e);
            UB.logException(e);
            Ue.getInstance().checkForEventListenerIntegrity(Boolean.FALSE);
        }
    }

    public void setTextListener(ViewGroup viewGroup, Context context) {
        try {
            ArrayList<View> allChild = Ah.getAllChild(viewGroup);
            for (int i = 0; i < allChild.size(); i++) {
                View view = allChild.get(i);
                if (view instanceof EditText) {
                    if (!this.eZZgcb) {
                        this.eYHHPF = new UY(context);
                        this.eZZgcb = true;
                    }
                    this.eYHHPF.listen((EditText) view);
                }
            }
        } catch (Exception e) {
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&GPFKMQYI\u001dH^JE\u0010C_F@VtLz"), e);
            UB.logException(e);
            Ue.getInstance().checkForEventListenerIntegrity(Boolean.FALSE);
        }
    }

    public void setTouchListener(Window window) {
        try {
            if (this.ACrvvJ == null) {
                this.ACrvvJ = new Ui();
            }
            this.ACrvvJ.listen(window);
        } catch (Exception e) {
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&GPFKMQYI\u001dHTGRX\u000f[TZR}Lz"), e);
            UB.logException(e);
            Ue.getInstance().checkForEventListenerIntegrity(Boolean.FALSE);
        }
    }

    public synchronized void startMotionListener() {
        try {
            this.nDkLMH.start();
            Ue.getInstance().checkForDeviceMotionIntegrity(Boolean.TRUE);
        } catch (Exception e) {
            onInitFailure(e.getMessage(), SDKInitFailure.MOTION_SENSOR_FAILURE);
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&WVBXMQYI\u001dQTFX_A\u0016XU]{Nmu"), e);
            UB.logException(e);
            Ue.getInstance().checkForDeviceMotionIntegrity(Boolean.FALSE);
        }
    }

    public synchronized void startOrientationListener() {
        try {
            this.vzCwMk.start();
            Ue.getInstance().checkForDeviceOrientationIntegrity(Boolean.TRUE);
        } catch (Exception e) {
            onInitFailure(e.getMessage(), SDKInitFailure.ORIENTATION_SENSOR_FAILURE);
            Ue.getInstance().checkForDeviceOrientationIntegrity(Boolean.FALSE);
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&WVBXMQYI\u001dSI[T^[WA]\\t\tefSHknp"), e);
            UB.logException(e);
        }
    }

    public synchronized void stopMotionListener() {
        try {
            this.nDkLMH.stop();
        } catch (Exception e) {
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&WVLZIQYI\u001dQTFX_A\u0016XU]{Nmu"), e);
            UB.logException(e);
        }
    }

    public synchronized void stopOrientationListener() {
        try {
            this.vzCwMk.stop();
        } catch (Exception e) {
            O.e(CircleProgressBar.zw("Z\\YBLGMLGS"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&WVLZIQYI\u001dSI[T^[WA]\\t\tefSHknp"), e);
            UB.logException(e);
        }
    }
}
