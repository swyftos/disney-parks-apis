package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0015\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/h2;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Lx3/h;", "x", "y", "", "rtlAware", "<init>", "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "O2", "(FFZ)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "F", "getX-D9Ej5fM", "()F", "setX-0680j_4", "(F)V", "b", "getY-D9Ej5fM", "setY-0680j_4", "c", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "d", "q2", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class h2 extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float x;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float y;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    public /* synthetic */ h2(float f6, float f7, boolean z5, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(h2 h2Var, androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        if (h2Var.rtlAware) {
            androidx.compose.ui.layout.v.a.Q(aVar, vVar, aVar.r1(h2Var.x), aVar.r1(h2Var.y), 0.0f, 4, null);
        } else {
            androidx.compose.ui.layout.v.a.K(aVar, vVar, aVar.r1(h2Var.x), aVar.r1(h2Var.y), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    public final void O2(float x5, float y5, boolean rtlAware) {
        if (!x3.h.j(this.x, x5) || !x3.h.j(this.y, y5) || this.rtlAware != rtlAware) {
            z2.h0.c(this);
        }
        this.x = x5;
        this.y = y5;
        this.rtlAware = rtlAware;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(j6);
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.g2
            public final Object invoke(Object obj) {
                return h2.N2(this.f3572a, vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    private h2(float f6, float f7, boolean z5) {
        this.x = f6;
        this.y = f7;
        this.rtlAware = z5;
    }
}
