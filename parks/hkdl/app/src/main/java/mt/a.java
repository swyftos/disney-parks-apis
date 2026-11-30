package mt;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.disney.wdpro.support.views.n;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import java.util.HashSet;
import java.util.List;
import ls.n2;
import ts.FinderMapListItem;
import ts.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a implements e<k, k> {
    private final SparseBooleanArray expandCache = new SparseBooleanArray();
    private final RecyclerViewExpandableItemManager expandableItemManager;
    private List<k> listItems;
    private com.google.common.collect.k<String, k> nestedListItems;
    private final g onExpandListener;
    private c onItemClick;

    /* JADX INFO: renamed from: mt.a$a, reason: collision with other inner class name */
    class C0103a extends n {
        final /* synthetic */ FinderMapListItem val$characterListItem;

        C0103a(FinderMapListItem finderMapListItem) {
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

    private void i() {
        for (int i = 0; i < this.listItems.size(); i++) {
            int iJ = RecyclerViewExpandableItemManager.j(i);
            if (!j(this.listItems.get(i))) {
                this.expandableItemManager.b(iJ);
            }
        }
    }

    private boolean j(k kVar) {
        return kVar != null && this.nestedListItems.J(kVar.getId()).size() > 1;
    }

    private void k(boolean z, int i, k kVar) {
        g gVar = this.onExpandListener;
        if (gVar != null) {
            gVar.T1(z, i, kVar);
        }
    }

    private void l(FinderMapListItem finderMapListItem, mt.c cVar, int i) {
        m(finderMapListItem, cVar, i, false);
    }

    private void m(FinderMapListItem finderMapListItem, mt.c cVar, int i, boolean z) {
        Context context = ((RecyclerView.f0) cVar).itemView.getContext();
        k70.d dVarL = new k70.d(context).l(finderMapListItem.getName());
        if (j(finderMapListItem)) {
            dVarL.l(m.a(context.getString(z ? n2.character_list_item_expanded : n2.character_list_item_collapsed)));
        } else {
            dVarL.l(cVar.getLocation().getText().toString());
        }
        dVarL.l(m.e(context.getString(n2.finder_list_adapter_position_in_list), Integer.valueOf(i + 1), Integer.valueOf(this.listItems.size()))).j(n2.accessibility_button_suffix);
        ((RecyclerView.f0) cVar).itemView.setContentDescription(dVarL.toString());
    }

    private void n(RecyclerView.f0 f0Var, FinderMapListItem finderMapListItem, int i) {
        Context context = f0Var.itemView.getContext();
        List listJ = this.nestedListItems.J(finderMapListItem.getId());
        f0Var.itemView.setContentDescription(new k70.d(context).l(finderMapListItem.getName()).l(m.a(context.getString(n2.accessibility_location))).e(m.e(context.getString(n2.finder_list_adapter_position_in_list), Integer.valueOf(i + 1), Integer.valueOf(listJ.size()))).l(((FinderMapListItem) listJ.get(i)).getSpot()).j(n2.accessibility_button_suffix).toString());
    }

    @Override // mt.e
    public int a() {
        List<k> list = this.listItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // mt.e
    public int b(int i) {
        List<k> list = this.listItems;
        if (list == null || this.nestedListItems == null) {
            return 0;
        }
        k kVar = list.get(i);
        if (this.nestedListItems.J(kVar.getId()) == null) {
            return 0;
        }
        return this.nestedListItems.J(kVar.getId()).size();
    }

    @Override // mt.e
    public void c(List<k> list, com.google.common.collect.k<String, k> kVar) {
        this.listItems = list;
        this.nestedListItems = kVar;
        this.expandCache.clear();
        i();
    }

    @Override // mt.e
    public void d(mt.c cVar, int i, int i2) {
        k kVar = this.listItems.get(i);
        if (kVar instanceof FinderMapListItem) {
            FinderMapListItem finderMapListItem = (FinderMapListItem) kVar;
            cVar.k(finderMapListItem, new HashSet<>(), null, this.listItems.size(), i);
            l(finderMapListItem, cVar, i);
            if (j(finderMapListItem)) {
                cVar.getLocation().setVisibility(8);
                ((RecyclerView.f0) cVar).itemView.setOnClickListener(null);
                ((RecyclerView.f0) cVar).itemView.setLongClickable(false);
            } else {
                cVar.getLocation().setVisibility(0);
                ((RecyclerView.f0) cVar).itemView.setAccessibilityDelegate(null);
                ((RecyclerView.f0) cVar).itemView.setLongClickable(false);
                ((RecyclerView.f0) cVar).itemView.setClickable(true);
                ((RecyclerView.f0) cVar).itemView.setOnClickListener(new C0103a(finderMapListItem));
            }
        }
    }

    @Override // mt.e
    public void e(nt.e.a aVar, int i, int i2, int i3) {
        k kVar = this.listItems.get(i);
        List listJ = this.nestedListItems.J(kVar.getId());
        k kVar2 = (k) listJ.get(i2);
        if ((kVar instanceof FinderMapListItem) && (kVar2 instanceof FinderMapListItem)) {
            FinderMapListItem finderMapListItem = (FinderMapListItem) kVar2;
            aVar.k(finderMapListItem, new HashSet<>(), null, listJ.size(), i2);
            n(aVar, (FinderMapListItem) kVar, i2);
            ((RecyclerView.f0) aVar).itemView.setOnClickListener(new b(finderMapListItem));
        }
    }

    @Override // mt.e
    public boolean f(mt.c cVar, int i, boolean z) {
        return j(this.listItems.get(i));
    }

    @Override // mt.e
    public void g(mt.c cVar, boolean z, int i) {
        k kVar = this.listItems.get(i);
        if (j(kVar)) {
            boolean z2 = this.expandCache.get(i, false);
            if (!(z2 && z) && (z2 || z)) {
                cVar.x(z, true);
                this.onExpandListener.A(((RecyclerView.f0) cVar).itemView, z2, i, kVar.getId());
            } else {
                cVar.x(z, false);
            }
            this.expandCache.put(i, z);
            k(z, i, kVar);
            m((FinderMapListItem) kVar, cVar, i, z);
        }
    }

    public void o(c cVar) {
        this.onItemClick = cVar;
    }
}
