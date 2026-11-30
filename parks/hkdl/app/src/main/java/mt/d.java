package mt;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import bp.l;
import com.disney.wdpro.support.dashboard.ActionHandler;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d extends cf0.a<c, nt.e.a> {
    private final ActionHandler actionHandler;
    private e expandableListAdapterHandler;
    private final l glueTextUtil;

    public d(e eVar, l lVar, ActionHandler actionHandler) {
        setHasStableIds(true);
        this.expandableListAdapterHandler = eVar;
        this.glueTextUtil = lVar;
        this.actionHandler = actionHandler;
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void f(nt.e.a aVar, int i, int i2, int i3) {
        this.expandableListAdapterHandler.e(aVar, i, i2, i3);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void c(c cVar, int i, int i2) {
        this.expandableListAdapterHandler.d(cVar, i, i2);
        int iD = cVar.d();
        if ((Integer.MIN_VALUE & iD) != 0) {
            this.expandableListAdapterHandler.g(cVar, (iD & 4) != 0, i);
        }
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public boolean D(c cVar, int i, int i2, int i3, boolean z) {
        return this.expandableListAdapterHandler.f(cVar, i, z);
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public nt.e.a t(ViewGroup viewGroup, int i) {
        return new nt.e.a(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_item, viewGroup, false), this.glueTextUtil, this.actionHandler, true, rt.a.LEGACY);
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public c k(ViewGroup viewGroup, int i) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_group, viewGroup, false), this.glueTextUtil, this.actionHandler);
    }

    public void P(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("ExpandableListAdapterHandler cannot be null.");
        }
        this.expandableListAdapterHandler = eVar;
    }

    public int a() {
        return this.expandableListAdapterHandler.a();
    }

    public int b(int i) {
        return this.expandableListAdapterHandler.b(i);
    }

    public int o(int i) {
        return 0;
    }

    public long p(int i, int i2) {
        return (((long) i) * 1000) + ((long) i2);
    }

    public long u(int i) {
        return i;
    }

    public int x(int i, int i2) {
        return 1;
    }
}
