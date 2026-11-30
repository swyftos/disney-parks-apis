package v5;

import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lv5/b;", "b", "()Lv5/b;", "Lkotlinx/coroutines/p0;", "a", "(Lkotlinx/coroutines/p0;)Lv5/b;", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final b a(p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        return new b(p0Var);
    }

    public static final b b() {
        p2 immediate;
        try {
            immediate = g1.c().getImmediate();
        } catch (NotImplementedError unused) {
            immediate = EmptyCoroutineContext.INSTANCE;
        } catch (IllegalStateException unused2) {
            immediate = EmptyCoroutineContext.INSTANCE;
        }
        return new b(immediate.plus(b3.b((f2) null, 1, (Object) null)));
    }
}
