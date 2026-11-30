package com.baidu.location.c.a;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.DhcpInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.location.c.g;
import com.baidu.location.c.i;
import com.baidu.location.c.m;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements com.baidu.location.c.c.a {
    private Context g;
    private boolean c = false;
    private WifiManager d = null;
    private c e = null;
    private m f = null;
    private AtomicInteger h = new AtomicInteger(0);
    public long i = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private long m = 0;
    private WifiInfo n = null;
    private String o = null;
    private final Object p = new Object();
    private final Object q = new Object();
    private Handler r = null;
    private String s = null;

    /* JADX INFO: renamed from: com.baidu.location.c.a.b$b, reason: collision with other inner class name */
    private static class C0078b {
        private static b a = new b();
    }

    private class c extends BroadcastReceiver {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.j();
                synchronized (b.this.p) {
                    try {
                        b.this.p.notifyAll();
                        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                            i.i().a("WifiScan finished, in callback.");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            if ((!com.baidu.location.c.c.a.b || i.i().a(intent)) && intent.getAction().equals("android.net.wifi.SCAN_RESULTS")) {
                b.this.i = System.currentTimeMillis() / 1000;
                b.this.r.post(new a());
            }
        }
    }

    public static b a() {
        return C0078b.a;
    }

    private synchronized WifiInfo g() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.l > 5000) {
                WifiManager wifiManager = this.d;
                if (wifiManager != null) {
                    this.n = wifiManager.getConnectionInfo();
                }
                this.l = jCurrentTimeMillis;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.n;
    }

    private void h() {
        try {
            if (this.d.isWifiEnabled() || this.d.isScanAlwaysAvailable()) {
                this.d.startScan();
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    i.i().a("wifimanager start scan ...");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.j = System.currentTimeMillis();
        synchronized (this.p) {
            try {
                int i = this.h.get();
                if (i != 0) {
                    this.p.wait(i);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private String i() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.d;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return b(dhcpInfo.gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        WifiManager wifiManager = this.d;
        if (wifiManager == null) {
            return;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (scanResults != null && scanResults.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    long j = 0;
                    for (int i = 0; i < scanResults.size(); i++) {
                        if (i == 0) {
                            try {
                                j = (jCurrentTimeMillis - scanResults.get(0).timestamp) / 1000000;
                            } catch (Exception e) {
                                e.printStackTrace();
                                j = 0;
                            }
                            sb.append(scanResults.get(0).BSSID + ";" + Math.abs(scanResults.get(0).level) + ";" + scanResults.get(0).SSID.trim() + ";" + scanResults.get(0).frequency + ";" + j + "|");
                        }
                        sb.append(scanResults.get(i).BSSID + ";" + Math.abs(scanResults.get(i).level) + ";" + scanResults.get(i).SSID.trim() + ";" + scanResults.get(i).frequency + ";" + (((jCurrentTimeMillis - scanResults.get(i).timestamp) / 1000000) - j) + "|");
                    }
                    sb.append("\t");
                    sb.append(simpleDateFormat.format(new Date(jCurrentTimeMillis)));
                    sb.append("\t");
                    sb.append(jCurrentTimeMillis);
                    sb.append("\tnull\n");
                    i.i().a(sb.toString());
                }
            }
            if (scanResults != null) {
                m mVar = new m(scanResults, System.currentTimeMillis());
                synchronized (this.q) {
                    try {
                        m mVar2 = this.f;
                        if (mVar2 == null || !a(mVar, mVar2)) {
                            this.f = mVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            if (com.baidu.location.c.c.a.a) {
                e2.printStackTrace();
            }
        }
    }

    public long c() {
        return this.j;
    }

    public m d() {
        m mVarA;
        synchronized (this.q) {
            mVarA = a(this.f);
        }
        if (mVarA == null || !mVarA.b()) {
            try {
                WifiManager wifiManager = this.d;
                return wifiManager != null ? new m(wifiManager.getScanResults(), this.j) : new m(null, 0L);
            } catch (Exception e) {
                if (com.baidu.location.c.c.a.a) {
                    e.printStackTrace();
                }
            }
        }
        return mVarA;
    }

    public String e() {
        StringBuffer stringBuffer = new StringBuffer();
        WifiInfo wifiInfoF = a().f();
        String strA = a(wifiInfoF, (String) null);
        if (wifiInfoF != null && strA != null) {
            String strReplace = strA.replace(":", "");
            int rssi = wifiInfoF.getRssi();
            String strI = a().i();
            if (rssi < 0) {
                rssi = -rssi;
            }
            if (strReplace != null && rssi < 100 && !"020000000000".equals(strReplace)) {
                stringBuffer.append("&wf=");
                stringBuffer.append(strReplace);
                stringBuffer.append(";");
                stringBuffer.append("" + rssi + ";");
                String ssid = wifiInfoF.getSSID();
                if (ssid != null && (ssid.contains("&") || ssid.contains(";"))) {
                    ssid = ssid.replace("&", "_");
                }
                stringBuffer.append(ssid);
                stringBuffer.append("&wf_n=1");
                if (strI != null) {
                    stringBuffer.append("&wf_gw=");
                    stringBuffer.append(strI);
                }
                return stringBuffer.toString();
            }
        }
        return null;
    }

    public WifiInfo f() {
        try {
            WifiInfo wifiInfoG = g();
            String strA = a(wifiInfoG, (String) null);
            if (wifiInfoG != null && strA != null && wifiInfoG.getRssi() > -100) {
                String strReplace = strA.replace(":", "");
                if (!"000000000000".equals(strReplace) && !"".equals(strReplace) && !"020000000000".equals(strReplace)) {
                    return wifiInfoG;
                }
            }
        } catch (Error | Exception unused) {
        }
        return null;
    }

    private String b(long j) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 24) & 255)));
        return stringBuffer.toString();
    }

    public m a(long j) {
        g gVarI;
        String str;
        if (this.d != null && j < 2147483647L) {
            boolean z = com.baidu.location.c.c.a.a;
            if (z && com.baidu.location.c.c.a.b) {
                i.i().a("Wi-Fi diffTime = " + j + "mLastDiffTime = " + this.k);
            }
            if (j == this.k) {
                if (z && com.baidu.location.c.c.a.b) {
                    i.i().a("System.currentTimeMillis() = " + System.currentTimeMillis() + "wifi diffTime = " + j + ", mScanTime = " + this.j);
                }
                if (System.currentTimeMillis() - this.j > j) {
                    if (z && com.baidu.location.c.c.a.b) {
                        gVarI = i.i();
                        str = "time is over";
                        gVarI.a(str);
                    }
                    h();
                }
            } else {
                if (z && com.baidu.location.c.c.a.b) {
                    gVarI = i.i();
                    str = "diffTime is changed";
                    gVarI.a(str);
                }
                h();
            }
        }
        this.k = j;
        return this.f;
    }

    private m a(m mVar) {
        if (mVar != null) {
            return new m(mVar.a, mVar.b);
        }
        return null;
    }

    private String b(String str) {
        return (str == null || !(str.contains("&") || str.contains(";"))) ? str : str.replace("&", "_").replace(";", "_");
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02c0 A[Catch: Error | Exception -> 0x008a, Error | Exception -> 0x008a, TryCatch #1 {Error | Exception -> 0x008a, blocks: (B:19:0x0059, B:28:0x009d, B:40:0x00b8, B:40:0x00b8, B:50:0x00e4, B:50:0x00e4, B:52:0x00ec, B:52:0x00ec, B:56:0x0103, B:58:0x010f, B:68:0x0129, B:68:0x0129, B:70:0x012d, B:70:0x012d, B:72:0x0131, B:72:0x0131, B:74:0x014e, B:74:0x014e, B:77:0x015b, B:77:0x015b, B:92:0x01a3, B:92:0x01a3, B:94:0x01a8, B:94:0x01a8, B:96:0x01b6, B:96:0x01b6, B:98:0x01c2, B:98:0x01c2, B:101:0x01d9, B:101:0x01d9, B:103:0x01f1, B:103:0x01f1, B:105:0x01f7, B:105:0x01f7, B:112:0x021d, B:114:0x0223, B:116:0x022f, B:118:0x023f, B:146:0x031d, B:146:0x031d, B:135:0x02bc, B:135:0x02bc, B:137:0x02c0, B:137:0x02c0, B:126:0x0275, B:128:0x027b, B:130:0x0287, B:132:0x0297, B:138:0x02c4, B:138:0x02c4, B:140:0x02cc, B:140:0x02cc, B:142:0x02d0, B:142:0x02d0, B:143:0x02f2, B:143:0x02f2, B:95:0x01b0, B:95:0x01b0, B:64:0x0120, B:64:0x0120, B:66:0x0124, B:66:0x0124, B:147:0x032a, B:147:0x032a, B:149:0x0336, B:149:0x0336, B:151:0x033a, B:151:0x033a, B:154:0x0359, B:154:0x0359, B:156:0x0361, B:156:0x0361, B:158:0x036d, B:158:0x036d, B:162:0x037e, B:162:0x037e, B:164:0x0388, B:164:0x0388, B:166:0x0394, B:166:0x0394, B:169:0x03a8, B:169:0x03a8, B:173:0x03be, B:173:0x03be, B:163:0x0385, B:163:0x0385, B:175:0x03c3, B:175:0x03c3, B:177:0x03db, B:177:0x03db, B:181:0x03ee, B:181:0x03ee, B:184:0x0408, B:184:0x0408, B:186:0x040e, B:186:0x040e, B:188:0x041d, B:188:0x041d, B:189:0x0435, B:189:0x0435, B:191:0x043b, B:191:0x043b, B:193:0x0443, B:193:0x0443, B:197:0x045f, B:197:0x045f, B:194:0x044c, B:194:0x044c, B:196:0x0459, B:196:0x0459, B:198:0x0463, B:198:0x0463, B:200:0x0467, B:200:0x0467, B:202:0x046b, B:202:0x046b, B:203:0x0487, B:203:0x0487, B:204:0x048e, B:204:0x048e, B:206:0x04ae, B:206:0x04ae, B:208:0x04bd, B:208:0x04bd, B:209:0x04c7, B:209:0x04c7), top: B:218:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6 A[PHI: r12
  0x00c6: PHI (r12v2 int) = (r12v1 int), (r12v12 int) binds: [B:41:0x00be, B:43:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    @SuppressLint({"NewApi"})
    public String a(int i, boolean z, m mVar, int i2) {
        String str;
        String strReplace;
        String strI;
        int rssi;
        long jElapsedRealtimeNanos;
        int size;
        boolean z2;
        boolean z3;
        ?? r26;
        long j;
        int i3;
        int i4;
        char c2;
        int i5;
        boolean z4;
        int i10;
        int i11;
        Random random;
        char c3;
        ?? r27;
        Random random2;
        char c4;
        long j2;
        boolean z5;
        b bVar = this;
        if (mVar == null || mVar.a() < 1) {
            return null;
        }
        try {
            Random random3 = new Random();
            StringBuffer stringBuffer = new StringBuffer(512);
            StringBuilder sb = new StringBuilder();
            ArrayList<Long> arrayList = new ArrayList();
            WifiInfo wifiInfoF = bVar.f();
            String strA = bVar.a(wifiInfoF, (String) null);
            if (wifiInfoF == null || strA == null) {
                str = null;
                strReplace = null;
                strI = null;
                rssi = -1;
            } else {
                strReplace = strA.replace(":", "");
                rssi = wifiInfoF.getRssi();
                strI = a().i();
                if (rssi < 0) {
                    rssi = -rssi;
                }
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    str = null;
                    try {
                        i.i().a("wifi connected mac = " + strReplace);
                        i.i().a("wifi connected mac rssi= " + rssi);
                    } catch (Error | Exception e) {
                        e = e;
                        if (!com.baidu.location.c.c.a.a) {
                            return str;
                        }
                        e.printStackTrace();
                        return str;
                    }
                } else {
                    str = null;
                }
            }
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
                while (true) {
                    i11 = i5;
                    if (i4 >= size) {
                        break;
                    }
                    int i12 = i3 + 1;
                    if (mVar.a.get(i4) == null || mVar.a.get(i4).level == 0) {
                        char c5 = c2;
                        random = random3;
                        c3 = c5;
                        size = size;
                        r27 = r26;
                    } else {
                        if (z3) {
                            try {
                                random2 = random3;
                                c4 = c2;
                                try {
                                    j2 = (jElapsedRealtimeNanos - mVar.a.get(i4).timestamp) / 1000000;
                                } catch (Exception e2) {
                                    e = e2;
                                    if (com.baidu.location.c.c.a.a) {
                                        e.printStackTrace();
                                    }
                                    j2 = 0;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                random2 = random3;
                                c4 = c2;
                            }
                            boolean z10 = com.baidu.location.c.c.a.a;
                            if (z10 && com.baidu.location.c.c.a.b) {
                                i.i().a("wifi noUpdateTime = " + j2);
                            }
                            arrayList.add(Long.valueOf(j2));
                            if (j2 > j) {
                                if (z10) {
                                    i.i().a("wifi maxScanTime = " + j2);
                                }
                                j = j2;
                            }
                        } else {
                            random2 = random3;
                            c4 = c2;
                            size = size;
                        }
                        try {
                            r27 = r26;
                            if (mVar.a.get(i4).is80211mcResponder()) {
                                ?? stringBuffer2 = r26 == 0 ? new StringBuffer() : r26;
                                try {
                                    stringBuffer2.append(i4);
                                    stringBuffer2.append("|");
                                    r27 = stringBuffer2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r26 = stringBuffer2;
                                    th.printStackTrace();
                                    r27 = r26;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (z4) {
                            stringBuffer.append("&wf=");
                            z4 = false;
                        } else {
                            stringBuffer.append("|");
                            sb.append("|");
                        }
                        String str2 = mVar.a.get(i4).BSSID;
                        if (str2 != null) {
                            String strReplace2 = str2.replace(":", "");
                            stringBuffer.append(strReplace2);
                            sb.append(strReplace2);
                            int i13 = mVar.a.get(i4).level;
                            if (i13 < 0) {
                                i13 = -i13;
                            }
                            String str3 = String.format(Locale.CHINA, ";%d;", Integer.valueOf(i13));
                            stringBuffer.append(str3);
                            sb.append(str3);
                            i10++;
                            if (strReplace == null || !strReplace.equals(strReplace2)) {
                                bVar = this;
                                i5 = i11;
                                z5 = false;
                            } else {
                                bVar = this;
                                mVar.e = bVar.a(mVar.a.get(i4).capabilities);
                                i5 = i10;
                                z5 = true;
                            }
                            if (z5) {
                                random = random2;
                                c3 = c4;
                                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                    i.i().a("wifi str add connected ssid = " + mVar.a.get(i4).SSID);
                                }
                                stringBuffer.append(bVar.b(mVar.a.get(i4).SSID));
                                sb.append(bVar.b(mVar.a.get(i4).SSID));
                            } else if (c4 == 0) {
                                random = random2;
                                try {
                                    if (random.nextInt(10) != 2 || mVar.a.get(i4).SSID == null || mVar.a.get(i4).SSID.length() >= 30) {
                                        c3 = c4;
                                    } else {
                                        stringBuffer.append(bVar.b(mVar.a.get(i4).SSID));
                                        sb.append(bVar.b(mVar.a.get(i4).SSID));
                                        c3 = 1;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    c3 = c4;
                                    if (com.baidu.location.c.c.a.a) {
                                        e.printStackTrace();
                                    }
                                }
                            } else {
                                random = random2;
                                c3 = c4;
                                if (c3 == 1) {
                                    try {
                                        if (random.nextInt(20) == 1 && mVar.a.get(i4).SSID != null && mVar.a.get(i4).SSID.length() < 30) {
                                            stringBuffer.append(bVar.b(mVar.a.get(i4).SSID));
                                            sb.append(bVar.b(mVar.a.get(i4).SSID));
                                            c3 = 2;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        if (com.baidu.location.c.c.a.a) {
                                            e.printStackTrace();
                                        }
                                    }
                                }
                            }
                        } else {
                            bVar = this;
                            random = random2;
                            c3 = c4;
                            r27 = r27;
                        }
                        i4++;
                        Random random4 = random;
                        c2 = c3;
                        random3 = random4;
                        i3 = i12;
                        size = size;
                        r26 = r27;
                    }
                    i5 = i11;
                    i4++;
                    Random random5 = random;
                    c2 = c3;
                    random3 = random5;
                    i3 = i12;
                    size = size;
                    r26 = r27;
                }
            } catch (Error unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z11 = jElapsedRealtimeNanos > 0;
            if (z11) {
                z11 = z11 && z;
            }
            size = mVar.a.size();
            if (size > i) {
                size = i;
                if (i < i2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            z3 = z11;
            int i14 = rssi;
            String str4 = strI;
            r26 = str;
            j = 0;
            i3 = 0;
            i4 = 0;
            c2 = 0;
            i5 = 0;
            z4 = true;
            i10 = 0;
            int i15 = size;
            bVar.s = sb.toString();
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("last wifi str = " + bVar.s);
            }
            if (z2) {
                boolean z12 = true;
                for (int i16 = i15; i16 < mVar.a.size(); i16++) {
                    i3++;
                    if (mVar.a.get(i16) != null && mVar.a.get(i16).level != 0) {
                        if (z12) {
                            stringBuffer.append("&wf2=");
                            z12 = false;
                        } else {
                            stringBuffer.append("|");
                        }
                        String str5 = mVar.a.get(i16).BSSID;
                        if (str5 != null) {
                            stringBuffer.append(str5.replace(":", ""));
                            int i17 = mVar.a.get(i16).level;
                            if (i17 < 0) {
                                i17 = -i17;
                            }
                            stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i17)));
                        }
                        if (i3 >= i2) {
                            break;
                        }
                    }
                }
            }
            if (z4) {
                return str;
            }
            stringBuffer.append("&wf_n=" + i11);
            if (r26 != 0) {
                stringBuffer.append("&wf_mc=");
                stringBuffer.append(r26.toString());
            }
            if (strReplace != null && i14 != -1) {
                stringBuffer.append("&wf_rs=" + i14);
            }
            if (j > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
                StringBuffer stringBuffer3 = new StringBuffer(BmTrackAnimation.TRACK_MOVE_FORWARD);
                stringBuffer3.append("&wf_ut=");
                Long l = (Long) arrayList.get(0);
                boolean z13 = true;
                for (Long l2 : arrayList) {
                    if (z13) {
                        stringBuffer3.append(l2.longValue());
                        z13 = false;
                    } else {
                        long jLongValue = l2.longValue() - l.longValue();
                        if (jLongValue != 0) {
                            stringBuffer3.append("");
                            stringBuffer3.append(jLongValue);
                        }
                    }
                    stringBuffer3.append("|");
                }
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    i.i().a("wifi scantime list str = " + stringBuffer3.toString());
                }
                stringBuffer.append(stringBuffer3.toString());
            }
            stringBuffer.append("&wf_st=");
            stringBuffer.append(mVar.b);
            stringBuffer.append("&wf_et=");
            stringBuffer.append(mVar.c);
            stringBuffer.append("&wf_vt=");
            stringBuffer.append(bVar.i);
            if (i11 > 0) {
                mVar.d = true;
                stringBuffer.append("&wf_en=");
                stringBuffer.append(mVar.e ? 1 : 0);
            }
            if (str4 != null) {
                stringBuffer.append("&wf_gw=");
                stringBuffer.append(str4);
            }
            return stringBuffer.toString();
        } catch (Error | Exception e6) {
            e = e6;
            str = null;
        }
    }

    public void b() {
        if (this.c) {
            try {
                this.g.unregisterReceiver(this.e);
                this.i = 0L;
            } catch (Exception e) {
                if (com.baidu.location.c.c.a.a) {
                    e.printStackTrace();
                }
            }
            this.e = null;
            this.d = null;
            this.c = false;
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("wifimanager stop ...");
            }
        }
    }

    public synchronized String a(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null && str == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.m > 1000) {
                if (wifiInfo != null) {
                    this.o = wifiInfo.getBSSID();
                } else {
                    this.o = str;
                }
                this.m = jCurrentTimeMillis;
            }
            return this.o;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public String a(m mVar, int i, String str, boolean z, int i2) {
        long jElapsedRealtimeNanos;
        boolean z2;
        StringBuffer stringBuffer;
        int size;
        boolean z3;
        long j;
        int i3;
        int i4;
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        long j3;
        long j4;
        if (mVar.a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long j5 = 0;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            while (true) {
                j2 = j5;
                boolean z4 = z3;
                if (i3 >= size) {
                    i11 = i5;
                    i12 = i10;
                    break;
                }
                if (mVar.a.get(i3) == null || mVar.a.get(i3).level == 0) {
                    i3 = i3;
                    j3 = jElapsedRealtimeNanos;
                    z2 = z2;
                } else {
                    i4++;
                    if (z4) {
                        stringBuffer.append("&wf=");
                        z4 = false;
                    } else {
                        stringBuffer.append("|");
                    }
                    String strReplace = mVar.a.get(i3).BSSID.replace(":", "");
                    stringBuffer.append(strReplace);
                    if (str != 0 && strReplace.equals(str)) {
                        i10 = i4;
                    }
                    int i13 = mVar.a.get(i3).level;
                    if (i13 < 0) {
                        i13 = -i13;
                    }
                    stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i13)));
                    i11 = i5 + 1;
                    if (z2) {
                        try {
                            j3 = jElapsedRealtimeNanos;
                            try {
                                j4 = (j3 - mVar.a.get(i3).timestamp) / 1000000;
                            } catch (Throwable th2) {
                                th = th2;
                                if (com.baidu.location.c.c.a.a) {
                                    th.printStackTrace();
                                }
                                j4 = j2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j3 = jElapsedRealtimeNanos;
                        }
                        boolean z5 = com.baidu.location.c.c.a.a;
                        if (z5 && com.baidu.location.c.c.a.b) {
                            i.i().a("wifi noUpdateTime = " + j4);
                        }
                        arrayList.add(Long.valueOf(j4));
                        if (j4 > j) {
                            if (z5 && com.baidu.location.c.c.a.b) {
                                i.i().a("wifi maxScanTime = " + j4);
                            }
                            j = j4;
                        }
                    } else {
                        i3 = i3;
                        j3 = jElapsedRealtimeNanos;
                        z2 = z2;
                    }
                    if (i11 > i) {
                        i12 = i10;
                        z3 = z4;
                        break;
                    }
                    i5 = i11;
                }
                z3 = z4;
                i3++;
                j5 = j2;
                jElapsedRealtimeNanos = j3;
                z2 = z2;
            }
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        z2 = jElapsedRealtimeNanos > 0;
        stringBuffer = new StringBuffer(512);
        size = mVar.a.size();
        z3 = true;
        j = 0;
        i3 = 0;
        i4 = 0;
        i5 = 0;
        i10 = 0;
        if (z) {
            return stringBuffer.toString();
        }
        if (i12 > 0) {
            stringBuffer.append("&wf_n=");
            stringBuffer.append(i12);
        }
        if (i11 > i && i2 > i + 1) {
            for (int i14 = i11; i14 < size; i14++) {
                if (i14 == i11) {
                    stringBuffer.append("&wf2=");
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(mVar.a.get(i14).BSSID.replace(":", ""));
                int i15 = mVar.a.get(i14).level;
                if (i15 < 0) {
                    i15 = -i15;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i15)));
                if (i14 >= i2) {
                    break;
                }
            }
        }
        if (z3) {
            return null;
        }
        if (j > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > j2) {
            StringBuffer stringBuffer2 = new StringBuffer(BmTrackAnimation.TRACK_MOVE_FORWARD);
            stringBuffer2.append("&wf_ut=");
            Long l = (Long) arrayList.get(0);
            Iterator it = arrayList.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                if (z10) {
                    stringBuffer2.append(jLongValue);
                    z10 = false;
                } else {
                    long jLongValue2 = jLongValue - l.longValue();
                    if (jLongValue2 != j2) {
                        stringBuffer2.append("" + jLongValue2);
                    }
                }
                stringBuffer2.append("|");
            }
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("wifi scantime list str = " + stringBuffer2.toString());
            }
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    public void a(int i) {
        this.h.set(i);
    }

    public void a(Context context, List<String> list) {
        if (this.c) {
            return;
        }
        this.g = context;
        this.d = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.e = new c();
        if (this.r == null) {
            this.r = new Handler(Looper.getMainLooper());
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains("android.net.wifi.SCAN_RESULTS")) {
            list.add("android.net.wifi.SCAN_RESULTS");
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.g.registerReceiver(this.e, new IntentFilter(it.next()));
            }
        } catch (Exception e) {
            if (com.baidu.location.c.c.a.a) {
                e.printStackTrace();
            }
        }
        this.c = true;
        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
            i.i().a("wifimanager start ...");
        }
    }

    public boolean a(m mVar, m mVar2) {
        List<ScanResult> list = mVar.a;
        if (list == null || mVar2 == null || mVar2.a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), mVar2.a.size());
        for (int i = 0; i < iMin; i++) {
            try {
                if (mVar.a.get(i) != null) {
                    String str = mVar.a.get(i).BSSID;
                    String str2 = mVar2.a.get(i).BSSID;
                    if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                        return false;
                    }
                }
            } catch (Exception e) {
                if (com.baidu.location.c.c.a.a) {
                    e.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean a(m mVar, m mVar2, float f) {
        if (mVar != null && mVar2 != null) {
            List<ScanResult> list = mVar.a;
            List<ScanResult> list2 = mVar2.a;
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                int size = list.size();
                int size2 = list2.size();
                if (size == 0 && size2 == 0) {
                    return true;
                }
                if (size != 0 && size2 != 0) {
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = list.get(i2) != null ? list.get(i2).BSSID : null;
                        if (str != null) {
                            for (int i3 = 0; i3 < size2; i3++) {
                                String str2 = list2.get(i3) != null ? list2.get(i3).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i++;
                                    break;
                                }
                            }
                        }
                    }
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                        i.i().a("wifi same!" + (i / size));
                    }
                    if (i >= size * f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }
}
