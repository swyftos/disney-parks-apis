package i0;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.baidu.location.LocationConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/p1;", "scrollScope", "Lj0/v0;", "a", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Lc0/p1;)Lj0/v0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d1 {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"i0/d1$a", "Lj0/v0;", "Lc0/p1;", "", "index", "offset", "", "d", "(II)V", "targetIndex", "targetOffset", "f", "(II)I", "", "pixels", "e", "(F)F", "b", "()I", "firstVisibleItemIndex", "g", "firstVisibleItemScrollOffset", "c", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,75:1\n118#2:76\n35#2,5:77\n119#2:82\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n65#1:76\n65#1:77,5\n65#1:82\n*E\n"})
    public static final class a implements p006j0.v0, p002c0.p1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ p002c0.p1 f17047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LazyGridState f17048b;

        a(p002c0.p1 p1Var, LazyGridState lazyGridState) {
            this.f17048b = lazyGridState;
            this.f17047a = p1Var;
        }

        @Override // p006j0.v0
        public int b() {
            return this.f17048b.getFirstVisibleItemIndex();
        }

        @Override // p006j0.v0
        public int c() {
            v vVar = (v) CollectionsKt.lastOrNull(this.f17048b.getLayoutInfo().h());
            if (vVar != null) {
                return vVar.getIndex();
            }
            return 0;
        }

        @Override // p006j0.v0
        public void d(int index, int offset) {
            this.f17048b.snapToItemIndexInternal$foundation_release(index, offset, true);
        }

        @Override // p002c0.p1
        public float e(float pixels) {
            return this.f17047a.e(pixels);
        }

        @Override // p006j0.v0
        public int f(int targetIndex, int targetOffset) {
            Integer numValueOf;
            v vVar;
            l0 layoutInfo = this.f17048b.getLayoutInfo();
            int iB = 0;
            if (layoutInfo.h().isEmpty()) {
                return 0;
            }
            int iB2 = b();
            if (targetIndex > c() || iB2 > targetIndex) {
                int slotsPerLine$foundation_release = this.f17048b.getSlotsPerLine$foundation_release();
                iB = (m0.b(layoutInfo) * (((targetIndex - b()) + ((slotsPerLine$foundation_release - 1) * ((targetIndex < b() ? 1 : 0) != 0 ? -1 : 1))) / slotsPerLine$foundation_release)) - g();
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
                if (layoutInfo.getOrientation() == p002c0.j1.Vertical) {
                    if (vVar2 != null) {
                        numValueOf = Integer.valueOf(u3.n.j(vVar2.getOffset()));
                    }
                } else if (vVar2 != null) {
                    numValueOf = Integer.valueOf(u3.n.i(vVar2.getOffset()));
                }
                if (numValueOf != null) {
                    iB = numValueOf.intValue();
                }
            }
            return iB + targetOffset;
        }

        @Override // p006j0.v0
        public int g() {
            return this.f17048b.getFirstVisibleItemScrollOffset();
        }

        @Override // p006j0.v0
        public int getItemCount() {
            return this.f17048b.getLayoutInfo().getTotalItemsCount();
        }
    }

    public static final p006j0.v0 a(LazyGridState lazyGridState, p002c0.p1 p1Var) {
        return new a(p1Var, lazyGridState);
    }
}
