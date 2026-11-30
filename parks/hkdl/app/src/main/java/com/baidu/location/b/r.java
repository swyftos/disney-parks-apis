package com.baidu.location.b;

import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Instrumented
public class r extends o {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static r f11488p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f11489q = "0";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f11490r = false;
    private long J;
    private double N;
    private double O;
    private b S;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o.c f11503t;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11502s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f11504u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private BDLocation f11505v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private BDLocation f11506w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Location f11507x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.baidu.location.c.m f11508y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.baidu.location.c.b f11509z = null;
    private HashSet<String> A = null;
    private com.baidu.location.c.m B = null;
    private com.baidu.location.c.b C = null;
    private boolean D = true;
    private volatile boolean E = false;
    private boolean F = false;
    private long G = 0;
    private long H = 0;
    private Address I = null;
    private String K = null;
    private List<Poi> L = null;
    private PoiRegion M = null;
    private boolean P = false;
    private long Q = 0;
    private long R = 0;
    private boolean T = false;
    private boolean U = false;
    private boolean V = true;
    public final Handler W = new o.b();
    private boolean X = false;
    private boolean Y = false;
    private c Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f11491a0 = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f11492b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f11493c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f11494d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private String f11495e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f11496f0 = false;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f11497g0 = false;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f11498h0 = false;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f11499i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Address f11500j0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f11501k0 = true;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r.this.g(null);
        }
    }

    private class b implements Runnable {
    }

    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.this.f11491a0) {
                r.this.f11491a0 = false;
            }
            if (r.this.F) {
                r.this.F = false;
                r.this.h(null);
            }
        }

        /* synthetic */ c(r rVar, a aVar) {
            this();
        }
    }

    private r() {
        this.f11503t = null;
        this.f11503t = new o.c();
        this.f11447h = new o.a();
    }

    public static synchronized r c() {
        try {
            if (f11488p == null) {
                f11488p = new r();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11488p;
    }

    private void l() {
        try {
            String str = null;
            String strA = u.a().a("FirstLocAddr", (String) null);
            if (strA != null) {
                String[] strArrSplit = new String(Base64.decode(strA.getBytes(), 0)).split("_");
                if (strArrSplit.length == 2) {
                    this.f11499i0 = Long.parseLong(strArrSplit[0]);
                    str = strArrSplit[1];
                }
                if (str != null) {
                    String[] strArrSplit2 = str.split(";");
                    if (strArrSplit2.length == 11) {
                        this.f11500j0 = new Address.Builder().country(strArrSplit2[0]).countryCode(strArrSplit2[1]).province(strArrSplit2[2]).city(strArrSplit2[3]).cityCode(strArrSplit2[4]).district(strArrSplit2[5]).street(strArrSplit2[6]).streetNumber(strArrSplit2[7]).adcode(strArrSplit2[8]).town(strArrSplit2[9]).townCode(strArrSplit2[10]).build();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private String[] m() {
        boolean z6;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&apl=");
        int iA = com.baidu.location.e.i.a(com.baidu.location.f.getServiceContext());
        if (iA == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iA);
        String strD = com.baidu.location.e.i.d(com.baidu.location.f.getServiceContext());
        if (strD.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strD);
        stringBuffer.append("&loc=");
        int iB = com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext());
        if (iB == 0) {
            strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
            z6 = true;
        } else {
            z6 = false;
        }
        stringBuffer.append(iB);
        stringBuffer.append("&lmd=");
        int iB2 = com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext());
        if (iB2 >= 0) {
            stringBuffer.append(iB2);
        }
        String strH = com.baidu.location.c.h.a().h();
        String strN = com.baidu.location.c.h.a().n();
        stringBuffer.append(strN);
        stringBuffer.append(strH);
        stringBuffer.append(com.baidu.location.e.i.e(com.baidu.location.f.getServiceContext()));
        if (iA == 1) {
            h.a().a(62, 7, "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!");
        } else if (strD.contains("per=0|0|")) {
            h.a().a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
        } else if (z6) {
            h.a().a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
        } else if (strH != null && strN != null && strH.equals("&sim=1") && !strN.equals("&wifio=1")) {
            h.a().a(62, 6, "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!");
        } else if (!com.baidu.location.e.i.h(com.baidu.location.f.getServiceContext())) {
            h.a().a(62, 9, "Location failed beacuse we can not get any loc information!");
        }
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    private void n() {
        this.E = false;
        this.U = false;
        this.V = false;
        this.P = false;
        o();
        if (this.f11501k0) {
            this.f11501k0 = false;
        }
    }

    private void o() {
        if (this.f11505v == null || !com.baidu.location.c.h.a().l()) {
            return;
        }
        com.baidu.location.b.b.a().d();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    public Address a(BDLocation bDLocation) {
        Address addressBuild;
        if (com.baidu.location.e.i.d.equals("all") || com.baidu.location.e.i.f || com.baidu.location.e.i.h) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.O, this.N, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            float f6 = fArr[0];
            if (f6 >= 100.0d) {
                if (this.I == null) {
                    if (System.currentTimeMillis() - this.f11499i0 < 3000) {
                        addressBuild = this.f11500j0;
                    } else {
                        addressBuild = null;
                    }
                } else if (f6 < 1000.0d) {
                    addressBuild = new Address.Builder().country(this.I.country).countryCode(this.I.countryCode).province(this.I.province).city(this.I.city).cityCode(this.I.cityCode).district(this.I.district).adcode(this.I.adcode).town(this.I.town).townCode(this.I.townCode).build();
                } else {
                    addressBuild = null;
                }
                this.K = null;
                this.L = null;
                this.M = null;
                this.P = true;
                this.W.post(new a());
                return addressBuild;
            }
            Address address = this.I;
            if (address != null) {
                return address;
            }
        }
        return null;
    }

    public void b(Message message) {
        if (this.X) {
            c(message);
        }
    }

    public void d() {
        this.D = true;
        this.E = false;
        this.X = true;
        l();
    }

    public void e() {
        this.E = false;
        this.F = false;
        this.U = false;
        this.V = true;
        k();
        this.X = false;
    }

    public String f() {
        return this.K;
    }

    public List<Poi> g() {
        return this.L;
    }

    public PoiRegion h() {
        return this.M;
    }

    public void i() {
        if (this.F) {
            h(null);
            this.F = false;
        }
    }

    public boolean j() {
        return this.f11498h0;
    }

    public void k() {
        this.f11505v = null;
    }

    private void c(Message message) {
        if (!com.baidu.location.e.i.c(com.baidu.location.f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            d.a().a(bDLocation);
            return;
        }
        if (com.baidu.location.e.i.b()) {
            LogInstrumentation.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            f11490r = true;
        }
        com.baidu.location.c.e.a().a(com.baidu.location.f.getServiceContext());
        int iD = d.a().d(message);
        if (iD == 1) {
            d(message);
            return;
        }
        if (iD == 2) {
            if (com.baidu.location.c.f.a().j()) {
                e(message);
            }
        } else {
            if (iD != 3 && iD != 4) {
                throw new IllegalArgumentException(String.format("this type %d is illegal", Integer.valueOf(iD)));
            }
            g(message);
        }
    }

    private void d(Message message) {
        if (com.baidu.location.c.f.a().j()) {
            e(message);
            w.a().c();
        } else {
            g(message);
            w.a().b();
        }
    }

    private void e(Message message) {
        BDLocation bDLocation = new BDLocation(com.baidu.location.c.f.a().f());
        Location locationG = com.baidu.location.c.f.a().g();
        if (locationG != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationG.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationG != null) {
            bDLocation.setExtrainfo(locationG.getExtras());
        }
        if (com.baidu.location.e.i.d.equals("all") || com.baidu.location.e.i.f || com.baidu.location.e.i.h) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.O, this.N, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.I;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.K;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.L;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.M;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.P = true;
                g(null);
            }
        }
        this.f11505v = bDLocation;
        this.f11506w = null;
        d(bDLocation);
    }

    private void f(Message message) {
        c cVar;
        if (!com.baidu.location.c.h.a().k()) {
            h(message);
            return;
        }
        this.F = true;
        if (this.Z == null) {
            this.Z = new c(this, null);
        }
        if (this.f11491a0 && (cVar = this.Z) != null) {
            this.W.removeCallbacks(cVar);
        }
        this.W.postDelayed(this.Z, 3500L);
        this.f11491a0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Message message) {
        this.f11492b0 = 0;
        if (!this.D) {
            f(message);
            this.R = SystemClock.uptimeMillis();
            return;
        }
        this.f11492b0 = 1;
        this.R = SystemClock.uptimeMillis();
        if (com.baidu.location.c.h.a().b(com.baidu.location.e.i.D)) {
            f(message);
        } else {
            h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    public void h(Message message) {
        Location locationC;
        boolean zA;
        String str;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.G;
        if (!this.E || jCurrentTimeMillis2 > 12000) {
            if (System.currentTimeMillis() - this.G > 0 && System.currentTimeMillis() - this.G < 1000) {
                if (this.f11505v != null) {
                    d.a().a(this.f11505v);
                }
                n();
                return;
            }
            this.E = true;
            this.f11502s = a(this.f11509z, this.A);
            boolean zA2 = a(this.f11508y);
            boolean zH = com.baidu.location.e.i.h(com.baidu.location.f.getServiceContext());
            if (zH) {
                locationC = com.baidu.location.c.e.a().c();
                zA = com.baidu.location.c.e.a().a(this.f11507x, locationC);
            } else {
                locationC = null;
                zA = false;
            }
            if (!zA2 && !this.f11502s && this.f11505v != null && !this.P && !com.baidu.location.c.h.a().m() && !zA) {
                if (this.f11506w != null && System.currentTimeMillis() - this.H > 30000) {
                    this.f11505v = this.f11506w;
                    this.f11506w = null;
                }
                if (w.a().d()) {
                    this.f11505v.setDirection(w.a().e());
                }
                if (this.f11505v.getLocType() == 62) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.f11493c0;
                    if (jCurrentTimeMillis <= 0) {
                        jCurrentTimeMillis = 0;
                    }
                } else {
                    jCurrentTimeMillis = 0;
                }
                if (this.f11505v.getLocType() == 61 || this.f11505v.getLocType() == 161 || this.f11505v.getLocType() == 160 || (this.f11505v.getLocType() == 62 && jCurrentTimeMillis < 15000)) {
                    d.a().a(this.f11505v);
                    n();
                    return;
                }
            }
            this.G = System.currentTimeMillis();
            String strA = a((String) null);
            this.Y = false;
            if (strA == null) {
                this.Y = true;
                this.f11493c0 = System.currentTimeMillis();
                String[] strArrM = new String[2];
                try {
                    strArrM = m();
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - this.Q > 60000) {
                    this.Q = jCurrentTimeMillis3;
                }
                String strO = com.baidu.location.c.h.a().o();
                if (strO != null) {
                    str = strO + b() + strArrM[0];
                } else {
                    str = "" + b() + strArrM[0];
                }
                if (this.f11442c != null && com.baidu.location.c.h.a().b(this.f11442c) != null) {
                    str = com.baidu.location.c.h.a().b(this.f11442c) + str;
                }
                String strA2 = com.baidu.location.e.c.a().a(true);
                if (strA2 != null) {
                    str = str + strA2;
                }
            } else {
                str = strA + com.baidu.location.e.i.d(com.baidu.location.f.getServiceContext());
            }
            String strB = com.baidu.location.a.a.a().b();
            if (strB != null) {
                str = str + "&ak=" + strB + "&aks=lbs_locsdk";
            }
            if (zH) {
                String strB2 = com.baidu.location.c.e.a().b(locationC);
                if (strB2 != null) {
                    str = str + strB2 + "&per_c=1";
                }
                this.f11507x = locationC;
            }
            if (this.f11504u != null) {
                str = str + this.f11504u;
                this.f11504u = null;
            }
            String str2 = (str + g.a().c()) + "&cnloc=" + n.a().b();
            long jB = this.f11441b != null ? com.baidu.location.c.h.a().b(this.f11441b) : 0L;
            if (str2.length() > com.baidu.location.e.i.a0) {
                String[] strArrSplit = str2.split("&cl_list=");
                if (strArrSplit.length == 2) {
                    String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                    if (strArrSplit2.length == 2) {
                        str2 = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                    } else {
                        str2 = strArrSplit[0] + "&cl_list=null";
                    }
                }
            }
            this.f11503t.a(str2, jB);
            this.f11509z = this.f11442c;
            this.A = this.f11443d;
            this.f11508y = this.f11441b;
            if (this.D) {
                this.D = false;
                if (com.baidu.location.c.h.a().l() && message != null) {
                    d.a().e(message);
                }
            }
            int i6 = this.f11492b0;
            if (i6 > 0) {
                if (i6 == 2) {
                    com.baidu.location.c.h.a().k();
                }
                this.f11492b0 = 0;
            }
        }
    }

    @Override // com.baidu.location.b.o
    public void a() {
        b bVar = this.S;
        if (bVar != null && this.T) {
            this.T = false;
            this.W.removeCallbacks(bVar);
        }
        if (com.baidu.location.c.f.a().j()) {
            BDLocation bDLocation = new BDLocation(com.baidu.location.c.f.a().f());
            Location locationG = com.baidu.location.c.f.a().g();
            if (locationG != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationG.getProvider())) {
                bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationG != null) {
                bDLocation.setExtrainfo(locationG.getExtras());
            }
            if (com.baidu.location.e.i.d.equals("all") || com.baidu.location.e.i.f || com.baidu.location.e.i.h) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.O, this.N, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.I;
                    if (address != null) {
                        bDLocation.setAddr(address);
                    }
                    String str = this.K;
                    if (str != null) {
                        bDLocation.setLocationDescribe(str);
                    }
                    List<Poi> list = this.L;
                    if (list != null) {
                        bDLocation.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.M;
                    if (poiRegion != null) {
                        bDLocation.setPoiRegion(poiRegion);
                    }
                }
            }
            d.a().a(bDLocation);
        } else {
            if (this.U) {
                n();
                return;
            }
            if (this.f11502s || this.f11505v == null) {
                BDLocation bDLocation2 = new BDLocation();
                bDLocation2.setLocType(63);
                this.f11505v = null;
                d.a().a(bDLocation2);
            } else {
                d.a().a(this.f11505v);
            }
            this.f11506w = null;
        }
        n();
    }

    public void b(BDLocation bDLocation) {
        h hVarA;
        int i6;
        String str;
        String strN;
        BDLocation bDLocation2;
        String str2;
        new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.I = address;
            if (address != null && (str2 = address.cityCode) != null) {
                f11489q = str2;
                this.J = System.currentTimeMillis();
            }
            this.N = bDLocation.getLongitude();
            this.O = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.K = bDLocation.getLocationDescribe();
            this.N = bDLocation.getLongitude();
            this.O = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.L = bDLocation.getPoiList();
            this.N = bDLocation.getLongitude();
            this.O = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.M = bDLocation.getPoiRegion();
            this.N = bDLocation.getLongitude();
            this.O = bDLocation.getLatitude();
        }
        boolean z6 = false;
        if (com.baidu.location.c.f.a().j()) {
            BDLocation bDLocation3 = new BDLocation(com.baidu.location.c.f.a().f());
            Location locationG = com.baidu.location.c.f.a().g();
            if (locationG != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationG.getProvider())) {
                bDLocation3.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationG != null) {
                bDLocation3.setExtrainfo(locationG.getExtras());
            }
            if (com.baidu.location.e.i.d.equals("all") || com.baidu.location.e.i.f || com.baidu.location.e.i.h) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.O, this.N, bDLocation3.getLatitude(), bDLocation3.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.I;
                    if (address2 != null) {
                        bDLocation3.setAddr(address2);
                    }
                    String str3 = this.K;
                    if (str3 != null) {
                        bDLocation3.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.L;
                    if (list != null) {
                        bDLocation3.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.M;
                    if (poiRegion != null) {
                        bDLocation3.setPoiRegion(poiRegion);
                    }
                }
            }
            d(bDLocation3);
        } else {
            if (this.U) {
                float[] fArr2 = new float[2];
                BDLocation bDLocation4 = this.f11505v;
                if (bDLocation4 != null) {
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f11505v.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
                }
                if (fArr2[0] > 10.0f) {
                    this.f11505v = bDLocation;
                    if (!this.V) {
                        this.V = false;
                        d.a().a(bDLocation);
                    }
                } else if (bDLocation.getUserIndoorState() > -1) {
                    this.f11505v = bDLocation;
                    d.a().a(bDLocation);
                }
                n();
                return;
            }
            if (bDLocation.getLocType() == 167) {
                h.a().a(BDLocation.TypeServerError, 8, "NetWork location failed because baidu location service can not caculate the location!");
            } else if (bDLocation.getLocType() == 161) {
                int iB = com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext());
                if (iB == 0 || iB == 2) {
                    h.a().a(BDLocation.TypeNetWorkLocation, 1, "NetWork location successful, open gps will be better!");
                } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strN = com.baidu.location.c.h.a().n()) != null && !strN.equals("&wifio=1")) {
                    h.a().a(BDLocation.TypeNetWorkLocation, 2, "NetWork location successful, open wifi will be better!");
                }
            } else {
                int locType = bDLocation.getLocType();
                int i7 = BDLocation.TypeCoarseLocation;
                if (locType == 160) {
                    hVarA = h.a();
                    i6 = 10;
                    str = "Coarse location successful, open Accurately locate permission will be better!";
                } else if (com.baidu.location.e.i.h(com.baidu.location.f.getServiceContext())) {
                    i7 = 62;
                    if (bDLocation.getLocType() == 62) {
                        hVarA = h.a();
                        i6 = 11;
                        str = "Coarse location failed because we can not get any loc result";
                    }
                }
                hVarA.a(i7, i6, str);
            }
            this.f11506w = null;
            if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.f11505v) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.f11505v.getNetworkLocationType()) && System.currentTimeMillis() - this.H < 30000) {
                this.f11506w = bDLocation;
                z6 = true;
            }
            d dVarA = d.a();
            if (z6) {
                dVarA.a(this.f11505v);
            } else {
                dVarA.a(bDLocation);
                this.H = System.currentTimeMillis();
            }
            if (!com.baidu.location.e.i.a(bDLocation)) {
                this.f11505v = null;
            } else if (!z6) {
                this.f11505v = bDLocation;
            }
            int iA = com.baidu.location.e.i.a(o.f11440a, "ssid\":\"", "\"");
            if (iA == Integer.MIN_VALUE || this.f11508y == null) {
                this.f11504u = null;
            } else {
                this.f11504u = com.baidu.location.c.h.a().a(iA, this.f11508y);
            }
            com.baidu.location.c.h.a().l();
        }
        n();
    }

    private void d(BDLocation bDLocation) {
        if (com.baidu.location.e.i.k || bDLocation.getMockGpsStrategy() <= 0) {
            d.a().a(bDLocation);
        } else {
            d.a().c(bDLocation);
        }
    }

    private void e(BDLocation bDLocation) {
        this.f11498h0 = bDLocation != null && bDLocation.isInIndoorPark();
    }

    @Override // com.baidu.location.b.o
    public void a(Message message) {
        b bVar = this.S;
        if (bVar != null && this.T) {
            this.T = false;
            this.W.removeCallbacks(bVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i6 = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            b(bDLocation.getTraffic());
            e(bDLocation);
            if (i6 == 1) {
                g.a().a(bDLocation, BDLocation.BDLOCATION_COOR_TYPE_GCJ02, null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.Y) {
            bDLocation.setLocType(62);
        }
        if (!this.f11494d0 && bDLocation != null && bDLocation.getLocType() == 161) {
            String cityCode = bDLocation.getCityCode();
            if (!TextUtils.isEmpty(cityCode)) {
                u.a().b("mapcity", cityCode);
                e.b().a(cityCode);
                this.f11494d0 = true;
            }
        }
        if (bDLocation != null) {
            n.a().a(bDLocation);
        }
        b(bDLocation);
    }

    public void c(BDLocation bDLocation) {
        this.f11505v = new BDLocation(bDLocation);
    }

    private void b(String str) {
        this.f11497g0 = str != null && "subway".equals(str.toLowerCase());
    }

    private boolean a(com.baidu.location.c.b bVar, com.baidu.location.c.b bVar2) {
        if (bVar2 == bVar) {
            return false;
        }
        if (bVar2 == null || bVar == null) {
            return true;
        }
        return true ^ bVar.a(bVar2);
    }

    private boolean a(com.baidu.location.c.b bVar, HashSet<String> hashSet) {
        com.baidu.location.c.b bVarF = com.baidu.location.c.h.a().f();
        this.f11442c = bVarF;
        boolean zA = a(bVar, bVarF);
        if (com.baidu.location.e.i.T == 0) {
            return zA;
        }
        boolean z6 = zA || com.baidu.location.c.h.a().a(bVar, this.f11442c);
        HashSet<String> hashSetC = com.baidu.location.c.h.a().c(this.f11442c);
        this.f11443d = hashSetC;
        return z6 || a(hashSet, hashSetC);
    }

    private boolean a(com.baidu.location.c.m mVar) {
        com.baidu.location.c.m mVarR = com.baidu.location.c.h.a().r();
        this.f11441b = mVarR;
        if (mVar == mVarR) {
            return false;
        }
        if (mVarR == null || mVar == null) {
            return true;
        }
        return !com.baidu.location.c.h.a().a(this.f11441b, mVar, com.baidu.location.e.i.N);
    }

    private boolean a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i6++;
            }
        }
        return ((float) i6) < ((float) size) * com.baidu.location.e.i.U;
    }
}
