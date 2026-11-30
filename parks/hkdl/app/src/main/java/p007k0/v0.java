package p007k0;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import p002c0.p1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/p1;", "scrollScope", "Lj0/v0;", "a", "(Lk0/d1;Lc0/p1;)Lj0/v0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v0 {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"k0/v0$a", "Lj0/v0;", "Lc0/p1;", "", "index", "offset", "", "d", "(II)V", "targetIndex", "targetOffset", "f", "(II)I", "", "pixels", "e", "(F)F", "b", "()I", "firstVisibleItemIndex", "g", "firstVisibleItemScrollOffset", "c", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements p006j0.v0, p1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ p1 f18983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d1 f18984b;

        a(p1 p1Var, d1 d1Var) {
            this.f18984b = d1Var;
            this.f18983a = p1Var;
        }

        @Override // p006j0.v0
        public int b() {
            return this.f18984b.getFirstVisiblePage();
        }

        @Override // p006j0.v0
        public int c() {
            return ((n) CollectionsKt.last(this.f18984b.y().i())).getIndex();
        }

        @Override // p006j0.v0
        public void d(int index, int offset) {
            this.f18984b.l0(index, offset / this.f18984b.F(), true);
        }

        @Override // p002c0.p1
        public float e(float pixels) {
            return this.f18983a.e(pixels);
        }

        @Override // p006j0.v0
        public int f(int targetIndex, int targetOffset) {
            return (int) (RangesKt.coerceIn(u0.a(this.f18984b) + ((long) MathKt.roundToInt((((targetIndex - this.f18984b.s()) * this.f18984b.F()) - (this.f18984b.t() * this.f18984b.F())) + targetOffset)), this.f18984b.getMinScrollOffset(), this.f18984b.getMaxScrollOffset()) - u0.a(this.f18984b));
        }

        @Override // p006j0.v0
        public int g() {
            return this.f18984b.getFirstVisiblePageOffset();
        }

        @Override // p006j0.v0
        public int getItemCount() {
            return this.f18984b.D();
        }
    }

    public static final p006j0.v0 a(d1 d1Var, p1 p1Var) {
        return new a(p1Var, d1Var);
    }
}
