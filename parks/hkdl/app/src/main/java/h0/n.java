package h0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p006j0.m1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lh0/n;", "Landroidx/compose/foundation/lazy/layout/a;", "Lh0/p0;", "Lj0/p;", "cacheWindow", "<init>", "(Lj0/p;)V", "Lh0/o0;", "", "delta", "Lh0/c0;", "layoutInfo", "", "d", "(Lh0/o0;FLh0/c0;)V", "e", "(Lh0/o0;Lh0/c0;)V", "Lj0/m1;", "", "firstVisibleItemIndex", "a", "(Lj0/m1;I)V", "Lh0/m;", "m", "Lh0/m;", "cacheWindowScope", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n1#1,147:1\n65#1,4:148\n65#1,4:152\n*S KotlinDebug\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n41#1:148,4\n45#1:152,4\n*E\n"})
public final class n extends androidx.compose.foundation.lazy.layout.a implements p0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final m cacheWindowScope;

    public n(p006j0.p pVar) {
        super(pVar);
        this.cacheWindowScope = new m();
    }

    @Override // h0.p0
    public void a(m1 m1Var, int i6) {
        int nestedPrefetchItemCount = m1Var.getNestedPrefetchItemCount() == -1 ? 2 : m1Var.getNestedPrefetchItemCount();
        for (int i7 = 0; i7 < nestedPrefetchItemCount; i7++) {
            m1Var.a(i6 + i7);
        }
    }

    @Override // h0.p0
    public void d(o0 o0Var, float f6, c0 c0Var) {
        this.cacheWindowScope.r(c0Var);
        this.cacheWindowScope.s(o0Var);
        u(this.cacheWindowScope, f6);
    }

    @Override // h0.p0
    public void e(o0 o0Var, c0 c0Var) {
        this.cacheWindowScope.r(c0Var);
        this.cacheWindowScope.s(o0Var);
        v(this.cacheWindowScope);
    }
}
