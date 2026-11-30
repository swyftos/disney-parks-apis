package com.baidu.location.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.b.r;
import com.baidu.location.b.x;
import com.baidu.location.pb.CellCommonValue;
import com.baidu.location.pb.CellValue;
import com.baidu.location.pb.CellValueList;
import com.baidu.location.pb.LteCellValue;
import com.baidu.location.pb.NrCellValue;
import com.baidu.mapapi.UIMsg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h {
    private i e;
    private c f;
    private TelephonyManager g;
    private final String a = "NetLocDataManager";
    private final int b = 2000;
    private final int c = 100;
    private final int d = UIMsg.m_AppUI.MSG_RADAR_SEARCH_RETURN_RESULT;
    private ConnectivityManager h = null;
    private WifiManager i = null;
    private Handler j = null;
    private String k = null;
    private boolean l = false;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private long p = 0;
    private boolean q = false;
    private boolean r = false;
    private long s = 0;

    private static class b {
        private static final h a = new h();
    }

    public class c extends g {
        private long a = 0;
        private boolean b = false;

        class a implements Runnable {
            final /* synthetic */ boolean a;

            a(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!h.this.l) {
                    h.this.l = this.a;
                }
                r.c().i();
                if (System.currentTimeMillis() - x.b() <= 5000) {
                    com.baidu.location.b.b.a().c();
                }
            }
        }

        public c() {
        }

        @Override // com.baidu.location.c.g
        public void a(String str) {
        }

        @Override // com.baidu.location.c.g
        public boolean a(Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", true);
                h.this.n = System.currentTimeMillis() / 1000;
                if (h.this.j == null) {
                    return true;
                }
                h.this.j.post(new a(booleanExtra));
            } else if (action.equals("android.net.wifi.STATE_CHANGE")) {
                if (!((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED) || System.currentTimeMillis() - this.a < 5000) {
                    return false;
                }
                this.a = System.currentTimeMillis();
                if (!this.b) {
                    this.b = true;
                    return false;
                }
                if (h.this.j == null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.baidu.location.c.g
        public boolean a(List<CellInfo> list) {
            return true;
        }
    }

    static class d implements Comparator<ScanResult> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    private static class e implements Comparator<j> {
        private e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(j jVar, j jVar2) {
            return jVar.g - jVar2.g;
        }
    }

    private synchronized String s() {
        String str;
        str = this.k;
        return (str == null || str.length() == 0) ? null : this.k.replace("\n", "");
    }

    private int t() {
        try {
            TelephonyManager telephonyManager = this.g;
            if (telephonyManager != null) {
                return com.baidu.location.e.i.a(telephonyManager.getSignalStrength(), "getLteRssnr");
            }
            return Integer.MAX_VALUE;
        } catch (Exception unused) {
            return Integer.MAX_VALUE;
        }
    }

    public int a(CellIdentityNr cellIdentityNr) {
        try {
            return com.baidu.location.e.i.a(cellIdentityNr, "getHwTac");
        } catch (Throwable unused) {
            return -1;
        }
    }

    @SuppressLint({"NewApi"})
    public long b(m mVar) {
        long jElapsedRealtimeNanos;
        long j;
        List<ScanResult> list = mVar.a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z = jElapsedRealtimeNanos > 0;
        if (!z) {
            return 0L;
        }
        int size = mVar.a.size();
        if (size > 16) {
            size = 16;
        }
        long j2 = 2147483647L;
        for (int i = 0; i < size; i++) {
            if (mVar.a.get(i) != null && mVar.a.get(i).level != 0 && z) {
                try {
                    j = (jElapsedRealtimeNanos - mVar.a.get(i).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j = 0;
                }
                if (j < j2) {
                    j2 = j;
                }
            }
        }
        if (!z) {
            j2 = 0;
        }
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    public long c(m mVar) {
        long jElapsedRealtimeNanos;
        long j;
        if (mVar.a() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z = jElapsedRealtimeNanos > 0;
            if (z) {
                int size = mVar.a.size();
                if (size > 16) {
                    size = 16;
                }
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                for (int i = 0; i < size; i++) {
                    if (mVar.a.get(i) != null && mVar.a.get(i).level != 0 && z) {
                        try {
                            j = (jElapsedRealtimeNanos - mVar.a.get(i).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j = 0;
                        }
                        j3 += j;
                        j2++;
                        if (j > j4) {
                            j4 = j;
                        }
                    }
                }
                return j2 > 1 ? (j3 - j4) / (j2 - 1) : j4;
            }
        }
        return 0L;
    }

    public synchronized void d() {
        c();
        this.g = null;
        this.i = null;
        this.f = null;
    }

    public boolean e() {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.e();
        }
        return false;
    }

    public synchronized com.baidu.location.c.b f() {
        try {
            try {
                i iVar = this.e;
                if (iVar == null) {
                    return null;
                }
                iVar.b(1000);
                a(this.g, com.baidu.location.e.i.W, com.baidu.location.e.i.X, com.baidu.location.e.i.Y, com.baidu.location.e.i.Z);
                com.baidu.location.c.b bVarE = this.e.e(UIMsg.m_AppUI.MSG_RADAR_SEARCH_RETURN_RESULT);
                this.q = a(bVarE, UIMsg.m_AppUI.MSG_RADAR_SEARCH_RETURN_RESULT, com.baidu.location.b.e.b().d4);
                return bVarE;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public int g() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = this.h;
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                return activeNetworkInfo.getSubtype();
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public String h() {
        int simState = -1;
        try {
            TelephonyManager telephonyManager = this.g;
            if (telephonyManager != null) {
                simState = telephonyManager.getSimState();
            }
        } catch (Exception unused) {
        }
        return "&sim=" + simState;
    }

    public void i() {
        this.s = 0L;
    }

    public boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.m;
        if (j > 0 && j <= 5000) {
            return false;
        }
        this.m = jCurrentTimeMillis;
        i();
        return k();
    }

    public boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        i iVar = this.e;
        long jC = iVar != null ? iVar.c() : 0L;
        long j = jCurrentTimeMillis - jC;
        if (j > 0) {
            long j2 = this.s + 5000;
            if (j <= j2 || jCurrentTimeMillis - (this.n * 1000) <= j2 || j < 25000) {
                return false;
            }
            if (l() && !m() && j <= this.s + 10000) {
                return false;
            }
        }
        return a(jC);
    }

    public boolean l() {
        try {
            ConnectivityManager connectivityManager = this.h;
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(1).isConnected();
            }
        } catch (Error | Exception unused) {
        }
        return false;
    }

    public boolean m() {
        return false;
    }

    @SuppressLint({"NewApi"})
    public String n() {
        WifiManager wifiManager = this.i;
        if (wifiManager == null) {
            return "";
        }
        try {
            return (wifiManager.isWifiEnabled() || this.i.isScanAlwaysAvailable()) ? "&wifio=1" : "";
        } catch (Exception | NoSuchMethodError unused) {
            return "";
        }
    }

    public String o() {
        i iVar = this.e;
        if (iVar == null || com.baidu.location.e.i.e == 4) {
            return null;
        }
        return iVar.f();
    }

    public WifiInfo p() {
        i iVar;
        if (com.baidu.location.e.i.e == 4 || (iVar = this.e) == null) {
            return null;
        }
        return iVar.g();
    }

    public String q() {
        m mVarR;
        if (com.baidu.location.b.e.b().G3 == 0 || (mVarR = r()) == null || mVarR.a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ScanResult scanResult : mVarR.a) {
            if (scanResult != null && scanResult.level != 0 && scanResult.BSSID != null) {
                arrayList.add(scanResult);
            }
        }
        Collections.sort(arrayList, new d());
        int iMin = Math.min(com.baidu.location.b.e.b().I3, arrayList.size());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iMin; i++) {
            String strReplace = ((ScanResult) arrayList.get(i)).BSSID.replace(":", "");
            String strB = b(((ScanResult) arrayList.get(i)).SSID);
            int i2 = ((ScanResult) arrayList.get(i)).level;
            if (i2 < 0) {
                i2 = -i2;
            }
            sb.append(strReplace + "," + strB + "," + i2);
            sb.append(";");
        }
        return sb.toString();
    }

    public m r() {
        i iVar = this.e;
        return (iVar == null || com.baidu.location.e.i.e == 4) ? new m(null, 0L) : iVar.h();
    }

    private String c(String str) {
        return (str == null || !(str.contains("&") || str.contains(";"))) ? str : str.replace("&", "_").replace(";", "_");
    }

    public int a(m mVar) {
        int i;
        for (int i2 = 0; i2 < mVar.a(); i2++) {
            if (mVar.a.get(i2) != null && (i = -mVar.a.get(i2).level) > 0) {
                return i;
            }
        }
        return 0;
    }

    public String b(com.baidu.location.c.b bVar) {
        if (this.e == null) {
            return null;
        }
        return this.e.c(bVar) + "&cl_list=" + s();
    }

    private String b(String str) {
        if (str != null && str.length() > com.baidu.location.b.e.b().H3) {
            str = str.substring(0, com.baidu.location.b.e.b().H3);
        }
        return (str == null || !(str.contains("&") || str.contains(";"))) ? str : str.replace("&", "_").replace(";", "_");
    }

    public int a(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    try {
                        i = Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                    }
                }
            }
            return i;
        }
    }

    public HashSet<String> c(com.baidu.location.c.b bVar) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.b(bVar);
        }
        return null;
    }

    public synchronized void b() {
        if (this.e == null) {
            this.e = new i();
        }
        try {
            c cVar = new c();
            this.f = cVar;
            i iVar = this.e;
            if (iVar != null) {
                iVar.a(cVar);
            }
        } catch (Exception unused) {
        }
    }

    public void c() {
        i iVar = this.e;
        if (iVar != null) {
            iVar.b();
        }
    }

    @SuppressLint({"NewApi"})
    public boolean b(long j) {
        m mVarR;
        try {
            return (this.i.isWifiEnabled() || this.i.isScanAlwaysAvailable()) && !l() && (mVarR = r()) != null && a(mVarR, j);
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    public com.baidu.location.c.b a(com.baidu.location.c.b bVar, TelephonyManager telephonyManager) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.a(bVar, telephonyManager);
        }
        return null;
    }

    public static h a() {
        return b.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.baidu.location.c.h] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.baidu.location.c.j] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    private j a(CellInfo cellInfo, TelephonyManager telephonyManager) {
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis;
        long jElapsedRealtimeNanos2;
        long jCurrentTimeMillis2;
        j jVar;
        long jElapsedRealtimeNanos3;
        long jCurrentTimeMillis3;
        long jElapsedRealtimeNanos4;
        long jCurrentTimeMillis4;
        int i = Build.VERSION.SDK_INT;
        try {
            if (cellInfo instanceof CellInfoGsm) {
                jVar = new j();
                CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                jVar.a = 1;
                if (cellInfo.isRegistered()) {
                    jVar.d = 1;
                }
                jVar.b = cellIdentity.getMccString();
                jVar.c = cellIdentity.getMncString();
                jVar.f = cellInfo.getCellConnectionStatus();
                if (i >= 30) {
                    jElapsedRealtimeNanos3 = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                } else {
                    jElapsedRealtimeNanos3 = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                }
            } else {
                CellIdentityNr cellIdentityNr = null;
                if (cellInfo instanceof CellInfoCdma) {
                    j jVar2 = new j();
                    CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
                    jVar2.a = 2;
                    jVar2.c = cellIdentity2.getSystemId() != Integer.MAX_VALUE ? String.valueOf(cellIdentity2.getSystemId()) : null;
                    if (cellInfo.isRegistered()) {
                        jVar2.d = 1;
                    }
                    jVar2.f = cellInfo.getCellConnectionStatus();
                    try {
                        String networkOperator = telephonyManager.getNetworkOperator();
                        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                            jVar2.b = networkOperator.substring(0, 3);
                        }
                    } catch (Exception unused) {
                    }
                    if (i >= 30) {
                        jElapsedRealtimeNanos4 = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                        jCurrentTimeMillis4 = System.currentTimeMillis();
                    } else {
                        jElapsedRealtimeNanos4 = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                        jCurrentTimeMillis4 = System.currentTimeMillis();
                    }
                    jVar2.e = jCurrentTimeMillis4 - jElapsedRealtimeNanos4;
                    return jVar2;
                }
                if (cellInfo instanceof CellInfoWcdma) {
                    jVar = new j();
                    CellIdentityWcdma cellIdentity3 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    jVar.a = 4;
                    if (cellInfo.isRegistered()) {
                        jVar.d = 1;
                    }
                    jVar.b = cellIdentity3.getMccString();
                    jVar.c = cellIdentity3.getMncString();
                    jVar.f = cellInfo.getCellConnectionStatus();
                    if (i >= 30) {
                        jElapsedRealtimeNanos3 = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                        jCurrentTimeMillis3 = System.currentTimeMillis();
                    } else {
                        jElapsedRealtimeNanos3 = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                        jCurrentTimeMillis3 = System.currentTimeMillis();
                    }
                } else {
                    if (!(cellInfo instanceof CellInfoTdscdma)) {
                        ?? r13 = cellInfo instanceof CellInfoLte;
                        try {
                            if (r13 != 0) {
                                k kVar = new k();
                                CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                                CellIdentityLte cellIdentity4 = cellInfoLte.getCellIdentity();
                                CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                                kVar.a = 3;
                                if (cellInfo.isRegistered()) {
                                    kVar.d = 1;
                                }
                                kVar.h = cellIdentity4.getCi();
                                kVar.i = cellIdentity4.getPci();
                                kVar.j = cellIdentity4.getTac();
                                kVar.r = cellSignalStrength.getTimingAdvance();
                                kVar.b = cellIdentity4.getMccString();
                                kVar.c = cellIdentity4.getMncString();
                                kVar.f = cellInfo.getCellConnectionStatus();
                                kVar.l = cellIdentity4.getBandwidth();
                                kVar.k = cellIdentity4.getEarfcn();
                                kVar.m = Math.abs(cellSignalStrength.getRssi());
                                kVar.n = Math.abs(cellSignalStrength.getRsrp());
                                kVar.g = Math.abs(cellSignalStrength.getRsrp());
                                kVar.o = cellSignalStrength.getRsrq();
                                int rssnr = cellSignalStrength.getRssnr();
                                if (rssnr == Integer.MAX_VALUE && cellInfo.isRegistered()) {
                                    rssnr = t();
                                }
                                kVar.p = rssnr;
                                kVar.q = cellSignalStrength.getCqi();
                                if (i >= 30) {
                                    jElapsedRealtimeNanos2 = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                                    jCurrentTimeMillis2 = System.currentTimeMillis();
                                } else {
                                    jElapsedRealtimeNanos2 = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                                    jCurrentTimeMillis2 = System.currentTimeMillis();
                                }
                                kVar.e = jCurrentTimeMillis2 - jElapsedRealtimeNanos2;
                                return kVar;
                            }
                            if (!(cellInfo instanceof CellInfoNr)) {
                                return null;
                            }
                            l lVar = new l();
                            try {
                                cellIdentityNr = (CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                            if (cellIdentityNr != null) {
                                lVar.a = 6;
                                lVar.b = cellIdentityNr.getMccString();
                                lVar.c = cellIdentityNr.getMncString();
                                lVar.h = cellIdentityNr.getNci();
                                lVar.i = cellIdentityNr.getPci();
                                int tac = cellIdentityNr.getTac();
                                lVar.j = tac;
                                if (tac == Integer.MAX_VALUE) {
                                    try {
                                        lVar.j = a(cellIdentityNr);
                                    } catch (Throwable unused2) {
                                    }
                                }
                                if (lVar.j == Integer.MAX_VALUE) {
                                    try {
                                        lVar.j = a(cellIdentityNr.toString());
                                    } catch (Throwable unused3) {
                                    }
                                }
                                lVar.k = cellIdentityNr.getNrarfcn();
                            }
                            if (cellInfo.isRegistered()) {
                                lVar.d = 1;
                            }
                            lVar.f = cellInfo.getCellConnectionStatus();
                            lVar.l = Math.abs(cellSignalStrengthNr.getSsRsrp());
                            lVar.g = Math.abs(cellSignalStrengthNr.getSsRsrp());
                            lVar.m = Math.abs(cellSignalStrengthNr.getSsRsrq());
                            lVar.n = cellSignalStrengthNr.getSsSinr();
                            lVar.o = Math.abs(cellSignalStrengthNr.getCsiRsrp());
                            lVar.p = Math.abs(cellSignalStrengthNr.getCsiRsrq());
                            lVar.q = cellSignalStrengthNr.getCsiSinr();
                            if (i >= 30) {
                                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                                jCurrentTimeMillis = System.currentTimeMillis();
                            } else {
                                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                                jCurrentTimeMillis = System.currentTimeMillis();
                            }
                            lVar.e = jCurrentTimeMillis - jElapsedRealtimeNanos;
                            return lVar;
                        } catch (Error unused4) {
                            this = r13;
                            this.e = System.currentTimeMillis();
                            return this;
                        }
                    }
                    jVar = new j();
                    CellIdentityTdscdma cellIdentity5 = ((CellInfoTdscdma) cellInfo).getCellIdentity();
                    jVar.a = 5;
                    if (cellInfo.isRegistered()) {
                        jVar.d = 1;
                    }
                    jVar.b = cellIdentity5.getMccString();
                    jVar.c = cellIdentity5.getMncString();
                    jVar.f = cellInfo.getCellConnectionStatus();
                    if (i >= 30) {
                        jElapsedRealtimeNanos3 = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                        jCurrentTimeMillis3 = System.currentTimeMillis();
                    } else {
                        jElapsedRealtimeNanos3 = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                        jCurrentTimeMillis3 = System.currentTimeMillis();
                    }
                }
            }
            jVar.e = jCurrentTimeMillis3 - jElapsedRealtimeNanos3;
            return jVar;
        } catch (Error unused5) {
        }
    }

    public m a(int i) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.f(i);
        }
        return null;
    }

    public String a(int i, m mVar) {
        if (i == 0) {
            return null;
        }
        int i2 = 1;
        if (mVar.a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        int size = mVar.a.size();
        int i3 = com.baidu.location.e.i.t;
        if (size > i3) {
            size = i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            if (mVar.a.get(i5) != null) {
                if ((i2 & i) != 0 && mVar.a.get(i5).BSSID != null) {
                    stringBuffer.append(i4 == 0 ? "&ssid=" : "|");
                    stringBuffer.append(mVar.a.get(i5).BSSID.replace(":", ""));
                    stringBuffer.append(";");
                    stringBuffer.append(c(mVar.a.get(i5).SSID));
                    i4++;
                }
                i2 <<= 1;
            }
        }
        return stringBuffer.toString();
    }

    public String a(int i, boolean z, m mVar, int i2) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.a(i, z, mVar, i2);
        }
        return null;
    }

    public String a(WifiInfo wifiInfo, String str) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.a(wifiInfo, str);
        }
        return null;
    }

    public String a(com.baidu.location.c.b bVar) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.a(bVar);
        }
        return null;
    }

    public String a(m mVar, int i, String str, boolean z, int i2) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.a(mVar, i, str, z, i2);
        }
        return null;
    }

    private String a(List<CellInfo> list, TelephonyManager telephonyManager, int i, int[] iArr, boolean z, int i2) {
        ArrayList arrayList = new ArrayList();
        if (i != 1 && com.baidu.location.b.e.b().w2 != 1) {
            return null;
        }
        boolean z2 = com.baidu.location.b.e.b().w2 != 1 && z;
        Iterator<CellInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next(), telephonyManager));
        }
        return a(a(arrayList, i2), iArr, z2);
    }

    private String a(List<j> list, int[] iArr, boolean z) {
        if (list == null || list.size() == 0) {
            return null;
        }
        CellValueList cellValueList = new CellValueList();
        for (j jVar : list) {
            CellValue cellValue = new CellValue();
            CellCommonValue cellCommonValue = new CellCommonValue();
            cellCommonValue.setCellType(jVar.a);
            String str = jVar.b;
            if (str != null) {
                cellCommonValue.setMcc(com.google.protobuf.micro.a.c(str));
            }
            String str2 = jVar.c;
            if (str2 != null) {
                cellCommonValue.setMnc(com.google.protobuf.micro.a.c(str2));
            }
            cellCommonValue.setRegistered(jVar.d);
            cellCommonValue.setTimestamp(jVar.e);
            int i = jVar.f;
            if (i != Integer.MAX_VALUE) {
                cellCommonValue.setCellconnectionstatus(i);
            }
            if (!z) {
                cellValue.setCellCommonValue(cellCommonValue);
            }
            if (jVar instanceof k) {
                LteCellValue lteCellValue = new LteCellValue();
                k kVar = (k) jVar;
                int i2 = kVar.h;
                if (i2 != Integer.MAX_VALUE && (!z || iArr[0] == 1)) {
                    lteCellValue.setCi(i2);
                }
                int i3 = kVar.i;
                if (i3 != Integer.MAX_VALUE && (!z || iArr[1] == 1)) {
                    lteCellValue.setPci(i3);
                }
                int i4 = kVar.j;
                if (i4 != Integer.MAX_VALUE && (!z || iArr[2] == 1)) {
                    lteCellValue.setTac(i4);
                }
                int i5 = kVar.k;
                if (i5 != Integer.MAX_VALUE && (!z || iArr[3] == 1)) {
                    lteCellValue.setEarfcn(i5);
                }
                int i10 = kVar.l;
                if (i10 != Integer.MAX_VALUE && (!z || iArr[4] == 1)) {
                    lteCellValue.setBandwidth(i10);
                }
                int i11 = kVar.m;
                if (i11 != Integer.MAX_VALUE && (!z || iArr[5] == 1)) {
                    lteCellValue.setRssi(i11);
                }
                int i12 = kVar.n;
                if (i12 != Integer.MAX_VALUE && (!z || iArr[6] == 1)) {
                    lteCellValue.setRsrp(i12);
                }
                int i13 = kVar.o;
                if (i13 != Integer.MAX_VALUE && (!z || iArr[7] == 1)) {
                    lteCellValue.setRsrq(i13);
                }
                int i14 = kVar.p;
                if (i14 != Integer.MAX_VALUE && (!z || iArr[8] == 1)) {
                    lteCellValue.setRssnr(i14);
                }
                int i15 = kVar.q;
                if (i15 != Integer.MAX_VALUE && (!z || iArr[9] == 1)) {
                    lteCellValue.setCqi(i15);
                }
                int i16 = kVar.r;
                if (i16 != Integer.MAX_VALUE && (!z || iArr[10] == 1)) {
                    lteCellValue.setTimingadvance(i16);
                }
                cellValue.setLteCellValue(lteCellValue);
            } else if (jVar instanceof l) {
                NrCellValue nrCellValue = new NrCellValue();
                l lVar = (l) jVar;
                long j = lVar.h;
                if (j != Long.MAX_VALUE && (!z || iArr[0] == 1)) {
                    nrCellValue.setCi(j);
                }
                int i17 = lVar.i;
                if (i17 != Integer.MAX_VALUE && (!z || iArr[1] == 1)) {
                    nrCellValue.setPci(i17);
                }
                int i18 = lVar.j;
                if (i18 != Integer.MAX_VALUE && (!z || iArr[2] == 1)) {
                    nrCellValue.setTac(i18);
                }
                int i19 = lVar.k;
                if (i19 != Integer.MAX_VALUE && (!z || iArr[11] == 1)) {
                    nrCellValue.setNrarfcn(i19);
                }
                int i20 = lVar.l;
                if (i20 != Integer.MAX_VALUE && (!z || iArr[12] == 1)) {
                    nrCellValue.setSsrsrp(i20);
                }
                int i21 = lVar.m;
                if (i21 != Integer.MAX_VALUE && (!z || iArr[13] == 1)) {
                    nrCellValue.setSsrsrq(i21);
                }
                int i22 = lVar.n;
                if (i22 != Integer.MAX_VALUE && (!z || iArr[14] == 1)) {
                    nrCellValue.setSssinr(i22);
                }
                int i23 = lVar.o;
                if (i23 != Integer.MAX_VALUE && (!z || iArr[15] == 1)) {
                    nrCellValue.setCsirsrp(i23);
                }
                int i24 = lVar.p;
                if (i24 != Integer.MAX_VALUE && (!z || iArr[16] == 1)) {
                    nrCellValue.setCsirsrq(i24);
                }
                int i25 = lVar.q;
                if (i25 != Integer.MAX_VALUE && (!z || iArr[17] == 1)) {
                    nrCellValue.setCsisinr(i25);
                }
                cellValue.setNrCellValue(nrCellValue);
            }
            cellValueList.addCellValue(cellValue);
        }
        return Base64.encodeToString(cellValueList.toByteArray(), 0);
    }

    private static List<j> a(List<j> list, int i) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list;
        }
        Collections.sort(list.subList(1, list.size()), new e());
        list.size();
        return list.subList(0, Math.min(list.size(), i));
    }

    public synchronized void a(Context context) {
        try {
            if (this.e == null) {
                return;
            }
            try {
                this.g = (TelephonyManager) context.getSystemService("phone");
                this.i = (WifiManager) context.getSystemService("wifi");
                this.h = (ConnectivityManager) context.getSystemService("connectivity");
                if (Looper.myLooper() != null) {
                    this.j = new Handler();
                }
                this.e.a(i.b.GET_ALL_DATA);
                a(true);
                this.e.b(true);
                this.e.d(30);
                this.e.a(false);
                this.e.a(context, new ArrayList());
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void a(TelephonyManager telephonyManager, int i, int[] iArr, boolean z, int i2) {
        if (telephonyManager != null) {
            try {
                this.k = a(this.e.d(), telephonyManager, i, iArr, z, i2);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(boolean z) {
        int i;
        i iVar;
        i iVar2 = this.e;
        if (iVar2 == null || this.r == z) {
            return;
        }
        if (z) {
            iVar2.a(100);
            iVar = this.e;
            i = 2000;
        } else {
            i = 0;
            iVar2.a(0);
            iVar = this.e;
        }
        iVar.c(i);
        this.r = z;
    }

    public boolean a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 2000) {
            return false;
        }
        this.o = System.currentTimeMillis();
        if (com.baidu.location.e.i.e != 4) {
            a(0);
        }
        i iVar = this.e;
        return iVar != null && iVar.c() - j > 0;
    }

    private boolean a(com.baidu.location.c.b bVar, int i, int i2) {
        return false;
    }

    public boolean a(com.baidu.location.c.b bVar, com.baidu.location.c.b bVar2) {
        i iVar = this.e;
        if (iVar != null) {
            return iVar.a(bVar, bVar2);
        }
        return false;
    }

    private boolean a(m mVar, long j) {
        long jElapsedRealtimeNanos;
        List<ScanResult> list;
        long j2;
        long j3;
        long j4 = 1000;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z = jElapsedRealtimeNanos > 0;
        if (!z || (list = mVar.a) == null || list.size() == 0) {
            return false;
        }
        int size = mVar.a.size();
        if (size > 16) {
            size = 16;
        }
        long j5 = 0;
        long j10 = 0;
        int i = 0;
        while (true) {
            j2 = j4;
            if (i >= size) {
                break;
            }
            if (mVar.a.get(i) != null && mVar.a.get(i).level != 0 && z) {
                try {
                    j3 = (jElapsedRealtimeNanos - mVar.a.get(i).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j3 = 0;
                }
                j10 += j3;
                if (j3 > j5) {
                    j5 = j3;
                }
            }
            i++;
            j4 = j2;
        }
        return j5 * j2 > j || (j10 / ((long) size)) * j2 > j;
    }

    public boolean a(m mVar, m mVar2, float f) {
        boolean zA = mVar2.a(mVar, f);
        long jCurrentTimeMillis = System.currentTimeMillis() - com.baidu.location.b.d.a;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000 || !zA || c(mVar2) - c(mVar) <= 30) {
            return zA;
        }
        return false;
    }
}
