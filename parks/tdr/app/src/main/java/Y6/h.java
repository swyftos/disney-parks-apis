package Y6;

import V6.l;
import V6.n;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: OnCreateViewHolderListenerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0010\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0013\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u0012\u001a\u00020\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LY6/h;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LY6/g;", "<init>", "()V", "LV6/b;", "fastAdapter", "Landroid/view/ViewGroup;", "parent", "", "viewType", "LV6/n;", "itemVHFactory", "a", "(LV6/b;Landroid/view/ViewGroup;ILV6/n;)Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "b", "(LV6/b;Landroidx/recyclerview/widget/RecyclerView$F;LV6/n;)Landroidx/recyclerview/widget/RecyclerView$F;", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class h<Item extends l<? extends RecyclerView.F>> implements g<Item> {
    @Override // Y6.g
    public RecyclerView.F a(V6.b<Item> fastAdapter, ViewGroup parent, int viewType, n<?> itemVHFactory) {
        t.f(fastAdapter, "fastAdapter");
        t.f(parent, "parent");
        t.f(itemVHFactory, "itemVHFactory");
        return itemVHFactory.i(parent);
    }

    @Override // Y6.g
    public RecyclerView.F b(V6.b<Item> fastAdapter, RecyclerView.F viewHolder, n<?> itemVHFactory) {
        List<c<Item>> listA;
        t.f(fastAdapter, "fastAdapter");
        t.f(viewHolder, "viewHolder");
        t.f(itemVHFactory, "itemVHFactory");
        Z6.f.b(fastAdapter.n(), viewHolder);
        if (!(itemVHFactory instanceof V6.i)) {
            itemVHFactory = null;
        }
        V6.i iVar = (V6.i) itemVHFactory;
        if (iVar != null && (listA = iVar.a()) != null) {
            Z6.f.b(listA, viewHolder);
        }
        return viewHolder;
    }
}
