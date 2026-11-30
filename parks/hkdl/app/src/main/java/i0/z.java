package i0;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0014\u0010\"\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Li0/z;", "Li0/x;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Li0/u;", "intervalContent", "Lj0/a0;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Li0/u;Lj0/a0;)V", "", "index", "", "c", "(I)Ljava/lang/Object;", "e", "key", "", "g", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "b", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Li0/u;", "Lj0/a0;", "()Lj0/a0;", "getItemCount", "itemCount", "Landroidx/collection/p;", "d", "()Landroidx/collection/p;", "headerIndexes", "Li0/i1;", "h", "()Li0/i1;", "spanLayoutProvider", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class z implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LazyGridState state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u intervalContent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p006j0.a0 keyIndexMap;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderImpl$Item$1\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,106:1\n50#2,3:107\n*S KotlinDebug\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderImpl$Item$1\n*L\n82#1:107,3\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17283b;

        a(int i6) {
            this.f17283b = i6;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(726189336, i6, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item.<anonymous> (LazyGridItemProvider.kt:81)");
            }
            u uVar = z.this.intervalContent;
            int i7 = this.f17283b;
            j0.g.a<o> aVar = uVar.c().get(i7);
            aVar.c().a().invoke(e0.f17050a, Integer.valueOf(i7 - aVar.getStartIndex()), composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public z(LazyGridState lazyGridState, u uVar, p006j0.a0 a0Var) {
        this.state = lazyGridState;
        this.intervalContent = uVar;
        this.keyIndexMap = a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(z zVar, int i6, Object obj, int i7, Composer composer, int i8) {
        zVar.g(i6, obj, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }

    @Override // i0.x
    /* JADX INFO: renamed from: a, reason: from getter */
    public p006j0.a0 getKeyIndexMap() {
        return this.keyIndexMap;
    }

    @Override // p006j0.x
    public int b(Object key) {
        return getKeyIndexMap().b(key);
    }

    @Override // p006j0.x
    public Object c(int index) {
        Object objC = getKeyIndexMap().c(index);
        return objC == null ? this.intervalContent.e(index) : objC;
    }

    @Override // i0.x
    public androidx.collection.p d() {
        return this.intervalContent.m();
    }

    @Override // p006j0.x
    public Object e(int index) {
        return this.intervalContent.b(index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof z) {
            return Intrinsics.areEqual(this.intervalContent, ((z) other).intervalContent);
        }
        return false;
    }

    @Override // p006j0.x
    public void g(int i6, Object obj, Composer composer, final int i7) {
        int i8;
        final int i9;
        final Object obj2;
        Composer composerD = composer.D(1493551140);
        if ((i7 & 6) == 0) {
            i8 = (composerD.z(i6) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.R(obj) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= composerD.changed(this) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1493551140, i8, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item (LazyGridItemProvider.kt:79)");
            }
            i9 = i6;
            obj2 = obj;
            p006j0.r0.c(obj2, i9, this.state.getPinnedItems(), s1.v.e(726189336, true, new a(i6), composerD, 54), composerD, ((i8 >> 3) & 14) | 3072 | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            i9 = i6;
            obj2 = obj;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: i0.y
                public final Object invoke(Object obj3, Object obj4) {
                    return z.j(this.f17273a, i9, obj2, i7, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    @Override // p006j0.x
    public int getItemCount() {
        return this.intervalContent.d();
    }

    @Override // i0.x
    public i1 h() {
        return this.intervalContent.getSpanLayoutProvider();
    }

    public int hashCode() {
        return this.intervalContent.hashCode();
    }
}
