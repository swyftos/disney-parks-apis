package u90;

import android.location.Location;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.wayfinding.model.d;
import com.disney.wdpro.wayfinding.model.e;
import com.disney.wdpro.wayfindingui.utils.k;
import com.disney.wdpro.wayfindingui.utils.m;
import com.disney.wdpro.wayfindingui.utils.o;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class b implements u90.a {
    private static final double FIRST_STEP_OFF_PATH_DISTANCE = 27.432d;
    private static final long NAVIGATION_UPDATE_INTERVAL = 5000;
    private static final String TAG_LISTENER = "ROUTING_LISTENER";
    private Bus bus;
    private int currentStep;
    private boolean fetchingNewRoute;
    private boolean isRouting;
    private l locationMonitor;
    private double maxStepTolerance;
    private double minStepTolerance;
    private boolean[] reachedSteps;
    private d route;
    private List<p> routePoints;
    private List<String> routingListeners = q1.i();
    private List<a> stepInfoList;
    private com.disney.wdpro.wayfindingui.manager.c wayfindingUIManager;

    private static class a {
        private e step;
        private double stepTolerance;

        public a(e eVar, double d) {
            this.step = eVar;
            this.stepTolerance = d;
        }
    }

    @Inject
    public b(Bus bus, l lVar, com.disney.wdpro.wayfindingui.manager.b bVar, com.disney.wdpro.wayfindingui.manager.c cVar) {
        this.locationMonitor = lVar;
        this.bus = bus;
        this.wayfindingUIManager = cVar;
        this.maxStepTolerance = m.a(bVar.a());
        this.minStepTolerance = m.a(bVar.c());
    }

    private double g(e eVar, e eVar2) {
        double dB = o.b(new p(eVar.m().lat, eVar.m().lng), new p(eVar2.m().lat, eVar2.m().lng)) / 2.0d;
        double d = this.minStepTolerance;
        if (dB < d) {
            return d;
        }
        double d2 = this.maxStepTolerance;
        return dB > d2 ? d2 : dB;
    }

    private List<a> h(d dVar) {
        ArrayList arrayListI = q1.i();
        for (int i = 0; i < dVar.o().size(); i++) {
            double dG = this.maxStepTolerance;
            if (i > 1) {
                dG = g(dVar.n(i - 1), dVar.n(i));
            }
            arrayListI.add(new a(dVar.n(i), dG));
        }
        return arrayListI;
    }

    private boolean i(p pVar) {
        int i = this.currentStep;
        return com.disney.wdpro.wayfindingui.utils.l.a(pVar, this.routePoints, true, i == 0 ? FIRST_STEP_OFF_PATH_DISTANCE : this.stepInfoList.get(i).stepTolerance);
    }

    private void n() {
        this.isRouting = false;
        this.locationMonitor.e(TAG_LISTENER);
    }

    private void o() {
        if (this.currentStep < this.route.o().size()) {
            Bus bus = this.bus;
            int i = this.currentStep;
            bus.post(new u90.a.d(i, this.reachedSteps[i]));
        }
    }

    private boolean p(p pVar, a aVar, double d) {
        return o.b(pVar, new p(aVar.step.e().lat, aVar.step.e().lng)) < d + aVar.stepTolerance;
    }

    private boolean q(p pVar, a aVar, double d) {
        return o.b(pVar, new p(aVar.step.m().lat, aVar.step.m().lng)) < d + aVar.stepTolerance;
    }

    private void r() {
        this.isRouting = true;
        this.locationMonitor.d(5000L, 2.0f, TAG_LISTENER, false);
    }

    private boolean s(p pVar, double d) {
        boolean zQ = q(pVar, this.stepInfoList.get(this.currentStep), d);
        boolean zQ2 = false;
        boolean z = this.currentStep == this.stepInfoList.size() - 1;
        boolean[] zArr = this.reachedSteps;
        int i = this.currentStep;
        boolean z2 = zArr[i];
        if (!z2 && zQ) {
            zArr[i] = true;
            return true;
        }
        if (z2 && !zQ && !z) {
            this.currentStep = i + 1;
            return true;
        }
        int i2 = i + 1;
        while (i2 < this.stepInfoList.size() && !zQ2) {
            zQ2 = q(pVar, this.stepInfoList.get(i2), d);
            if (!zQ2 || this.currentStep >= this.stepInfoList.size() - 1) {
                i2++;
            } else {
                this.currentStep = i2;
                i2++;
                zQ2 = true;
            }
        }
        return zQ2;
    }

    @Override // u90.a
    public int a() {
        return this.currentStep;
    }

    @Override // u90.a
    public void b(d dVar) {
        this.currentStep = 0;
        this.route = dVar;
        List<a> listH = h(dVar);
        this.stepInfoList = listH;
        this.reachedSteps = new boolean[listH.size()];
        this.routePoints = k.a(dVar.k());
        this.isRouting = true;
        this.locationMonitor.d(5000L, 2.0f, TAG_LISTENER, false);
        try {
            this.bus.register(this);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // u90.a
    public void c(String str) {
        this.routingListeners.remove(str);
        if (this.routingListeners.isEmpty() && this.isRouting) {
            n();
        }
    }

    @Override // u90.a
    public void d(String str) {
        this.routingListeners.add(str);
        if (this.isRouting || this.route == null) {
            return;
        }
        r();
    }

    @Override // u90.a
    public void e() {
        if (this.isRouting) {
            this.bus.unregister(this);
            this.locationMonitor.e(TAG_LISTENER);
            this.route = null;
            this.stepInfoList.clear();
            this.reachedSteps = null;
            this.routePoints.clear();
            this.isRouting = false;
        }
    }

    @Override // u90.a
    public boolean f() {
        return this.isRouting;
    }

    @Override // u90.a
    public d getRoute() {
        return this.route;
    }

    @Subscribe
    public void j(com.disney.wdpro.wayfindingui.manager.c.a aVar) {
        if (aVar.b()) {
            List<d> listB = m.b(aVar.a());
            if (listB.isEmpty()) {
                this.bus.post(new u90.a.b(null));
            } else {
                d dVar = listB.get(0);
                this.route = dVar;
                this.routePoints = k.a(dVar.k());
                this.bus.post(new u90.a.b(this.route));
                b(this.route);
            }
        } else {
            this.bus.post(new u90.a.b(null));
        }
        this.fetchingNewRoute = false;
    }

    @Override // u90.a
    public Location k() {
        return this.locationMonitor.c(true);
    }

    @Subscribe
    public void l(com.disney.wdpro.commons.monitor.m.d dVar) {
        if (this.fetchingNewRoute || !this.isRouting) {
            return;
        }
        Location locationA = dVar.a();
        p pVar = new p(locationA.getLatitude(), locationA.getLongitude());
        if (!i(pVar)) {
            this.bus.post(new u90.a.c());
            this.wayfindingUIManager.h(pVar, new p(this.route.g().lat, this.route.g().lng));
            this.fetchingNewRoute = true;
            return;
        }
        if (s(pVar, locationA.getAccuracy())) {
            o();
        }
        if (this.currentStep == this.route.o().size() - 1) {
            List<a> list = this.stepInfoList;
            if (p(pVar, list.get(list.size() - 1), locationA.getAccuracy())) {
                this.bus.post(new u90.a.C0045a());
                e();
            }
        }
    }

    @Subscribe
    public void m(com.disney.wdpro.commons.monitor.m.b bVar) {
    }
}
