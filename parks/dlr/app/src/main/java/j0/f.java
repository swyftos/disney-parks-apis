package j0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lj0/f;", "Landroidx/compose/foundation/lazy/layout/a;", "Lj0/a1;", "Lk0/p;", "cacheWindow", "<init>", "(Lk0/p;)V", "Lj0/z0;", "", "delta", "Lj0/l0;", "layoutInfo", "", "d", "(Lj0/z0;FLj0/l0;)V", "e", "(Lj0/z0;Lj0/l0;)V", "Lk0/m1;", "", "firstVisibleItemIndex", "a", "(Lk0/m1;I)V", "Lj0/h;", "m", "Lj0/h;", "cacheWindowScope", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowPrefetchStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n55#1,4:165\n55#1,4:169\n1#2:173\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowPrefetchStrategy\n*L\n39#1:165,4\n43#1:169,4\n*E\n"})
public final class f extends androidx.compose.foundation.lazy.layout.a implements a1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h cacheWindowScope;

    public f(@NotNull p005k0.p pVar) {
        super(pVar);
        this.cacheWindowScope = new h();
    }

    @Override // j0.a1
    public void a(@NotNull p005k0.m1 m1Var, int i6) {
        int nestedPrefetchItemCount = m1Var.getNestedPrefetchItemCount();
        for (int i7 = 0; i7 < nestedPrefetchItemCount; i7++) {
            m1Var.a(i6 + i7);
        }
    }

    @Override // j0.a1
    public void d(@NotNull z0 z0Var, float f6, @NotNull l0 l0Var) {
        this.cacheWindowScope.s(l0Var);
        this.cacheWindowScope.t(z0Var);
        u(this.cacheWindowScope, f6);
    }

    @Override // j0.a1
    public void e(@NotNull z0 z0Var, @NotNull l0 l0Var) {
        this.cacheWindowScope.s(l0Var);
        this.cacheWindowScope.t(z0Var);
        v(this.cacheWindowScope);
    }
}
