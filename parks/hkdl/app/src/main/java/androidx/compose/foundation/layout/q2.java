package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/foundation/layout/q2;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Lu3/h;", "start", "top", "end", "bottom", "", "rtlAware", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "a", "F", "getStart-D9Ej5fM", "()F", "R2", "(F)V", "b", "getTop-D9Ej5fM", "S2", "c", "getEnd-D9Ej5fM", "P2", "d", "getBottom-D9Ej5fM", "O2", "e", "Z", "getRtlAware", "()Z", "Q2", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,477:1\n113#2:478\n113#2:479\n113#2:480\n113#2:481\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingNode\n*L\n391#1:478\n392#1:479\n393#1:480\n394#1:481\n*E\n"})
final class q2 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float start;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float top;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float end;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float bottom;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    public /* synthetic */ q2(float f6, float f7, float f8, float f9, boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(q2 q2Var, androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        if (q2Var.rtlAware) {
            androidx.compose.ui.layout.v.a.R(aVar, vVar, aVar.o1(q2Var.start), aVar.o1(q2Var.top), 0.0f, 4, null);
        } else {
            androidx.compose.ui.layout.v.a.J(aVar, vVar, aVar.o1(q2Var.start), aVar.o1(q2Var.top), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    public final void O2(float f6) {
        this.bottom = f6;
    }

    public final void P2(float f6) {
        this.end = f6;
    }

    public final void Q2(boolean z6) {
        this.rtlAware = z6;
    }

    public final void R2(float f6) {
        this.start = f6;
    }

    public final void S2(float f6) {
        this.top = f6;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        int iO1 = mVar.o1(this.start) + mVar.o1(this.end);
        int iO2 = mVar.o1(this.top) + mVar.o1(this.bottom);
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.i(j6, -iO1, -iO2));
        return androidx.compose.ui.layout.m.q1(mVar, u3.c.g(j6, vVarN0.getWidth() + iO1), u3.c.f(j6, vVarN0.getHeight() + iO2), null, new Function1() { // from class: androidx.compose.foundation.layout.p2
            public final Object invoke(Object obj) {
                return q2.N2(this.f3538a, vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    private q2(float f6, float f7, float f8, float f9, boolean z6) {
        this.start = f6;
        this.top = f7;
        this.end = f8;
        this.bottom = f9;
        this.rtlAware = z6;
    }
}
