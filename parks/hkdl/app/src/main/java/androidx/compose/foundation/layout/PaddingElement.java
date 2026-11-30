package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BP\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Lw2/z0;", "Landroidx/compose/foundation/layout/q2;", "Lu3/h;", "start", "top", "end", "bottom", "", "rtlAware", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/y1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "p", "()Landroidx/compose/foundation/layout/q2;", "node", "s", "(Landroidx/compose/foundation/layout/q2;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "m", "(Landroidx/compose/ui/platform/y1;)V", "e", "F", "getStart-D9Ej5fM", "()F", "setStart-0680j_4", "(F)V", "f", "getTop-D9Ej5fM", "setTop-0680j_4", "g", "getEnd-D9Ej5fM", "setEnd-0680j_4", "h", "getBottom-D9Ej5fM", "setBottom-0680j_4", "i", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "j", "Lkotlin/jvm/functions/Function1;", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingElement\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,477:1\n102#2:478\n102#2:479\n102#2:480\n102#2:481\n113#2:486\n113#2:487\n113#2:488\n113#2:489\n93#3,4:482\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingElement\n*L\n346#1:478\n347#1:479\n348#1:480\n349#1:481\n336#1:486\n337#1:487\n338#1:488\n339#1:489\n345#1:482,4\n*E\n"})
final class PaddingElement extends w2.z0<q2> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float start;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float top;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float end;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float bottom;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Function1<androidx.compose.ui.platform.y1, Unit> inspectorInfo;

    public /* synthetic */ PaddingElement(float f6, float f7, float f8, float f9, boolean z6, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, z6, function1);
    }

    public boolean equals(Object other) {
        PaddingElement paddingElement = other instanceof PaddingElement ? (PaddingElement) other : null;
        return paddingElement != null && u3.h.l(this.start, paddingElement.start) && u3.h.l(this.top, paddingElement.top) && u3.h.l(this.end, paddingElement.end) && u3.h.l(this.bottom, paddingElement.bottom) && this.rtlAware == paddingElement.rtlAware;
    }

    public int hashCode() {
        return (((((((u3.h.m(this.start) * 31) + u3.h.m(this.top)) * 31) + u3.h.m(this.end)) * 31) + u3.h.m(this.bottom)) * 31) + Boolean.hashCode(this.rtlAware);
    }

    @Override // w2.z0
    public void m(androidx.compose.ui.platform.y1 y1Var) {
        this.inspectorInfo.invoke(y1Var);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public q2 i() {
        return new q2(this.start, this.top, this.end, this.bottom, this.rtlAware, null);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(q2 node) {
        node.R2(this.start);
        node.S2(this.top);
        node.P2(this.end);
        node.O2(this.bottom);
        node.Q2(this.rtlAware);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PaddingElement(float f6, float f7, float f8, float f9, boolean z6, Function1<? super androidx.compose.ui.platform.y1, Unit> function1) {
        this.start = f6;
        this.top = f7;
        this.end = f8;
        this.bottom = f9;
        this.rtlAware = z6;
        this.inspectorInfo = function1;
        boolean z7 = true;
        boolean z8 = f6 >= 0.0f || Float.isNaN(f6);
        float f10 = this.top;
        boolean z9 = z8 & (f10 >= 0.0f || Float.isNaN(f10));
        float f11 = this.end;
        boolean z10 = z9 & (f11 >= 0.0f || Float.isNaN(f11));
        float f12 = this.bottom;
        if (f12 < 0.0f && !Float.isNaN(f12)) {
            z7 = false;
        }
        if (!z10 || !z7) {
            g0.a.a("Padding must be non-negative");
        }
    }
}
