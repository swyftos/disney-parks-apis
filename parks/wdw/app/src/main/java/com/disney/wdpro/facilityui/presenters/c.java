package com.disney.wdpro.facilityui.presenters;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.facility.model.BusStopInformation;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.j0;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.facilityui.util.e0;
import com.google.common.base.s;
import com.google.common.collect.b0;
import com.google.common.collect.g2;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import x4.e;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    private final Bus bus;
    private String currentBusStopId;
    private String facilityId;
    private final p facilityUIManager;
    protected boolean isInitialized;
    private final j0 nextBusManager;
    private j0.b nextBusPushEvent;
    private com.disney.wdpro.facilityui.views.c nextBusView;
    private final v reachabilityMonitor;
    private List<Facility> currentBusStopsAvailable = new ArrayList();
    private final e5.d.a callback = new a(this);
    private final j0.a initializationFinishedCallback = new b(this);

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends e5.d.a {
        private final WeakReference<c> presenterReference;

        public a(c cVar) {
            this.presenterReference = new WeakReference<>(cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(j0.b bVar) {
            c cVar = this.presenterReference.get();
            if (cVar != null) {
                cVar.nextBusPushEvent = bVar;
                cVar.currentBusStopsAvailable = bVar.e();
                cVar.i();
                cVar.q();
            }
        }

        public void a(e5.d dVar, int i) {
            if (dVar instanceof j0.b) {
                final j0.b bVar = (j0.b) dVar;
                if (bVar.g()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.facilityui.presenters.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.c(bVar);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements j0.a {
        private final WeakReference<c> presenterReference;

        public b(c cVar) {
            this.presenterReference = new WeakReference<>(cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            c cVar = this.presenterReference.get();
            if (cVar == null || cVar.isInitialized) {
                return;
            }
            cVar.isInitialized = true;
            cVar.nextBusManager.a();
        }

        @Override // com.disney.wdpro.facilityui.manager.j0.a
        public void onFinish() {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.facilityui.presenters.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            });
        }
    }

    @Inject
    public c(j0 j0Var, p pVar, Bus bus, v vVar) {
        this.nextBusManager = (j0) s.t(j0Var, "Next bus manager can not be null");
        this.facilityUIManager = (p) s.t(pVar, "FacilityUIManager can not be null");
        this.bus = (Bus) s.s(bus);
        this.reachabilityMonitor = (v) s.s(vVar);
    }

    private boolean h() {
        return this.reachabilityMonitor.r().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet(this.nextBusPushEvent.f().size());
        Iterator<BusStopInformation> it = this.nextBusPushEvent.f().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getId());
        }
        for (Facility facility : this.currentBusStopsAvailable) {
            if (hashSet.contains(facility.getId())) {
                arrayList.add(new e(facility.getShortName() != null ? facility.getShortName() : facility.getName(), facility.getId()));
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.disney.wdpro.facilityui.presenters.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                e eVar = (e) obj;
                e eVar2 = (e) obj2;
                return b0.k().g(eVar == null ? null : (String) eVar.a, eVar2 != null ? (String) eVar2.a : null, g2.natural().nullsLast()).j();
            }
        });
        this.nextBusView.Y(arrayList);
    }

    private void o() {
        this.bus.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        j0.b bVar = this.nextBusPushEvent;
        if (bVar == null || this.currentBusStopId == null) {
            return;
        }
        for (BusStopInformation busStopInformation : bVar.f()) {
            if (this.currentBusStopId.equals(busStopInformation.getId())) {
                this.nextBusView.x(busStopInformation);
                return;
            }
        }
    }

    private void r() {
        this.facilityUIManager.b(this.facilityId);
        this.nextBusManager.a();
    }

    public void g() {
        this.nextBusManager.close();
        j0.b bVar = this.nextBusPushEvent;
        if (bVar != null) {
            bVar.d(this.callback);
        }
    }

    @Subscribe
    public void j(j0.b bVar) {
        if (!h() || bVar == null || !bVar.g()) {
            if (this.isInitialized) {
                this.nextBusView.e0(!h());
                return;
            }
            return;
        }
        this.nextBusPushEvent = bVar;
        this.currentBusStopsAvailable = bVar.e();
        if (this.isInitialized) {
            i();
            q();
        }
        j0.b bVar2 = this.nextBusPushEvent;
        if (bVar2 != null) {
            bVar2.b(this.callback);
        }
    }

    @Subscribe
    public void k(p.e eVar) {
        if (eVar.isSuccess()) {
            this.nextBusView.R((Facility) eVar.getPayload());
        }
    }

    public void l() {
        o();
        r();
    }

    public void m() {
        this.bus.unregister(this);
    }

    public void n(String str) {
        e0.b(str);
        this.currentBusStopId = str;
        q();
    }

    public void p(com.disney.wdpro.facilityui.views.c cVar, String str) {
        e0.a(str);
        this.nextBusView = (com.disney.wdpro.facilityui.views.c) s.s(cVar);
        this.facilityId = (String) s.s(str);
        this.nextBusManager.b(str, this.initializationFinishedCallback);
    }
}
