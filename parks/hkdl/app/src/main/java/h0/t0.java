package h0;

import androidx.compose.foundation.lazy.LazyListState;
import com.baidu.location.LocationConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import p002c0.p1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/p1;", "scrollScope", "Lj0/v0;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;Lc0/p1;)Lj0/v0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t0 {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"h0/t0$a", "Lj0/v0;", "Lc0/p1;", "", "index", "offset", "", "d", "(II)V", "targetIndex", "targetOffset", "f", "(II)I", "", "pixels", "e", "(F)F", "b", "()I", "firstVisibleItemIndex", "g", "firstVisibleItemScrollOffset", "c", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,67:1\n118#2:68\n35#2,5:69\n119#2:74\n*S KotlinDebug\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n*L\n61#1:68\n61#1:69,5\n61#1:74\n*E\n"})
    public static final class a implements p006j0.v0, p1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ p1 f16080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LazyListState f16081b;

        a(p1 p1Var, LazyListState lazyListState) {
            this.f16081b = lazyListState;
            this.f16080a = p1Var;
        }

        @Override // p006j0.v0
        public int b() {
            return this.f16081b.getFirstVisibleItemIndex();
        }

        @Override // p006j0.v0
        public int c() {
            s sVar = (s) CollectionsKt.lastOrNull(this.f16081b.getLayoutInfo().h());
            if (sVar != null) {
                return sVar.getIndex();
            }
            return 0;
        }

        @Override // p006j0.v0
        public void d(int index, int offset) {
            this.f16081b.snapToItemIndexInternal$foundation_release(index, offset, true);
        }

        @Override // p002c0.p1
        public float e(float pixels) {
            return this.f16080a.e(pixels);
        }

        @Override // p006j0.v0
        public int f(int targetIndex, int targetOffset) {
            s sVar;
            c0 layoutInfo = this.f16081b.getLayoutInfo();
            int iA = 0;
            if (layoutInfo.h().isEmpty()) {
                return 0;
            }
            int iB = b();
            if (targetIndex > c() || iB > targetIndex) {
                iA = (d0.a(layoutInfo) * (targetIndex - b())) - g();
            } else {
                List<s> listH = layoutInfo.h();
                int size = listH.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        sVar = null;
                        break;
                    }
                    sVar = listH.get(i6);
                    if (sVar.getIndex() == targetIndex) {
                        break;
                    }
                    i6++;
                }
                s sVar2 = sVar;
                if (sVar2 != null) {
                    iA = sVar2.getOffset();
                }
            }
            return iA + targetOffset;
        }

        @Override // p006j0.v0
        public int g() {
            return this.f16081b.getFirstVisibleItemScrollOffset();
        }

        @Override // p006j0.v0
        public int getItemCount() {
            return this.f16081b.getLayoutInfo().getTotalItemsCount();
        }
    }

    public static final p006j0.v0 a(LazyListState lazyListState, p1 p1Var) {
        return new a(p1Var, lazyListState);
    }
}
