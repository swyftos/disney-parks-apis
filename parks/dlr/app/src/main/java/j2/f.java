package j2;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import apptentive.com.android.feedback.Apptentive;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x3.b;
import x3.c;
import x3.r;
import x3.s;
import z2.e0;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Lfe/f;", "Landroidx/compose/ui/e$c;", "Lz2/e0;", "", "width", "height", "<init>", "(II)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "I", "getWidth", "()I", "N2", "(I)V", "b", "getHeight", "M2", "lottie-compose_release"}, k = 1, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class f extends e.c implements e0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int height;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    static final class a extends Lambda implements Function1<v.a, Unit> {
        final /* synthetic */ v l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v vVar) {
            super(1);
            this.l = vVar;
        }

        public final void a(@NotNull v.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$layout");
            v.a.Q(aVar, this.l, 0, 0, 0.0f, 4, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public f(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public final void M2(int i) {
        this.height = i;
    }

    public final void N2(int i) {
        this.width = i;
    }

    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public x2.e0 m217measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j) {
        long jA;
        Intrinsics.checkNotNullParameter(mVar, "$this$measure");
        Intrinsics.checkNotNullParameter(c0Var, "measurable");
        long jD = c.d(j, s.a(this.width, this.height));
        if (b.k(j) != Integer.MAX_VALUE || b.l(j) == Integer.MAX_VALUE) {
            jA = (b.l(j) != Integer.MAX_VALUE || b.k(j) == Integer.MAX_VALUE) ? c.a(r.g(jD), r.g(jD), r.f(jD), r.f(jD)) : c.a((r.f(jD) * this.width) / this.height, (r.f(jD) * this.width) / this.height, r.f(jD), r.f(jD));
        } else {
            jA = c.a(r.g(jD), r.g(jD), (r.g(jD) * this.height) / this.width, (r.g(jD) * this.height) / this.width);
        }
        v vVarU0 = c0Var.u0(jA);
        return m.s1(mVar, vVarU0.S0(), vVarU0.L0(), (Map) null, new a(vVarU0), 4, (Object) null);
    }
}
