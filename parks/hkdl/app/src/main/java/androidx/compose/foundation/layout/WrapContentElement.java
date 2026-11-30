package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Lw2/z0;", "Landroidx/compose/foundation/layout/f4;", "Landroidx/compose/foundation/layout/k0;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lu3/r;", "Lu3/t;", "Lu3/n;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/k0;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "p", "()Landroidx/compose/foundation/layout/f4;", "node", "", "s", "(Landroidx/compose/foundation/layout/f4;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Landroidx/compose/foundation/layout/k0;", "f", "Z", "g", "Lkotlin/jvm/functions/Function2;", "h", "Ljava/lang/Object;", "i", "Ljava/lang/String;", "j", "a", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class WrapContentElement extends w2.z0<f4> {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k0 direction;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean unbounded;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Function2<u3.r, u3.t, u3.n> alignmentCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Object align;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String inspectorName;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement$a;", "", "<init>", "()V", "Ly1/e$b;", "align", "", "unbounded", "Landroidx/compose/foundation/layout/WrapContentElement;", "h", "(Ly1/e$b;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Ly1/e$c;", "d", "(Ly1/e$c;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Ly1/e;", "f", "(Ly1/e;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentElement$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1134:1\n54#2:1135\n59#2:1139\n85#3:1136\n80#3:1138\n90#3:1140\n80#3:1142\n32#4:1137\n32#4:1141\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentElement$Companion\n*L\n973#1:1135\n984#1:1139\n973#1:1136\n973#1:1138\n984#1:1140\n984#1:1142\n973#1:1137\n984#1:1141\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u3.n e(y1.e.c cVar, u3.r rVar, u3.t tVar) {
            return u3.n.c(u3.n.d((((long) 0) << 32) | (4294967295L & ((long) cVar.a(0, (int) (rVar.getPackedValue() & 4294967295L))))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u3.n g(y1.e eVar, u3.r rVar, u3.t tVar) {
            return u3.n.c(eVar.a(u3.r.INSTANCE.a(), rVar.getPackedValue(), tVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u3.n i(y1.e.b bVar, u3.r rVar, u3.t tVar) {
            return u3.n.c(u3.n.d((((long) bVar.a(0, (int) (rVar.getPackedValue() >> 32), tVar)) << 32) | (((long) 0) & 4294967295L)));
        }

        public final WrapContentElement d(final y1.e.c align, boolean unbounded) {
            return new WrapContentElement(k0.Vertical, unbounded, new Function2() { // from class: androidx.compose.foundation.layout.c4
                public final Object invoke(Object obj, Object obj2) {
                    return WrapContentElement.Companion.e(align, (u3.r) obj, (u3.t) obj2);
                }
            }, align, "wrapContentHeight");
        }

        public final WrapContentElement f(final y1.e align, boolean unbounded) {
            return new WrapContentElement(k0.Both, unbounded, new Function2() { // from class: androidx.compose.foundation.layout.d4
                public final Object invoke(Object obj, Object obj2) {
                    return WrapContentElement.Companion.g(align, (u3.r) obj, (u3.t) obj2);
                }
            }, align, "wrapContentSize");
        }

        public final WrapContentElement h(final y1.e.b align, boolean unbounded) {
            return new WrapContentElement(k0.Horizontal, unbounded, new Function2() { // from class: androidx.compose.foundation.layout.b4
                public final Object invoke(Object obj, Object obj2) {
                    return WrapContentElement.Companion.i(align, (u3.r) obj, (u3.t) obj2);
                }
            }, align, "wrapContentWidth");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(k0 k0Var, boolean z6, Function2<? super u3.r, ? super u3.t, u3.n> function2, Object obj, String str) {
        this.direction = k0Var;
        this.unbounded = z6;
        this.alignmentCallback = function2;
        this.align = obj;
        this.inspectorName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WrapContentElement.class != other.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) other;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && Intrinsics.areEqual(this.align, wrapContentElement.align);
    }

    public int hashCode() {
        return (((this.direction.hashCode() * 31) + Boolean.hashCode(this.unbounded)) * 31) + this.align.hashCode();
    }

    @Override // w2.z0
    public void m(androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d(this.inspectorName);
        y1Var.getProperties().a("align", this.align);
        y1Var.getProperties().a("unbounded", Boolean.valueOf(this.unbounded));
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public f4 i() {
        return new f4(this.direction, this.unbounded, this.alignmentCallback);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(f4 node) {
        node.P2(this.direction);
        node.Q2(this.unbounded);
        node.O2(this.alignmentCallback);
    }
}
