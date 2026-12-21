package R6;

import R6.l;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: AbstractAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\t\u0010\u0015¨\u0006\u0017"}, d2 = {"LR6/a;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LR6/c;", "<init>", "()V", "LR6/b;", "a", "LR6/b;", "e", "()LR6/b;", "c", "(LR6/b;)V", "fastAdapter", "", "b", "I", "f", "()I", "(I)V", "order", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class a<Item extends l<? extends RecyclerView.F>> implements c<Item> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b<Item> fastAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int order = -1;

    @Override // R6.c
    public void a(int i10) {
        this.order = i10;
    }

    @Override // R6.c
    public void c(b<Item> bVar) {
        this.fastAdapter = bVar;
    }

    public b<Item> e() {
        return this.fastAdapter;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public int getOrder() {
        return this.order;
    }
}
