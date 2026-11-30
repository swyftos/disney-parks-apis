package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f11467a = 12000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f11468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f11469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LocationClient f11470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f11471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f11472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<c> f11473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BDLocation f11476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f11477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11478l;

    @Instrumented
    private class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        private String a(BDLocation bDLocation) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", bDLocation.getLatitude());
                jSONObject.put("longitude", bDLocation.getLongitude());
                jSONObject.put("radius", bDLocation.getRadius());
                jSONObject.put("errorcode", 1);
                if (bDLocation.hasAltitude()) {
                    jSONObject.put("altitude", bDLocation.getAltitude());
                }
                if (bDLocation.hasSpeed()) {
                    jSONObject.put("speed", bDLocation.getSpeed() / 3.6f);
                }
                if (bDLocation.getLocType() == 61) {
                    jSONObject.put("direction", bDLocation.getDirection());
                }
                if (bDLocation.getBuildingName() != null) {
                    jSONObject.put("buildingname", bDLocation.getBuildingName());
                }
                if (bDLocation.getBuildingID() != null) {
                    jSONObject.put("buildingid", bDLocation.getBuildingID());
                }
                if (bDLocation.getFloor() != null) {
                    jSONObject.put("floor", bDLocation.getFloor());
                }
                return JSONObjectInstrumentation.toString(jSONObject);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.baidu.location.b.q$a] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    c cVar = (c) message.obj;
                    if (q.this.f11473g != null) {
                        q.this.f11473g.add(cVar);
                    }
                    if (q.this.f11470d != null) {
                        if (q.this.f11470d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - q.this.f11475i;
                            if (q.this.f11476j != null && jCurrentTimeMillis <= 10000) {
                                Message messageObtainMessage = q.this.f11472f.obtainMessage(2);
                                messageObtainMessage.obj = q.this.f11476j;
                                messageObtainMessage.sendToTarget();
                                return;
                            }
                        }
                        if (q.this.f11478l) {
                            q.this.f11472f.removeCallbacks(q.this.f11477k);
                            q.this.f11478l = false;
                        }
                        if (q.this.f11477k == null) {
                            q qVar = q.this;
                            qVar.f11477k = new g();
                        }
                        q.this.f11472f.postDelayed(q.this.f11477k, q.f11467a);
                        q.this.f11478l = true;
                        return;
                    }
                    return;
                case 2:
                    a(a((BDLocation) message.obj));
                    return;
                case 3:
                    if (q.this.f11473g == null) {
                        q.this.f11473g = new ArrayList();
                    } else {
                        q.this.f11473g.clear();
                    }
                    q.this.f11470d.registerLocationListener(q.this.f11471e);
                    return;
                case 4:
                    if (q.this.f11473g != null) {
                        q.this.f11473g.clear();
                        q.this.f11473g = null;
                    }
                    q.this.f11470d.unRegisterLocationListener(q.this.f11471e);
                    q.this.f11475i = 0L;
                    q.this.f11476j = null;
                    if (q.this.f11477k != null && q.this.f11478l) {
                        q.this.f11472f.removeCallbacks(q.this.f11477k);
                    }
                    q.this.f11478l = false;
                    q.this.f11469c.removeJavascriptInterface("BaiduLocAssistant");
                    return;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = JSONObjectInstrumentation.toString(jSONObject);
                        break;
                    } catch (Exception unused) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                case 6:
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorcode", 2);
                        string = JSONObjectInstrumentation.toString(jSONObject2);
                        break;
                    } catch (Exception unused2) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            a(string);
        }

        private void a(String str) {
            if (q.this.f11478l) {
                q.this.f11472f.removeCallbacks(q.this.f11477k);
                q.this.f11478l = false;
            }
            if (q.this.f11473g == null || q.this.f11473g.size() <= 0) {
                return;
            }
            Iterator it = q.this.f11473g.iterator();
            while (it.hasNext()) {
                try {
                    c cVar = (c) it.next();
                    if (cVar.b() != null) {
                        String str2 = "javascript:" + cVar.b() + "('" + str + "')";
                        WebView webView = q.this.f11469c;
                        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                        webView.loadUrl(str2);
                    }
                    it.remove();
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f11481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f11482c;

        c(String str) {
            this.f11480a = null;
            this.f11481b = null;
            this.f11482c = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("action")) {
                    this.f11480a = jSONObject.getString("action");
                }
                if (jSONObject.has("callback")) {
                    this.f11481b = jSONObject.getString("callback");
                }
                if (jSONObject.has("timeout")) {
                    long j6 = jSONObject.getLong("timeout");
                    if (j6 >= 1000) {
                        long unused = q.f11467a = j6;
                    }
                }
                this.f11482c = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.f11480a = null;
                this.f11481b = null;
            }
        }

        public String a() {
            return this.f11480a;
        }

        public String b() {
            return this.f11481b;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final q f11484a = new q();
    }

    private class e {
        private e() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !q.this.f11474h) {
                return;
            }
            c cVar = q.this.new c(str);
            if (cVar.a() == null || !cVar.a().equals("requestLoc") || q.this.f11472f == null) {
                return;
            }
            Message messageObtainMessage = q.this.f11472f.obtainMessage(1);
            messageObtainMessage.obj = cVar;
            messageObtainMessage.sendToTarget();
        }

        @JavascriptInterface
        public void showLog(String str) {
        }
    }

    public class f extends BDAbstractLocationListener {
        public f() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            Message messageObtainMessage;
            String str;
            if (!q.this.f11474h || bDLocation == null) {
                return;
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            int locType = bDLocation2.getLocType();
            String coorType = bDLocation2.getCoorType();
            if (locType == 61 || locType == 161 || locType == 66) {
                if (coorType != null) {
                    if (coorType.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) {
                        bDLocation2 = LocationClient.getBDLocationInCoorType(bDLocation2, "gcj2wgs");
                    } else {
                        if (coorType.equals("bd09")) {
                            str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                        } else if (coorType.equals(BDLocation.BDLOCATION_GCJ02_TO_BD09LL)) {
                            str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
                        }
                        bDLocation2 = LocationClient.getBDLocationInCoorType(LocationClient.getBDLocationInCoorType(bDLocation2, str), "gcj2wgs");
                    }
                }
                q.this.f11475i = System.currentTimeMillis();
                q.this.f11476j = new BDLocation(bDLocation2);
                messageObtainMessage = q.this.f11472f.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = q.this.f11472f.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    private class g implements Runnable {
        private g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.f11478l = false;
            q.this.f11472f.obtainMessage(6).sendToTarget();
        }
    }

    private q() {
        this.f11468b = null;
        this.f11470d = null;
        this.f11471e = new f();
        this.f11472f = null;
        this.f11473g = null;
        this.f11474h = false;
        this.f11475i = 0L;
        this.f11476j = null;
        this.f11477k = null;
        this.f11478l = false;
    }

    public void b() {
        if (this.f11474h) {
            this.f11472f.obtainMessage(4).sendToTarget();
            this.f11474h = false;
        }
    }

    public static q a() {
        return d.f11484a;
    }

    public void a(Context context, WebView webView, LocationClient locationClient) {
        if (this.f11474h) {
            return;
        }
        this.f11468b = context;
        this.f11469c = webView;
        this.f11470d = locationClient;
        b bVar = new b(Looper.getMainLooper());
        this.f11472f = bVar;
        bVar.obtainMessage(3).sendToTarget();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        this.f11469c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f11469c.removeJavascriptInterface("accessibility");
        this.f11469c.removeJavascriptInterface("accessibilityTraversal");
        a(this.f11469c);
        this.f11474h = true;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    private void a(WebView webView) {
        webView.addJavascriptInterface(new e(), "BaiduLocAssistant");
    }
}
