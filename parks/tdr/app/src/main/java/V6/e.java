package V6;

import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: IAdapterNotifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LV6/e;", "LV6/g;", "LV6/b;", "fastAdapter", "", "newItemsCount", "previousItemsCount", "itemsBeforeThisAdapter", "", "a", "(LV6/b;III)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
public final class e implements g {
    e() {
    }

    @Override // V6.g
    public boolean a(b<?> fastAdapter, int newItemsCount, int previousItemsCount, int itemsBeforeThisAdapter) {
        t.f(fastAdapter, "fastAdapter");
        if (newItemsCount > previousItemsCount) {
            if (previousItemsCount > 0) {
                b.F(fastAdapter, itemsBeforeThisAdapter, previousItemsCount, null, 4, null);
            }
            fastAdapter.G(itemsBeforeThisAdapter + previousItemsCount, newItemsCount - previousItemsCount);
            return false;
        }
        if (newItemsCount > 0) {
            b.F(fastAdapter, itemsBeforeThisAdapter, newItemsCount, null, 4, null);
            if (newItemsCount >= previousItemsCount) {
                return false;
            }
            fastAdapter.H(itemsBeforeThisAdapter + newItemsCount, previousItemsCount - newItemsCount);
            return false;
        }
        if (newItemsCount == 0) {
            fastAdapter.H(itemsBeforeThisAdapter, previousItemsCount);
            return false;
        }
        fastAdapter.D();
        return false;
    }
}
