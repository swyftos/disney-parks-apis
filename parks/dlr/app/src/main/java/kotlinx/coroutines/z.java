package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"T", "Lkotlinx/coroutines/x;", "Lkotlin/Result;", "result", "", "d", "(Lkotlinx/coroutines/x;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/f2;", "parent", "b", "(Lkotlinx/coroutines/f2;)Lkotlinx/coroutines/x;", "value", "a", "(Ljava/lang/Object;)Lkotlinx/coroutines/x;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompletableDeferred.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletableDeferred.kt\nkotlinx/coroutines/CompletableDeferredKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class z {
    @NotNull
    public static final <T> x<T> a(T t) {
        y yVar = new y(null);
        yVar.D(t);
        return yVar;
    }

    @NotNull
    public static final <T> x<T> b(@Nullable f2 f2Var) {
        return new y(f2Var);
    }

    public static /* synthetic */ x c(f2 f2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f2Var = null;
        }
        return b(f2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean d(@NotNull x<T> xVar, @NotNull Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        return th == null ? xVar.D(obj) : xVar.a(th);
    }
}
