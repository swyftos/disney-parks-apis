package w8;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/p0;", "scope", "Lw8/r0;", "delegate", "Lw8/t0;", "a", "(Lkotlinx/coroutines/p0;Lw8/r0;)Lw8/t0;", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class u0 {
    public static final <Key, Value> t0<Key, Value> a(kotlinx.coroutines.p0 p0Var, r0<Key, Value> r0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(r0Var, "delegate");
        return new s0(p0Var, r0Var);
    }
}
