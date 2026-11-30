package qm;

import android.app.Application;
import android.content.Context;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.EdgeCallback;
import com.adobe.marketing.mobile.ExperienceEvent;
import com.adobe.marketing.mobile.MobileCore;
import com.google.common.base.v;
import com.google.common.collect.u0;
import com.google.common.collect.v0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class e implements j {
    private static boolean initCompleted;
    private sm.a adobeTrackingHelper;
    private Map<String, String> analyticsDefaultContext;
    private k analyticsListener;
    private Context context;
    private final n crashHelper;
    private final i environment;
    private String previousAction;
    private String previousState;
    private rm.d productsCustomFormattingUtil;
    private ExecutorService analyticsExecutor = Executors.newSingleThreadExecutor();
    private List<l> trackActionPendingList = u0.h();

    public e(i iVar, n nVar, rm.d dVar, k kVar, m mVar) {
        i iVar2 = (i) com.google.common.base.p.s(iVar);
        this.environment = iVar2;
        this.crashHelper = (n) com.google.common.base.p.s(nVar);
        this.productsCustomFormattingUtil = (rm.d) com.google.common.base.p.s(dVar);
        this.analyticsListener = kVar;
        HashMap mapN = v0.n();
        this.analyticsDefaultContext = mapN;
        mapN.put("app.instance.id", iVar2.d());
        this.analyticsDefaultContext.put("buildinfo", r());
        this.adobeTrackingHelper = new sm.a(mVar);
    }

    public static /* synthetic */ void p(Long l) {
        if (l.longValue() > 0) {
            Analytics.c();
        }
    }

    private String q() {
        String swid = this.environment.getSwid();
        return v.b(swid) ? "SwidNotPassed" : swid;
    }

    private String r() {
        return String.format("%s %s (%s)", this.environment.b(), this.environment.a(), this.environment.c());
    }

    private synchronized Map<String, String> u() {
        try {
            this.analyticsDefaultContext.put("guest.swid", q());
            String str = this.previousState;
            if (str != null) {
                this.analyticsDefaultContext.put("previous.page", str);
            }
            String str2 = this.previousAction;
            if (str2 != null) {
                this.analyticsDefaultContext.put("previous.action", str2);
            }
            if (!this.environment.e()) {
                this.analyticsDefaultContext.put("uniqueHitID", this.environment.d() + "_" + System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
        return v0.o(this.analyticsDefaultContext);
    }

    private void w(String str, Map<String, String> map, String str2) {
        HashMap map2 = new HashMap(map);
        if (map.containsKey("&&products")) {
            map2.put(this.productsCustomFormattingUtil.getMasterKey(), this.productsCustomFormattingUtil.h(map.get("&&products")));
        }
        map2.put(str2, str);
        map2.put("eventType", str2);
        Edge.c(new ExperienceEvent.Builder().c(map2).a(), (EdgeCallback) null);
    }

    private void x(String str, Map<String, String> map) {
        if (this.adobeTrackingHelper.e()) {
            w(str, map, "state");
        }
        if (this.adobeTrackingHelper.c()) {
            MobileCore.r(str, map);
        }
        k kVar = this.analyticsListener;
        if (kVar != null) {
            kVar.b(str, map);
        }
    }

    private void y(String str, Map<String, String> map, boolean z) {
        com.google.common.base.p.z(!v.b(str), "Action must be specified.");
        Map<String, String> mapO = o();
        if (z) {
            map = t(map);
        } else if (map == null) {
            map = mapO;
        }
        if (initCompleted) {
            v(str, map);
            this.previousAction = str;
        }
        this.crashHelper.sendBreadcrumb(str);
    }

    @Override // qm.j
    public synchronized void a(Application application) {
        if (initCompleted) {
            return;
        }
        this.context = application;
        this.adobeTrackingHelper.b(application);
        initCompleted = true;
    }

    @Override // qm.j
    public void b(String str, Map<String, String> map) {
        y(str, map, true);
    }

    @Override // qm.j
    public void c(String str, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("eventType", str);
        map2.toString();
        Objects.toString(map);
        Edge.c(new ExperienceEvent.Builder().c(map2).b(map).a(), (EdgeCallback) null);
    }

    @Override // qm.j
    public void d(String str, String str2, Map<String, String> map) {
        if ("ignore".equals(str)) {
            return;
        }
        Map<String, String> mapT = t(map);
        if (v.b(str)) {
            return;
        }
        if (initCompleted) {
            x(str, mapT);
            this.previousState = str;
        }
        this.crashHelper.sendBreadcrumb(str, true);
    }

    @Override // qm.j
    public final void e(String str, Map.Entry<String, String>... entryArr) {
        Map<String, String> mapO = o();
        if (entryArr != null) {
            for (Map.Entry<String, String> entry : entryArr) {
                mapO.put(entry.getKey(), entry.getValue());
            }
        }
        y(str, mapO, true);
    }

    @Override // qm.j
    public void f(Application application) {
        MobileCore.n(application);
        MobileCore.j((Map) null);
    }

    @Override // qm.j
    public final void g(String str, String str2, Map.Entry<String, String>... entryArr) {
        Map<String, String> mapO = o();
        if (entryArr != null) {
            for (Map.Entry<String, String> entry : entryArr) {
                mapO.put(entry.getKey(), entry.getValue());
            }
        }
        d(str, str2, mapO);
    }

    @Override // qm.j
    public void h(String str, String str2) {
        this.analyticsDefaultContext.put(str, str2);
    }

    @Override // qm.j
    public void i() {
        MobileCore.i();
    }

    @Override // qm.j
    public void j(Boolean bool) {
        this.adobeTrackingHelper.f(bool.booleanValue(), this.context);
    }

    @Override // qm.j
    public void k(String str, Map.Entry<String, String>... entryArr) {
        l.a aVar = new l.a(str);
        aVar.a(u()).b(entryArr);
        this.trackActionPendingList.add(aVar.d());
    }

    @Override // qm.j
    public void m(l lVar) {
        com.google.common.base.p.z(lVar != null, "analyticsModel must be specified.");
        Map<String, String> mapO = o();
        mapO.putAll(lVar.b());
        y(lVar.a(), mapO, true);
    }

    @Override // qm.j
    public void n() {
        Analytics.b(new AdobeCallback() { // from class: qm.d
            public final void b(Object obj) {
                e.p((Long) obj);
            }
        });
    }

    @Override // qm.j
    public Map<String, String> o() {
        return new HashMap();
    }

    public boolean s() {
        return initCompleted;
    }

    public Map<String, String> t(Map<String, String> map) {
        Map<String, String> mapU = u();
        if (map != null) {
            mapU.putAll(map);
        }
        return mapU;
    }

    public void v(String str, Map<String, String> map) {
        if (this.adobeTrackingHelper.e()) {
            w(str, map, "action");
        }
        if (this.adobeTrackingHelper.c()) {
            MobileCore.q(str, map);
        }
        k kVar = this.analyticsListener;
        if (kVar != null) {
            kVar.a(str, map);
        }
    }
}
