package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.l3;
import p008k1.n3;
import s1.IntRef;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\" \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011¨\u0006\u0014"}, d2 = {"T", "Lkotlin/Function0;", "calculation", "Lk1/n3;", "d", "(Lkotlin/jvm/functions/Function0;)Lk1/n3;", "Lk1/l3;", "policy", "c", "(Lk1/l3;Lkotlin/jvm/functions/Function0;)Lk1/n3;", "Lm1/c;", "Lk1/k0;", "b", "()Lm1/c;", "Ls1/e0;", "Ls1/x;", "a", "Ls1/e0;", "calculationBlockNestedLevel", "derivedStateObservers", "runtime"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,398:1\n1#2:399\n1086#3:400\n424#4,8:401\n424#4,8:409\n44#4:417\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n*L\n367#1:400\n371#1:401,8\n375#1:409,8\n395#1:417\n*E\n"})
final /* synthetic */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s1.e0<IntRef> f4603a = new s1.e0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s1.e0<m1.c<p008k1.k0>> f4604b = new s1.e0<>();

    public static final m1.c<p008k1.k0> b() {
        s1.e0<m1.c<p008k1.k0>> e0Var = f4604b;
        m1.c<p008k1.k0> cVarA = e0Var.a();
        if (cVarA != null) {
            return cVarA;
        }
        m1.c<p008k1.k0> cVar = new m1.c<>(new p008k1.k0[0], 0);
        e0Var.b(cVar);
        return cVar;
    }

    public static final <T> n3<T> c(l3<T> l3Var, Function0<? extends T> function0) {
        return new g(function0, l3Var);
    }

    public static final <T> n3<T> d(Function0<? extends T> function0) {
        return new g(function0, null);
    }
}
