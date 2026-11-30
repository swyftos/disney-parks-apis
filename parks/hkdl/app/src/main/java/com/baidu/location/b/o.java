package com.baidu.location.b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f11440a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f11447h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.location.c.m f11441b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.baidu.location.c.b f11442c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet<String> f11443d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11444e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11445f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11446g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11448i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Handler f11449j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f11450k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f11451l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11452m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f11453n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11454o = 0;

    static class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f11455o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f11456p;

        public a() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            stringBuffer.append("&prod=");
            stringBuffer.append(com.baidu.location.e.c.a);
            stringBuffer.append("&resid=");
            stringBuffer.append("12");
            String str = com.baidu.location.e.c.e;
            if (str == null) {
                str = "";
            }
            stringBuffer.append("&mapver=");
            stringBuffer.append(str);
            stringBuffer.append(com.baidu.location.e.i.e(com.baidu.location.f.getServiceContext()));
            stringBuffer.append("&cu=");
            stringBuffer.append(com.baidu.location.e.c.a().b());
            stringBuffer.append("&error=");
            stringBuffer.append(this.f11456p);
            if (this.f11455o > 0) {
                stringBuffer.append("&tm=");
                stringBuffer.append(this.f11455o);
            }
            ((com.baidu.location.e.g) this).g.put("info", Jni.encodeTp4(stringBuffer.toString()));
            ((com.baidu.location.e.g) this).g.put("qt", "monitor");
        }

        public void a(boolean z6) {
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
        }
    }

    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                int i6 = message.what;
                if (i6 == 21) {
                    o.this.a(message);
                } else if (i6 == 62 || i6 == 63) {
                    o.this.a();
                }
            }
        }
    }

    class c extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f11458o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f11459p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f11460q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        long f11461r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        long f11462s = 0;

        public c() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            if ((com.baidu.location.e.i.f || com.baidu.location.e.i.h) && o.this.f11450k != null && o.this.f11451l != null) {
                this.f11459p += String.format(Locale.CHINA, "&ki=%s&sn=%s", o.this.f11450k, o.this.f11451l);
            }
            if (p.a().b()) {
                this.f11459p += "&enc=2";
            }
            String strQ = com.baidu.location.c.h.a().q();
            if (strQ != null) {
                ((com.baidu.location.e.g) this).m = Jni.encodeTp4(strQ);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f11459p);
            this.f11459p = null;
            if (this.f11458o == null) {
                this.f11458o = b0.b();
            }
            ((com.baidu.location.e.g) this).g.put("bloc", strEncodeTp4);
            String str = this.f11458o;
            if (str != null) {
                ((com.baidu.location.e.g) this).g.put("up", str);
            }
            ((com.baidu.location.e.g) this).g.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
            ((com.baidu.location.e.g) this).n = 0L;
        }

        public void a(String str, long j6) {
            this.f11459p = str;
            this.f11461r = System.currentTimeMillis();
            this.f11460q = j6;
            ExecutorService executorServiceB = z.a().b();
            if (com.baidu.location.e.i.b()) {
                a(executorServiceB, false, (String) null);
            } else if (executorServiceB != null) {
                a(executorServiceB, com.baidu.location.e.e.b);
            } else {
                b(com.baidu.location.e.e.b);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r12 = ((com.baidu.location.e.g) r11).e;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(boolean z6) {
            String strB;
            BDLocation bDLocation;
            Message messageObtainMessage;
            if (!z6 || strB == null) {
                Message messageObtainMessage2 = o.this.f11449j.obtainMessage(63);
                messageObtainMessage2.obj = "HttpStatus error";
                messageObtainMessage2.sendToTarget();
            } else {
                try {
                    o.f11440a = strB;
                    if (strB.contains("enc3")) {
                        strB = com.baidu.location.e.i.d(strB);
                    } else if (strB.contains("enc") && p.a().b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (jSONObject.has("enc")) {
                                strB = p.a().b(jSONObject.getString("enc"));
                            }
                        } catch (Exception unused) {
                        }
                    }
                    int iOptInt = 1;
                    if (strB.contains("net_loc_save")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strB);
                            JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                            if (jSONObject3 != null && jSONObject3.has("net_loc_save")) {
                                iOptInt = jSONObject3.optInt("net_loc_save", 1);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strB);
                        bDLocation.getLocType();
                        if (com.baidu.location.e.i.h(com.baidu.location.f.getServiceContext()) && bDLocation.getLocType() == 161) {
                            bDLocation.setLocType(BDLocation.TypeCoarseLocation);
                            bDLocation.setRadius(2000.0f);
                        }
                        if (bDLocation.getLocType() == 161) {
                            m.a().a(strB);
                        }
                        if (w.a().d()) {
                            bDLocation.setDirection(w.a().e());
                        }
                    } catch (Exception e7) {
                        e7.printStackTrace();
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(0);
                    }
                    this.f11458o = null;
                    if (bDLocation.getLocType() == 0 && bDLocation.getLatitude() == Double.MIN_VALUE && bDLocation.getLongitude() == Double.MIN_VALUE) {
                        messageObtainMessage = o.this.f11449j.obtainMessage(63);
                        messageObtainMessage.obj = "HttpStatus error";
                    } else {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f11461r) / 1000;
                        if (jCurrentTimeMillis < 0) {
                            jCurrentTimeMillis = 0;
                        }
                        if (this.f11460q < 0) {
                            this.f11460q = 0L;
                        }
                        bDLocation.setDelayTime(this.f11460q + jCurrentTimeMillis);
                        messageObtainMessage = o.this.f11449j.obtainMessage(21);
                        messageObtainMessage.obj = bDLocation;
                        messageObtainMessage.arg1 = iOptInt;
                    }
                    messageObtainMessage.sendToTarget();
                } catch (Exception unused3) {
                    Message messageObtainMessage3 = o.this.f11449j.obtainMessage(63);
                    messageObtainMessage3.obj = "HttpStatus error";
                    messageObtainMessage3.sendToTarget();
                }
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
        }
    }

    public abstract void a();

    public abstract void a(Message message);

    public String b() {
        String strC = d.a().c();
        String str = com.baidu.location.c.h.a().l() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(com.baidu.location.c.h.a().g()));
        if (System.currentTimeMillis() - this.f11453n > 60000) {
            this.f11453n = System.currentTimeMillis();
            String strC2 = com.baidu.location.e.i.c();
            if (!TextUtils.isEmpty(strC2)) {
                str = str + "&qcip6c=" + strC2;
            }
        }
        if (this.f11444e) {
            this.f11444e = false;
        } else if (!this.f11446g) {
            String strE = b0.e();
            if (strE != null) {
                str = str + strE;
            }
            this.f11446g = true;
        }
        return str + strC;
    }

    public String a(String str) {
        com.baidu.location.c.m mVar;
        String strO;
        if (this.f11450k == null) {
            this.f11450k = com.baidu.location.a.a.b(com.baidu.location.f.getServiceContext());
        }
        if (this.f11451l == null) {
            this.f11451l = com.baidu.location.a.a.c(com.baidu.location.f.getServiceContext());
        }
        com.baidu.location.c.b bVar = this.f11442c;
        if (bVar == null || !bVar.a()) {
            this.f11442c = com.baidu.location.c.h.a().f();
        }
        com.baidu.location.c.m mVar2 = this.f11441b;
        if (mVar2 == null || !mVar2.b()) {
            this.f11441b = com.baidu.location.c.h.a().r();
        }
        Location locationG = com.baidu.location.c.f.a().j() ? com.baidu.location.c.f.a().g() : null;
        com.baidu.location.c.b bVar2 = this.f11442c;
        if ((bVar2 == null || bVar2.d() || this.f11442c.c()) && (((mVar = this.f11441b) == null || mVar.a() == 0) && locationG == null)) {
            return null;
        }
        String strB = b();
        if (m.a().d() == -2) {
            strB = strB + "&imo=1";
        }
        int iB = com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext());
        if (iB >= 0) {
            strB = strB + "&lmd=" + iB;
            if (!this.f11452m) {
                this.f11452m = true;
                try {
                    if (com.baidu.location.f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strB = strB + "&rtt=1";
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        com.baidu.location.c.m mVar3 = this.f11441b;
        if ((mVar3 == null || mVar3.a() == 0) && (strO = com.baidu.location.c.h.a().o()) != null) {
            strB = strO + strB;
        }
        if (com.baidu.location.c.h.a().m()) {
            strB = strB + "&wf_freq=1";
        }
        String str2 = strB;
        if (!this.f11445f) {
            return com.baidu.location.e.i.a(this.f11442c, this.f11441b, locationG, str2, 0);
        }
        this.f11445f = false;
        return com.baidu.location.e.i.a(this.f11442c, this.f11441b, locationG, str2, 0, true);
    }
}
