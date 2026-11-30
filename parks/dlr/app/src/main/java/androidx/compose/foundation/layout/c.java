package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0017\u001a\u00020\u0014*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/e;", "Lx2/a;", "alignmentLine", "Lx3/h;", "before", "after", "f", "(Landroidx/compose/ui/e;Lx2/a;FF)Landroidx/compose/ui/e;", "top", "bottom", "h", "(Landroidx/compose/ui/e;FF)Landroidx/compose/ui/e;", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Lx2/a;FFLx2/c0;J)Lx2/e0;", "", "e", "(Lx2/a;)Z", "horizontal", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n110#2:365\n110#2:366\n97#3:367\n97#3:368\n97#3:372\n97#3:373\n252#4:369\n252#4:370\n1#5:371\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n75#1:365\n119#1:366\n146#1:367\n153#1:368\n323#1:372\n328#1:373\n181#1:369\n184#1:370\n*E\n"})
public final class c {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n1#1,110:1\n76#2,5:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ x2.a f3506l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3507p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f3508q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(x2.a aVar, float f6, float f7) {
            super(1);
            this.f3506l = aVar;
            this.f3507p = f6;
            this.f3508q = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("paddingFrom");
            y1Var.getProperties().a("alignmentLine", this.f3506l);
            y1Var.getProperties().a("before", x3.h.e(this.f3507p));
            y1Var.getProperties().a("after", x3.h.e(this.f3508q));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.e0 c(androidx.compose.ui.layout.m mVar, final x2.a aVar, final float f6, float f7, x2.c0 c0Var, long j6) {
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(e(aVar) ? x3.b.d(j6, 0, 0, 0, 0, 11, null) : x3.b.d(j6, 0, 0, 0, 0, 14, null));
        int iH = vVarU0.H(aVar);
        if (iH == Integer.MIN_VALUE) {
            iH = 0;
        }
        int height = e(aVar) ? vVarU0.getHeight() : vVarU0.getWidth();
        int iK = (e(aVar) ? x3.b.k(j6) : x3.b.l(j6)) - height;
        final int iCoerceIn = RangesKt.coerceIn((!Float.isNaN(f6) ? mVar.r1(f6) : 0) - iH, 0, iK);
        final int iCoerceIn2 = RangesKt.coerceIn(((!Float.isNaN(f7) ? mVar.r1(f7) : 0) - height) + iH, 0, iK - iCoerceIn);
        final int width = e(aVar) ? vVarU0.getWidth() : Math.max(vVarU0.getWidth() + iCoerceIn + iCoerceIn2, x3.b.n(j6));
        final int iMax = e(aVar) ? Math.max(vVarU0.getHeight() + iCoerceIn + iCoerceIn2, x3.b.m(j6)) : vVarU0.getHeight();
        return androidx.compose.ui.layout.m.s1(mVar, width, iMax, null, new Function1() { // from class: androidx.compose.foundation.layout.b
            public final Object invoke(Object obj) {
                return c.d(aVar, f6, iCoerceIn, width, iCoerceIn2, vVarU0, iMax, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(x2.a aVar, float f6, int i6, int i7, int i8, androidx.compose.ui.layout.v vVar, int i9, androidx.compose.ui.layout.v.a aVar2) {
        int width;
        int i10;
        if (e(aVar)) {
            width = 0;
        } else {
            width = !x3.h.j(f6, x3.h.INSTANCE.c()) ? i6 : (i7 - i8) - vVar.getWidth();
        }
        if (e(aVar)) {
            if (x3.h.j(f6, x3.h.INSTANCE.c())) {
                i6 = (i9 - i8) - vVar.getHeight();
            }
            i10 = i6;
        } else {
            i10 = 0;
        }
        androidx.compose.ui.layout.v.a.Q(aVar2, vVar, width, i10, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private static final boolean e(x2.a aVar) {
        return aVar instanceof x2.m;
    }

    @NotNull
    public static final androidx.compose.ui.e f(@NotNull androidx.compose.ui.e eVar, @NotNull x2.a aVar, float f6, float f7) {
        return eVar.then(new AlignmentLineOffsetDpElement(aVar, f6, f7, androidx.compose.ui.platform.w1.b() ? new a(aVar, f6, f7) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static /* synthetic */ androidx.compose.ui.e g(androidx.compose.ui.e eVar, x2.a aVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f6 = x3.h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        return f(eVar, aVar, f6, f7);
    }

    @NotNull
    public static final androidx.compose.ui.e h(@NotNull androidx.compose.ui.e eVar, float f6, float f7) {
        return eVar.then(!Float.isNaN(f6) ? g(androidx.compose.ui.e.INSTANCE, x2.b.a(), f6, 0.0f, 4, null) : androidx.compose.ui.e.INSTANCE).then(!Float.isNaN(f7) ? g(androidx.compose.ui.e.INSTANCE, x2.b.b(), 0.0f, f7, 2, null) : androidx.compose.ui.e.INSTANCE);
    }
}
