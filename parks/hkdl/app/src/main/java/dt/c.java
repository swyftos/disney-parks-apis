package dt;

import au.x;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.views.j;
import com.squareup.otto.Bus;
import ls.n2;
import ps.f;
import zs.m;
import zs.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c extends j {
    private final ps.c actionLocationTracker;
    private final Bus bus;
    private final m finderDetailModel;

    public static class a {
        private final x finderItem;

        a(x xVar) {
            this.finderItem = xVar;
        }

        public x a() {
            return this.finderItem;
        }
    }

    public c(n nVar, ps.c cVar, Bus bus) {
        this.actionLocationTracker = cVar;
        this.finderDetailModel = nVar.m();
        this.bus = bus;
    }

    public String f() {
        return gu.c.FIND_ON_MAP.getFormattedIdentifier();
    }

    public NavigationEntry g() {
        x xVarG = this.finderDetailModel.g();
        this.actionLocationTracker.d("FindOnMap", new f(xVarG));
        this.bus.post(new a(xVarG));
        return null;
    }

    public int j() {
        return n2.icon_maps;
    }

    public int p() {
        return n2.finder_detail_find_on_map;
    }
}
