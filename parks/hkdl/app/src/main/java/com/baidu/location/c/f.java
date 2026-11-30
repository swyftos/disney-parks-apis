package com.baidu.location.c;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssMeasurementsEvent;
import android.location.GnssNavigationMessage;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.b0;
import com.baidu.location.b.r;
import com.baidu.location.b.x;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.license.LicenseCode;
import com.baidu.platform.comapi.location.CoordinateType;
import com.baidu.platform.comapi.map.MapController;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class f {
    private static f a = null;
    private static Location b = null;
    private static int c = -1;
    public static int d = 0;
    private static int e = 0;
    private static int f = 0;
    private static int g = 0;
    private static int h = 0;
    private static int i = 0;
    private static int j = 0;
    private static int k = 0;
    private static int l = 0;
    private static int m = 0;
    private static long n = 0;
    private static String o = null;
    private static double p = 100.0d;
    public static String q = "";
    public static String r = "";
    private static float s = -1.0f;
    private static final Lock t = new ReentrantLock();
    private d A;
    private boolean B;
    private boolean D;
    private b W;
    private BDLocation q0;
    private Context u;
    private String u0;
    private Location w;
    private GpsStatus z;
    private LocationManager v = null;
    private g x = null;
    private i y = null;
    private e C = null;
    private GpsStatus.NmeaListener E = null;
    private OnNmeaMessageListener F = null;
    private long G = 0;
    private boolean H = false;
    private boolean I = false;
    private String J = null;
    private boolean K = false;
    private long L = 0;
    private long M = 0;
    private double N = -1.0d;
    private double O = 0.0d;
    private double P = 0.0d;
    private long Q = 0;
    private long R = 0;
    private long S = 0;
    private HandlerC0079f T = null;
    private long U = 0;
    private long V = 0;
    private c X = null;
    public ArrayList<ArrayList<Float>> Y = new ArrayList<>();
    private ArrayList<ArrayList<Float>> Z = new ArrayList<>();
    private ArrayList<ArrayList<Float>> a0 = new ArrayList<>();
    private ArrayList<ArrayList<Float>> b0 = new ArrayList<>();
    private ArrayList<ArrayList<Float>> c0 = new ArrayList<>();
    private ArrayList<ArrayList<Float>> d0 = new ArrayList<>();
    private ArrayList<ArrayList<Float>> e0 = new ArrayList<>();
    private ArrayList<ArrayList<Float>> f0 = new ArrayList<>();
    private String g0 = null;
    private long h0 = 0;
    private ArrayList<Integer> i0 = new ArrayList<>();
    private final LinkedHashMap<String, Float> j0 = new LinkedHashMap<>();
    private long k0 = 0;
    private String l0 = null;
    private String m0 = null;
    private long n0 = 0;
    private long o0 = -1;
    private long p0 = -1;
    private boolean r0 = false;
    private boolean s0 = false;
    private long t0 = 0;
    private long v0 = 0;
    private boolean w0 = false;
    private boolean x0 = false;
    private boolean y0 = false;
    private StringBuilder z0 = new StringBuilder();
    private String A0 = "";
    private long B0 = -1;
    private long C0 = 0;
    private long D0 = 0;
    private boolean E0 = false;
    private long F0 = 0;
    private long G0 = 0;
    private long H0 = 0;
    private long I0 = 0;
    public long J0 = 0;

    class a implements OnNmeaMessageListener {
        a() {
        }

        @Override // android.location.OnNmeaMessageListener
        public void onNmeaMessage(String str, long j) {
            if (f.this.T != null) {
                f.this.T.sendMessage(f.this.T.obtainMessage(5, str));
            }
        }
    }

    @TargetApi(24)
    private class b extends GnssMeasurementsEvent.Callback {
    }

    @TargetApi(24)
    private class c extends GnssNavigationMessage.Callback {
        public int a;

        private c() {
            this.a = 0;
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onGnssNavigationMessageReceived(GnssNavigationMessage gnssNavigationMessage) {
            if (f.this.S != 0) {
                com.baidu.location.b.b.a().a(gnssNavigationMessage, f.this.S);
            } else {
                com.baidu.location.b.b.a().a(gnssNavigationMessage, System.currentTimeMillis() / 1000);
            }
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onStatusChanged(int i) {
            this.a = i;
        }

        /* synthetic */ c(f fVar, a aVar) {
            this();
        }
    }

    @TargetApi(24)
    private class d extends GnssStatus.Callback {
        private d() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i) {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (f.this.v == null || gnssStatus == null) {
                return;
            }
            f.this.V = System.currentTimeMillis();
            int satelliteCount = gnssStatus.getSatelliteCount();
            f.this.c0.clear();
            f.this.d0.clear();
            f.this.e0.clear();
            f.this.f0.clear();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < satelliteCount; i4++) {
                i++;
                ArrayList arrayList2 = new ArrayList();
                int constellationType = gnssStatus.getConstellationType(i4);
                arrayList2.add(Float.valueOf(gnssStatus.getAzimuthDegrees(i4)));
                arrayList2.add(Float.valueOf(gnssStatus.getElevationDegrees(i4)));
                arrayList2.add(Float.valueOf(gnssStatus.getCn0DbHz(i4)));
                if (gnssStatus.usedInFix(i4)) {
                    i2++;
                    arrayList2.add(fValueOf);
                    if (constellationType == 1) {
                        i3++;
                    }
                } else {
                    arrayList2.add(Float.valueOf(0.0f));
                }
                arrayList2.add(Float.valueOf(gnssStatus.getSvid(i4)));
                if (constellationType == 1) {
                    arrayList2.add(fValueOf);
                    arrayList = f.this.c0;
                } else {
                    if (constellationType == 5) {
                        arrayList2.add(Float.valueOf(2.0f));
                        f.this.d0.add(arrayList2);
                        f.this.C0 = System.currentTimeMillis();
                    } else if (constellationType == 3) {
                        arrayList2.add(Float.valueOf(3.0f));
                        arrayList = f.this.e0;
                    } else if (constellationType == 6) {
                        arrayList2.add(Float.valueOf(4.0f));
                        arrayList = f.this.f0;
                    }
                }
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(f.this.c0);
            arrayList3.addAll(f.this.d0);
            arrayList3.addAll(f.this.e0);
            arrayList3.addAll(f.this.f0);
            f.this.b((ArrayList<ArrayList<Float>>) arrayList3);
            f fVar = f.this;
            fVar.Z = fVar.a(true, false, false, false, true, -1.0f);
            f fVar2 = f.this;
            f.q = fVar2.a((ArrayList<ArrayList<Float>>) fVar2.Z);
            f fVar3 = f.this;
            fVar3.a0 = fVar3.a(true, true, true, true, true, -1.0f);
            f fVar4 = f.this;
            fVar4.b0 = fVar4.a(true, true, true, true, false, -1.0f);
            f fVar5 = f.this;
            f.r = fVar5.a((ArrayList<ArrayList<Float>>) fVar5.b0);
            if (com.baidu.location.b.e.b().u2 == 1) {
                com.baidu.location.b.j.a().a(f.this.b0);
            }
            f.d = i2;
            int unused = f.e = i3;
            int unused2 = f.m = i;
            long unused3 = f.n = System.currentTimeMillis();
            f fVar6 = f.this;
            int unused4 = f.f = fVar6.a((ArrayList<ArrayList<Float>>) fVar6.e0, true, -1.0f).size();
            f fVar7 = f.this;
            int unused5 = f.g = fVar7.a((ArrayList<ArrayList<Float>>) fVar7.f0, true, -1.0f).size();
            f fVar8 = f.this;
            int unused6 = f.h = fVar8.a((ArrayList<ArrayList<Float>>) fVar8.d0, true, -1.0f).size();
            f fVar9 = f.this;
            int unused7 = f.i = fVar9.a((ArrayList<ArrayList<Float>>) fVar9.c0, false, -1.0f).size();
            f fVar10 = f.this;
            int unused8 = f.j = fVar10.a((ArrayList<ArrayList<Float>>) fVar10.e0, false, -1.0f).size();
            f fVar11 = f.this;
            int unused9 = f.k = fVar11.a((ArrayList<ArrayList<Float>>) fVar11.f0, false, -1.0f).size();
            f fVar12 = f.this;
            int unused10 = f.l = fVar12.a((ArrayList<ArrayList<Float>>) fVar12.d0, false, -1.0f).size();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            f.this.e((Location) null);
            f.this.b(false);
            f.d = 0;
            int unused = f.e = 0;
            int unused2 = f.f = 0;
            int unused3 = f.g = 0;
            int unused4 = f.h = 0;
            int unused5 = f.i = 0;
            int unused6 = f.j = 0;
            int unused7 = f.k = 0;
            int unused8 = f.l = 0;
            int unused9 = f.m = 0;
            int unused10 = f.c = -1;
            Location unused11 = f.b = null;
        }

        /* synthetic */ d(f fVar, a aVar) {
            this();
        }
    }

    private class e implements GpsStatus.Listener {
        private long a;

        private e() {
            this.a = 0L;
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (f.this.v == null) {
                return;
            }
            int i2 = 0;
            if (i == 2) {
                f.this.e((Location) null);
                f.this.b(false);
                f.d = 0;
                int unused = f.e = 0;
                int unused2 = f.f = 0;
                int unused3 = f.g = 0;
                int unused4 = f.h = 0;
                return;
            }
            if (i == 4 && f.this.I) {
                try {
                    if (f.this.z == null) {
                        f fVar = f.this;
                        fVar.z = fVar.v.getGpsStatus(null);
                    } else {
                        f.this.v.getGpsStatus(f.this.z);
                    }
                    f.this.V = System.currentTimeMillis();
                    f.this.c0.clear();
                    f.this.d0.clear();
                    f.this.e0.clear();
                    f.this.f0.clear();
                    int i3 = 0;
                    for (GpsSatellite gpsSatellite : f.this.z.getSatellites()) {
                        ArrayList arrayList2 = new ArrayList();
                        int prn = gpsSatellite.getPrn();
                        arrayList2.add(Float.valueOf(gpsSatellite.getAzimuth()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getElevation()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getSnr()));
                        if (gpsSatellite.usedInFix()) {
                            i2++;
                            arrayList2.add(fValueOf);
                            if (prn >= 1 && prn <= 32) {
                                i3++;
                            }
                        } else {
                            arrayList2.add(Float.valueOf(0.0f));
                        }
                        arrayList2.add(Float.valueOf(prn));
                        if (prn >= 1 && prn <= 32) {
                            arrayList2.add(fValueOf);
                            arrayList = f.this.c0;
                        } else if (prn >= 201 && prn <= 261) {
                            arrayList2.add(Float.valueOf(2.0f));
                            arrayList = f.this.d0;
                        } else if (prn >= 65 && prn <= 96) {
                            arrayList2.add(Float.valueOf(3.0f));
                            arrayList = f.this.e0;
                        } else if (prn >= 301 && prn <= 336) {
                            arrayList2.add(Float.valueOf(4.0f));
                            arrayList = f.this.f0;
                        }
                        arrayList.add(arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(f.this.c0);
                    arrayList3.addAll(f.this.d0);
                    arrayList3.addAll(f.this.e0);
                    arrayList3.addAll(f.this.f0);
                    f.this.b((ArrayList<ArrayList<Float>>) arrayList3);
                    f fVar2 = f.this;
                    fVar2.Z = fVar2.a(true, false, false, false, true, -1.0f);
                    f fVar3 = f.this;
                    f.q = fVar3.a((ArrayList<ArrayList<Float>>) fVar3.Z);
                    f fVar4 = f.this;
                    fVar4.a0 = fVar4.a(true, true, true, true, true, -1.0f);
                    f fVar5 = f.this;
                    fVar5.b0 = fVar5.a(true, true, true, true, false, -1.0f);
                    f fVar6 = f.this;
                    f.r = fVar6.a((ArrayList<ArrayList<Float>>) fVar6.b0);
                    if (com.baidu.location.b.e.b().u2 == 1) {
                        com.baidu.location.b.j.a().a(f.this.b0);
                    }
                    if (i3 > 0) {
                        int unused5 = f.e = i3;
                    }
                    if (i2 > 0 || System.currentTimeMillis() - this.a > 100) {
                        this.a = System.currentTimeMillis();
                        f.d = i2;
                    }
                    long unused6 = f.n = System.currentTimeMillis();
                } catch (Exception unused7) {
                }
            }
        }

        /* synthetic */ e(f fVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.f$f, reason: collision with other inner class name */
    private static class HandlerC0079f extends Handler {
        WeakReference<f> a;
        f b;

        HandlerC0079f(f fVar) {
            this.a = new WeakReference<>(fVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                f fVar = this.a.get();
                this.b = fVar;
                if (fVar == null) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Location location = (Location) message.obj;
                    this.b.a(location, com.baidu.location.b.e.b().u2 == 1 ? com.baidu.location.b.j.a().a(location) : -1);
                } else if (i == 3) {
                    fVar.a("&og=1", (Location) message.obj);
                } else if (i == 4) {
                    fVar.a("&og=2", (Location) message.obj);
                } else {
                    if (i != 5) {
                        return;
                    }
                    fVar.a((String) message.obj);
                }
            }
        }
    }

    private class g implements LocationListener {
        private g() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null && com.baidu.location.e.i.e == 4) {
                return;
            }
            if (com.baidu.location.e.i.h(com.baidu.location.f.getServiceContext())) {
                com.baidu.location.c.e.a().a(location);
                return;
            }
            if (!com.baidu.location.e.i.a(location) && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d) {
                f.this.S = location.getTime() / 1000;
                f.this.o0 = System.currentTimeMillis();
                if (f.this.R != 0) {
                    f.this.Q = System.currentTimeMillis() - f.this.R;
                }
                f.this.R = System.currentTimeMillis();
                int i = f.d;
                if (i == 0) {
                    try {
                        i = location.getExtras().getInt("satellites");
                    } catch (Exception unused) {
                    }
                }
                if (i == 0 || r.c().j()) {
                    long unused2 = f.this.V;
                }
                f.this.b(true);
                f.this.e(location);
                f.this.H = false;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            f.this.e((Location) null);
            f.this.b(false);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            if (i == 0) {
                f.this.e((Location) null);
                f.this.b(false);
            } else if (i != 1) {
                if (i != 2) {
                    return;
                }
                f.this.H = false;
            } else {
                f.this.G = System.currentTimeMillis();
                f.this.H = true;
                f.this.b(false);
            }
        }

        /* synthetic */ g(f fVar, a aVar) {
            this();
        }
    }

    private class h implements GpsStatus.NmeaListener {
        private h() {
        }

        @Override // android.location.GpsStatus.NmeaListener
        public void onNmeaReceived(long j, String str) {
            if (f.this.T != null) {
                f.this.T.sendMessage(f.this.T.obtainMessage(5, str));
            }
        }

        /* synthetic */ h(f fVar, a aVar) {
            this();
        }
    }

    private class i implements LocationListener {
        private long a;

        private i() {
            this.a = 0L;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (!(f.this.I && com.baidu.location.e.i.e == 4) && location != null && TextUtils.equals(location.getProvider(), "gps") && System.currentTimeMillis() - this.a >= 10000 && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d && b0.a(location, false)) {
                this.a = System.currentTimeMillis();
                if (f.this.T != null) {
                    f.this.J0 = System.currentTimeMillis();
                    f.this.T.sendMessage(f.this.T.obtainMessage(4, location));
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        /* synthetic */ i(f fVar, a aVar) {
            this();
        }
    }

    private f() {
        this.B = false;
        this.D = false;
        this.u0 = null;
        try {
            Class.forName("android.location.GnssStatus");
            this.B = true;
        } catch (ClassNotFoundException unused) {
            this.B = false;
        }
        try {
            this.u0 = Build.MANUFACTURER;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.D = false;
    }

    public static String l() {
        long jCurrentTimeMillis = System.currentTimeMillis() - n;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis >= 3000) {
            return null;
        }
        return String.format(Locale.US, "&gsvn=%d&gsfn=%d", Integer.valueOf(m), Integer.valueOf(d));
    }

    private int f(Location location) {
        if (location == null) {
            return 0;
        }
        try {
            if (location.isFromMockProvider()) {
                return 100;
            }
            if (Math.abs(this.o0 - this.p0) >= 3000) {
                this.p0 = -1L;
                this.s0 = false;
                this.r0 = false;
                this.q0 = null;
            } else if (this.q0 == null) {
                if (!this.r0) {
                    return LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION;
                }
                if (this.s0) {
                    return UIMsg.MsgDefine.RENDER_STATE_FIRST_FRAME;
                }
            } else if (!this.s0 && this.r0) {
                return 400;
            }
            if (this.o0 > 0 && this.p0 == -1) {
                return 500;
            }
        } catch (Error | Exception unused) {
        }
        return 0;
    }

    public BDLocation h() {
        if (this.q0 != null && Math.abs(System.currentTimeMillis() - this.p0) <= 3000) {
            return this.q0;
        }
        return null;
    }

    public synchronized String m() {
        String str;
        str = "-2";
        try {
            try {
                if (Math.abs(System.currentTimeMillis() - this.h0) < 3000) {
                    str = this.g0;
                    if (str == null) {
                        str = "0";
                    }
                } else {
                    str = "-1";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return "&gnsf=" + str;
    }

    public static String b(Location location) {
        String strA = a(location);
        if (strA == null) {
            return strA;
        }
        return strA + "&g_tp=0";
    }

    public Location g() {
        if (this.w != null && Math.abs(System.currentTimeMillis() - this.w.getTime()) <= 60000) {
            return this.w;
        }
        return null;
    }

    public boolean i() {
        try {
            if (d == 0) {
                try {
                    this.w.getExtras().getInt("satellites");
                } catch (Exception unused) {
                }
            }
            Location location = this.w;
            return (location == null || location.getLatitude() == 0.0d || this.w.getLongitude() == 0.0d) ? false : true;
        } catch (Exception unused2) {
            Location location2 = this.w;
            return (location2 == null || location2.getLatitude() == 0.0d || this.w.getLongitude() == 0.0d) ? false : true;
        }
    }

    public boolean j() {
        if (!i() || com.baidu.location.e.i.h(com.baidu.location.f.getServiceContext()) || System.currentTimeMillis() - this.L > 10000) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.H || jCurrentTimeMillis - this.G >= 3000) {
            return this.K;
        }
        return true;
    }

    public boolean k() {
        return this.E0;
    }

    public static String c(Location location) {
        String strA = a(location);
        if (strA == null) {
            return strA;
        }
        return strA + o;
    }

    public static synchronized f a() {
        try {
            if (a == null) {
                a = new f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }

    public synchronized void b() {
        if (com.baidu.location.f.isServing) {
            Context serviceContext = com.baidu.location.f.getServiceContext();
            this.u = serviceContext;
            try {
                this.v = (LocationManager) serviceContext.getSystemService(MapController.LOCATION_LAYER_TAG);
            } catch (Exception unused) {
            }
            this.T = new HandlerC0079f(this);
        }
    }

    public synchronized void e() {
        d();
        if (this.v == null) {
            return;
        }
        try {
            HandlerC0079f handlerC0079f = this.T;
            if (handlerC0079f != null) {
                handlerC0079f.removeCallbacksAndMessages(null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.v = null;
        if (com.baidu.location.b.e.b().u2 == 1 && com.baidu.location.b.j.a().b()) {
            com.baidu.location.b.j.a().c();
        }
    }

    public String f() {
        boolean z;
        if (this.w == null) {
            return null;
        }
        String str = "{\"result\":{\"time\":\"" + com.baidu.location.e.i.a() + "\",\"error\":\"61\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%d\",\"d\":\"%f\",\"s\":\"%f\",\"n\":\"%d\"";
        int accuracy = (int) (this.w.hasAccuracy() ? this.w.getAccuracy() : 10.0f);
        float speed = (float) (((double) this.w.getSpeed()) * 3.6d);
        if (!this.w.hasSpeed()) {
            speed = -1.0f;
        }
        double[] dArrCoorEncrypt = new double[2];
        if (com.baidu.location.e.f.a().a(this.w.getLongitude(), this.w.getLatitude())) {
            dArrCoorEncrypt = Jni.coorEncrypt(this.w.getLongitude(), this.w.getLatitude(), "gps2gcj");
            if (dArrCoorEncrypt[0] <= 0.0d && dArrCoorEncrypt[1] <= 0.0d) {
                dArrCoorEncrypt[0] = this.w.getLongitude();
                dArrCoorEncrypt[1] = this.w.getLatitude();
            }
            z = true;
        } else {
            dArrCoorEncrypt[0] = this.w.getLongitude();
            double latitude = this.w.getLatitude();
            dArrCoorEncrypt[1] = latitude;
            if (dArrCoorEncrypt[0] <= 0.0d && latitude <= 0.0d) {
                dArrCoorEncrypt[0] = this.w.getLongitude();
                dArrCoorEncrypt[1] = this.w.getLatitude();
            }
            z = false;
        }
        Locale locale = Locale.CHINA;
        String str2 = String.format(locale, str, Double.valueOf(dArrCoorEncrypt[0]), Double.valueOf(dArrCoorEncrypt[1]), Integer.valueOf(accuracy), Float.valueOf(this.w.getBearing()), Float.valueOf(speed), Integer.valueOf(d));
        if (!z) {
            str2 = str2 + ",\"in_cn\":\"0\"";
        }
        if (!com.baidu.location.e.i.k) {
            str2 = str2 + String.format(locale, ",\"is_mock\":%d", Integer.valueOf(f(this.w)));
        }
        if (this.w.hasAltitude()) {
            return str2 + String.format(locale, ",\"h\":%.2f}}", Double.valueOf(this.w.getAltitude()));
        }
        return str2 + "}}";
    }

    public static String a(Location location) {
        StringBuilder sb;
        if (location == null) {
            return null;
        }
        float speed = (float) (((double) location.getSpeed()) * 3.6d);
        if (!location.hasSpeed()) {
            speed = -1.0f;
        }
        int accuracy = (int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f);
        double altitude = location.hasAltitude() ? location.getAltitude() : 555.0d;
        float bearing = location.hasBearing() ? location.getBearing() : -1.0f;
        String str = s < -0.01f ? String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(d), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(d), Integer.valueOf(e), Integer.valueOf(f), Integer.valueOf(g), Integer.valueOf(h), Integer.valueOf(m), Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(k), Integer.valueOf(l), Double.valueOf(p)) : String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f&ll_bp=%.2f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(d), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(d), Integer.valueOf(e), Integer.valueOf(f), Integer.valueOf(g), Integer.valueOf(h), Integer.valueOf(m), Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(k), Integer.valueOf(l), Double.valueOf(p), Float.valueOf(s));
        try {
            if (c != 2 || b == null) {
                sb = new StringBuilder();
                sb.append(str);
                sb.append("&ll_fake=");
                sb.append(c);
            } else {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(String.format(Locale.CHINA, "&ll_fake=%d|%.5f|%.5f|%d", Integer.valueOf(c), Double.valueOf(b.getLongitude()), Double.valueOf(b.getLatitude()), Long.valueOf(b.getTime() / 1000)));
            }
            return sb.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        if (arrayList == null || arrayList.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder(100);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.c0);
            sb.append(com.baidu.location.e.d.g(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.f(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.a(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.h(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.b(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.c(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.e(arrayList2));
            sb.append("|");
            sb.append(com.baidu.location.e.d.d(arrayList2));
            string = sb.toString();
        }
        this.g0 = string;
        this.h0 = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Location location) {
        if (this.T == null || System.currentTimeMillis() - this.v0 <= 3000) {
            return;
        }
        this.T.sendMessage(this.T.obtainMessage(1, location));
    }

    public void c() {
        if (this.I) {
            return;
        }
        a aVar = null;
        try {
            if (!this.B) {
                e eVar = new e(this, aVar);
                this.C = eVar;
                this.v.addGpsStatusListener(eVar);
            } else if (com.baidu.location.e.i.a(this.u, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                d dVar = new d(this, aVar);
                this.A = dVar;
                this.v.registerGnssStatusCallback(dVar);
            }
            i iVar = new i(this, aVar);
            this.y = iVar;
            this.v.requestLocationUpdates("passive", 9000L, 0.0f, iVar);
        } catch (Exception unused) {
        }
        try {
            this.x = new g(this, aVar);
            try {
                if (com.baidu.location.e.i.a(this.u, "android.permission.ACCESS_LOCATION_EXTRA_COMMANDS") == 1) {
                    this.v.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
                }
            } catch (Exception unused2) {
            }
            if (com.baidu.location.e.i.a(this.u, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                this.v.requestLocationUpdates("gps", 1000L, 0.0f, this.x);
                this.E0 = true;
            }
            if (this.B && this.X == null && com.baidu.location.e.i.P == 1 && new Random().nextDouble() < com.baidu.location.e.i.O) {
                this.X = new c(this, aVar);
            }
            c cVar = this.X;
            if (cVar != null) {
                this.v.registerGnssNavigationMessageCallback(cVar);
            }
            this.U = System.currentTimeMillis();
            if (!com.baidu.location.e.i.k && com.baidu.location.e.i.j0 == 1) {
                a aVar2 = new a();
                this.F = aVar2;
                this.v.addNmeaListener(aVar2);
            }
            this.I = true;
        } catch (Exception unused3) {
        }
    }

    public void d() {
        d dVar;
        if (this.I) {
            LocationManager locationManager = this.v;
            if (locationManager != null) {
                try {
                    e eVar = this.C;
                    if (eVar != null) {
                        locationManager.removeGpsStatusListener(eVar);
                        this.C = null;
                    }
                    if (this.B && (dVar = this.A) != null) {
                        this.v.unregisterGnssStatusCallback(dVar);
                        this.A = null;
                    }
                    i iVar = this.y;
                    if (iVar != null) {
                        this.v.removeUpdates(iVar);
                        this.y = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    g gVar = this.x;
                    if (gVar != null) {
                        this.v.removeUpdates(gVar);
                        this.E0 = false;
                    }
                    OnNmeaMessageListener onNmeaMessageListener = this.F;
                    if (onNmeaMessageListener != null) {
                        this.v.removeNmeaListener(onNmeaMessageListener);
                    }
                    if (this.E != null) {
                        Class.forName("android.location.LocationManager").getMethod("removeNmeaListener", GpsStatus.NmeaListener.class).invoke(this.v, this.E);
                    }
                    c cVar = this.X;
                    if (cVar != null) {
                        this.v.unregisterGnssNavigationMessageCallback(cVar);
                    }
                    a(0);
                } catch (Exception unused2) {
                }
            }
            com.baidu.location.e.i.c = 0;
            com.baidu.location.e.i.n = 0;
            this.x = null;
            this.I = false;
            b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(ArrayList<ArrayList<Float>> arrayList) {
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() == 0) {
            return sb.toString();
        }
        boolean z = true;
        for (ArrayList<Float> arrayList2 : arrayList) {
            if (arrayList2.size() == 6) {
                if (z) {
                    z = false;
                } else {
                    sb.append("|");
                }
                sb.append(String.format("%.1f;", arrayList2.get(0)));
                sb.append(String.format("%.1f;", arrayList2.get(1)));
                sb.append(String.format("%.1f;", arrayList2.get(2)));
                sb.append(String.format("%.0f;", arrayList2.get(3)));
                sb.append(String.format("%.0f;", arrayList2.get(4)));
                sb.append(String.format("%.0f", arrayList2.get(5)));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        this.K = z;
        s = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<ArrayList<Float>> a(ArrayList<ArrayList<Float>> arrayList, boolean z, float f2) {
        ArrayList<ArrayList<Float>> arrayList2 = new ArrayList<>();
        if (arrayList.size() <= 40 && arrayList.size() != 0) {
            for (ArrayList<Float> arrayList3 : arrayList) {
                if (arrayList3.size() == 6) {
                    float fFloatValue = arrayList3.get(3).floatValue();
                    float fFloatValue2 = arrayList3.get(2).floatValue();
                    if (!z || fFloatValue >= 1.0f) {
                        if (f2 <= 0.0f || fFloatValue2 >= f2) {
                            arrayList2.add(arrayList3);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    private boolean b(String str) {
        String str2;
        int i2;
        if (str.indexOf("*") != -1 && str.indexOf("$") != -1 && str.indexOf("$") <= str.indexOf("*") && str.length() >= str.indexOf("*")) {
            byte[] bytes = str.substring(0, str.indexOf("*")).getBytes();
            if (bytes.length >= 2) {
                int i3 = bytes[1];
                for (int i4 = 2; i4 < bytes.length; i4++) {
                    i3 ^= bytes[i4];
                }
                str2 = String.format("%02x", Integer.valueOf(i3));
            } else {
                str2 = "";
            }
            int iIndexOf = str.indexOf("*");
            if (iIndexOf != -1 && str.length() >= (i2 = iIndexOf + 3) && str2.equalsIgnoreCase(str.substring(iIndexOf + 1, i2))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<ArrayList<Float>> a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f2) {
        ArrayList<ArrayList<Float>> arrayList = new ArrayList<>();
        if (z) {
            arrayList.addAll(a(this.c0, z5, f2));
        }
        if (z2) {
            arrayList.addAll(a(this.d0, z5, f2));
        }
        if (z3) {
            arrayList.addAll(a(this.e0, z5, f2));
        }
        if (z4) {
            arrayList.addAll(a(this.f0, z5, f2));
        }
        return arrayList;
    }

    public void a(int i2) {
        b bVar;
        LocationManager locationManager;
        if (i2 != 0) {
            if (i2 == 2) {
                this.y0 = false;
            } else if (i2 == 1) {
            }
            if (!this.x0 || this.y0 || !this.B || (bVar = this.W) == null || (locationManager = this.v) == null) {
                return;
            }
            try {
                locationManager.unregisterGnssMeasurementsCallback(bVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.w0 = false;
            return;
        }
        this.y0 = false;
        this.x0 = false;
        if (this.x0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location, int i2) {
        if (location == null) {
            this.w = null;
            return;
        }
        if (d == 0) {
            try {
                location.getExtras().getInt("satellites");
            } catch (Exception unused) {
            }
        }
        if (this.D && com.baidu.location.e.i.a(location.getSpeed(), 0.0f) && !com.baidu.location.e.i.a(this.O, 0.0d) && System.currentTimeMillis() - this.P < 2000.0d) {
            location.setSpeed((float) this.O);
        }
        Location location2 = new Location(location);
        this.L = System.currentTimeMillis();
        this.w = location;
        int i3 = d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.w.setTime(jCurrentTimeMillis);
        float speed = (float) (((double) this.w.getSpeed()) * 3.6d);
        if (!this.w.hasSpeed()) {
            speed = -1.0f;
        }
        if (i3 == 0) {
            try {
                i3 = this.w.getExtras().getInt("satellites");
            } catch (Exception unused2) {
            }
        }
        this.J = String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d", Double.valueOf(this.w.getLongitude()), Double.valueOf(this.w.getLatitude()), Float.valueOf(speed), Float.valueOf(this.w.getBearing()), Integer.valueOf(i3), Long.valueOf(jCurrentTimeMillis));
        if (this.w != null) {
            BDLocation bDLocation = new BDLocation(f());
            com.baidu.location.b.g.a().a(bDLocation, CoordinateType.GCJ02, this.w);
            Bundle extras = location.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt("sat_num", i3);
            if (Math.abs(System.currentTimeMillis() - this.C0) >= 3000) {
                extras.putBoolean("is_support_beidou", false);
            } else {
                extras.putBoolean("is_support_beidou", true);
            }
            bDLocation.setExtrainfo(extras);
            Location location3 = this.w;
            if (location3 != null && "bd_beidou".equals(location3.getProvider())) {
                bDLocation.setGnssProvider("bd_beidou");
            }
            a(bDLocation);
            if (d > 2 && b0.a(this.w, true) && "gps".equals(this.w.getProvider())) {
                boolean zJ = com.baidu.location.c.h.a().j();
                com.baidu.location.c.b bVarF = com.baidu.location.c.h.a().f();
                if (bVarF != null) {
                    x.a(new com.baidu.location.c.b(bVarF));
                }
                x.a(System.currentTimeMillis());
                x.a(new Location(this.w));
                x.a(com.baidu.location.b.d.a().c());
                x.b(com.baidu.location.b.g.a().c());
                if (!zJ) {
                    com.baidu.location.b.b.a().b();
                }
            }
        }
        if ("gps".equals(location2.getProvider())) {
            com.baidu.location.b.b.a().a(location2, d);
        }
    }

    public void a(BDLocation bDLocation) {
        if (com.baidu.location.e.i.k || f(this.w) <= 0) {
            com.baidu.location.b.d.a().d(bDLocation);
        } else {
            com.baidu.location.b.d.a().c(bDLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (TextUtils.isEmpty(str) || !b(str)) {
            return;
        }
        if (str.startsWith("$GPGGA,")) {
            a(str, 2, 4, 6);
        } else if (str.startsWith("$GPRMC,")) {
            a(str, 3, 5, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    private void a(String str, int i2, int i3, int i4) {
        if (TextUtils.isEmpty(str) || !b(str)) {
            return;
        }
        String[] strArrSplit = str.split(",");
        if (str.startsWith("$GPGGA,")) {
            if (strArrSplit.length < 7) {
                return;
            }
        } else if (str.startsWith("$GPRMC,") && strArrSplit.length < 6) {
            return;
        }
        if (TextUtils.isEmpty(strArrSplit[i2].trim()) || strArrSplit[i2].trim().length() <= 2) {
            this.q0 = null;
        } else {
            try {
                double dDoubleValue = Double.valueOf(strArrSplit[i2].substring(0, 2)).doubleValue() + (Double.valueOf(strArrSplit[i2].substring(2)).doubleValue() / 60.0d);
                if (this.q0 == null) {
                    this.q0 = new BDLocation();
                }
                this.q0.setLatitude(dDoubleValue);
            } catch (NumberFormatException unused) {
                this.s0 = true;
            }
        }
        if (this.q0 == null || TextUtils.isEmpty(strArrSplit[i3].trim()) || strArrSplit[i3].trim().length() <= 3) {
            this.q0 = null;
        } else {
            try {
                this.q0.setLongitude(Double.valueOf(strArrSplit[i3].substring(0, 3)).doubleValue() + (Double.valueOf(strArrSplit[i3].substring(3)).doubleValue() / 60.0d));
            } catch (NumberFormatException unused2) {
                this.s0 = true;
            }
        }
        if (!TextUtils.isEmpty(strArrSplit[i4].trim())) {
            if (i4 == 2) {
                if (TextUtils.equals(strArrSplit[i4], "V")) {
                    this.r0 = false;
                } else if (TextUtils.equals(strArrSplit[i4], "A")) {
                    this.r0 = true;
                }
            } else if (i4 == 6) {
                if (TextUtils.equals(strArrSplit[i4], "0")) {
                    this.r0 = false;
                } else {
                    this.r0 = true;
                }
            }
        }
        if (this.q0 != null) {
            this.s0 = false;
        }
        this.p0 = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Location location) {
        if (location == null) {
            return;
        }
        String str2 = str + com.baidu.location.b.d.a().c();
        boolean zJ = com.baidu.location.c.h.a().j();
        com.baidu.location.c.b bVarF = com.baidu.location.c.h.a().f();
        if (bVarF != null) {
            x.a(new com.baidu.location.c.b(bVarF));
        }
        x.a(System.currentTimeMillis());
        x.a(new Location(location));
        x.a(str2);
        x.b(com.baidu.location.b.g.a().c());
        if (zJ) {
            return;
        }
        b0.a(x.c(), (m) null, x.d(), str2, x.e());
    }

    public void a(boolean z) {
        if (z) {
            c();
        } else {
            d();
        }
    }

    public static boolean a(Location location, Location location2, boolean z) {
        if (location == location2) {
            return false;
        }
        if (location == null || location2 == null) {
            return true;
        }
        float speed = location2.getSpeed();
        if (z && ((com.baidu.location.e.i.n == 3 || !com.baidu.location.e.f.a().a(location2.getLongitude(), location2.getLatitude())) && speed < 5.0f)) {
            return true;
        }
        float fDistanceTo = location2.distanceTo(location);
        if (speed > com.baidu.location.e.i.q) {
            return fDistanceTo > com.baidu.location.e.i.s;
        }
        if (speed > com.baidu.location.e.i.p) {
            return fDistanceTo > com.baidu.location.e.i.r;
        }
        return fDistanceTo > 5.0f;
    }
}
