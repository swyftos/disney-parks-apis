package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.BusStopInformation;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class l0 implements j0 {
    private static final int SECONDS_RETRIEVAL_DELAY = 5;
    private final oo.m facilityRepository;
    private final oo.c0 nextBusRepository;

    @Inject
    public l0(oo.c0 c0Var, oo.m mVar) {
        this.nextBusRepository = c0Var;
        this.facilityRepository = mVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.j0
    public j0.b a() {
        com.disney.wdpro.dash.g<BusStopInformation> gVarB = this.nextBusRepository.b();
        if (gVarB != null && !gVarB.y0()) {
            try {
                Thread.sleep(TimeUnit.SECONDS.toMillis(5L));
                gVarB = this.nextBusRepository.b();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                gVarB = null;
            }
        }
        if (gVarB != null) {
            gVarB.load();
        }
        ArrayList arrayList = new ArrayList();
        if (gVarB != null && !gVarB.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (BusStopInformation busStopInformation : gVarB) {
                if (busStopInformation != null && busStopInformation.getId() != null) {
                    arrayList2.add(busStopInformation.getId());
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(this.facilityRepository.n(arrayList2));
            }
        }
        return new j0.b(gVarB, arrayList);
    }

    @Override // com.disney.wdpro.facilityui.manager.j0
    public void b(String str, final j0.a aVar) {
        close();
        oo.c0 c0Var = this.nextBusRepository;
        Objects.requireNonNull(aVar);
        c0Var.a(str, new oo.c0.a() { // from class: com.disney.wdpro.facilityui.manager.k0
            @Override // oo.c0.a
            public final void a() {
                aVar.onFinish();
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.manager.j0
    public void close() {
        this.nextBusRepository.close();
    }
}
