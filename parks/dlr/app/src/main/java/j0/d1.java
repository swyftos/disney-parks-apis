package j0;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Ld0/q1;", "scrollScope", "Lk0/v0;", "a", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Ld0/q1;)Lk0/v0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d1 {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"j0/d1$a", "Lk0/v0;", "Ld0/q1;", "", "index", "offset", "", "c", "(II)V", "targetIndex", "targetOffset", "f", "(II)I", "", "pixels", "e", "(F)F", "a", "()I", "firstVisibleItemIndex", "g", "firstVisibleItemScrollOffset", "b", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,75:1\n118#2:76\n35#2,5:77\n119#2:82\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n65#1:76\n65#1:77,5\n65#1:82\n*E\n"})
    public static final class a implements p005k0.v0, p001d0.q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ p001d0.q1 f16242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LazyGridState f16243b;

        a(p001d0.q1 q1Var, LazyGridState lazyGridState) {
            this.f16243b = lazyGridState;
            this.f16242a = q1Var;
        }

        @Override // p005k0.v0
        public int a() {
            return this.f16243b.getFirstVisibleItemIndex();
        }

        @Override // p005k0.v0
        public int b() {
            v vVar = (v) CollectionsKt.lastOrNull(this.f16243b.getLayoutInfo().h());
            if (vVar != null) {
                return vVar.getIndex();
            }
            return 0;
        }

        @Override // p005k0.v0
        public void c(int index, int offset) {
            this.f16243b.snapToItemIndexInternal$foundation_release(index, offset, true);
        }

        @Override // p001d0.q1
        public float e(float pixels) {
            return this.f16242a.e(pixels);
        }

        @Override // p005k0.v0
        public int f(int targetIndex, int targetOffset) {
            Integer numValueOf;
            v vVar;
            l0 layoutInfo = this.f16243b.getLayoutInfo();
            int iB = 0;
            if (layoutInfo.h().isEmpty()) {
                return 0;
            }
            int iA = a();
            if (targetIndex > b() || iA > targetIndex) {
                int slotsPerLine$foundation_release = this.f16243b.getSlotsPerLine$foundation_release();
                iB = (m0.b(layoutInfo) * (((targetIndex - a()) + ((slotsPerLine$foundation_release - 1) * ((targetIndex < a() ? 1 : 0) != 0 ? -1 : 1))) / slotsPerLine$foundation_release)) - g();
            } else {
                List<v> listH = layoutInfo.h();
                int size = listH.size();
                int i6 = 0;
                while (true) {
                    numValueOf = null;
                    if (i6 >= size) {
                        vVar = null;
                        break;
                    }
                    vVar = listH.get(i6);
                    if (vVar.getIndex() == targetIndex) {
                        break;
                    }
                    i6++;
                }
                v vVar2 = vVar;
                if (layoutInfo.getOrientation() == p001d0.j1.Vertical) {
                    if (vVar2 != null) {
                        numValueOf = Integer.valueOf(x3.n.j(vVar2.getOffset()));
                    }
                } else if (vVar2 != null) {
                    numValueOf = Integer.valueOf(x3.n.i(vVar2.getOffset()));
                }
                if (numValueOf != null) {
                    iB = numValueOf.intValue();
                }
            }
            return iB + targetOffset;
        }

        @Override // p005k0.v0
        public int g() {
            return this.f16243b.getFirstVisibleItemScrollOffset();
        }

        @Override // p005k0.v0
        public int getItemCount() {
            return this.f16243b.getLayoutInfo().getTotalItemsCount();
        }
    }

    @NotNull
    public static final p005k0.v0 a(@NotNull LazyGridState lazyGridState, @NotNull p001d0.q1 q1Var) {
        return new a(q1Var, lazyGridState);
    }
}
