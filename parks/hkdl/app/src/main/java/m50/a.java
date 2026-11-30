package m50;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\nR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lm50/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lj60/c$a;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "itemAdapterPosition", "z", "(I)I", "", "w", "()Z", "recyclerParent", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerParent", "()Landroidx/recyclerview/widget/RecyclerView;", "I", "", "Lcom/disney/wdpro/commons/adapter/g;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "getDelegateAdapters", "()Landroidx/collection/m1;", "setDelegateAdapters", "(Landroidx/collection/m1;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a extends RecyclerView.h<RecyclerView.f0> implements j60.c.a {
    private RecyclerView recyclerParent;
    private List<g> items = new ArrayList();
    private m1<Object> delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);

    protected final void I(RecyclerView recyclerView) {
        this.recyclerParent = recyclerView;
    }

    public final m1<Object> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    protected final List<g> getItems() {
        return this.items;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerParent = recyclerView;
    }

    @Override // j60.c.a
    public boolean w() {
        RecyclerView recyclerView = this.recyclerParent;
        Boolean boolValueOf = recyclerView != null ? Boolean.valueOf(recyclerView.canScrollVertically(1)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        return !boolValueOf.booleanValue();
    }

    @Override // j60.c.a
    public int z(int itemAdapterPosition) {
        if (itemAdapterPosition > -1 && itemAdapterPosition < this.items.size()) {
            while (-1 < itemAdapterPosition) {
                u50.a aVar = (g) this.items.get(itemAdapterPosition);
                if (aVar instanceof u50.a) {
                    return aVar.a();
                }
                itemAdapterPosition--;
            }
        }
        return -1;
    }
}
