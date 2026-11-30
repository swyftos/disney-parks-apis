package a1;

import b1.b1;
import b1.d1;
import b1.g0;
import b1.n0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import p009p0.m3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lb1/b1;", "", "selectableId", "Lkotlin/Function0;", "Lx2/r;", "layoutCoordinates", "Landroidx/compose/ui/e;", "b", "(Lb1/b1;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0006R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, d2 = {"a1/l$a", "Lp0/m3;", "Lh2/e;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "c", "delta", "b", "onStop", "onCancel", "J", "getLastPosition", "()J", "setLastPosition", "lastPosition", "getDragTotalDistance", "setDragTotalDistance", "dragTotalDistance", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements m3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long lastPosition;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long dragTotalDistance;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<x2.r> f551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b1 f552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f553e;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function0<? extends x2.r> function0, b1 b1Var, long j6) {
            this.f551c = function0;
            this.f552d = b1Var;
            this.f553e = j6;
            h2.e.Companion companion = h2.e.INSTANCE;
            this.lastPosition = companion.c();
            this.dragTotalDistance = companion.c();
        }

        @Override // p009p0.m3
        public void a(long point) {
        }

        @Override // p009p0.m3
        public void b(long delta) {
            x2.r rVar = (x2.r) this.f551c.invoke();
            if (rVar != null) {
                b1 b1Var = this.f552d;
                long j6 = this.f553e;
                if (rVar.t() && d1.d(b1Var, j6)) {
                    long jQ = h2.e.q(this.dragTotalDistance, delta);
                    this.dragTotalDistance = jQ;
                    long jQ2 = h2.e.q(this.lastPosition, jQ);
                    if (b1Var.e(rVar, jQ2, this.lastPosition, false, g0.INSTANCE.n(), true)) {
                        this.lastPosition = jQ2;
                        this.dragTotalDistance = h2.e.INSTANCE.c();
                    }
                }
            }
        }

        @Override // p009p0.m3
        public void c(long startPoint) {
            x2.r rVar = (x2.r) this.f551c.invoke();
            if (rVar != null) {
                b1 b1Var = this.f552d;
                if (!rVar.t()) {
                    return;
                }
                b1Var.a(rVar, startPoint, g0.INSTANCE.n(), true);
                this.lastPosition = startPoint;
            }
            if (d1.d(this.f552d, this.f553e)) {
                this.dragTotalDistance = h2.e.INSTANCE.c();
            }
        }

        @Override // p009p0.m3
        public void d() {
        }

        @Override // p009p0.m3
        public void onCancel() {
            if (d1.d(this.f552d, this.f553e)) {
                this.f552d.d();
            }
        }

        @Override // p009p0.m3
        public void onStop() {
            if (d1.d(this.f552d, this.f553e)) {
                this.f552d.d();
            }
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"a1/l$b", "Lb1/p;", "Lh2/e;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "Lb1/g0;", "adjustment", "", "clickCount", "c", "(JLb1/g0;I)Z", "a", "(JLb1/g0;)Z", "", "b", "()V", "J", "getLastPosition", "()J", "setLastPosition", "(J)V", "lastPosition", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements b1.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long lastPosition = h2.e.INSTANCE.c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<x2.r> f555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b1 f556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f557d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends x2.r> function0, b1 b1Var, long j6) {
            this.f555b = function0;
            this.f556c = b1Var;
            this.f557d = j6;
        }

        @Override // b1.p
        public boolean a(long dragPosition, g0 adjustment) {
            x2.r rVar = (x2.r) this.f555b.invoke();
            if (rVar == null) {
                return true;
            }
            b1 b1Var = this.f556c;
            long j6 = this.f557d;
            if (!rVar.t() || !d1.d(b1Var, j6)) {
                return false;
            }
            if (!b1Var.e(rVar, dragPosition, this.lastPosition, false, adjustment, false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // b1.p
        public void b() {
            this.f556c.d();
        }

        @Override // b1.p
        public boolean c(long downPosition, g0 adjustment, int clickCount) {
            x2.r rVar = (x2.r) this.f555b.invoke();
            if (rVar == null) {
                return false;
            }
            b1 b1Var = this.f556c;
            long j6 = this.f557d;
            if (!rVar.t()) {
                return false;
            }
            b1Var.a(rVar, downPosition, adjustment, false);
            this.lastPosition = downPosition;
            return d1.d(b1Var, j6);
        }

        @Override // b1.p
        public boolean d(long dragPosition) {
            x2.r rVar = (x2.r) this.f555b.invoke();
            if (rVar == null) {
                return true;
            }
            b1 b1Var = this.f556c;
            long j6 = this.f557d;
            if (!rVar.t() || !d1.d(b1Var, j6)) {
                return false;
            }
            if (!b1Var.e(rVar, dragPosition, this.lastPosition, false, g0.INSTANCE.l(), false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // b1.p
        public boolean e(long downPosition) {
            x2.r rVar = (x2.r) this.f555b.invoke();
            if (rVar == null) {
                return false;
            }
            b1 b1Var = this.f556c;
            long j6 = this.f557d;
            if (!rVar.t()) {
                return false;
            }
            if (b1Var.e(rVar, downPosition, this.lastPosition, false, g0.INSTANCE.l(), false)) {
                this.lastPosition = downPosition;
            }
            return d1.d(b1Var, j6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e b(b1 b1Var, long j6, Function0<? extends x2.r> function0) {
        a aVar = new a(function0, b1Var, j6);
        return n0.n(androidx.compose.ui.e.INSTANCE, new b(function0, b1Var, j6), aVar);
    }
}
