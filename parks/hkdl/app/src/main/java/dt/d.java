package dt;

import com.disney.wdpro.support.views.j;
import com.google.common.collect.u0;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import zs.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d implements b {
    private final Bus bus;
    private final ps.c facilityUIAnalyticsTracker;

    @Inject
    public d(ps.c cVar, Bus bus) {
        this.facilityUIAnalyticsTracker = cVar;
        this.bus = bus;
    }

    @Override // dt.b
    public List<j> a(n nVar) {
        ArrayList arrayListH = u0.h();
        if (nVar.S()) {
            arrayListH.add(new c(nVar, this.facilityUIAnalyticsTracker, this.bus));
        }
        return arrayListH;
    }
}
