package p007l0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p001d0.q1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll0/d1;", "state", "Ld0/q1;", "scrollScope", "Lk0/v0;", "a", "(Ll0/d1;Ld0/q1;)Lk0/v0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v0 {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"l0/v0$a", "Lk0/v0;", "Ld0/q1;", "", "index", "offset", "", "c", "(II)V", "targetIndex", "targetOffset", "f", "(II)I", "", "pixels", "e", "(F)F", "a", "()I", "firstVisibleItemIndex", "g", "firstVisibleItemScrollOffset", "b", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements p005k0.v0, q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ q1 f17910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d1 f17911b;

        a(q1 q1Var, d1 d1Var) {
            this.f17911b = d1Var;
            this.f17910a = q1Var;
        }

        @Override // p005k0.v0
        public int a() {
            return this.f17911b.getFirstVisiblePage();
        }

        @Override // p005k0.v0
        public int b() {
            return ((n) CollectionsKt.last(this.f17911b.y().i())).getIndex();
        }

        @Override // p005k0.v0
        public void c(int index, int offset) {
            this.f17911b.m0(index, offset / this.f17911b.G(), true);
        }

        @Override // p001d0.q1
        public float e(float pixels) {
            return this.f17910a.e(pixels);
        }

        @Override // p005k0.v0
        public int f(int targetIndex, int targetOffset) {
            return (int) (RangesKt.coerceIn(u0.a(this.f17911b) + ((long) MathKt.roundToInt((((targetIndex - this.f17911b.s()) * this.f17911b.G()) - (this.f17911b.t() * this.f17911b.G())) + targetOffset)), this.f17911b.getMinScrollOffset(), this.f17911b.getMaxScrollOffset()) - u0.a(this.f17911b));
        }

        @Override // p005k0.v0
        public int g() {
            return this.f17911b.getFirstVisiblePageOffset();
        }

        @Override // p005k0.v0
        public int getItemCount() {
            return this.f17911b.E();
        }
    }

    @NotNull
    public static final p005k0.v0 a(@NotNull d1 d1Var, @NotNull q1 q1Var) {
        return new a(q1Var, d1Var);
    }
}
