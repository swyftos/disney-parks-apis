package com.baidu.location.b;

import android.content.Intent;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.LruCache;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationConst;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f11148a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f11149b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<b> f11150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f11154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BDLocation f11155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BDLocation f11156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Object f11157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private LruCache<String, JSONObject> f11159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f11160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f11161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f11162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String[] f11163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f11164q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BDLocation f11165r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11167t;

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Messenger f11169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LocationClientOption f11170c = new LocationClientOption();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11171d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11172e;

        public b(Message message) {
            this.f11168a = null;
            this.f11169b = null;
            this.f11172e = 1;
            this.f11169b = message.replyTo;
            this.f11172e = message.arg1;
            this.f11168a = message.getData().getString("packName");
            this.f11170c.prodName = message.getData().getString("prodName");
            com.baidu.location.e.c.a().a(this.f11170c.prodName, this.f11168a);
            this.f11170c.coorType = message.getData().getString("coorType");
            this.f11170c.addrType = message.getData().getString("addrType");
            this.f11170c.enableSimulateGps = message.getData().getBoolean("enableSimulateGps", false);
            com.baidu.location.e.i.k = com.baidu.location.e.i.k || this.f11170c.enableSimulateGps;
            if (!com.baidu.location.e.i.d.equals("all")) {
                com.baidu.location.e.i.d = this.f11170c.addrType;
            }
            this.f11170c.openGps = message.getData().getBoolean("openGPS");
            this.f11170c.scanSpan = message.getData().getInt("scanSpan");
            this.f11170c.timeOut = message.getData().getInt("timeOut");
            this.f11170c.priority = message.getData().getInt("priority");
            this.f11170c.location_change_notify = message.getData().getBoolean("location_change_notify");
            this.f11170c.mIsNeedDeviceDirect = message.getData().getBoolean("needDirect", false);
            this.f11170c.isNeedAltitude = message.getData().getBoolean("isneedaltitude", false);
            this.f11170c.isNeedNewVersionRgc = message.getData().getBoolean("isneednewrgc", false);
            com.baidu.location.e.i.g = com.baidu.location.e.i.g || this.f11170c.isNeedNewVersionRgc;
            com.baidu.location.e.i.f = com.baidu.location.e.i.f || message.getData().getBoolean("isneedaptag", false);
            com.baidu.location.e.i.h = com.baidu.location.e.i.h || message.getData().getBoolean("isneedaptagd", false);
            com.baidu.location.e.i.v = message.getData().getFloat("autoNotifyLocSensitivity", 0.5f);
            int i6 = message.getData().getInt("wfnum", com.baidu.location.e.i.L);
            float f6 = message.getData().getFloat("wfsm", com.baidu.location.e.i.N);
            int i7 = message.getData().getInt("gnmcon", com.baidu.location.e.i.P);
            double d7 = message.getData().getDouble("gnmcrm", com.baidu.location.e.i.O);
            int i8 = message.getData().getInt("iupl", 1);
            com.baidu.location.e.i.d0 = message.getData().getInt("ct", 10);
            com.baidu.location.e.i.e0 = message.getData().getInt("suci", 3);
            com.baidu.location.e.i.g0 = message.getData().getDoubleArray("cgs");
            com.baidu.location.e.i.h0 = message.getData().getInt("ums", 1);
            com.baidu.location.e.i.f0 = message.getData().getInt("smn", 40);
            if (i8 <= 0) {
                com.baidu.location.e.i.c0 = 0;
            } else if (com.baidu.location.e.i.c0 == -1) {
                com.baidu.location.e.i.c0 = 1;
            }
            if (message.getData().getInt("opetco", 1) == 0) {
                com.baidu.location.e.i.i0 = 0;
            }
            if (message.getData().getInt("lpcs", com.baidu.location.e.i.j0) == 0) {
                com.baidu.location.e.i.j0 = 0;
            }
            if (i7 == 1) {
                com.baidu.location.e.i.P = 1;
            }
            if (d7 > com.baidu.location.e.i.O) {
                com.baidu.location.e.i.O = d7;
            }
            com.baidu.location.e.i.K = com.baidu.location.e.i.K || message.getData().getBoolean("ischeckper", false);
            com.baidu.location.e.i.l0 = com.baidu.location.e.i.l0 || message.getData().getBoolean("isEnableBeidouMode", false);
            if (i6 > com.baidu.location.e.i.L) {
                com.baidu.location.e.i.L = i6;
            }
            if (f6 > com.baidu.location.e.i.N) {
                com.baidu.location.e.i.N = f6;
            }
            int i9 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
            if (i9 < com.baidu.location.e.i.D) {
                com.baidu.location.e.i.D = i9;
            }
            int i10 = message.getData().getInt("autoNotifyMaxInterval", 0);
            if (i10 >= com.baidu.location.e.i.z) {
                com.baidu.location.e.i.z = i10;
            }
            int i11 = message.getData().getInt("autoNotifyMinDistance", 0);
            if (i11 >= com.baidu.location.e.i.B) {
                com.baidu.location.e.i.B = i11;
            }
            int i12 = message.getData().getInt("autoNotifyMinTimeInterval", 0);
            if (i12 >= com.baidu.location.e.i.A) {
                com.baidu.location.e.i.A = i12;
            }
            LocationClientOption locationClientOption = this.f11170c;
            if (locationClientOption.mIsNeedDeviceDirect || locationClientOption.isNeedAltitude) {
                w.a().a(this.f11170c.mIsNeedDeviceDirect);
                w.a().b();
            }
            d.this.f11154g = d.this.f11154g || this.f11170c.isNeedAltitude;
            if (message.getData().getInt("hpdts", com.baidu.location.e.i.Q) == 1) {
                com.baidu.location.e.i.Q = 1;
            } else {
                com.baidu.location.e.i.Q = 0;
            }
            if (message.getData().getInt("oldts", com.baidu.location.e.i.R) == 1) {
                com.baidu.location.e.i.R = 1;
            } else {
                com.baidu.location.e.i.R = 0;
            }
            int i13 = message.getData().getInt("onic", com.baidu.location.e.i.S);
            if (i13 == 0) {
                com.baidu.location.e.i.S = i13;
            }
            int i14 = message.getData().getInt("nlcs", com.baidu.location.e.i.T);
            if (i14 == 1) {
                com.baidu.location.e.i.T = i14;
            }
            com.baidu.location.e.i.U = message.getData().getFloat("ncsr", com.baidu.location.e.i.U);
            com.baidu.location.e.i.V = message.getData().getFloat("cscr", com.baidu.location.e.i.V);
            com.baidu.location.e.i.W = message.getData().getInt("cls", com.baidu.location.e.i.W);
            int[] intArray = message.getData().getIntArray("ocs");
            com.baidu.location.e.i.X = intArray;
            com.baidu.location.e.i.Y = com.baidu.location.e.i.a(intArray);
            com.baidu.location.e.i.Z = message.getData().getInt("topCellNumber");
            com.baidu.location.e.i.a0 = message.getData().getInt("locStrLength");
            com.baidu.location.e.i.b0 = message.getData().getInt("hils");
            com.baidu.location.c.h.a().a((WifiInfo) null, message.getData().getString("connectBssid", null));
        }

        private double a(boolean z6, BDLocation bDLocation, BDLocation bDLocation2) {
            double d7;
            double dA;
            double latitude;
            double longitude;
            double latitude2;
            double longitude2;
            double[] dArrCoorEncrypt;
            double[] dArrCoorEncrypt2;
            if (!z6) {
                if (!TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                    double[] dArrCoorEncrypt3 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), "gcj2wgs");
                    bDLocation.setLatitude(dArrCoorEncrypt3[1]);
                    d7 = dArrCoorEncrypt3[0];
                    bDLocation.setLongitude(d7);
                    bDLocation.setTime(com.baidu.location.e.i.a());
                    bDLocation.setCoorType("wgs84");
                    dA = com.baidu.location.e.i.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                }
                latitude = bDLocation2.getLatitude();
                longitude = bDLocation2.getLongitude();
                latitude2 = bDLocation.getLatitude();
                longitude2 = bDLocation.getLongitude();
                dA = com.baidu.location.e.i.a(latitude, longitude, latitude2, longitude2);
            } else if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                if (TextUtils.equals("bd09", bDLocation2.getCoorType())) {
                    double[] dArrCoorEncrypt4 = Jni.coorEncrypt(bDLocation2.getLongitude(), bDLocation2.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    double[] dArrCoorEncrypt5 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    latitude = dArrCoorEncrypt4[1];
                    longitude = dArrCoorEncrypt4[0];
                    latitude2 = dArrCoorEncrypt5[1];
                    longitude2 = dArrCoorEncrypt5[0];
                } else {
                    latitude = bDLocation2.getLatitude();
                    longitude = bDLocation2.getLongitude();
                    latitude2 = bDLocation.getLatitude();
                    longitude2 = bDLocation.getLongitude();
                }
                dA = com.baidu.location.e.i.a(latitude, longitude, latitude2, longitude2);
            } else {
                if (TextUtils.equals("wgs84", bDLocation.getCoorType())) {
                    dArrCoorEncrypt = new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                } else {
                    if (TextUtils.equals("bd09", bDLocation.getCoorType())) {
                        dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    } else {
                        dArrCoorEncrypt2 = TextUtils.equals(BDLocation.BDLOCATION_GCJ02_TO_BD09LL, bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02) : new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                    }
                    dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
                }
                bDLocation.setLatitude(dArrCoorEncrypt[1]);
                d7 = dArrCoorEncrypt[0];
                bDLocation.setLongitude(d7);
                bDLocation.setTime(com.baidu.location.e.i.a());
                bDLocation.setCoorType("wgs84");
                dA = com.baidu.location.e.i.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            }
            bDLocation2.setDisToRealLocation(dA);
            if (bDLocation != null) {
                bDLocation2.setReallLocation(bDLocation);
            }
            return dA;
        }

        private BDLocation b() {
            BDLocation bDLocationH = com.baidu.location.c.f.a().h();
            if (bDLocationH == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationH.getLongitude(), bDLocationH.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            double[] dArrCoorEncrypt2 = Jni.coorEncrypt(dArrCoorEncrypt[0], dArrCoorEncrypt[1], this.f11170c.coorType);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt2[0]);
            bDLocation.setLatitude(dArrCoorEncrypt2[1]);
            bDLocation.setTime(com.baidu.location.e.i.a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType(this.f11170c.coorType);
            return bDLocation;
        }

        private BDLocation c() {
            BDLocation bDLocationH = com.baidu.location.c.f.a().h();
            if (bDLocationH == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationH.getLongitude(), bDLocationH.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt[0]);
            bDLocation.setLatitude(dArrCoorEncrypt[1]);
            bDLocation.setTime(com.baidu.location.e.i.a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType(BDLocation.BDLOCATION_COOR_TYPE_GCJ02);
            return bDLocation;
        }

        private int a(double d7) {
            if (d7 >= 0.0d && d7 <= 10.0d) {
                return 0;
            }
            if (d7 <= 10.0d || d7 > 100.0d) {
                return (d7 <= 100.0d || d7 > 200.0d) ? 3 : 2;
            }
            return 1;
        }

        public int a(int i6, boolean z6, BDLocation bDLocation) {
            double dA;
            if (i6 == 100) {
                if (z6) {
                    BDLocation bDLocationB = b();
                    if (bDLocationB == null) {
                        return 3;
                    }
                    a(true, bDLocationB, bDLocation);
                    return 3;
                }
                BDLocation bDLocationC = c();
                if (bDLocationC == null) {
                    return 3;
                }
                a(false, bDLocationC, bDLocation);
                return 3;
            }
            if (i6 == 200 || i6 == 300) {
                return 1;
            }
            if (i6 != 400) {
                return i6 == 500 ? 1 : 0;
            }
            if (z6) {
                BDLocation bDLocationB2 = b();
                if (bDLocationB2 == null) {
                    return -1;
                }
                dA = a(true, bDLocationB2, bDLocation);
            } else {
                BDLocation bDLocationC2 = c();
                if (bDLocationC2 == null) {
                    return -1;
                }
                dA = a(false, bDLocationC2, bDLocation);
            }
            return a(dA);
        }

        public void a() {
            if (this.f11170c.location_change_notify) {
                a(com.baidu.location.e.i.b ? 54 : 55);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i6) {
            Message messageObtain = Message.obtain((Handler) null, i6);
            try {
                Messenger messenger = this.f11169b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f11171d = 0;
            } catch (Exception e7) {
                if (e7 instanceof DeadObjectException) {
                    this.f11171d++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i6, Bundle bundle) {
            Message messageObtain = Message.obtain((Handler) null, i6);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f11169b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f11171d = 0;
            } catch (Exception e7) {
                if (e7 instanceof DeadObjectException) {
                    this.f11171d++;
                }
                e7.printStackTrace();
            }
        }

        private void a(int i6, String str, BDLocation bDLocation) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, bDLocation);
            bundle.setClassLoader(BDLocation.class.getClassLoader());
            Message messageObtain = Message.obtain((Handler) null, i6);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f11169b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f11171d = 0;
            } catch (Exception e7) {
                if (e7 instanceof DeadObjectException) {
                    this.f11171d++;
                }
            }
        }

        public void a(BDLocation bDLocation) {
            a(bDLocation, 21);
        }

        public void a(BDLocation bDLocation, int i6) {
            int iA;
            String str;
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (i6 == 21) {
                a(27, "locStr", bDLocation2);
            }
            String str2 = this.f11170c.coorType;
            if (str2 != null && !str2.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) {
                double longitude = bDLocation2.getLongitude();
                double latitude = bDLocation2.getLatitude();
                if (longitude != Double.MIN_VALUE && latitude != Double.MIN_VALUE) {
                    if ((bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) || bDLocation2.getCoorType() == null) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f11170c.coorType);
                        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
                        str = this.f11170c.coorType;
                    } else if (bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("wgs84") && !this.f11170c.coorType.equals(BDLocation.BDLOCATION_GCJ02_TO_BD09LL)) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, "wgs842mc");
                        bDLocation2.setLongitude(dArrCoorEncrypt2[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt2[1]);
                        str = "wgs84mc";
                    }
                    bDLocation2.setCoorType(str);
                }
                if (!com.baidu.location.e.i.k && bDLocation2.getMockGpsStrategy() > 0) {
                    iA = a(bDLocation2.getMockGpsStrategy(), true, bDLocation2);
                    bDLocation2.setMockGpsProbability(iA);
                }
            } else if (!com.baidu.location.e.i.k && bDLocation2.getMockGpsStrategy() > 0) {
                iA = a(bDLocation2.getMockGpsStrategy(), false, bDLocation2);
                bDLocation2.setMockGpsProbability(iA);
            }
            a(i6, "locStr", bDLocation2);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static d f11174a = new d();
    }

    private d() {
        this.f11150c = null;
        this.f11151d = false;
        this.f11152e = true;
        this.f11153f = false;
        this.f11154g = false;
        this.f11155h = null;
        this.f11156i = null;
        this.f11157j = new Object();
        this.f11158k = -1L;
        this.f11160m = null;
        this.f11161n = null;
        this.f11162o = null;
        this.f11163p = new String[]{"name", "mac", "onLng", "onLat", "onLocType", "onTime", "offLng", "offLat", "offLocType", "offTime"};
        this.f11164q = 0;
        this.f11165r = null;
        this.f11166s = false;
        this.f11167t = false;
        this.f11150c = new ArrayList<>();
        this.f11159l = new LruCache<>(3);
        this.f11161n = u.a().a("sp_loc_map_end_str", "");
        this.f11160m = u.a().a("sp_loc_navi_end_str", "");
        this.f11162o = u.a().a("sp_loc_last_navi_end_str", "");
        String strA = u.a().a("sp_bluetooth_info", "");
        if (strA == null || "".equals(strA)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strA);
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i6);
                this.f11159l.put(jSONObject.getString("mac"), jSONObject);
            }
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
    }

    private b a(Messenger messenger) {
        if (this.f11150c == null) {
            return null;
        }
        try {
            synchronized (this.f11157j) {
                try {
                    for (b bVar : this.f11150c) {
                        if (bVar.f11169b.equals(messenger)) {
                            return bVar;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private void f() throws Throwable {
        boolean z6 = false;
        try {
            try {
                synchronized (this.f11157j) {
                    try {
                        Iterator<b> it = this.f11150c.iterator();
                        z6 = false;
                        while (it.hasNext()) {
                            LocationClientOption locationClientOption = it.next().f11170c;
                            if (locationClientOption.openGps) {
                                z6 = true;
                            }
                            if (locationClientOption.location_change_notify) {
                                z6 = true;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                throw th;
            } catch (Exception e7) {
                e = e7;
                e.printStackTrace();
                com.baidu.location.e.i.a = z6;
                if (this.f11151d != z6 || (!com.baidu.location.c.f.a().k() && this.f11151d)) {
                    this.f11151d = z6;
                    com.baidu.location.c.f.a().a(this.f11151d);
                }
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    private void g() {
        try {
            Iterator<b> it = this.f11150c.iterator();
            while (it.hasNext()) {
                com.baidu.location.e.i.e = Math.min(com.baidu.location.e.i.e, it.next().f11170c.priority);
            }
            if (com.baidu.location.f.isServing) {
                return;
            }
            com.baidu.location.e.i.e = 4;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void b() throws Throwable {
        synchronized (this.f11157j) {
            try {
                ArrayList<b> arrayList = this.f11150c;
                if (arrayList != null) {
                    arrayList.clear();
                }
            } catch (Throwable unused) {
            }
        }
        this.f11155h = null;
        e();
    }

    public String c() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuffer stringBuffer = new StringBuffer(256);
        if (this.f11150c.isEmpty()) {
            sb = new StringBuilder();
        } else {
            String string = stringBuffer.toString();
            try {
                b bVar = this.f11150c.get(0);
                String str = bVar.f11170c.prodName;
                if (str != null) {
                    stringBuffer.append(str);
                }
                if (bVar.f11168a != null) {
                    stringBuffer.append(":");
                    stringBuffer.append(bVar.f11168a);
                    stringBuffer.append("|");
                }
                if (string == null || string.equals("")) {
                    sb2 = new StringBuilder();
                    sb2.append("&prod=");
                    sb2.append(com.baidu.location.e.c.b);
                    sb2.append(":");
                    sb2.append(com.baidu.location.e.c.a);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("&prod=");
                    sb2.append(string);
                }
                return sb2.toString();
            } catch (Exception unused) {
                sb = new StringBuilder();
            }
        }
        sb.append("&prod=");
        sb.append(com.baidu.location.e.c.b);
        sb.append(":");
        sb.append(com.baidu.location.e.c.a);
        return sb.toString();
    }

    public int d(Message message) {
        Messenger messenger;
        b bVarA;
        if (message == null || (messenger = message.replyTo) == null || (bVarA = a(messenger)) == null || bVarA.f11170c == null) {
            return 1;
        }
        return com.baidu.location.e.i.e;
    }

    public int e(Message message) {
        Messenger messenger;
        b bVarA;
        LocationClientOption locationClientOption;
        if (message == null || (messenger = message.replyTo) == null || (bVarA = a(messenger)) == null || (locationClientOption = bVarA.f11170c) == null) {
            return 1000;
        }
        return locationClientOption.scanSpan;
    }

    public static d a() {
        return c.f11174a;
    }

    private void e() throws Throwable {
        f();
        d();
        g();
    }

    public void b(Message message) throws Throwable {
        synchronized (this.f11157j) {
            try {
                b bVarA = a(message.replyTo);
                if (bVarA != null) {
                    this.f11150c.remove(bVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w.a().c();
        e();
        if (this.f11166s) {
            a("stop");
            this.f11164q = 0;
        }
    }

    public void c(BDLocation bDLocation) {
        Address addressA = r.c().a(bDLocation);
        String strF = r.c().f();
        List<Poi> listG = r.c().g();
        PoiRegion poiRegionH = r.c().h();
        if (addressA != null) {
            bDLocation.setAddr(addressA);
        }
        if (strF != null) {
            bDLocation.setLocationDescribe(strF);
        }
        if (listG != null) {
            bDLocation.setPoiList(listG);
        }
        if (poiRegionH != null) {
            bDLocation.setPoiRegion(poiRegionH);
        }
        a(bDLocation);
        r.c().c(bDLocation);
    }

    public void d() {
        try {
            synchronized (this.f11157j) {
                try {
                    Iterator<b> it = this.f11150c.iterator();
                    while (it.hasNext()) {
                        it.next().a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void a(Bundle bundle, int i6) {
        synchronized (this.f11157j) {
            Iterator<b> it = this.f11150c.iterator();
            while (it.hasNext()) {
                try {
                    b next = it.next();
                    next.a(i6, bundle);
                    if (next.f11171d > 4) {
                        it.remove();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void b(BDLocation bDLocation) {
        BDLocation bDLocation2;
        if (bDLocation == null || bDLocation.getLocType() != 161 || com.baidu.location.a.a.a().c()) {
            synchronized (this.f11157j) {
                Iterator<b> it = this.f11150c.iterator();
                while (it.hasNext()) {
                    try {
                        b next = it.next();
                        next.a(bDLocation);
                        if (next.f11171d > 4) {
                            it.remove();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            if (this.f11156i == null) {
                BDLocation bDLocation3 = new BDLocation();
                this.f11156i = bDLocation3;
                bDLocation3.setLocType(BDLocation.TypeServerCheckKeyError);
            }
            synchronized (this.f11157j) {
                Iterator<b> it2 = this.f11150c.iterator();
                while (it2.hasNext()) {
                    try {
                        b next2 = it2.next();
                        next2.a(this.f11156i);
                        if (next2.f11171d > 4) {
                            it2.remove();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (bDLocation != null && (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
            e.b().a(bDLocation.getLatitude(), bDLocation.getLongitude());
            e.b().a(bDLocation.getCityCode());
        }
        boolean z6 = r.f11490r;
        if (z6) {
            r.f11490r = false;
        }
        if (com.baidu.location.e.i.z >= 10000) {
            if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
                BDLocation bDLocation4 = this.f11155h;
                if (bDLocation4 != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f11155h.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                    if (fArr[0] <= com.baidu.location.e.i.B && !z6) {
                        return;
                    }
                    this.f11155h = null;
                    bDLocation2 = new BDLocation(bDLocation);
                } else {
                    bDLocation2 = new BDLocation(bDLocation);
                }
                this.f11155h = bDLocation2;
            }
        }
    }

    public boolean c(Message message) throws Throwable {
        b bVarA = a(message.replyTo);
        boolean z6 = false;
        if (bVarA == null) {
            return false;
        }
        LocationClientOption locationClientOption = bVarA.f11170c;
        int i6 = locationClientOption.scanSpan;
        locationClientOption.scanSpan = message.getData().getInt("scanSpan", bVarA.f11170c.scanSpan);
        if (bVarA.f11170c.scanSpan < 1000) {
            w.a().c();
            this.f11153f = false;
        } else {
            this.f11153f = true;
        }
        LocationClientOption locationClientOption2 = bVarA.f11170c;
        if (locationClientOption2.scanSpan > 999 && i6 < 1000) {
            if (locationClientOption2.mIsNeedDeviceDirect || locationClientOption2.isNeedAltitude) {
                w.a().a(bVarA.f11170c.mIsNeedDeviceDirect);
                w.a().b();
            }
            this.f11154g = this.f11154g || bVarA.f11170c.isNeedAltitude;
            z6 = true;
        }
        bVarA.f11170c.openGps = message.getData().getBoolean("openGPS", bVarA.f11170c.openGps);
        String string = message.getData().getString("coorType");
        LocationClientOption locationClientOption3 = bVarA.f11170c;
        if (string == null || string.equals("")) {
            string = bVarA.f11170c.coorType;
        }
        locationClientOption3.coorType = string;
        String string2 = message.getData().getString("addrType");
        LocationClientOption locationClientOption4 = bVarA.f11170c;
        if (string2 == null || string2.equals("")) {
            string2 = bVarA.f11170c.addrType;
        }
        locationClientOption4.addrType = string2;
        if (!com.baidu.location.e.i.d.equals(bVarA.f11170c.addrType)) {
            r.c().k();
        }
        bVarA.f11170c.timeOut = message.getData().getInt("timeOut", bVarA.f11170c.timeOut);
        bVarA.f11170c.location_change_notify = message.getData().getBoolean("location_change_notify", bVarA.f11170c.location_change_notify);
        bVarA.f11170c.priority = message.getData().getInt("priority", bVarA.f11170c.priority);
        com.baidu.location.e.i.e = bVarA.f11170c.priority;
        int i7 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
        if (i7 < com.baidu.location.e.i.D) {
            com.baidu.location.e.i.D = i7;
        }
        e();
        return z6;
    }

    public void d(BDLocation bDLocation) {
        c(bDLocation);
    }

    public void a(Message message) throws Throwable {
        if (message == null || message.replyTo == null) {
            return;
        }
        f11148a = System.currentTimeMillis();
        this.f11153f = true;
        com.baidu.location.c.h.a().i();
        a(new b(message));
        e();
        if (this.f11166s) {
            a("start");
            this.f11164q = 0;
        }
    }

    public void a(BDLocation bDLocation) {
        b(bDLocation);
    }

    private void a(b bVar) {
        if (bVar == null) {
            return;
        }
        synchronized (this.f11157j) {
            try {
                if (a(bVar.f11169b) != null) {
                    bVar.a(14);
                } else {
                    this.f11150c.add(bVar);
                    bVar.a(13);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(String str) {
        Intent intent = new Intent("com.baidu.location.flp.log");
        intent.setPackage("com.baidu.baidulocationdemo");
        intent.putExtra("data", str);
        intent.putExtra("pack", com.baidu.location.e.c.a);
        intent.putExtra("tag", LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        com.baidu.location.f.getServiceContext().sendBroadcast(intent);
    }

    public void a(boolean z6) {
        this.f11153f = z6;
        f11149b = z6 ? 1 : 0;
    }
}
