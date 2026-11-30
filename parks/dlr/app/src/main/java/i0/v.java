package i0;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001e\u0010&R\u0014\u0010(\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001dR\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010*¨\u0006,"}, d2 = {"Li0/v;", "Li0/t;", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Li0/r;", "intervalContent", "Landroidx/compose/foundation/lazy/a;", "itemScope", "Lk0/a0;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Li0/r;Landroidx/compose/foundation/lazy/a;Lk0/a0;)V", "", "index", "", "key", "", "g", "(ILjava/lang/Object;Ln1/m;I)V", "c", "(I)Ljava/lang/Object;", "e", "b", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/foundation/lazy/LazyListState;", "Li0/r;", "Landroidx/compose/foundation/lazy/a;", "f", "()Landroidx/compose/foundation/lazy/a;", "d", "Lk0/a0;", "()Lk0/a0;", "getItemCount", "itemCount", "Landroidx/collection/p;", "()Landroidx/collection/p;", "headerIndexes", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class v implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final LazyListState state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r intervalContent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.foundation.lazy.a itemScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p005k0.a0 keyIndexMap;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderImpl$Item$1\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,108:1\n50#2,3:109\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderImpl$Item$1\n*L\n79#1:109,3\n*E\n"})
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12609b;

        a(int i6) {
            this.f12609b = i6;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-824725566, i6, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item.<anonymous> (LazyListItemProvider.kt:78)");
            }
            r rVar = v.this.intervalContent;
            int i7 = this.f12609b;
            v vVar = v.this;
            k0.g.a<o> aVar = rVar.c().get(i7);
            aVar.c().a().invoke(vVar.getItemScope(), Integer.valueOf(i7 - aVar.getStartIndex()), mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public v(@NotNull LazyListState lazyListState, @NotNull r rVar, @NotNull androidx.compose.foundation.lazy.a aVar, @NotNull p005k0.a0 a0Var) {
        this.state = lazyListState;
        this.intervalContent = rVar;
        this.itemScope = aVar;
        this.keyIndexMap = a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(v vVar, int i6, Object obj, int i7, p008n1.m mVar, int i8) {
        vVar.g(i6, obj, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    @Override // i0.t
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public p005k0.a0 getKeyIndexMap() {
        return this.keyIndexMap;
    }

    @Override // p005k0.x
    public int b(@NotNull Object key) {
        return getKeyIndexMap().b(key);
    }

    @Override // p005k0.x
    @NotNull
    public Object c(int index) {
        Object objC = getKeyIndexMap().c(index);
        return objC == null ? this.intervalContent.e(index) : objC;
    }

    @Override // i0.t
    @NotNull
    public androidx.collection.p d() {
        return this.intervalContent.h();
    }

    @Override // p005k0.x
    @Nullable
    public Object e(int index) {
        return this.intervalContent.b(index);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof v) {
            return Intrinsics.areEqual(this.intervalContent, ((v) other).intervalContent);
        }
        return false;
    }

    @Override // i0.t
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public androidx.compose.foundation.lazy.a getItemScope() {
        return this.itemScope;
    }

    @Override // p005k0.x
    public void g(int i6, @NotNull Object obj, @Nullable p008n1.m mVar, final int i7) {
        int i8;
        final int i9;
        final Object obj2;
        p008n1.m mVarA = mVar.A(-462424778);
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
            if (p008n1.w.P()) {
                p008n1.w.Y(-462424778, i8, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item (LazyListItemProvider.kt:76)");
            }
            i9 = i6;
            obj2 = obj;
            p005k0.r0.c(obj2, i9, this.state.getPinnedItems(), v1.v.e(-824725566, true, new a(i6), mVarA, 54), mVarA, ((i8 >> 3) & 14) | 3072 | ((i8 << 3) & 112));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            i9 = i6;
            obj2 = obj;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i0.u
                public final Object invoke(Object obj3, Object obj4) {
                    return v.j(this.f12600a, i9, obj2, i7, (p008n1.m) obj3, ((Integer) obj4).intValue());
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
