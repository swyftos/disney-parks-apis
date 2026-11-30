package com.disney.wdpro.facilityui.fragments.maplist;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import co.FinderMapListItem;
import co.k;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.views.n;
import com.google.common.collect.m;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a implements e<k, k> {
    private final SparseBooleanArray expandCache = new SparseBooleanArray();
    private final RecyclerViewExpandableItemManager expandableItemManager;
    private List<k> listItems;
    private m<String, k> nestedListItems;
    private final g onExpandListener;
    private c onItemClick;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.maplist.a$a, reason: collision with other inner class name */
    class C0012a extends n {
        final /* synthetic */ FinderMapListItem val$characterListItem;

        C0012a(FinderMapListItem finderMapListItem) {
            this.val$characterListItem = finderMapListItem;
        }

        public void onDebouncedClick(View view) {
            if (a.this.onItemClick != null) {
                a.this.onItemClick.a(this.val$characterListItem);
            }
        }
    }

    class b extends n {
        final /* synthetic */ FinderMapListItem val$nestedCharacterListItem;

        b(FinderMapListItem finderMapListItem) {
            this.val$nestedCharacterListItem = finderMapListItem;
        }

        public void onDebouncedClick(View view) {
            if (a.this.onItemClick != null) {
                a.this.onItemClick.a(this.val$nestedCharacterListItem);
            }
        }
    }

    public interface c {
        void a(k kVar);
    }

    public a(g gVar, RecyclerViewExpandableItemManager recyclerViewExpandableItemManager) {
        this.onExpandListener = gVar;
        this.expandableItemManager = recyclerViewExpandableItemManager;
    }

    private void h() {
        for (int i = 0; i < this.listItems.size(); i++) {
            int iJ = RecyclerViewExpandableItemManager.j(i);
            if (!i(this.listItems.get(i))) {
                this.expandableItemManager.b(iJ);
            }
        }
    }

    private boolean i(k kVar) {
        return kVar != null && this.nestedListItems.get(kVar.getId()).size() > 1;
    }

    private void j(boolean z, int i, k kVar) {
        g gVar = this.onExpandListener;
        if (gVar != null) {
            gVar.w(z, i, kVar);
        }
    }

    private void k(FinderMapListItem finderMapListItem, com.disney.wdpro.facilityui.fragments.maplist.c cVar, int i) {
        l(finderMapListItem, cVar, i, false);
    }

    private void l(FinderMapListItem finderMapListItem, com.disney.wdpro.facilityui.fragments.maplist.c cVar, int i, boolean z) {
        Context context = ((RecyclerView.g0) cVar).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(context).m(finderMapListItem.getName());
        if (i(finderMapListItem)) {
            dVarM.m(com.disney.wdpro.commons.utils.m.a(context.getString(z ? n2.character_list_item_expanded : n2.character_list_item_collapsed)));
        } else {
            dVarM.m(cVar.getLocation().getText().toString());
        }
        dVarM.m(com.disney.wdpro.commons.utils.m.e(context.getString(n2.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.listItems.size())})).k(n2.accessibility_button_suffix);
        ((RecyclerView.g0) cVar).itemView.setContentDescription(dVarM.toString());
    }

    private void m(RecyclerView.g0 g0Var, FinderMapListItem finderMapListItem, int i) {
        Context context = g0Var.itemView.getContext();
        List list = this.nestedListItems.get(finderMapListItem.getId());
        g0Var.itemView.setContentDescription(new com.disney.wdpro.support.accessibility.d(context).m(finderMapListItem.getName()).m(com.disney.wdpro.commons.utils.m.a(context.getString(n2.accessibility_location))).f(com.disney.wdpro.commons.utils.m.e(context.getString(n2.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(i + 1), Integer.valueOf(list.size())})).m(((FinderMapListItem) list.get(i)).getSpot()).k(n2.accessibility_button_suffix).toString());
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public int b(int i) {
        List<k> list = this.listItems;
        if (list == null || this.nestedListItems == null) {
            return 0;
        }
        k kVar = list.get(i);
        if (this.nestedListItems.get(kVar.getId()) == null) {
            return 0;
        }
        return this.nestedListItems.get(kVar.getId()).size();
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public void c(List<k> list, m<String, k> mVar) {
        this.listItems = list;
        this.nestedListItems = mVar;
        this.expandCache.clear();
        h();
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public void d(com.disney.wdpro.facilityui.fragments.maplist.c cVar, int i, int i2) {
        k kVar = this.listItems.get(i);
        if (kVar instanceof FinderMapListItem) {
            FinderMapListItem finderMapListItem = (FinderMapListItem) kVar;
            cVar.h(finderMapListItem, new HashSet<>(), null, this.listItems.size(), i);
            k(finderMapListItem, cVar, i);
            if (i(finderMapListItem)) {
                cVar.getLocation().setVisibility(8);
                ((RecyclerView.g0) cVar).itemView.setOnClickListener(null);
                ((RecyclerView.g0) cVar).itemView.setLongClickable(false);
            } else {
                cVar.getLocation().setVisibility(0);
                ((RecyclerView.g0) cVar).itemView.setAccessibilityDelegate(null);
                ((RecyclerView.g0) cVar).itemView.setLongClickable(false);
                ((RecyclerView.g0) cVar).itemView.setClickable(true);
                ((RecyclerView.g0) cVar).itemView.setOnClickListener(new C0012a(finderMapListItem));
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public boolean e(com.disney.wdpro.facilityui.fragments.maplist.c cVar, int i, boolean z) {
        return i(this.listItems.get(i));
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public void f(com.disney.wdpro.facilityui.fragments.maplist.c cVar, boolean z, int i) {
        k kVar = this.listItems.get(i);
        if (i(kVar)) {
            boolean z2 = this.expandCache.get(i, false);
            if (!(z2 && z) && (z2 || z)) {
                cVar.t(z, true);
                this.onExpandListener.f(((RecyclerView.g0) cVar).itemView, z2, i, kVar.getId());
            } else {
                cVar.t(z, false);
            }
            this.expandCache.put(i, z);
            j(z, i, kVar);
            l((FinderMapListItem) kVar, cVar, i, z);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public void g(com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a aVar, int i, int i2, int i3) {
        k kVar = this.listItems.get(i);
        List list = this.nestedListItems.get(kVar.getId());
        k kVar2 = (k) list.get(i2);
        if ((kVar instanceof FinderMapListItem) && (kVar2 instanceof FinderMapListItem)) {
            FinderMapListItem finderMapListItem = (FinderMapListItem) kVar2;
            aVar.h(finderMapListItem, new HashSet<>(), null, list.size(), i2);
            m(aVar, (FinderMapListItem) kVar, i2);
            ((RecyclerView.g0) aVar).itemView.setOnClickListener(new b(finderMapListItem));
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.e
    public int getGroupCount() {
        List<k> list = this.listItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(c cVar) {
        this.onItemClick = cVar;
    }
}
