package Z6;

import V6.l;
import V6.m;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultItemList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b&\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R4\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LZ6/c;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LV6/m;", "<init>", "()V", "LV6/b;", "a", "LV6/b;", "_fastAdapter", "", "b", "Z", "e", "()Z", "setActive", "(Z)V", "active", "value", "f", "()LV6/b;", "g", "(LV6/b;)V", "fastAdapter", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class c<Item extends l<? extends RecyclerView.F>> implements m<Item> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private V6.b<Item> _fastAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean active = true;

    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getActive() {
        return this.active;
    }

    public final V6.b<Item> f() {
        if (getActive()) {
            return this._fastAdapter;
        }
        return null;
    }

    public final void g(V6.b<Item> bVar) {
        this._fastAdapter = bVar;
    }
}
