package wo;

import com.disney.wdpro.facilityui.fragments.detail.q;
import com.disney.wdpro.support.views.j;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class e implements b {
    private final Bus bus;
    private final qo.c facilityUIAnalyticsTracker;

    @Inject
    public e(qo.c cVar, Bus bus) {
        this.facilityUIAnalyticsTracker = cVar;
        this.bus = bus;
    }

    @Override // wo.b
    public List<j> a(q qVar) {
        ArrayList arrayListI = q1.i();
        if (qVar.S()) {
            arrayListI.add(new d(qVar, this.facilityUIAnalyticsTracker, this.bus));
        }
        return arrayListI;
    }
}
