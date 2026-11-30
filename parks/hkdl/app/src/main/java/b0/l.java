package b0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eBM\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u0010J/\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019RF\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lb0/l;", "Landroidx/compose/ui/window/q;", "Lkotlin/Function0;", "Lu3/n;", "anchorPositionBlock", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "position", "Lu3/p;", "menuBounds", "", "onPositionCalculated", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "anchorPosition", "(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Lu3/r;", "windowSize", "Lu3/t;", "layoutDirection", "popupContentSize", "a", "(Lu3/p;JLu3/t;J)J", "Lkotlin/jvm/functions/Function0;", "b", "Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuPopupPositionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,159:1\n54#2:160\n54#2:162\n59#2:164\n59#2:166\n85#3:161\n85#3:163\n90#3:165\n90#3:167\n80#3:169\n32#4:168\n*S KotlinDebug\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n*L\n80#1:160\n81#1:162\n87#1:164\n88#1:166\n80#1:161\n81#1:163\n87#1:165\n88#1:167\n76#1:169\n76#1:168\n*E\n"})
public final class l implements androidx.compose.ui.window.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function0<u3.n> anchorPositionBlock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function2<u3.n, u3.p, Unit> onPositionCalculated;

    public /* synthetic */ l(long j6, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, (Function2<? super u3.n, ? super u3.p, Unit>) function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.n c(long j6) {
        return u3.n.c(j6);
    }

    @Override // androidx.compose.ui.window.q
    public long a(u3.p anchorBounds, long windowSize, u3.t layoutDirection, long popupContentSize) {
        long packedValue = ((u3.n) this.anchorPositionBlock.invoke()).getPackedValue();
        long jD = u3.n.d((((long) m.b(anchorBounds.getLeft() + u3.n.i(packedValue), (int) (popupContentSize >> 32), (int) (windowSize >> 32), layoutDirection == u3.t.Ltr)) << 32) | (4294967295L & ((long) m.c(anchorBounds.getTop() + u3.n.j(packedValue), (int) (popupContentSize & 4294967295L), (int) (windowSize & 4294967295L), false, 8, null))));
        Function2<u3.n, u3.p, Unit> function2 = this.onPositionCalculated;
        if (function2 != null) {
            function2.invoke(u3.n.c(packedValue), u3.q.a(jD, popupContentSize));
        }
        return jD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(Function0<u3.n> function0, Function2<? super u3.n, ? super u3.p, Unit> function2) {
        this.anchorPositionBlock = function0;
        this.onPositionCalculated = function2;
    }

    public /* synthetic */ l(Function0 function0, Function2 function2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function0<u3.n>) function0, (Function2<? super u3.n, ? super u3.p, Unit>) ((i6 & 2) != 0 ? null : function2));
    }

    public /* synthetic */ l(long j6, Function2 function2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, (i6 & 2) != 0 ? null : function2, null);
    }

    private l(final long j6, Function2<? super u3.n, ? super u3.p, Unit> function2) {
        this((Function0<u3.n>) new Function0() { // from class: b0.k
            public final Object invoke() {
                return l.c(j6);
            }
        }, function2);
    }
}
