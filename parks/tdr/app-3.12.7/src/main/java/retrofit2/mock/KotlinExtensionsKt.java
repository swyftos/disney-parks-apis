package retrofit2.mock;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b¨\u0006\u0004"}, d2 = {"create", "Lretrofit2/mock/BehaviorDelegate;", "T", "Lretrofit2/mock/MockRetrofit;", "retrofit-mock"}, k = 2, mv = {1, 1, 15})
public final class KotlinExtensionsKt {
    public static final /* synthetic */ <T> BehaviorDelegate<T> create(MockRetrofit create) {
        C4448t.g(create, "$this$create");
        C4448t.k(4, "T");
        BehaviorDelegate<T> behaviorDelegateCreate = create.create(Object.class);
        C4448t.b(behaviorDelegateCreate, "create(T::class.java)");
        return behaviorDelegateCreate;
    }
}
