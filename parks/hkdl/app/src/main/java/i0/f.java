package i0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Li0/f;", "Landroidx/compose/foundation/lazy/layout/a;", "Li0/a1;", "Lj0/p;", "cacheWindow", "<init>", "(Lj0/p;)V", "Li0/z0;", "", "delta", "Li0/l0;", "layoutInfo", "", "f", "(Li0/z0;FLi0/l0;)V", "c", "(Li0/z0;Li0/l0;)V", "Lj0/m1;", "", "firstVisibleItemIndex", "a", "(Lj0/m1;I)V", "Li0/h;", "m", "Li0/h;", "cacheWindowScope", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowPrefetchStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n55#1,4:165\n55#1,4:169\n1#2:173\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowPrefetchStrategy\n*L\n39#1:165,4\n43#1:169,4\n*E\n"})
public final class f extends androidx.compose.foundation.lazy.layout.a implements a1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final h cacheWindowScope;

    public f(p006j0.p pVar) {
        super(pVar);
        this.cacheWindowScope = new h();
    }

    @Override // i0.a1
    public void a(p006j0.m1 m1Var, int i6) {
        int nestedPrefetchItemCount = m1Var.getNestedPrefetchItemCount();
        for (int i7 = 0; i7 < nestedPrefetchItemCount; i7++) {
            m1Var.a(i6 + i7);
        }
    }

    @Override // i0.a1
    public void c(z0 z0Var, l0 l0Var) {
        this.cacheWindowScope.s(l0Var);
        this.cacheWindowScope.t(z0Var);
        v(this.cacheWindowScope);
    }

    @Override // i0.a1
    public void f(z0 z0Var, float f6, l0 l0Var) {
        this.cacheWindowScope.s(l0Var);
        this.cacheWindowScope.t(z0Var);
        u(this.cacheWindowScope, f6);
    }
}
