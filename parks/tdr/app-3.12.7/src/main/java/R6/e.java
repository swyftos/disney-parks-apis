package R6;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: IAdapterNotifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LR6/e;", "LR6/g;", "LR6/b;", "fastAdapter", "", "newItemsCount", "previousItemsCount", "itemsBeforeThisAdapter", "", "a", "(LR6/b;III)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
public final class e implements g {
    e() {
    }

    @Override // R6.g
    public boolean a(b<?> fastAdapter, int newItemsCount, int previousItemsCount, int itemsBeforeThisAdapter) {
        C4448t.f(fastAdapter, "fastAdapter");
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
