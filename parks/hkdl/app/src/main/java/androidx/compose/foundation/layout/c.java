package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0017\u001a\u00020\u0014*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lu2/a;", "alignmentLine", "Lu3/h;", "before", "after", "f", "(Landroidx/compose/ui/Modifier;Lu2/a;FF)Landroidx/compose/ui/Modifier;", "top", "bottom", "h", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "c", "(Landroidx/compose/ui/layout/m;Lu2/a;FFLu2/c0;J)Lu2/e0;", "", "e", "(Lu2/a;)Z", "horizontal", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n110#2:365\n110#2:366\n97#3:367\n97#3:368\n97#3:372\n97#3:373\n252#4:369\n252#4:370\n1#5:371\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n75#1:365\n119#1:366\n146#1:367\n153#1:368\n323#1:372\n328#1:373\n181#1:369\n184#1:370\n*E\n"})
public final class c {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n1#1,110:1\n76#2,5:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u2.a f3330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f3332c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(u2.a aVar, float f6, float f7) {
            super(1);
            this.f3330a = aVar;
            this.f3331b = f6;
            this.f3332c = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("paddingFrom");
            y1Var.getProperties().a("alignmentLine", this.f3330a);
            y1Var.getProperties().a("before", u3.h.e(this.f3331b));
            y1Var.getProperties().a("after", u3.h.e(this.f3332c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u2.e0 c(androidx.compose.ui.layout.m mVar, final u2.a aVar, final float f6, float f7, u2.c0 c0Var, long j6) {
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(e(aVar) ? u3.b.d(j6, 0, 0, 0, 0, 11, null) : u3.b.d(j6, 0, 0, 0, 0, 14, null));
        int iO0 = vVarN0.o0(aVar);
        if (iO0 == Integer.MIN_VALUE) {
            iO0 = 0;
        }
        int height = e(aVar) ? vVarN0.getHeight() : vVarN0.getWidth();
        int iK = (e(aVar) ? u3.b.k(j6) : u3.b.l(j6)) - height;
        final int iCoerceIn = RangesKt.coerceIn((!Float.isNaN(f6) ? mVar.o1(f6) : 0) - iO0, 0, iK);
        final int iCoerceIn2 = RangesKt.coerceIn(((!Float.isNaN(f7) ? mVar.o1(f7) : 0) - height) + iO0, 0, iK - iCoerceIn);
        final int width = e(aVar) ? vVarN0.getWidth() : Math.max(vVarN0.getWidth() + iCoerceIn + iCoerceIn2, u3.b.n(j6));
        final int iMax = e(aVar) ? Math.max(vVarN0.getHeight() + iCoerceIn + iCoerceIn2, u3.b.m(j6)) : vVarN0.getHeight();
        return androidx.compose.ui.layout.m.q1(mVar, width, iMax, null, new Function1() { // from class: androidx.compose.foundation.layout.b
            public final Object invoke(Object obj) {
                return c.d(aVar, f6, iCoerceIn, width, iCoerceIn2, vVarN0, iMax, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(u2.a aVar, float f6, int i6, int i7, int i8, androidx.compose.ui.layout.v vVar, int i9, androidx.compose.ui.layout.v.a aVar2) {
        int width;
        int i10;
        if (e(aVar)) {
            width = 0;
        } else {
            width = !u3.h.l(f6, u3.h.INSTANCE.c()) ? i6 : (i7 - i8) - vVar.getWidth();
        }
        if (e(aVar)) {
            if (u3.h.l(f6, u3.h.INSTANCE.c())) {
                i6 = (i9 - i8) - vVar.getHeight();
            }
            i10 = i6;
        } else {
            i10 = 0;
        }
        androidx.compose.ui.layout.v.a.R(aVar2, vVar, width, i10, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private static final boolean e(u2.a aVar) {
        return aVar instanceof u2.m;
    }

    public static final Modifier f(Modifier modifier, u2.a aVar, float f6, float f7) {
        return modifier.then(new AlignmentLineOffsetDpElement(aVar, f6, f7, androidx.compose.ui.platform.w1.b() ? new a(aVar, f6, f7) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static /* synthetic */ Modifier g(Modifier modifier, u2.a aVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f6 = u3.h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            f7 = u3.h.INSTANCE.c();
        }
        return f(modifier, aVar, f6, f7);
    }

    public static final Modifier h(Modifier modifier, float f6, float f7) {
        return modifier.then(!Float.isNaN(f6) ? g(Modifier.INSTANCE, u2.b.a(), f6, 0.0f, 4, null) : Modifier.INSTANCE).then(!Float.isNaN(f7) ? g(Modifier.INSTANCE, u2.b.b(), 0.0f, f7, 2, null) : Modifier.INSTANCE);
    }
}
