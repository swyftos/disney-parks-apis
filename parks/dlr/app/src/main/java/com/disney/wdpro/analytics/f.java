package com.disney.wdpro.analytics;

import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.net.Uri;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.EdgeCallback;
import com.adobe.marketing.mobile.ExperienceEvent;
import com.adobe.marketing.mobile.MobileCore;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Singleton
public class f implements k {
    private static final String ACP_BEACON_MAJOR = "a.beacon.major";
    private static final String ACP_BEACON_MINOR = "a.beacon.minor";
    private static final String ACP_BEACON_PROXIMITY = "a.beacon.prox";
    private static final String ACP_BEACON_UUID = "a.beacon.uuid";
    public static final String ACTION_TRACK_LOCATION = "Location";
    public static final String CURRENT_REGION_PREF_KEY = "currentRegion";
    public static final String KEY_LATITUDE = "latitude";
    public static final String KEY_LONGITUDE = "longitude";
    public static final String KEY_PRODUCTS = "&&products";
    public static final String KEY_TRACK_ACTION = "action";
    public static final String KEY_TRACK_EVENT_TYPE = "eventType";
    public static final String KEY_TRACK_STATE = "state";
    public static final String PLACES_PREFERENCES = "places";
    private static boolean initCompleted;
    private hl.a adobeTrackingHelper;
    private Map<String, String> analyticsDefaultContext;
    private l analyticsListener;
    private Context context;
    private final o crashHelper;
    private final j environment;
    private String previousAction;
    private String previousState;
    private gl.d productsCustomFormattingUtil;
    private ExecutorService analyticsExecutor = Executors.newSingleThreadExecutor();
    private List<m> trackActionPendingList = n1.i();

    public f(j jVar, o oVar, gl.d dVar, l lVar, n nVar) {
        j jVar2 = (j) com.google.common.base.s.s(jVar);
        this.environment = jVar2;
        this.crashHelper = (o) com.google.common.base.s.s(oVar);
        this.productsCustomFormattingUtil = (gl.d) com.google.common.base.s.s(dVar);
        this.analyticsListener = lVar;
        HashMap mapT = q1.t();
        this.analyticsDefaultContext = mapT;
        mapT.put("app.instance.id", jVar2.c());
        this.analyticsDefaultContext.put("buildinfo", u());
        this.adobeTrackingHelper = new hl.a(nVar);
    }

    private void A(String str, Map<String, String> map, boolean z) {
        com.google.common.base.s.z(!y.b(str), "Action must be specified.");
        Map<String, String> mapR = r();
        if (z) {
            map = v(map);
        } else if (map == null) {
            map = mapR;
        }
        if (initCompleted) {
            x(str, map);
            this.previousAction = str;
        }
        this.crashHelper.sendBreadcrumb(str);
    }

    private final void B(String str, String str2, String str3, String str4, String str5, String str6) {
        com.google.common.base.s.t(str2, "To track the service the url is required");
        String string = Uri.parse(str2).buildUpon().clearQuery().toString();
        Map<String, String> mapR = r();
        mapR.put("service.name", string);
        if (str3 != null) {
            mapR.put("service.time", str3);
        }
        if (str4 != null) {
            mapR.put("service.payloadsize", str4);
        }
        if (str5 != null) {
            mapR.put("conversationid", str5);
        }
        if (str6 != null) {
            mapR.put("httpstatus", str6);
        }
        h(str, str + ":" + string, mapR);
    }

    public static /* synthetic */ void s(Long l) {
        if (l.longValue() > 0) {
            Analytics.c();
        }
    }

    private String t() {
        String swid = this.environment.getSwid();
        return y.b(swid) ? "SwidNotPassed" : swid;
    }

    private String u() {
        return String.format("%s %s (%s)", this.environment.a(), this.environment.getVersionName(), this.environment.b());
    }

    private synchronized Map<String, String> w() {
        try {
            this.analyticsDefaultContext.put("guest.swid", t());
            String str = this.previousState;
            if (str != null) {
                this.analyticsDefaultContext.put("previous.page", str);
            }
            String str2 = this.previousAction;
            if (str2 != null) {
                this.analyticsDefaultContext.put("previous.action", str2);
            }
            if (!this.environment.d()) {
                this.analyticsDefaultContext.put("uniqueHitID", this.environment.c() + "_" + System.currentTimeMillis());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return q1.u(this.analyticsDefaultContext);
    }

    private void y(String str, Map<String, String> map, String str2) {
        HashMap map2 = new HashMap(map);
        if (map.containsKey(KEY_PRODUCTS)) {
            map2.put(this.productsCustomFormattingUtil.getMasterKey(), this.productsCustomFormattingUtil.h(map.get(KEY_PRODUCTS)));
        }
        map2.put(str2, str);
        map2.put(KEY_TRACK_EVENT_TYPE, str2);
        Edge.c(new ExperienceEvent.Builder().c(map2).a(), (EdgeCallback) null);
    }

    private void z(String str, Map<String, String> map) {
        if (this.adobeTrackingHelper.e()) {
            y(str, map, KEY_TRACK_STATE);
        }
        if (this.adobeTrackingHelper.c()) {
            MobileCore.r(str, map);
        }
        l lVar = this.analyticsListener;
        if (lVar != null) {
            lVar.b(str, map);
        }
    }

    @Override // com.disney.wdpro.analytics.k
    public synchronized void a(Application application) {
        if (initCompleted) {
            return;
        }
        this.context = application;
        this.adobeTrackingHelper.b(application);
        initCompleted = true;
    }

    @Override // com.disney.wdpro.analytics.k
    public void b(String str, Map<String, String> map) {
        A(str, map, true);
    }

    @Override // com.disney.wdpro.analytics.k
    public void c(String str, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put(KEY_TRACK_EVENT_TYPE, str);
        map2.toString();
        Objects.toString(map);
        Edge.c(new ExperienceEvent.Builder().c(map2).b(map).a(), (EdgeCallback) null);
    }

    @Override // com.disney.wdpro.analytics.k
    public void d(String str, String str2, Map<String, String> map) {
        if (k.IGNORE.equals(str)) {
            return;
        }
        Map<String, String> mapV = v(map);
        if (y.b(str)) {
            return;
        }
        if (initCompleted) {
            z(str, mapV);
            this.previousState = str;
        }
        this.crashHelper.sendBreadcrumb(str, true);
    }

    @Override // com.disney.wdpro.analytics.k
    public final void e(String str, Map.Entry<String, String>... entryArr) {
        Map<String, String> mapR = r();
        if (entryArr != null) {
            for (Map.Entry<String, String> entry : entryArr) {
                mapR.put(entry.getKey(), entry.getValue());
            }
        }
        A(str, mapR, true);
    }

    @Override // com.disney.wdpro.analytics.k
    public final void f(String str, String str2, String str3) {
        if (initCompleted) {
            B("Service Error", str, str2, null, null, str3);
        }
    }

    @Override // com.disney.wdpro.analytics.k
    public void g(Application application) {
        MobileCore.n(application);
        MobileCore.j((Map) null);
    }

    @Override // com.disney.wdpro.analytics.k
    public void h(String str, String str2, Map<String, String> map) {
        com.google.common.base.s.z(!y.b(str), "Action must be specified.");
        Map<String, String> mapV = v(map);
        if (initCompleted) {
            x(str, mapV);
        }
        this.crashHelper.sendBreadcrumb(str2);
    }

    @Override // com.disney.wdpro.analytics.k
    public final void i(String str, String str2, Map.Entry<String, String>... entryArr) {
        Map<String, String> mapR = r();
        if (entryArr != null) {
            for (Map.Entry<String, String> entry : entryArr) {
                mapR.put(entry.getKey(), entry.getValue());
            }
        }
        d(str, str2, mapR);
    }

    @Override // com.disney.wdpro.analytics.k
    public void j(String str, String str2) {
        this.analyticsDefaultContext.put(str, str2);
    }

    @Override // com.disney.wdpro.analytics.k
    public void k() {
        MobileCore.i();
    }

    @Override // com.disney.wdpro.analytics.k
    public void l(m mVar) {
        com.google.common.base.s.z(mVar != null, "analyticsModel must be specified.");
        Map<String, String> mapR = r();
        mapR.putAll(mVar.b());
        A(mVar.a(), mapR, true);
    }

    @Override // com.disney.wdpro.analytics.k
    public void m(Boolean bool) {
        this.adobeTrackingHelper.f(bool.booleanValue(), this.context);
    }

    @Override // com.disney.wdpro.analytics.k
    public final void n(String str, String str2, String str3, String str4, String str5) {
        if (initCompleted) {
            B("Service Call", str, str2, str3, str4, str5);
        }
    }

    @Override // com.disney.wdpro.analytics.k
    public void o(String str, Map.Entry<String, String>... entryArr) {
        m.a aVar = new m.a(str);
        aVar.a(w()).b(entryArr);
        this.trackActionPendingList.add(aVar.d());
    }

    @Override // com.disney.wdpro.analytics.k
    public void p(Location location, Map<String, String> map) {
        if (!initCompleted || location == null) {
            return;
        }
        Map<String, String> mapV = v(map);
        mapV.put(KEY_LATITUDE, String.valueOf(location.getLatitude()));
        mapV.put(KEY_LONGITUDE, String.valueOf(location.getLongitude()));
        x(ACTION_TRACK_LOCATION, mapV);
    }

    @Override // com.disney.wdpro.analytics.k
    public void q() {
        Analytics.b(new AdobeCallback() { // from class: com.disney.wdpro.analytics.e
            public final void b(Object obj) {
                f.s((Long) obj);
            }
        });
    }

    @Override // com.disney.wdpro.analytics.k
    public Map<String, String> r() {
        return new HashMap();
    }

    public Map<String, String> v(Map<String, String> map) {
        Map<String, String> mapW = w();
        if (map != null) {
            mapW.putAll(map);
        }
        return mapW;
    }

    public void x(String str, Map<String, String> map) {
        if (this.adobeTrackingHelper.e()) {
            y(str, map, KEY_TRACK_ACTION);
        }
        if (this.adobeTrackingHelper.c()) {
            MobileCore.q(str, map);
        }
        l lVar = this.analyticsListener;
        if (lVar != null) {
            lVar.a(str, map);
        }
    }
}
