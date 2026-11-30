package jb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljb/e;", "Ljb/h;", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "old", "new", "d", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)Ljb/h;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
final class e extends ForwardingCoroutineContext {
    public e(@NotNull CoroutineContext coroutineContext) {
        super(coroutineContext);
    }

    @Override // jb.ForwardingCoroutineContext
    @NotNull
    public ForwardingCoroutineContext d(@NotNull CoroutineContext old, @NotNull CoroutineContext coroutineContext) {
        l0 l0VarE = m.e(old);
        l0 l0VarE2 = m.e(coroutineContext);
        if ((l0VarE instanceof DeferredDispatchCoroutineDispatcher) && !Intrinsics.areEqual(l0VarE, l0VarE2)) {
            ((DeferredDispatchCoroutineDispatcher) l0VarE).Q(false);
        }
        return new e(coroutineContext);
    }
}
