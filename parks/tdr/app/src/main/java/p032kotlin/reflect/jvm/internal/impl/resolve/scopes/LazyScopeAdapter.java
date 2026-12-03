package p032kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.a;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p032kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import p032kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: compiled from: LazyScopeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class LazyScopeAdapter extends AbstractScopeAdapter {
    private final NotNullLazyValue<MemberScope> lazyScope;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyScopeAdapter(a<? extends MemberScope> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        C1346t.f(getScope, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope lazyScope$lambda$1(a aVar) {
        MemberScope memberScope = (MemberScope) aVar.invoke();
        return memberScope instanceof AbstractScopeAdapter ? ((AbstractScopeAdapter) memberScope).getActualScope() : memberScope;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter
    protected MemberScope getWorkerScope() {
        return (MemberScope) this.lazyScope.invoke();
    }

    public /* synthetic */ LazyScopeAdapter(StorageManager storageManager, a aVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? LockBasedStorageManager.NO_LOCKS : storageManager, aVar);
    }

    public LazyScopeAdapter(StorageManager storageManager, final a<? extends MemberScope> getScope) {
        C1346t.f(storageManager, "storageManager");
        C1346t.f(getScope, "getScope");
        this.lazyScope = storageManager.createLazyValue(new a(getScope) { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter$$Lambda$0
            private final a arg$0;

            {
                this.arg$0 = getScope;
            }

            @Override // Ka.a
            public Object invoke() {
                return LazyScopeAdapter.lazyScope$lambda$1(this.arg$0);
            }
        });
    }
}
