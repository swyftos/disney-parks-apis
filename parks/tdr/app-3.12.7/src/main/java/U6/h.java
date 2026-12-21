package U6;

import R6.l;
import R6.n;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OnCreateViewHolderListenerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0010\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0013\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u0012\u001a\u00020\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LU6/h;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LU6/g;", "<init>", "()V", "LR6/b;", "fastAdapter", "Landroid/view/ViewGroup;", "parent", "", "viewType", "LR6/n;", "itemVHFactory", "a", "(LR6/b;Landroid/view/ViewGroup;ILR6/n;)Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "b", "(LR6/b;Landroidx/recyclerview/widget/RecyclerView$F;LR6/n;)Landroidx/recyclerview/widget/RecyclerView$F;", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class h<Item extends l<? extends RecyclerView.F>> implements g<Item> {
    @Override // U6.g
    public RecyclerView.F a(R6.b<Item> fastAdapter, ViewGroup parent, int viewType, n<?> itemVHFactory) {
        C4448t.f(fastAdapter, "fastAdapter");
        C4448t.f(parent, "parent");
        C4448t.f(itemVHFactory, "itemVHFactory");
        return itemVHFactory.i(parent);
    }

    @Override // U6.g
    public RecyclerView.F b(R6.b<Item> fastAdapter, RecyclerView.F viewHolder, n<?> itemVHFactory) {
        List<c<Item>> listA;
        C4448t.f(fastAdapter, "fastAdapter");
        C4448t.f(viewHolder, "viewHolder");
        C4448t.f(itemVHFactory, "itemVHFactory");
        V6.f.b(fastAdapter.n(), viewHolder);
        if (!(itemVHFactory instanceof R6.i)) {
            itemVHFactory = null;
        }
        R6.i iVar = (R6.i) itemVHFactory;
        if (iVar != null && (listA = iVar.a()) != null) {
            V6.f.b(listA, viewHolder);
        }
        return viewHolder;
    }
}
