package z0;

import a1.b1;
import a1.d1;
import a1.g0;
import a1.n0;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import p009o0.m3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"La1/b1;", "", "selectableId", "Lkotlin/Function0;", "Lu2/r;", "layoutCoordinates", "Landroidx/compose/ui/Modifier;", "b", "(La1/b1;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0006R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, d2 = {"z0/l$a", "Lo0/m3;", "Le2/e;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "c", "delta", "b", "onStop", "onCancel", "J", "getLastPosition", "()J", "setLastPosition", "lastPosition", "getDragTotalDistance", "setDragTotalDistance", "dragTotalDistance", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements m3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long lastPosition;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long dragTotalDistance;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<u2.r> f24584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b1 f24585d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f24586e;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function0<? extends u2.r> function0, b1 b1Var, long j6) {
            this.f24584c = function0;
            this.f24585d = b1Var;
            this.f24586e = j6;
            e2.e.Companion companion = e2.e.INSTANCE;
            this.lastPosition = companion.c();
            this.dragTotalDistance = companion.c();
        }

        @Override // p009o0.m3
        public void a(long point) {
        }

        @Override // p009o0.m3
        public void b(long delta) {
            u2.r rVar = (u2.r) this.f24584c.invoke();
            if (rVar != null) {
                b1 b1Var = this.f24585d;
                long j6 = this.f24586e;
                if (rVar.t() && d1.d(b1Var, j6)) {
                    long jQ = e2.e.q(this.dragTotalDistance, delta);
                    this.dragTotalDistance = jQ;
                    long jQ2 = e2.e.q(this.lastPosition, jQ);
                    if (b1Var.h(rVar, jQ2, this.lastPosition, false, g0.INSTANCE.n(), true)) {
                        this.lastPosition = jQ2;
                        this.dragTotalDistance = e2.e.INSTANCE.c();
                    }
                }
            }
        }

        @Override // p009o0.m3
        public void c(long startPoint) {
            u2.r rVar = (u2.r) this.f24584c.invoke();
            if (rVar != null) {
                b1 b1Var = this.f24585d;
                if (!rVar.t()) {
                    return;
                }
                b1Var.b(rVar, startPoint, g0.INSTANCE.n(), true);
                this.lastPosition = startPoint;
            }
            if (d1.d(this.f24585d, this.f24586e)) {
                this.dragTotalDistance = e2.e.INSTANCE.c();
            }
        }

        @Override // p009o0.m3
        public void d() {
        }

        @Override // p009o0.m3
        public void onCancel() {
            if (d1.d(this.f24585d, this.f24586e)) {
                this.f24585d.d();
            }
        }

        @Override // p009o0.m3
        public void onStop() {
            if (d1.d(this.f24585d, this.f24586e)) {
                this.f24585d.d();
            }
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"z0/l$b", "La1/p;", "Le2/e;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "La1/g0;", "adjustment", "", "clickCount", "a", "(JLa1/g0;I)Z", "b", "(JLa1/g0;)Z", "", "c", "()V", "J", "getLastPosition", "()J", "setLastPosition", "(J)V", "lastPosition", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements a1.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long lastPosition = e2.e.INSTANCE.c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<u2.r> f24588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b1 f24589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f24590d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends u2.r> function0, b1 b1Var, long j6) {
            this.f24588b = function0;
            this.f24589c = b1Var;
            this.f24590d = j6;
        }

        @Override // a1.p
        public boolean a(long downPosition, g0 adjustment, int clickCount) {
            u2.r rVar = (u2.r) this.f24588b.invoke();
            if (rVar == null) {
                return false;
            }
            b1 b1Var = this.f24589c;
            long j6 = this.f24590d;
            if (!rVar.t()) {
                return false;
            }
            b1Var.b(rVar, downPosition, adjustment, false);
            this.lastPosition = downPosition;
            return d1.d(b1Var, j6);
        }

        @Override // a1.p
        public boolean b(long dragPosition, g0 adjustment) {
            u2.r rVar = (u2.r) this.f24588b.invoke();
            if (rVar == null) {
                return true;
            }
            b1 b1Var = this.f24589c;
            long j6 = this.f24590d;
            if (!rVar.t() || !d1.d(b1Var, j6)) {
                return false;
            }
            if (!b1Var.h(rVar, dragPosition, this.lastPosition, false, adjustment, false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // a1.p
        public void c() {
            this.f24589c.d();
        }

        @Override // a1.p
        public boolean d(long dragPosition) {
            u2.r rVar = (u2.r) this.f24588b.invoke();
            if (rVar == null) {
                return true;
            }
            b1 b1Var = this.f24589c;
            long j6 = this.f24590d;
            if (!rVar.t() || !d1.d(b1Var, j6)) {
                return false;
            }
            if (!b1Var.h(rVar, dragPosition, this.lastPosition, false, g0.INSTANCE.l(), false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // a1.p
        public boolean e(long downPosition) {
            u2.r rVar = (u2.r) this.f24588b.invoke();
            if (rVar == null) {
                return false;
            }
            b1 b1Var = this.f24589c;
            long j6 = this.f24590d;
            if (!rVar.t()) {
                return false;
            }
            if (b1Var.h(rVar, downPosition, this.lastPosition, false, g0.INSTANCE.l(), false)) {
                this.lastPosition = downPosition;
            }
            return d1.d(b1Var, j6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier b(b1 b1Var, long j6, Function0<? extends u2.r> function0) {
        a aVar = new a(function0, b1Var, j6);
        return n0.n(Modifier.INSTANCE, new b(function0, b1Var, j6), aVar);
    }
}
