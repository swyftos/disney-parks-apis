package V6;

import R6.l;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: DefaultItemListImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0019\b\u0007\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u001a\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\tR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"LV6/d;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LV6/c;", "", "_items", "<init>", "(Ljava/util/List;)V", "", "position", "get", "(I)LR6/l;", "size", "()I", "preItemCount", "Lza/G;", "b", "(I)V", "", "items", "d", "(Ljava/util/List;I)V", "LR6/g;", "adapterNotifier", "c", "(Ljava/util/List;ILR6/g;)V", "Ljava/util/List;", "get_items", "()Ljava/util/List;", "set_items", "a", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class d<Item extends l<? extends RecyclerView.F>> extends c<Item> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<Item> _items;

    public /* synthetic */ d(List list, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }

    @Override // R6.m
    public List<Item> a() {
        return this._items;
    }

    @Override // R6.m
    public void b(int preItemCount) {
        int size = this._items.size();
        this._items.clear();
        R6.b<Item> bVarF = f();
        if (bVarF != null) {
            bVarF.H(preItemCount, size);
        }
    }

    @Override // R6.m
    public void c(List<? extends Item> items, int preItemCount, R6.g adapterNotifier) {
        C4448t.f(items, "items");
        int size = items.size();
        int size2 = this._items.size();
        List<Item> list = this._items;
        if (items != list) {
            if (!list.isEmpty()) {
                this._items.clear();
            }
            this._items.addAll(items);
        }
        R6.b<Item> bVarF = f();
        if (bVarF != null) {
            if (adapterNotifier == null) {
                adapterNotifier = R6.g.f10553a;
            }
            adapterNotifier.a(bVarF, size, size2, preItemCount);
        }
    }

    @Override // R6.m
    public void d(List<? extends Item> items, int preItemCount) {
        C4448t.f(items, "items");
        int size = this._items.size();
        this._items.addAll(items);
        R6.b<Item> bVarF = f();
        if (bVarF != null) {
            bVarF.G(preItemCount + size, items.size());
        }
    }

    @Override // R6.m
    public Item get(int position) {
        return this._items.get(position);
    }

    @Override // R6.m
    public int size() {
        return this._items.size();
    }

    public d(List<Item> _items) {
        C4448t.f(_items, "_items");
        this._items = _items;
    }
}
