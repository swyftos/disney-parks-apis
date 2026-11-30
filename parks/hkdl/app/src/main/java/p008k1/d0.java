package p008k1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.a0;
import s1.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000e\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t2\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lk1/a2;", "Lk1/x;", "key", "", "a", "(Lk1/a2;Lk1/x;)Z", "b", "(Lk1/a2;Lk1/x;)Ljava/lang/Object;", "", "Lk1/h2;", "values", "parentScope", "previous", "c", "([Lk1/h2;Lk1/a2;Lk1/a2;)Lk1/a2;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositionLocalMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class d0 {
    public static final <T> boolean a(a2 a2Var, x<T> xVar) {
        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return a2Var.containsKey(xVar);
    }

    public static final <T> T b(a2 a2Var, x<T> xVar) {
        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        r3<T> r3VarA = (r3<T>) a2Var.get(xVar);
        if (r3VarA == null) {
            r3VarA = xVar.a();
        }
        return (T) r3VarA.a(a2Var);
    }

    public static final a2 c(h2<?>[] h2VarArr, a2 a2Var, a2 a2Var2) {
        z.a aVarN = a0.a().builder();
        for (h2<?> h2Var : h2VarArr) {
            x<?> xVarB = h2Var.b();
            Intrinsics.checkNotNull(xVarB, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            g2 g2Var = (g2) xVarB;
            if (h2Var.getCanOverride() || !a(a2Var, g2Var)) {
                r3 r3Var = (r3) a2Var2.get(g2Var);
                Intrinsics.checkNotNull(h2Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarN.put(g2Var, g2Var.b(h2Var, r3Var));
            }
        }
        return aVarN.build();
    }

    public static /* synthetic */ a2 d(h2[] h2VarArr, a2 a2Var, a2 a2Var2, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            a2Var2 = a0.a();
        }
        return c(h2VarArr, a2Var, a2Var2);
    }
}
