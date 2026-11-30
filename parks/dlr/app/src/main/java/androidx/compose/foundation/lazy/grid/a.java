package androidx.compose.foundation.lazy.grid;

import j0.e1;
import j0.f1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.c;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B&\u0012\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR+\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/grid/a;", "Lj0/f1;", "Lkotlin/Function2;", "Lx3/d;", "Lx3/b;", "Lj0/e1;", "Lkotlin/ExtensionFunctionType;", "calculation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "density", "constraints", "a", "(Lx3/d;J)Lj0/e1;", "Lkotlin/jvm/functions/Function2;", "b", "J", "cachedConstraints", "", "c", "F", "cachedDensity", "d", "Lj0/e1;", "cachedSizes", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridSlotCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,653:1\n1#2:654\n*E\n"})
final class a implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<d, x3.b, e1> calculation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long cachedConstraints = c.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float cachedDensity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private e1 cachedSizes;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull Function2<? super d, ? super x3.b, e1> function2) {
        this.calculation = function2;
    }

    @Override // j0.f1
    @NotNull
    public e1 a(@NotNull d density, long constraints) {
        if (this.cachedSizes != null && x3.b.f(this.cachedConstraints, constraints) && this.cachedDensity == density.getDensity()) {
            e1 e1Var = this.cachedSizes;
            Intrinsics.checkNotNull(e1Var);
            return e1Var;
        }
        this.cachedConstraints = constraints;
        this.cachedDensity = density.getDensity();
        e1 e1Var2 = (e1) this.calculation.invoke(density, x3.b.a(constraints));
        this.cachedSizes = e1Var2;
        return e1Var2;
    }
}
