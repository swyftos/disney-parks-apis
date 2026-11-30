package p008n1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v1.a0;
import v1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000e\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t2\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Ln1/p2;", "Ln1/d0;", "key", "", "a", "(Ln1/p2;Ln1/d0;)Z", "b", "(Ln1/p2;Ln1/d0;)Ljava/lang/Object;", "", "Ln1/x2;", "values", "parentScope", "previous", "c", "([Ln1/x2;Ln1/p2;Ln1/p2;)Ln1/p2;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositionLocalMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class j0 {
    public static final <T> boolean a(@NotNull p2 p2Var, @NotNull d0<T> d0Var) {
        Intrinsics.checkNotNull(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return p2Var.containsKey(d0Var);
    }

    public static final <T> T b(@NotNull p2 p2Var, @NotNull d0<T> d0Var) {
        Intrinsics.checkNotNull(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        a5<T> a5VarA = (a5<T>) p2Var.get(d0Var);
        if (a5VarA == null) {
            a5VarA = d0Var.a();
        }
        return (T) a5VarA.a(p2Var);
    }

    @NotNull
    public static final p2 c(@NotNull x2<?>[] x2VarArr, @NotNull p2 p2Var, @NotNull p2 p2Var2) {
        z.a aVarN = a0.a().builder();
        for (x2<?> x2Var : x2VarArr) {
            d0<?> d0VarB = x2Var.b();
            Intrinsics.checkNotNull(d0VarB, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            w2 w2Var = (w2) d0VarB;
            if (x2Var.getCanOverride() || !a(p2Var, w2Var)) {
                a5 a5Var = (a5) p2Var2.get(w2Var);
                Intrinsics.checkNotNull(x2Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarN.put(w2Var, w2Var.b(x2Var, a5Var));
            }
        }
        return aVarN.build();
    }

    public static /* synthetic */ p2 d(x2[] x2VarArr, p2 p2Var, p2 p2Var2, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            p2Var2 = a0.a();
        }
        return c(x2VarArr, p2Var, p2Var2);
    }
}
