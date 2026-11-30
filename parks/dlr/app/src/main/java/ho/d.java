package ho;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.fragments.detail.p;
import com.disney.wdpro.facilityui.fragments.detail.q;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.views.j;
import com.squareup.otto.Bus;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class d extends j {
    private final ao.c actionLocationTracker;
    private final Bus bus;
    private final p finderDetailModel;

    public static class a {
        private final x finderItem;

        a(x xVar) {
            this.finderItem = xVar;
        }

        public x a() {
            return this.finderItem;
        }
    }

    public d(q qVar, ao.c cVar, Bus bus) {
        this.actionLocationTracker = cVar;
        this.finderDetailModel = qVar.m();
        this.bus = bus;
    }

    public String getIdentifier() {
        return com.disney.wdpro.facilityui.util.c.FIND_ON_MAP.getFormattedIdentifier();
    }

    public NavigationEntry getNavigationEntry() {
        x xVarG = this.finderDetailModel.g();
        this.actionLocationTracker.c("FindOnMap", new ao.g(xVarG));
        this.bus.post(new a(xVarG));
        return null;
    }

    public int iconStringResource() {
        return n2.icon_maps;
    }

    public int textResource() {
        return n2.finder_detail_find_on_map;
    }
}
