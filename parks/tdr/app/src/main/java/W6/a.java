package W6;

import V6.l;
import Z6.h;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.V;

/* JADX INFO: compiled from: ItemAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \b*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005:\u0001\tB\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"LW6/a;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LW6/c;", "<init>", "()V", "j", "a", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class a<Item extends l<? extends RecyclerView.F>> extends c<Item, Item> {
    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        Ka.l<l<? extends RecyclerView.F>, l<? extends RecyclerView.F>> lVar = h.a;
        if (lVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type (element: Item) -> Item?");
        }
        super((Ka.l) V.f(lVar, 1));
    }
}
