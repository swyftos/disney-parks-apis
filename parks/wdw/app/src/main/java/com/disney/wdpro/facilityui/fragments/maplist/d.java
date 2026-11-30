package com.disney.wdpro.facilityui.fragments.maplist;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.support.dashboard.ActionHandler;

/* JADX INFO: loaded from: classes3.dex */
public class d extends qf0.a<c, com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a> {
    private static final int CHILD_VIEW_TYPE = 1;
    private static final int HEADER_VIEW_TYPE = 0;
    private static final long MAX_CHILD_COUNT = 1000;
    private final ActionHandler actionHandler;
    private e expandableListAdapterHandler;
    private final l glueTextUtil;

    public d(e eVar, l lVar, ActionHandler actionHandler) {
        setHasStableIds(true);
        this.expandableListAdapterHandler = eVar;
        this.glueTextUtil = lVar;
        this.actionHandler = actionHandler;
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
    public void q(com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a aVar, int i, int i2, int i3) {
        this.expandableListAdapterHandler.f(aVar, i, i2, i3);
    }

    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void k(c cVar, int i, int i2) {
        this.expandableListAdapterHandler.a(cVar, i, i2);
        int iB = cVar.b();
        if ((Integer.MIN_VALUE & iB) != 0) {
            this.expandableListAdapterHandler.e(cVar, (iB & 4) != 0, i);
        }
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public boolean S(c cVar, int i, int i2, int i3, boolean z) {
        return this.expandableListAdapterHandler.b(cVar, i, z);
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a K(ViewGroup viewGroup, int i) {
        return new com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a(LayoutInflater.from(viewGroup.getContext()).inflate(m2.cell_expandable_list_item, viewGroup, false), this.glueTextUtil, this.actionHandler, true, bp.a.LEGACY);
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
    public c w(ViewGroup viewGroup, int i) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(m2.cell_expandable_list_group, viewGroup, false), this.glueTextUtil, this.actionHandler);
    }

    public void i0(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("ExpandableListAdapterHandler cannot be null.");
        }
        this.expandableListAdapterHandler = eVar;
    }
}
