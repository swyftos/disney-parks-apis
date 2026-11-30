package com.disney.wdpro.facilityui.fragments.finders.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import ap.d;
import com.disney.wdpro.facilityui.adapters.f;
import com.disney.wdpro.facilityui.m2;

/* JADX INFO: loaded from: classes3.dex */
public class b extends qf0.a<d, f> {
    private static final int CHILD_VIEW_TYPE = 1;
    private static final int HEADER_VIEW_TYPE = 0;
    private static final long MAX_CHILD_COUNT = 1000;
    private ap.b expandableListAdapterHandler;

    public b(ap.b bVar) {
        setHasStableIds(true);
        this.expandableListAdapterHandler = bVar;
    }

    public int D(int i) {
        return 0;
    }

    public int N(int i, int i2) {
        return 1;
    }

    public int c(int i) {
        return this.expandableListAdapterHandler.c(i);
    }

    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void q(f fVar, int i, int i2, int i3) {
        this.expandableListAdapterHandler.h(fVar, i, i2, i3);
    }

    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void k(d dVar, int i, int i2) {
        this.expandableListAdapterHandler.g(dVar, i, i2);
        int iB = dVar.b();
        if ((Integer.MIN_VALUE & iB) != 0) {
            this.expandableListAdapterHandler.f(dVar, (iB & 4) != 0, i);
        }
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public boolean S(d dVar, int i, int i2, int i3, boolean z) {
        return this.expandableListAdapterHandler.e(dVar, i, z);
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public f K(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(m2.cell_expandable_list_item, viewGroup, false));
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

    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public d w(ViewGroup viewGroup, int i) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(m2.cell_expandable_list_group, viewGroup, false));
    }

    public void i0(ap.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("ExpandableListAdapterHandler cannot be null.");
        }
        this.expandableListAdapterHandler = bVar;
    }
}
