package V6;

import R6.n;
import R6.o;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: DefaultItemVHFactoryCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0015"}, d2 = {"LV6/e;", "LR6/n;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItemVHFactory;", "ItemVHFactory", "LR6/o;", "<init>", "()V", "", "type", "item", "", "a", "(ILR6/n;)Z", "get", "(I)LR6/n;", "b", "(I)Z", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "typeInstances", "fastadapter"}, k = 1, mv = {1, 4, 2})
public final class e<ItemVHFactory extends n<? extends RecyclerView.F>> implements o<ItemVHFactory> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<ItemVHFactory> typeInstances = new SparseArray<>();

    @Override // R6.o
    public boolean a(int type, ItemVHFactory item) {
        C4448t.f(item, "item");
        if (this.typeInstances.indexOfKey(type) >= 0) {
            return false;
        }
        this.typeInstances.put(type, item);
        return true;
    }

    @Override // R6.o
    public boolean b(int type) {
        return this.typeInstances.indexOfKey(type) >= 0;
    }

    @Override // R6.o
    public ItemVHFactory get(int type) {
        ItemVHFactory itemvhfactory = this.typeInstances.get(type);
        C4448t.e(itemvhfactory, "typeInstances.get(type)");
        return itemvhfactory;
    }
}
