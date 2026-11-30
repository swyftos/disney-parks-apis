package lt;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kt.d;
import ls.l2;
import ns.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b extends cf0.a<d, f> {
    private kt.b expandableListAdapterHandler;

    public b(kt.b bVar) {
        setHasStableIds(true);
        this.expandableListAdapterHandler = bVar;
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void f(f fVar, int i, int i2, int i3) {
        this.expandableListAdapterHandler.e(fVar, i, i2, i3);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void c(d dVar, int i, int i2) {
        this.expandableListAdapterHandler.d(dVar, i, i2);
        int iD = dVar.d();
        if ((Integer.MIN_VALUE & iD) != 0) {
            this.expandableListAdapterHandler.f(dVar, (iD & 4) != 0, i);
        }
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public boolean D(d dVar, int i, int i2, int i3, boolean z) {
        return this.expandableListAdapterHandler.g(dVar, i, z);
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public f t(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_item, viewGroup, false));
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public d k(ViewGroup viewGroup, int i) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_group, viewGroup, false));
    }

    public void P(kt.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("ExpandableListAdapterHandler cannot be null.");
        }
        this.expandableListAdapterHandler = bVar;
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
