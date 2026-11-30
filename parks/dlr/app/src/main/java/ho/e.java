package ho;

import com.disney.wdpro.facilityui.fragments.detail.q;
import com.disney.wdpro.support.views.j;
import com.google.common.collect.n1;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e implements b {
    private final Bus bus;
    private final ao.c facilityUIAnalyticsTracker;

    @Inject
    public e(ao.c cVar, Bus bus) {
        this.facilityUIAnalyticsTracker = cVar;
        this.bus = bus;
    }

    @Override // ho.b
    public List<j> a(q qVar) {
        ArrayList arrayListI = n1.i();
        if (qVar.S()) {
            arrayListI.add(new d(qVar, this.facilityUIAnalyticsTracker, this.bus));
        }
        return arrayListI;
    }
}
