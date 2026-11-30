package i0;

import androidx.compose.foundation.lazy.LazyListState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p001d0.q1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "state", "Ld0/q1;", "scrollScope", "Lk0/v0;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;Ld0/q1;)Lk0/v0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t0 {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"i0/t0$a", "Lk0/v0;", "Ld0/q1;", "", "index", "offset", "", "c", "(II)V", "targetIndex", "targetOffset", "f", "(II)I", "", "pixels", "e", "(F)F", "a", "()I", "firstVisibleItemIndex", "g", "firstVisibleItemScrollOffset", "b", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,67:1\n118#2:68\n35#2,5:69\n119#2:74\n*S KotlinDebug\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n*L\n61#1:68\n61#1:69,5\n61#1:74\n*E\n"})
    public static final class a implements p005k0.v0, q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ q1 f12598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LazyListState f12599b;

        a(q1 q1Var, LazyListState lazyListState) {
            this.f12599b = lazyListState;
            this.f12598a = q1Var;
        }

        @Override // p005k0.v0
        public int a() {
            return this.f12599b.getFirstVisibleItemIndex();
        }

        @Override // p005k0.v0
        public int b() {
            s sVar = (s) CollectionsKt.lastOrNull(this.f12599b.getLayoutInfo().h());
            if (sVar != null) {
                return sVar.getIndex();
            }
            return 0;
        }

        @Override // p005k0.v0
        public void c(int index, int offset) {
            this.f12599b.snapToItemIndexInternal$foundation_release(index, offset, true);
        }

        @Override // p001d0.q1
        public float e(float pixels) {
            return this.f12598a.e(pixels);
        }

        @Override // p005k0.v0
        public int f(int targetIndex, int targetOffset) {
            s sVar;
            c0 layoutInfo = this.f12599b.getLayoutInfo();
            int iA = 0;
            if (layoutInfo.h().isEmpty()) {
                return 0;
            }
            int iA2 = a();
            if (targetIndex > b() || iA2 > targetIndex) {
                iA = (d0.a(layoutInfo) * (targetIndex - a())) - g();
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

        @Override // p005k0.v0
        public int g() {
            return this.f12599b.getFirstVisibleItemScrollOffset();
        }

        @Override // p005k0.v0
        public int getItemCount() {
            return this.f12599b.getLayoutInfo().getTotalItemsCount();
        }
    }

    @NotNull
    public static final p005k0.v0 a(@NotNull LazyListState lazyListState, @NotNull q1 q1Var) {
        return new a(q1Var, lazyListState);
    }
}
