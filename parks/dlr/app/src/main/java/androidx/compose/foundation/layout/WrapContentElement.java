package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Lz2/z0;", "Landroidx/compose/foundation/layout/h4;", "Landroidx/compose/foundation/layout/l0;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lx3/r;", "Lx3/t;", "Lx3/n;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/l0;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "m", "()Landroidx/compose/foundation/layout/h4;", "node", "", "r", "(Landroidx/compose/foundation/layout/h4;)V", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Landroidx/compose/foundation/layout/l0;", "f", "Z", "g", "Lkotlin/jvm/functions/Function2;", "h", "Ljava/lang/Object;", "i", "Ljava/lang/String;", "j", "a", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class WrapContentElement extends z2.z0<h4> {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final l0 direction;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean unbounded;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<x3.r, x3.t, x3.n> alignmentCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object align;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String inspectorName;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement$a;", "", "<init>", "()V", "Lb2/e$b;", "align", "", "unbounded", "Landroidx/compose/foundation/layout/WrapContentElement;", "h", "(Lb2/e$b;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Lb2/e$c;", "d", "(Lb2/e$c;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Lb2/e;", "f", "(Lb2/e;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentElement$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1134:1\n54#2:1135\n59#2:1139\n85#3:1136\n80#3:1138\n90#3:1140\n80#3:1142\n32#4:1137\n32#4:1141\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentElement$Companion\n*L\n973#1:1135\n984#1:1139\n973#1:1136\n973#1:1138\n984#1:1140\n984#1:1142\n973#1:1137\n984#1:1141\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x3.n e(b2.e.c cVar, x3.r rVar, x3.t tVar) {
            return x3.n.c(x3.n.d((((long) 0) << 32) | (4294967295L & ((long) cVar.a(0, (int) (rVar.getPackedValue() & 4294967295L))))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x3.n g(b2.e eVar, x3.r rVar, x3.t tVar) {
            return x3.n.c(eVar.a(x3.r.INSTANCE.a(), rVar.getPackedValue(), tVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x3.n i(b2.e.b bVar, x3.r rVar, x3.t tVar) {
            return x3.n.c(x3.n.d((((long) bVar.a(0, (int) (rVar.getPackedValue() >> 32), tVar)) << 32) | (((long) 0) & 4294967295L)));
        }

        @NotNull
        public final WrapContentElement d(@NotNull final b2.e.c align, boolean unbounded) {
            return new WrapContentElement(l0.Vertical, unbounded, new Function2() { // from class: androidx.compose.foundation.layout.e4
                public final Object invoke(Object obj, Object obj2) {
                    return WrapContentElement.Companion.e(align, (x3.r) obj, (x3.t) obj2);
                }
            }, align, "wrapContentHeight");
        }

        @NotNull
        public final WrapContentElement f(@NotNull final b2.e align, boolean unbounded) {
            return new WrapContentElement(l0.Both, unbounded, new Function2() { // from class: androidx.compose.foundation.layout.f4
                public final Object invoke(Object obj, Object obj2) {
                    return WrapContentElement.Companion.g(align, (x3.r) obj, (x3.t) obj2);
                }
            }, align, "wrapContentSize");
        }

        @NotNull
        public final WrapContentElement h(@NotNull final b2.e.b align, boolean unbounded) {
            return new WrapContentElement(l0.Horizontal, unbounded, new Function2() { // from class: androidx.compose.foundation.layout.d4
                public final Object invoke(Object obj, Object obj2) {
                    return WrapContentElement.Companion.i(align, (x3.r) obj, (x3.t) obj2);
                }
            }, align, "wrapContentWidth");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(@NotNull l0 l0Var, boolean z5, @NotNull Function2<? super x3.r, ? super x3.t, x3.n> function2, @NotNull Object obj, @NotNull String str) {
        this.direction = l0Var;
        this.unbounded = z5;
        this.alignmentCallback = function2;
        this.align = obj;
        this.inspectorName = str;
    }

    public boolean equals(@Nullable Object other) {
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

    @Override // z2.z0
    public void k(@NotNull androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d(this.inspectorName);
        y1Var.getProperties().a("align", this.align);
        y1Var.getProperties().a("unbounded", Boolean.valueOf(this.unbounded));
    }

    @Override // z2.z0
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public h4 f() {
        return new h4(this.direction, this.unbounded, this.alignmentCallback);
    }

    @Override // z2.z0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(@NotNull h4 node) {
        node.P2(this.direction);
        node.Q2(this.unbounded);
        node.O2(this.alignmentCallback);
    }
}
