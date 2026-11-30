package ln0;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\t8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\u0004R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000eR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lc5/l;", "T", "", "<init>", "()V", "Lc5/d0;", "newState", "c", "(Lc5/d0;)Lc5/d0;", "Lln0/d0;", "a", "Lln0/d0;", "getCachedValue$annotations", "cachedValue", "()Lc5/d0;", "currentState", "Lln0/i;", "b", "()Lln0/i;", "flow", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataStoreInMemoryCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreInMemoryCache.kt\nandroidx/datastore/core/DataStoreInMemoryCache\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,79:1\n198#2,5:80\n*S KotlinDebug\n*F\n+ 1 DataStoreInMemoryCache.kt\nandroidx/datastore/core/DataStoreInMemoryCache\n*L\n45#1:80,5\n*E\n"})
public final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d0<d0<T>> cachedValue;

    public l() {
        h0 h0Var = h0.f10635b;
        Intrinsics.checkNotNull(h0Var, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.cachedValue = s0.a(h0Var);
    }

    public final d0<T> a() {
        return (d0) this.cachedValue.getValue();
    }

    public final i<d0<T>> b() {
        return this.cachedValue;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final d0<T> c(d0<T> newState) throws NoWhenBranchMatchedException {
        Object value;
        d0<T> d0Var;
        Intrinsics.checkNotNullParameter(newState, "newState");
        d0<d0<T>> d0Var2 = this.cachedValue;
        do {
            value = d0Var2.getValue();
            d0Var = (d0) value;
            if (d0Var instanceof x ? true : Intrinsics.areEqual(d0Var, h0.f10635b)) {
                d0Var = newState;
            } else if (d0Var instanceof f) {
                if (newState.getVersion() > d0Var.getVersion()) {
                    d0Var = newState;
                }
            } else if (!(d0Var instanceof r)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!d0Var2.b(value, d0Var));
        return d0Var;
    }
}
