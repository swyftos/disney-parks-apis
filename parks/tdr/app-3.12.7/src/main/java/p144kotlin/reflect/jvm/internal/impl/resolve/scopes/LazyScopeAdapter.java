package p144kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.a;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p144kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import p144kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: compiled from: LazyScopeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class LazyScopeAdapter extends AbstractScopeAdapter {
    private final NotNullLazyValue<MemberScope> lazyScope;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyScopeAdapter(a<? extends MemberScope> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        C4448t.f(getScope, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope lazyScope$lambda$1(a aVar) {
        MemberScope memberScope = (MemberScope) aVar.invoke();
        return memberScope instanceof AbstractScopeAdapter ? ((AbstractScopeAdapter) memberScope).getActualScope() : memberScope;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter
    protected MemberScope getWorkerScope() {
        return (MemberScope) this.lazyScope.invoke();
    }

    public /* synthetic */ LazyScopeAdapter(StorageManager storageManager, a aVar, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? LockBasedStorageManager.NO_LOCKS : storageManager, aVar);
    }

    public LazyScopeAdapter(StorageManager storageManager, final a<? extends MemberScope> getScope) {
        C4448t.f(storageManager, "storageManager");
        C4448t.f(getScope, "getScope");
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
