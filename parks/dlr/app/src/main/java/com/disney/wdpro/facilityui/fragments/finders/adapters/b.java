package com.disney.wdpro.facilityui.fragments.finders.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.adapters.f;
import com.disney.wdpro.facilityui.l2;
import lo.d;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class b extends ie0.a<d, f> {
    private static final int CHILD_VIEW_TYPE = 1;
    private static final int HEADER_VIEW_TYPE = 0;
    private static final long MAX_CHILD_COUNT = 1000;
    private lo.b expandableListAdapterHandler;

    public b(lo.b bVar) {
        setHasStableIds(true);
        this.expandableListAdapterHandler = bVar;
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void h(f fVar, int i, int i2, int i3) {
        this.expandableListAdapterHandler.f(fVar, i, i2, i3);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void d(d dVar, int i, int i2) {
        this.expandableListAdapterHandler.a(dVar, i, i2);
        int iB = dVar.b();
        if ((Integer.MIN_VALUE & iB) != 0) {
            this.expandableListAdapterHandler.d(dVar, (iB & 4) != 0, i);
        }
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public boolean D(d dVar, int i, int i2, int i3, boolean z) {
        return this.expandableListAdapterHandler.e(dVar, i, z);
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public f w(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_item, viewGroup, false));
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public d n(ViewGroup viewGroup, int i) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_group, viewGroup, false));
    }

    public void P(lo.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("ExpandableListAdapterHandler cannot be null.");
        }
        this.expandableListAdapterHandler = bVar;
    }

    public int b(int i) {
        return this.expandableListAdapterHandler.b(i);
    }

    public long getChildId(int i, int i2) {
        return (((long) i) * 1000) + ((long) i2);
    }

    public int getGroupCount() {
        return this.expandableListAdapterHandler.getGroupCount();
    }

    public long getGroupId(int i) {
        return i;
    }

    public int r(int i) {
        return 0;
    }

    public int y(int i, int i2) {
        return 1;
    }
}
