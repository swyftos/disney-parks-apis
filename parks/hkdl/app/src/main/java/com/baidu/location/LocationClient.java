package com.baidu.location;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.webkit.WebView;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.b.i;
import com.baidu.location.b.q;
import com.baidu.location.c.h;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Instrumented
public final class LocationClient implements i.b {
    public static final int CONNECT_HOT_SPOT_FALSE = 0;
    public static final int CONNECT_HOT_SPOT_TRUE = 1;
    public static final int CONNECT_HOT_SPOT_UNKNOWN = -1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION = 10;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_GPS = 1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_WIFI = 2;
    public static final int LOC_DIAGNOSTIC_TYPE_COARSE_FAIL = 11;
    public static final int LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN = 9;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_LOC_PERMISSION = 4;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_NET = 3;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CLOSE_FLYMODE = 7;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_INSERT_SIMCARD_OR_OPEN_WIFI = 6;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_OPEN_PHONE_LOC_SWITCH = 5;
    public static final int LOC_DIAGNOSTIC_TYPE_SERVER_FAIL = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f11030a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f11031b = false;
    private Boolean B;
    private Boolean C;
    private Boolean D;
    private boolean E;
    private i F;
    private boolean G;
    private boolean H;
    private boolean I;
    private String J;
    private ServiceConnection K;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LocationClientOption f11034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LocationClientOption f11035f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f11037h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f11039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Messenger f11040k;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f11054y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11032c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11033d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11036g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Messenger f11038i = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<BDLocationListener> f11041l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<BDAbstractLocationListener> f11042m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BDLocation f11043n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BDLocation f11044o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11045p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11046q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11047r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f11048s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11049t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f11050u = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f11051v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f11052w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f11053x = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f11055z = false;
    private boolean A = true;

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LocationClient.this.f11038i = new Messenger(iBinder);
            if (LocationClient.this.f11038i == null) {
                return;
            }
            LocationClient.this.f11036g = true;
            if (LocationClient.this.A) {
                LocationClient.this.f11039j.obtainMessage(2).sendToTarget();
                return;
            }
            try {
                Message messageObtain = Message.obtain((Handler) null, 11);
                messageObtain.replyTo = LocationClient.this.f11040k;
                messageObtain.setData(LocationClient.this.d());
                LocationClient.this.f11038i.send(messageObtain);
                LocationClient.this.f11036g = true;
                if (LocationClient.this.f11034e != null) {
                    LocationClient.this.D.getClass();
                    LocationClient.this.f11039j.obtainMessage(4).sendToTarget();
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LocationClient.this.f11038i = null;
            LocationClient.this.f11036g = false;
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (LocationClient.this.F != null) {
                    if (com.baidu.location.e.i.g(LocationClient.this.f11037h) > 0) {
                        LocationClient.this.F.a();
                    }
                    LocationClient.this.F.c();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    private static class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<LocationClient> f11058a;

        c(Looper looper, LocationClient locationClient) {
            super(looper);
            this.f11058a = new WeakReference<>(locationClient);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LocationClient locationClient = this.f11058a.get();
            if (locationClient == null) {
                return;
            }
            int i6 = message.what;
            if (i6 == 21) {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                if (!locationClient.H && locationClient.G && bDLocation.getLocType() == 66) {
                    return;
                }
                if (!locationClient.H && locationClient.G) {
                    locationClient.H = true;
                    return;
                }
                if (!locationClient.H) {
                    locationClient.H = true;
                }
                locationClient.a(message, 21);
                return;
            }
            try {
                if (i6 == 303) {
                    Bundle data2 = message.getData();
                    int i7 = data2.getInt("loctype");
                    int i8 = data2.getInt("diagtype");
                    byte[] byteArray = data2.getByteArray("diagmessage");
                    if (i7 <= 0 || i8 <= 0 || byteArray == null || locationClient.f11042m == null) {
                        return;
                    }
                    Iterator it = locationClient.f11042m.iterator();
                    while (it.hasNext()) {
                        ((BDAbstractLocationListener) it.next()).onLocDiagnosticMessage(i7, i8, new String(byteArray, "UTF-8"));
                    }
                    return;
                }
                if (i6 == 406) {
                    Bundle data3 = message.getData();
                    byte[] byteArray2 = data3.getByteArray("mac");
                    String str = byteArray2 != null ? new String(byteArray2, "UTF-8") : null;
                    int i9 = data3.getInt("hotspot", -1);
                    if (locationClient.f11042m != null) {
                        Iterator it2 = locationClient.f11042m.iterator();
                        while (it2.hasNext()) {
                            ((BDAbstractLocationListener) it2.next()).onConnectHotSpotMessage(str, i9);
                        }
                        return;
                    }
                    return;
                }
                if (i6 == 701) {
                    locationClient.b((BDLocation) message.obj);
                    return;
                }
                if (i6 == 1300) {
                    locationClient.c(message);
                    return;
                }
                if (i6 == 1400) {
                    locationClient.d(message);
                    return;
                }
                if (i6 == 54) {
                    if (locationClient.f11034e.location_change_notify) {
                        locationClient.f11049t = true;
                        return;
                    }
                    return;
                }
                if (i6 == 55) {
                    if (locationClient.f11034e.location_change_notify) {
                        locationClient.f11049t = false;
                        return;
                    }
                    return;
                }
                if (i6 == 703) {
                    Bundle data4 = message.getData();
                    int i10 = data4.getInt("id", 0);
                    if (i10 > 0) {
                        locationClient.a(i10, (Notification) data4.getParcelable("notification"));
                        return;
                    }
                    return;
                }
                if (i6 == 704) {
                    locationClient.a(message.getData().getBoolean("removenotify"));
                    return;
                }
                switch (i6) {
                    case 1:
                        locationClient.a();
                        break;
                    case 2:
                        locationClient.b();
                        break;
                    case 3:
                        locationClient.a(message);
                        break;
                    case 4:
                        locationClient.e();
                        break;
                    case 5:
                        locationClient.b(message);
                        break;
                    case 6:
                        locationClient.e(message);
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            } catch (Exception unused) {
            }
        }
    }

    private class d implements Runnable {
        private d() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x004b A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0053 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x005b A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x007f A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (LocationClient.this.f11050u) {
                try {
                    LocationClient.this.f11047r = false;
                    if (LocationClient.this.f11038i != null && LocationClient.this.f11040k != null) {
                        if (LocationClient.this.f11041l == null || LocationClient.this.f11041l.size() < 1) {
                            if (LocationClient.this.f11042m != null && LocationClient.this.f11042m.size() >= 1) {
                                if (LocationClient.this.f11046q) {
                                    if (LocationClient.this.f11048s == null) {
                                        LocationClient locationClient = LocationClient.this;
                                        locationClient.f11048s = locationClient.new d();
                                    }
                                    LocationClient.this.f11039j.postDelayed(LocationClient.this.f11048s, LocationClient.this.f11034e.scanSpan);
                                } else {
                                    LocationClient.this.f11039j.obtainMessage(4).sendToTarget();
                                }
                            }
                        } else if (LocationClient.this.f11046q) {
                            if (LocationClient.this.f11048s == null) {
                                LocationClient locationClient2 = LocationClient.this;
                                locationClient2.f11048s = locationClient2.new d();
                            }
                            LocationClient.this.f11039j.postDelayed(LocationClient.this.f11048s, LocationClient.this.f11034e.scanSpan);
                        } else {
                            LocationClient.this.f11039j.obtainMessage(4).sendToTarget();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* synthetic */ d(LocationClient locationClient, a aVar) {
            this();
        }
    }

    private class e extends Thread {
        private e() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (LocationClient.this.f11035f.isOnceLocation()) {
                    com.baidu.location.c.e.a().b(LocationClient.this.f11037h);
                }
                if (LocationClient.this.D.booleanValue()) {
                    if (LocationClient.this.F == null) {
                        h.a().b();
                        LocationClient.this.F = new i(LocationClient.this.f11037h, LocationClient.this.f11035f, LocationClient.this, null, false);
                    }
                    LocationClient locationClient = LocationClient.this;
                    locationClient.J = locationClient.F.g();
                    if (LocationClient.this.f11035f.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
                        LocationClient.this.F.d();
                        LocationClient.this.F.e();
                    }
                }
                LocationClient.this.f11039j.obtainMessage(1).sendToTarget();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }

        /* synthetic */ e(LocationClient locationClient, a aVar) {
            this();
        }
    }

    public LocationClient(Context context) throws Exception {
        this.f11034e = new LocationClientOption();
        this.f11035f = new LocationClientOption();
        this.f11037h = null;
        Boolean bool = Boolean.FALSE;
        this.B = bool;
        this.C = bool;
        this.D = Boolean.TRUE;
        this.F = null;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = null;
        this.K = new a();
        c();
        this.f11037h = context;
        this.f11034e = new LocationClientOption();
        this.f11035f = new LocationClientOption();
        this.f11039j = new c(Looper.getMainLooper(), this);
        this.f11040k = new Messenger(this.f11039j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (!this.f11036g || this.f11038i == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 12);
        messageObtain.replyTo = this.f11040k;
        try {
            this.f11038i.send(messageObtain);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        try {
            this.f11037h.unbindService(this.K);
            if (this.I) {
                try {
                    this.f11037h.stopService(new Intent(this.f11037h, (Class<?>) f.class));
                } catch (Exception unused) {
                }
                this.I = false;
            }
        } catch (Exception unused2) {
        }
        synchronized (this.f11050u) {
            try {
                if (this.f11047r) {
                    this.f11039j.removeCallbacks(this.f11048s);
                    this.f11047r = false;
                }
            } catch (Exception unused3) {
            }
        }
        this.f11038i = null;
        this.f11046q = false;
        this.f11055z = false;
        this.f11036g = false;
        this.G = false;
        this.H = false;
        this.D = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle d() {
        if (this.f11034e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packName", this.f11033d);
        bundle.putString("prodName", this.f11034e.prodName);
        bundle.putString("coorType", this.f11034e.coorType);
        bundle.putString("addrType", this.f11034e.addrType);
        bundle.putBoolean("openGPS", this.f11034e.openGps);
        bundle.putBoolean("location_change_notify", this.f11034e.location_change_notify);
        bundle.putInt("scanSpan", this.f11034e.scanSpan);
        bundle.putBoolean("enableSimulateGps", this.f11034e.enableSimulateGps);
        bundle.putInt("timeOut", this.f11034e.timeOut);
        bundle.putInt("priority", this.f11034e.priority);
        bundle.putBoolean("map", this.B.booleanValue());
        bundle.putBoolean("import", this.C.booleanValue());
        bundle.putBoolean("needDirect", this.f11034e.mIsNeedDeviceDirect);
        bundle.putBoolean("isneedaptag", this.f11034e.isNeedAptag);
        bundle.putBoolean("isneedpoiregion", this.f11034e.isNeedPoiRegion);
        bundle.putBoolean("isneedregular", this.f11034e.isNeedRegular);
        bundle.putBoolean("isneedaptagd", this.f11034e.isNeedAptagd);
        bundle.putBoolean("isneedaltitude", this.f11034e.isNeedAltitude);
        bundle.putBoolean("isneednewrgc", this.f11034e.isNeedNewVersionRgc);
        bundle.putInt("autoNotifyMaxInterval", this.f11034e.a());
        bundle.putInt("autoNotifyMinTimeInterval", this.f11034e.getAutoNotifyMinTimeInterval());
        bundle.putInt("autoNotifyMinDistance", this.f11034e.getAutoNotifyMinDistance());
        bundle.putFloat("autoNotifyLocSensitivity", this.f11034e.b());
        bundle.putInt("wifitimeout", this.f11034e.wifiCacheTimeOut);
        bundle.putInt("wfnum", com.baidu.location.b.a.a().f11073d);
        bundle.putBoolean("ischeckper", com.baidu.location.b.a.a().f11072c);
        bundle.putFloat("wfsm", (float) com.baidu.location.b.a.a().f11075f);
        bundle.putDouble("gnmcrm", com.baidu.location.b.a.a().f11078i);
        bundle.putInt("gnmcon", com.baidu.location.b.a.a().f11079j);
        bundle.putInt("iupl", com.baidu.location.b.a.a().f11080k);
        bundle.putInt("lpcs", com.baidu.location.b.a.a().f11077h);
        bundle.putInt("hpdts", com.baidu.location.b.a.a().f11087r);
        bundle.putInt("oldts", com.baidu.location.b.a.a().f11088s);
        bundle.putInt("onic", com.baidu.location.b.a.a().f11089t);
        bundle.putInt("nlcs", com.baidu.location.b.a.a().f11090u);
        bundle.putFloat("ncsr", com.baidu.location.b.a.a().f11091v);
        bundle.putFloat("cscr", com.baidu.location.b.a.a().f11092w);
        bundle.putString("connectBssid", this.J);
        bundle.putInt("cls", com.baidu.location.b.a.a().f11093x);
        bundle.putIntArray("ocs", com.baidu.location.b.a.a().f11094y);
        bundle.putInt("topCellNumber", com.baidu.location.b.a.a().f11095z);
        bundle.putInt("locStrLength", com.baidu.location.b.a.a().A);
        return bundle;
    }

    public static BDLocation getBDLocationInCoorType(BDLocation bDLocation, String str) {
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), str);
        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
        return bDLocation2;
    }

    public static boolean judgePtIsInChina(double d7, double d8, String str) {
        return Jni.a(d7, d8, str);
    }

    public static void setAgreePrivacy(boolean z6) {
        f11031b = z6;
    }

    public static void setKey(String str) {
        f11030a = str;
    }

    public void disableAssistantLocation() {
        q.a().b();
    }

    public void disableLocInForeground(boolean z6) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("removenotify", z6);
        Message messageObtainMessage = this.f11039j.obtainMessage(704);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public void enableAssistantLocation(WebView webView) {
        q.a().a(this.f11037h, webView, this);
    }

    public void enableLocInForeground(int i6, Notification notification) {
        if (i6 <= 0 || notification == null) {
            LogInstrumentation.e("baidu_location_Client", "can not startLocInForeground if the param is unlegal");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("id", i6);
        bundle.putParcelable("notification", notification);
        Message messageObtainMessage = this.f11039j.obtainMessage(703);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public String getAccessKey() {
        try {
            String strB = com.baidu.location.a.a.b(this.f11037h);
            this.f11054y = strB;
            if (TextUtils.isEmpty(strB)) {
                throw new IllegalStateException("please setting key from Manifest.xml");
            }
            return String.format("KEY=%s", this.f11054y);
        } catch (Exception unused) {
            return null;
        }
    }

    public BDLocation getLastKnownLocation() {
        return this.f11043n;
    }

    public LocationClientOption getLocOption() {
        return this.f11034e;
    }

    public String getVersion() {
        return "9.6.6.3";
    }

    public boolean isStarted() {
        return this.f11036g;
    }

    public void onReceiveLightLocString(String str) {
    }

    @Override // com.baidu.location.b.i.b
    public void onReceiveLocation(BDLocation bDLocation) {
        if ((!this.H || this.G) && bDLocation != null) {
            Message messageObtainMessage = this.f11039j.obtainMessage(701);
            messageObtainMessage.obj = bDLocation;
            messageObtainMessage.sendToTarget();
        }
    }

    public void registerLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f11039j.obtainMessage(1300);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean requestHotSpotState() {
        if (this.f11038i != null && this.f11036g) {
            try {
                this.f11038i.send(Message.obtain((Handler) null, 406));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int requestLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.f11038i == null || this.f11040k == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.f11041l;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.f11042m) == null || arrayList.size() < 1)) {
            return 2;
        }
        if (System.currentTimeMillis() - this.f11032c < 1000) {
            return 6;
        }
        this.f11046q = true;
        Message messageObtainMessage = this.f11039j.obtainMessage(4);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.sendToTarget();
        return 0;
    }

    public void restart() {
        stop();
        this.A = false;
        this.f11039j.sendEmptyMessageDelayed(1, 1000L);
    }

    public void setLocOption(LocationClientOption locationClientOption) {
        if (locationClientOption == null) {
            locationClientOption = new LocationClientOption();
        }
        if (locationClientOption.a() > 0) {
            locationClientOption.setScanSpan(0);
            locationClientOption.setLocationNotify(true);
        }
        this.f11035f = new LocationClientOption(locationClientOption);
        Message messageObtainMessage = this.f11039j.obtainMessage(3);
        messageObtainMessage.obj = locationClientOption;
        messageObtainMessage.sendToTarget();
    }

    public void start() {
        this.A = false;
        f();
        g();
        LBSAuthManager.getInstance(this.f11037h.getApplicationContext()).setPrivacyMode(f11031b);
        com.baidu.location.b.a.a().a(this.f11037h, this.f11035f, (String) null);
        new e(this, null).start();
    }

    public void stop() {
        this.A = true;
        this.f11039j.obtainMessage(2).sendToTarget();
        i iVar = this.F;
        if (iVar != null) {
            iVar.f();
            this.F = null;
        }
    }

    public void unRegisterLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f11039j.obtainMessage(1400);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean updateLocation(Location location) {
        if (this.f11038i == null || this.f11040k == null || location == null) {
            return false;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, 57);
            messageObtain.obj = location;
            this.f11038i.send(messageObtain);
            return true;
        } catch (Exception e7) {
            e7.printStackTrace();
            return true;
        }
    }

    public LocationClient(Context context, LocationClientOption locationClientOption) throws Exception {
        this.f11034e = new LocationClientOption();
        this.f11035f = new LocationClientOption();
        this.f11037h = null;
        Boolean bool = Boolean.FALSE;
        this.B = bool;
        this.C = bool;
        this.D = Boolean.TRUE;
        this.F = null;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = null;
        this.K = new a();
        c();
        this.f11037h = context;
        this.f11034e = locationClientOption;
        this.f11035f = new LocationClientOption(locationClientOption);
        this.f11039j = new c(Looper.getMainLooper(), this);
        this.f11040k = new Messenger(this.f11039j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        if (this.f11041l == null) {
            this.f11041l = new ArrayList<>();
        }
        if (this.f11041l.contains(bDLocationListener)) {
            return;
        }
        this.f11041l.add(bDLocationListener);
    }

    private void c() throws Exception {
        if (f11031b) {
            return;
        }
        LogInstrumentation.e("baidu_location_Client", "The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
        throw new Exception("The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int i6;
        if (this.f11038i == null) {
            return;
        }
        int iG = com.baidu.location.e.i.g(this.f11037h);
        a aVar = null;
        if ((System.currentTimeMillis() - this.f11051v > 3000 || !this.f11034e.location_change_notify || this.f11046q) && iG == 1) {
            if (!this.f11055z || System.currentTimeMillis() - this.f11052w > 20000 || this.f11046q) {
                Message messageObtain = Message.obtain((Handler) null, 22);
                if (this.f11046q) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isWaitingLocTag", this.f11046q);
                    this.f11046q = false;
                    messageObtain.setData(bundle);
                }
                try {
                    messageObtain.replyTo = this.f11040k;
                    this.f11038i.send(messageObtain);
                    this.f11032c = System.currentTimeMillis();
                    this.f11045p = true;
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        } else if (iG < 1) {
            BDLocation bDLocation = new BDLocation();
            if (iG == -1) {
                i6 = 69;
            } else if (iG == -2) {
                i6 = 70;
            } else {
                if (iG == 0) {
                    i6 = 71;
                }
                a(bDLocation);
            }
            bDLocation.setLocType(i6);
            a(bDLocation);
        }
        synchronized (this.f11050u) {
            try {
                LocationClientOption locationClientOption = this.f11034e;
                if (locationClientOption != null && locationClientOption.scanSpan >= 1000 && !this.f11047r) {
                    if (this.f11048s == null) {
                        this.f11048s = new d(this, aVar);
                    }
                    this.f11039j.postDelayed(this.f11048s, this.f11034e.scanSpan);
                    this.f11047r = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        LocationClientOption locationClientOption = this.f11035f;
        if (locationClientOption == null) {
            return;
        }
        com.baidu.location.e.i.m0 = locationClientOption.mProxyHost;
        com.baidu.location.e.i.n0 = locationClientOption.mProxyPort;
        com.baidu.location.e.i.o0 = locationClientOption.mUsername;
        com.baidu.location.e.i.p0 = locationClientOption.mPassword;
    }

    private void g() {
        LBSAuthManager.getInstance(this.f11037h.getApplicationContext()).setPrivacyMode(f11031b);
        com.baidu.location.a.a.a().a(this.f11037h, f11030a);
    }

    public void registerLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f11039j.obtainMessage(5);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void unRegisterLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f11039j.obtainMessage(6);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BDLocation bDLocation) {
        if (this.A) {
            return;
        }
        this.f11043n = bDLocation;
        if (!this.H && bDLocation.getLocType() == 161) {
            this.G = true;
            com.baidu.location.b.a.a().a(bDLocation.getLatitude(), bDLocation.getLongitude(), bDLocation.getCoorType());
        }
        ArrayList<BDLocationListener> arrayList = this.f11041l;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.f11042m;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        if (this.f11042m == null) {
            this.f11042m = new ArrayList<>();
        }
        if (this.f11042m.contains(bDAbstractLocationListener)) {
            return;
        }
        this.f11042m.add(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        ArrayList<BDAbstractLocationListener> arrayList = this.f11042m;
        if (arrayList == null || !arrayList.contains(bDAbstractLocationListener)) {
            return;
        }
        this.f11042m.remove(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        ArrayList<BDLocationListener> arrayList = this.f11041l;
        if (arrayList == null || !arrayList.contains(bDLocationListener)) {
            return;
        }
        this.f11041l.remove(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f11036g) {
            return;
        }
        if (this.D.booleanValue()) {
            boolean zC = com.baidu.location.e.i.c(this.f11037h);
            if (this.f11035f.isOnceLocation()) {
                zC = true;
            }
            if (zC) {
                try {
                    new b().start();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f11035f.isOnceLocation()) {
            return;
        }
        this.D = Boolean.FALSE;
        this.f11033d = this.f11037h.getPackageName();
        this.f11053x = this.f11033d + "_bdls_v2.9";
        Intent intent = new Intent(this.f11037h, (Class<?>) f.class);
        try {
            intent.putExtra("debug_dev", this.E);
        } catch (Exception unused2) {
        }
        if (this.f11034e == null) {
            this.f11034e = new LocationClientOption();
        }
        intent.putExtra("cache_exception", this.f11034e.isIgnoreCacheException);
        intent.putExtra("kill_process", this.f11034e.isIgnoreKillProcess);
        intent.putExtra("auth_key", f11030a);
        intent.putExtra("proxyHost", this.f11034e.mProxyHost);
        intent.putExtra("proxyPort", this.f11034e.mProxyPort);
        intent.putExtra("username", this.f11034e.mUsername);
        intent.putExtra("password", this.f11034e.mPassword);
        intent.putExtra("cuid", LBSAuthManager.getInstance(this.f11037h).getCUID());
        try {
            this.f11037h.bindService(intent, this.K, 1);
        } catch (Exception e7) {
            e7.printStackTrace();
            this.f11036g = false;
        }
    }

    private void a(int i6) {
        if (this.f11043n.getCoorType() == null) {
            this.f11043n.setCoorType(this.f11034e.coorType);
        }
        if (this.f11045p || ((this.f11034e.location_change_notify && this.f11043n.getLocType() == 61) || this.f11043n.getLocType() == 66 || this.f11043n.getLocType() == 67 || this.f11055z || this.f11043n.getLocType() == 161)) {
            ArrayList<BDLocationListener> arrayList = this.f11041l;
            if (arrayList != null) {
                Iterator<BDLocationListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onReceiveLocation(this.f11043n);
                }
            }
            ArrayList<BDAbstractLocationListener> arrayList2 = this.f11042m;
            if (arrayList2 != null) {
                Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().onReceiveLocation(this.f11043n);
                }
            }
            if (this.f11043n.getLocType() == 66 || this.f11043n.getLocType() == 67) {
                return;
            }
            this.f11045p = false;
            this.f11052w = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i6, Notification notification) {
        try {
            Intent intent = new Intent(this.f11037h, (Class<?>) f.class);
            intent.putExtra("notification", notification);
            intent.putExtra("id", i6);
            intent.putExtra("command", 1);
            this.f11037h.startForegroundService(intent);
            this.I = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        Object obj;
        this.f11046q = false;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        LocationClientOption locationClientOption = (LocationClientOption) obj;
        if (this.f11034e.optionEquals(locationClientOption)) {
            return;
        }
        a aVar = null;
        if (this.f11034e.scanSpan != locationClientOption.scanSpan) {
            try {
                synchronized (this.f11050u) {
                    try {
                        if (this.f11047r) {
                            this.f11039j.removeCallbacks(this.f11048s);
                            this.f11047r = false;
                        }
                        if (locationClientOption.scanSpan >= 1000 && !this.f11047r) {
                            if (this.f11048s == null) {
                                this.f11048s = new d(this, aVar);
                            }
                            this.f11039j.postDelayed(this.f11048s, locationClientOption.scanSpan);
                            this.f11047r = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f11034e = new LocationClientOption(locationClientOption);
        if (this.f11038i != null && com.baidu.location.e.i.g(this.f11037h) >= 1) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 15);
                messageObtain.replyTo = this.f11040k;
                messageObtain.setData(d());
                this.f11038i.send(messageObtain);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message, int i6) {
        if (this.f11036g) {
            try {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                this.f11043n = bDLocation;
                if (bDLocation.getLocType() == 61) {
                    this.f11051v = System.currentTimeMillis();
                }
                if (this.f11043n.getLocType() == 61 || this.f11043n.getLocType() == 161) {
                    com.baidu.location.b.a.a().a(this.f11043n.getLatitude(), this.f11043n.getLongitude(), this.f11043n.getCoorType());
                }
                a(i6);
            } catch (Exception unused) {
            }
        }
    }

    private void a(BDLocation bDLocation) {
        ArrayList<BDLocationListener> arrayList = this.f11041l;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.f11042m;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z6) {
        try {
            Intent intent = new Intent(this.f11037h, (Class<?>) f.class);
            intent.putExtra("removenotify", z6);
            intent.putExtra("command", 2);
            this.f11037h.startService(intent);
            this.I = true;
        } catch (Exception unused) {
        }
    }
}
