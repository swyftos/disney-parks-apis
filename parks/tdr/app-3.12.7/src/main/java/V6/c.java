package V6;

import R6.l;
import R6.m;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: DefaultItemList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b&\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R4\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LV6/c;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LR6/m;", "<init>", "()V", "LR6/b;", "a", "LR6/b;", "_fastAdapter", "", "b", "Z", "e", "()Z", "setActive", "(Z)V", "active", "value", "f", "()LR6/b;", "g", "(LR6/b;)V", "fastAdapter", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class c<Item extends l<? extends RecyclerView.F>> implements m<Item> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private R6.b<Item> _fastAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean active = true;

    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getActive() {
        return this.active;
    }

    public final R6.b<Item> f() {
        if (getActive()) {
            return this._fastAdapter;
        }
        return null;
    }

    public final void g(R6.b<Item> bVar) {
        this._fastAdapter = bVar;
    }
}
