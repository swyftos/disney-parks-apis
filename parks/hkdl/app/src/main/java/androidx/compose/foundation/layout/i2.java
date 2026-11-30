package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\r\u001a\u00020\f2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0016\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010%\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 ¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/i2;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Lkotlin/Function1;", "Lu3/d;", "Lu3/n;", "Lkotlin/ExtensionFunctionType;", "offset", "", "rtlAware", "<init>", "(Lkotlin/jvm/functions/Function1;Z)V", "", "O2", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "a", "Lkotlin/jvm/functions/Function1;", "getOffset", "()Lkotlin/jvm/functions/Function1;", "setOffset", "(Lkotlin/jvm/functions/Function1;)V", "b", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "c", "q2", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class i2 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1<? super u3.d, u3.n> offset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    public i2(Function1<? super u3.d, u3.n> function1, boolean z6) {
        this.offset = function1;
        this.rtlAware = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(i2 i2Var, androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        long packedValue = ((u3.n) i2Var.offset.invoke(aVar)).getPackedValue();
        if (i2Var.rtlAware) {
            androidx.compose.ui.layout.v.a.V(aVar, vVar, u3.n.i(packedValue), u3.n.j(packedValue), 0.0f, null, 12, null);
        } else {
            androidx.compose.ui.layout.v.a.g0(aVar, vVar, u3.n.i(packedValue), u3.n.j(packedValue), 0.0f, null, 12, null);
        }
        return Unit.INSTANCE;
    }

    public final void O2(Function1<? super u3.d, u3.n> offset, boolean rtlAware) {
        if (this.offset != offset || this.rtlAware != rtlAware) {
            w2.h0.c(this);
        }
        this.offset = offset;
        this.rtlAware = rtlAware;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(j6);
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.h2
            public final Object invoke(Object obj) {
                return i2.N2(this.f3437a, vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }
}
