package U6;

import R6.l;
import R6.n;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: OnCreateViewHolderListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0005J9\u0010\u000e\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0011\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0010\u001a\u00020\u00022\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LU6/g;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "", "LR6/b;", "fastAdapter", "Landroid/view/ViewGroup;", "parent", "", "viewType", "LR6/n;", "itemVHFactory", "a", "(LR6/b;Landroid/view/ViewGroup;ILR6/n;)Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "b", "(LR6/b;Landroidx/recyclerview/widget/RecyclerView$F;LR6/n;)Landroidx/recyclerview/widget/RecyclerView$F;", "fastadapter"}, k = 1, mv = {1, 4, 2})
public interface g<Item extends l<? extends RecyclerView.F>> {
    RecyclerView.F a(R6.b<Item> fastAdapter, ViewGroup parent, int viewType, n<?> itemVHFactory);

    RecyclerView.F b(R6.b<Item> fastAdapter, RecyclerView.F viewHolder, n<?> itemVHFactory);
}
