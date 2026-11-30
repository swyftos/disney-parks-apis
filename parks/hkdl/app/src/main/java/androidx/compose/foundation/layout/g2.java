package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0015\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/g2;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Lu3/h;", "x", "y", "", "rtlAware", "<init>", "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "O2", "(FFZ)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "a", "F", "getX-D9Ej5fM", "()F", "setX-0680j_4", "(F)V", "b", "getY-D9Ej5fM", "setY-0680j_4", "c", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "d", "q2", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g2 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float x;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float y;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    public /* synthetic */ g2(float f6, float f7, boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(g2 g2Var, androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        if (g2Var.rtlAware) {
            androidx.compose.ui.layout.v.a.R(aVar, vVar, aVar.o1(g2Var.x), aVar.o1(g2Var.y), 0.0f, 4, null);
        } else {
            androidx.compose.ui.layout.v.a.J(aVar, vVar, aVar.o1(g2Var.x), aVar.o1(g2Var.y), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    public final void O2(float x6, float y6, boolean rtlAware) {
        if (!u3.h.l(this.x, x6) || !u3.h.l(this.y, y6) || this.rtlAware != rtlAware) {
            w2.h0.c(this);
        }
        this.x = x6;
        this.y = y6;
        this.rtlAware = rtlAware;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(j6);
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.f2
            public final Object invoke(Object obj) {
                return g2.N2(this.f3380a, vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    private g2(float f6, float f7, boolean z6) {
        this.x = f6;
        this.y = f7;
        this.rtlAware = z6;
    }
}
