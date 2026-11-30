package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static char[] f11334a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f11335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TelephonyManager f11336c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WifiManager f11338e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f11340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f11341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LocationClientOption f11342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f11343j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f11345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f11346m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f11347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f11348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11349p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.baidu.location.c.b f11337d = new com.baidu.location.c.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.baidu.location.c.m f11339f = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f11344k = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    c f11350q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f11351r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11352s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11353t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11354u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11355v = false;

    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            int i6 = dVar.f11366b;
            int i7 = dVar2.f11366b;
            if (i6 > i7) {
                return -1;
            }
            return i6 == i7 ? 0 : 1;
        }
    }

    public interface b {
        void onReceiveLocation(BDLocation bDLocation);
    }

    class c extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        LocationManager f11358p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        b f11359q;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f11357o = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f11360r = false;

        class a extends TimerTask {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Timer f11362a;

            a(Timer timer) {
                this.f11362a = timer;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                c cVar = c.this;
                if (!cVar.f11360r) {
                    cVar.c();
                }
                this.f11362a.cancel();
                this.f11362a.purge();
            }
        }

        private class b implements LocationListener {
            private b() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                c.this.c();
                c.this.f11360r = true;
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i6, Bundle bundle) {
            }

            /* synthetic */ b(c cVar, a aVar) {
                this();
            }
        }

        c() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        private void b() {
            try {
                this.f11358p = (LocationManager) i.this.f11335b.getSystemService("location");
                b bVar = new b(this, null);
                this.f11359q = bVar;
                LocationManager locationManager = this.f11358p;
                if (locationManager != null) {
                    try {
                        locationManager.requestLocationUpdates("network", 1000L, 0.0f, bVar, Looper.getMainLooper());
                    } catch (SecurityException e7) {
                        e7.printStackTrace();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            LocationManager locationManager;
            b bVar = this.f11359q;
            if (bVar == null || (locationManager = this.f11358p) == null) {
                return;
            }
            try {
                locationManager.removeUpdates(bVar);
            } catch (Exception unused) {
            }
        }

        public void a() {
            if (i.this.f11345l != null && i.this.f11346m != null) {
                this.f11357o += String.format(Locale.CHINA, "&ki=%s&sn=%s", i.this.f11345l, i.this.f11346m);
            }
            String str = this.f11357o + "&enc=2";
            this.f11357o = str;
            String strEncodeTp4 = Jni.encodeTp4(str);
            this.f11357o = null;
            ((com.baidu.location.e.g) this).g.put("bloc", strEncodeTp4);
            ((com.baidu.location.e.g) this).g.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }

        private void a(BDLocation bDLocation) {
            try {
                if (bDLocation.hasAddr()) {
                    Address address = bDLocation.getAddress();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(address.country);
                    stringBuffer.append(";");
                    stringBuffer.append(address.countryCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.province);
                    stringBuffer.append(";");
                    stringBuffer.append(address.city);
                    stringBuffer.append(";");
                    stringBuffer.append(address.cityCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.district);
                    stringBuffer.append(";");
                    stringBuffer.append(address.street);
                    stringBuffer.append(";");
                    stringBuffer.append(address.streetNumber);
                    stringBuffer.append(";");
                    stringBuffer.append(address.adcode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.town);
                    stringBuffer.append(";");
                    stringBuffer.append(address.townCode);
                    String strEncodeToString = Base64.encodeToString((System.currentTimeMillis() + "_" + stringBuffer.toString()).getBytes("UTF-8"), 0);
                    SharedPreferences sharedPreferencesA = u.a(i.this.f11335b);
                    if (sharedPreferencesA != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                        editorEdit.putString("FirstLocAddr", strEncodeToString);
                        editorEdit.apply();
                    }
                }
            } catch (Exception unused) {
            }
        }

        public void a(String str) {
            this.f11357o = str;
            b(com.baidu.location.e.e.b);
            if (i.this.f11353t) {
                b();
                Timer timer = new Timer();
                timer.schedule(new a(timer), 10000L);
                SharedPreferences.Editor editorEdit = i.this.f11335b.getSharedPreferences("cuidRelate", 0).edit();
                editorEdit.putLong("reqtime", System.currentTimeMillis());
                editorEdit.apply();
            }
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[Catch: Exception -> 0x0019, TryCatch #2 {Exception -> 0x0019, blocks: (B:6:0x000c, B:8:0x0014, B:24:0x0062, B:28:0x006c, B:30:0x0076, B:33:0x0088, B:35:0x0095, B:37:0x00a1, B:38:0x00a6, B:34:0x008c, B:39:0x00ed, B:23:0x005a, B:11:0x001c, B:18:0x003d, B:13:0x0024, B:15:0x002f, B:19:0x0040, B:21:0x0056), top: B:51:0x000c, inners: #0, #1 }] */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        
            r6 = ((com.baidu.location.e.g) r5).e;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(boolean z6) {
            String strB;
            BDLocation bDLocation;
            String str;
            i iVar;
            if (!z6 || strB == null) {
                i.this.b(63);
            } else {
                try {
                    if (strB.contains("enc3")) {
                        strB = com.baidu.location.e.i.d(strB);
                    } else if (strB.contains("\"enc\"")) {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (jSONObject.has("enc")) {
                                strB = p.a().b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strB);
                        i.this.a(strB);
                        if (!i.this.f11342i.isOnceLocation()) {
                            a(bDLocation);
                        }
                    } catch (Exception unused) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(63);
                    }
                    if (bDLocation.getLocType() != 161) {
                        i.this.b(bDLocation.getLocType());
                    } else {
                        if ("wgs84".equals(bDLocation.getCoorType())) {
                            if (i.this.f11342i.coorType.equals("bd09")) {
                                str = "wgs84mc";
                            }
                            iVar = i.this;
                            if (iVar.a(iVar.f11342i)) {
                                bDLocation.setLocType(BDLocation.TypeCoarseLocation);
                            }
                            n.a().a(bDLocation);
                            bDLocation.setLocationID(Jni.en1(i.this.f11347n + ";" + i.this.f11348o + ";" + bDLocation.getTime()));
                            bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                            i.this.f11355v = true;
                            i.this.f11343j.onReceiveLocation(bDLocation);
                        } else {
                            str = i.this.f11342i.coorType;
                        }
                        bDLocation.setCoorType(str);
                        iVar = i.this;
                        if (iVar.a(iVar.f11342i)) {
                            bDLocation.setLocType(BDLocation.TypeCoarseLocation);
                        }
                        n.a().a(bDLocation);
                        bDLocation.setLocationID(Jni.en1(i.this.f11347n + ";" + i.this.f11348o + ";" + bDLocation.getTime()));
                        bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                        i.this.f11355v = true;
                        i.this.f11343j.onReceiveLocation(bDLocation);
                    }
                } catch (Exception e8) {
                    i.this.b(63);
                    e8.printStackTrace();
                }
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
        }
    }

    private class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11366b;

        d(String str, int i6) {
            this.f11365a = str;
            this.f11366b = i6;
        }
    }

    public i(Context context, LocationClientOption locationClientOption, b bVar, String str, boolean z6) {
        StringBuilder sb;
        String str2 = null;
        this.f11335b = null;
        this.f11336c = null;
        this.f11338e = null;
        this.f11340g = null;
        this.f11341h = null;
        this.f11345l = null;
        this.f11346m = null;
        this.f11347n = null;
        this.f11348o = null;
        this.f11349p = false;
        Context applicationContext = context.getApplicationContext();
        this.f11335b = applicationContext;
        try {
            com.baidu.location.e.i.J = applicationContext.getPackageName();
        } catch (Exception unused) {
        }
        this.f11349p = true;
        this.f11342i = new LocationClientOption(locationClientOption);
        this.f11343j = bVar;
        this.f11347n = this.f11335b.getPackageName();
        this.f11348o = null;
        try {
            this.f11336c = (TelephonyManager) this.f11335b.getSystemService("phone");
            this.f11338e = (WifiManager) this.f11335b.getApplicationContext().getSystemService("wifi");
        } catch (Exception unused2) {
        }
        if (this.f11342i.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
            com.baidu.location.c.h.a().a(this.f11335b);
        }
        this.f11341h = "&" + this.f11347n + "&" + ((String) null);
        try {
            this.f11348o = LBSAuthManager.getInstance(this.f11335b).getCUID();
        } catch (Throwable unused3) {
            this.f11348o = null;
            this.f11336c = null;
            this.f11338e = null;
        }
        if (this.f11348o != null) {
            com.baidu.location.e.i.l = "" + this.f11348o;
            sb = new StringBuilder();
            sb.append("&prod=");
            sb.append(this.f11342i.prodName);
            sb.append(":");
            sb.append(this.f11347n);
            sb.append("|&cu=");
            str2 = this.f11348o;
        } else {
            sb = new StringBuilder();
            sb.append("&prod=");
            sb.append(this.f11342i.prodName);
            sb.append(":");
            sb.append(this.f11347n);
            sb.append("|&im=");
        }
        sb.append(str2);
        sb.append("&coor=");
        sb.append(locationClientOption.getCoorType());
        this.f11340g = sb.toString();
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&fw=");
        stringBuffer.append("9.663");
        stringBuffer.append("&sdk=");
        stringBuffer.append("9.663");
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append("12");
        locationClientOption.getAddrType();
        if (locationClientOption.getAddrType() != null && locationClientOption.getAddrType().equals("all")) {
            this.f11340g += "&addr=allj2";
            if (locationClientOption.isNeedNewVersionRgc) {
                stringBuffer.append("&adtp=n2");
            }
        }
        if (locationClientOption.isNeedAptag || locationClientOption.isNeedAptagd) {
            this.f11340g += "&sema=";
            if (locationClientOption.isNeedAptag) {
                this.f11340g += "aptag|";
            }
            if (locationClientOption.isNeedAptagd) {
                this.f11340g += "aptagd2|";
            }
            this.f11345l = com.baidu.location.a.a.b(this.f11335b);
            this.f11346m = com.baidu.location.a.a.c(this.f11335b);
        }
        stringBuffer.append("&first=1");
        if (z6) {
            stringBuffer.append("&state=fore");
        }
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        this.f11340g += stringBuffer.toString();
    }

    private Object a(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    private boolean i() {
        if (com.baidu.location.b.a.a().f11076g == 0) {
            return false;
        }
        SharedPreferences sharedPreferences = this.f11335b.getApplicationContext().getSharedPreferences("cuidRelate", 0);
        if (!sharedPreferences.contains("isInstalled")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (!com.baidu.location.e.i.b(this.f11335b, "com.baidu.map.location")) {
                editorEdit.putInt("isInstalled", 0);
                return false;
            }
            editorEdit.putInt("isInstalled", 1);
            editorEdit.apply();
        } else if (sharedPreferences.getInt("isInstalled", -1) == 0) {
            return false;
        }
        return sharedPreferences.getInt("cuidoc", 1) != 0 && (System.currentTimeMillis() - sharedPreferences.getLong("reqtime", 0L)) / 1000 >= sharedPreferences.getLong("cuidfreq", 60L) && com.baidu.location.e.i.b(this.f11335b) >= 2 && a(this.f11338e) && this.f11339f.a() > 3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0067  */
    private void j() {
        String strA;
        if (!i()) {
            this.f11353t = false;
            return;
        }
        this.f11353t = true;
        com.baidu.location.c.m mVar = this.f11339f;
        if (mVar == null) {
            strA = null;
        } else if (mVar.a() >= 10) {
            String strA2 = com.baidu.location.c.h.a().a(this.f11339f, 9, h(), this.f11353t, com.baidu.location.b.a.a().f11073d);
            if (TextUtils.isEmpty(strA2)) {
                strA = null;
            } else {
                strA = com.baidu.location.e.i.a(strA2.getBytes(), false);
            }
        } else {
            com.baidu.location.c.h hVarA = com.baidu.location.c.h.a();
            com.baidu.location.c.m mVar2 = this.f11339f;
            String strA3 = hVarA.a(mVar2, mVar2.a(), h(), this.f11353t, com.baidu.location.b.a.a().f11073d);
            if (TextUtils.isEmpty(strA3)) {
                strA = null;
            } else {
                strA = com.baidu.location.e.i.a(strA3.getBytes(), false);
            }
        }
        String strA4 = a(k());
        String strA5 = TextUtils.isEmpty(strA4) ? null : com.baidu.location.e.i.a(strA4.getBytes(), false);
        if (TextUtils.isEmpty(strA)) {
            this.f11353t = false;
        } else {
            this.f11344k += "&swf5=" + strA;
            this.f11353t = true;
        }
        if (TextUtils.isEmpty(strA5)) {
            return;
        }
        this.f11344k += "&hwf5=" + strA5;
        this.f11353t = true;
    }

    private List<WifiConfiguration> k() {
        try {
            WifiManager wifiManager = this.f11338e;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public String b() {
        try {
            return a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    public void e() {
        com.baidu.location.c.h.a().c();
    }

    public String g() {
        WifiInfo connectionInfo;
        if (this.f11338e == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f11352s > 1000 && (connectionInfo = this.f11338e.getConnectionInfo()) != null) {
            this.f11351r = connectionInfo.getBSSID();
            this.f11352s = jCurrentTimeMillis;
        }
        return this.f11351r;
    }

    public String h() {
        try {
            String strG = g();
            String strReplace = strG != null ? strG.replace(":", "") : null;
            if (strReplace == null || strReplace.length() == 12) {
                return new String(strReplace);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private String a(int i6) {
        String strB;
        String strA;
        com.baidu.location.c.b bVar;
        try {
            com.baidu.location.c.b bVarA = com.baidu.location.c.h.a().a(this.f11337d, this.f11336c);
            this.f11337d = bVarA;
            strB = (bVarA == null || !bVarA.b()) ? null : com.baidu.location.c.h.a().b(this.f11337d);
            try {
                if (!TextUtils.isEmpty(strB) && (bVar = this.f11337d) != null && bVar.n != null) {
                    strB = strB + this.f11337d.n;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strB = null;
        }
        try {
            this.f11339f = null;
            if (!a(this.f11338e) || this.f11342i.priority == 4) {
                strA = null;
            } else {
                this.f11339f = new com.baidu.location.c.m(this.f11338e.getScanResults(), 0L);
                strA = com.baidu.location.c.h.a().a(this.f11339f, i6, h(), this.f11353t, com.baidu.location.b.a.a().f11073d);
                try {
                    LocationClientOption locationClientOption = this.f11342i;
                    if (locationClientOption != null && locationClientOption.isOnceLocation()) {
                        this.f11338e.startScan();
                    }
                } catch (Exception unused3) {
                }
            }
        } catch (Exception unused4) {
        }
        if (strB == null && strA == null) {
            this.f11344k = null;
            return null;
        }
        if (strA != null) {
            if (strB == null) {
                strB = strA;
            } else {
                strB = strB + strA;
            }
        }
        if (strB == null) {
            return null;
        }
        this.f11344k = strB;
        if (this.f11340g != null) {
            this.f11344k += this.f11340g;
        }
        j();
        return strB + this.f11340g;
    }

    public void c() {
        int i6;
        if (this.f11344k == null) {
            int iG = com.baidu.location.e.i.g(this.f11335b);
            if (iG == -1) {
                i6 = 69;
            } else if (iG == -2) {
                i6 = 70;
            } else {
                i6 = iG == 0 ? 71 : 62;
            }
            if (!a(this.f11342i)) {
                b(i6);
                return;
            }
        }
        if (a(this.f11342i)) {
            com.baidu.location.c.e eVarA = com.baidu.location.c.e.a();
            String strB = eVarA.b(eVarA.c());
            com.baidu.location.c.e.a().b();
            if (strB == null) {
                b(62);
                return;
            }
            this.f11344k = strB + this.f11340g + "&per_c=1";
        }
        if (this.f11349p) {
            if (this.f11335b != null) {
                g.a().a(this.f11335b);
                this.f11344k += g.a().b();
            }
            String strB2 = com.baidu.location.a.a.a().b();
            if (strB2 != null) {
                this.f11344k += "&ak=" + strB2 + "&aks=lbs_locsdk";
            }
            String str = this.f11344k + "&cnloc=" + n.a().b();
            this.f11344k = str;
            this.f11350q.a(str);
        }
    }

    public void d() {
        if ((this.f11338e.isWifiEnabled() || this.f11338e.isScanAlwaysAvailable()) && this.f11342i.priority != 4) {
            com.baidu.location.c.h.a().a(0);
        }
        if (com.baidu.location.e.i.a(this.f11335b, "android.permission.ACCESS_FINE_LOCATION") == 1) {
            com.baidu.location.c.h.a().f();
        }
    }

    public void f() {
        com.baidu.location.c.h.a().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i6) {
        LocationClientOption locationClientOption = this.f11342i;
        if (locationClientOption == null || !locationClientOption.isOnceLocation()) {
            return;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLocType(i6);
        bDLocation.setLocationID(Jni.en1(this.f11347n + ";" + this.f11348o + ";" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()))));
        b bVar = this.f11343j;
        if (bVar != null) {
            bVar.onReceiveLocation(bDLocation);
        }
    }

    private String a(List<WifiConfiguration> list) {
        ArrayList<d> arrayList;
        int iIntValue;
        int i6 = 0;
        if (list == null || list.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (WifiConfiguration wifiConfiguration : list) {
                String str = wifiConfiguration.SSID;
                try {
                    iIntValue = ((Integer) a(wifiConfiguration, "numAssociation")).intValue();
                } catch (Throwable unused) {
                    iIntValue = 0;
                }
                if (iIntValue > 0 && !TextUtils.isEmpty(str)) {
                    arrayList.add(new d(str, iIntValue));
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, new a());
        }
        StringBuffer stringBuffer = new StringBuffer(200);
        for (d dVar : arrayList) {
            stringBuffer.append(dVar.f11365a);
            stringBuffer.append(",");
            stringBuffer.append(dVar.f11366b);
            stringBuffer.append("|");
            i6++;
            if (i6 == 4) {
                break;
            }
        }
        if (arrayList.size() >= 5) {
            stringBuffer.append(((d) arrayList.get(4)).f11365a);
            stringBuffer.append(",");
            stringBuffer.append(((d) arrayList.get(4)).f11366b);
        }
        return stringBuffer.toString();
    }

    public void a() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("content");
            String string = jSONObject.has("ideocfre") ? jSONObject.getString("ideocfre") : null;
            if (TextUtils.isEmpty(string) || !string.contains("|") || (strArrSplit = string.split("\\|")) == null || strArrSplit.length < 2) {
                return;
            }
            int i6 = Integer.parseInt(strArrSplit[0]);
            long j6 = Long.parseLong(strArrSplit[1]);
            SharedPreferences.Editor editorEdit = this.f11335b.getSharedPreferences("cuidRelate", 0).edit();
            editorEdit.putInt("cuidoc", i6);
            editorEdit.putLong("cuidfreq", j6);
            editorEdit.apply();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public static boolean a(WifiManager wifiManager) {
        try {
            return wifiManager.isWifiEnabled() || wifiManager.isScanAlwaysAvailable();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(LocationClientOption locationClientOption) {
        return locationClientOption != null && locationClientOption.isOnceLocation() && com.baidu.location.e.i.h(this.f11335b);
    }
}
