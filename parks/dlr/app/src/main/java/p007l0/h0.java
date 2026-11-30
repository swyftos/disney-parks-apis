package p007l0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.a0;
import p005k0.g;
import p005k0.q;
import p005k0.r0;
import p005k0.x;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001b¨\u0006&"}, d2 = {"Ll0/h0;", "Lk0/x;", "Ll0/d1;", "state", "Lk0/q;", "Ll0/u;", "intervalContent", "Lk0/a0;", "keyIndexMap", "<init>", "(Ll0/d1;Lk0/q;Lk0/a0;)V", "", "index", "", "key", "", "g", "(ILjava/lang/Object;Ln1/m;I)V", "c", "(I)Ljava/lang/Object;", "b", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ll0/d1;", "Lk0/q;", "Lk0/a0;", "Ll0/s0;", "d", "Ll0/s0;", "pagerScopeImpl", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h0 implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q<u> intervalContent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0 keyIndexMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s0 pagerScopeImpl = s0.f17882a;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider$Item$1\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,410:1\n50#2,3:411\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider$Item$1\n*L\n212#1:411,3\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17768b;

        a(int i6) {
            this.f17768b = i6;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1142237095, i6, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:211)");
            }
            q qVar = h0.this.intervalContent;
            int i7 = this.f17768b;
            h0 h0Var = h0.this;
            g.a aVar = qVar.c().get(i7);
            ((u) aVar.c()).a().invoke(h0Var.pagerScopeImpl, Integer.valueOf(i7 - aVar.getStartIndex()), mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public h0(@NotNull d1 d1Var, @NotNull q<u> qVar, @NotNull a0 a0Var) {
        this.state = d1Var;
        this.intervalContent = qVar;
        this.keyIndexMap = a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(h0 h0Var, int i6, Object obj, int i7, m mVar, int i8) {
        h0Var.g(i6, obj, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    @Override // p005k0.x
    public int b(@NotNull Object key) {
        return this.keyIndexMap.b(key);
    }

    @Override // p005k0.x
    @NotNull
    public Object c(int index) {
        Object objC = this.keyIndexMap.c(index);
        return objC == null ? this.intervalContent.e(index) : objC;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof h0) {
            return Intrinsics.areEqual(this.intervalContent, ((h0) other).intervalContent);
        }
        return false;
    }

    @Override // p005k0.x
    public void g(int i6, @NotNull Object obj, @Nullable m mVar, final int i7) {
        int i8;
        final int i9;
        final Object obj2;
        m mVarA = mVar.A(-1201380429);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.w(i6) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.P(obj) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= mVarA.changed(this) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (w.P()) {
                w.Y(-1201380429, i8, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:209)");
            }
            i9 = i6;
            obj2 = obj;
            r0.c(obj2, i9, this.state.getPinnedPages(), v.e(1142237095, true, new a(i6), mVarA, 54), mVarA, ((i8 >> 3) & 14) | 3072 | ((i8 << 3) & 112));
            if (w.P()) {
                w.X();
            }
        } else {
            i9 = i6;
            obj2 = obj;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: l0.g0
                public final Object invoke(Object obj3, Object obj4) {
                    return h0.j(this.f17737a, i9, obj2, i7, (m) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    @Override // p005k0.x
    public int getItemCount() {
        return this.intervalContent.d();
    }

    public int hashCode() {
        return this.intervalContent.hashCode();
    }
}
