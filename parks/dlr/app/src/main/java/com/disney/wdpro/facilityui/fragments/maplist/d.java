package com.disney.wdpro.facilityui.fragments.maplist;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.dashboard.ActionHandler;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class d extends ie0.a<c, com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a> {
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

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void h(com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a aVar, int i, int i2, int i3) {
        this.expandableListAdapterHandler.g(aVar, i, i2, i3);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, int i, int i2) {
        this.expandableListAdapterHandler.d(cVar, i, i2);
        int iB = cVar.b();
        if ((Integer.MIN_VALUE & iB) != 0) {
            this.expandableListAdapterHandler.f(cVar, (iB & 4) != 0, i);
        }
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public boolean D(c cVar, int i, int i2, int i3, boolean z) {
        return this.expandableListAdapterHandler.e(cVar, i, z);
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a w(ViewGroup viewGroup, int i) {
        return new com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_item, viewGroup, false), this.glueTextUtil, this.actionHandler, true, mo.a.LEGACY);
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public c n(ViewGroup viewGroup, int i) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_expandable_list_group, viewGroup, false), this.glueTextUtil, this.actionHandler);
    }

    public void P(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("ExpandableListAdapterHandler cannot be null.");
        }
        this.expandableListAdapterHandler = eVar;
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
