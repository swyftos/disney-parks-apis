package g2;

import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.k1;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import e2.e;
import e2.k;
import e2.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ki.h, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lg2/d;", "Lg2/h;", "b", "(Lg2/d;)Lg2/h;", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class C0345h {

    /* JADX INFO: renamed from: ki.h$a */
    @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010$\u001a\u00020!8VX\u0096\u0004ø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006%"}, d2 = {"ki/h$a", "Lg2/h;", "", "left", "top", "right", "bottom", "", "h", "(FFFF)V", "Landroidx/compose/ui/graphics/h0;", "clipOp", "c", "(FFFFI)V", "Landroidx/compose/ui/graphics/k1;", "path", "e", "(Landroidx/compose/ui/graphics/k1;I)V", d.a, "(FF)V", "degrees", "Le2/e;", "pivot", "g", "(FJ)V", "scaleX", "scaleY", "f", "(FFJ)V", "Landroidx/compose/ui/graphics/e1;", "matrix", "a", "([F)V", "Le2/k;", "b", "()J", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements h {
        final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        public void a(float[] matrix) {
            Intrinsics.checkNotNullParameter(matrix, "matrix");
            this.a.e().v(matrix);
        }

        public long b() {
            return this.a.b();
        }

        public void c(float left, float top, float right, float bottom, int clipOp) {
            this.a.e().c(left, top, right, bottom, clipOp);
        }

        public void d(float left, float top) {
            this.a.e().d(left, top);
        }

        public void e(k1 path, int clipOp) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.a.e().e(path, clipOp);
        }

        public void f(float scaleX, float scaleY, long pivot) {
            c0 c0VarE = this.a.e();
            c0VarE.d(e.m(pivot), e.n(pivot));
            c0VarE.j(scaleX, scaleY);
            c0VarE.d(-e.m(pivot), -e.n(pivot));
        }

        public void g(float degrees, long pivot) {
            c0 c0VarE = this.a.e();
            c0VarE.d(e.m(pivot), e.n(pivot));
            c0VarE.s(degrees);
            c0VarE.d(-e.m(pivot), -e.n(pivot));
        }

        public void h(float left, float top, float right, float bottom) {
            c0 c0VarE = this.a.e();
            d dVar = this.a;
            long jA = l.a(k.i(b()) - (right + left), k.g(b()) - (bottom + top));
            if (k.i(jA) < 0.0f || k.g(jA) < 0.0f) {
                throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
            }
            dVar.f(jA);
            c0VarE.d(left, top);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b(d dVar) {
        return new a(dVar);
    }
}
