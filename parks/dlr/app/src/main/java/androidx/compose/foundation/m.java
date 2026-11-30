package androidx.compose.foundation;

import androidx.compose.ui.graphics.SolidColor;
import j2.Stroke;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u001d\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/foundation/t;", "border", "Landroidx/compose/ui/graphics/x1;", "shape", "g", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/t;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/e;", "Lx3/h;", "width", "Landroidx/compose/ui/graphics/i0;", "color", "h", "(Landroidx/compose/ui/e;FJLandroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/a0;", "brush", "j", "(Landroidx/compose/ui/e;FLandroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/e;", "Lf2/d;", "Lf2/i;", "m", "(Lf2/d;)Lf2/i;", "Lh2/e;", "topLeft", "Lh2/k;", "borderSize", "", "fillArea", "", "strokeWidthPx", "o", "(Lf2/d;Landroidx/compose/ui/graphics/a0;JJZF)Lf2/i;", "Landroidx/compose/ui/graphics/k1;", "targetPath", "Lh2/i;", "roundedRect", "strokeWidth", "l", "(Landroidx/compose/ui/graphics/k1;Lh2/i;FZ)Landroidx/compose/ui/graphics/k1;", "widthPx", "k", "(FLh2/i;)Lh2/i;", "Lh2/a;", "value", "q", "(JF)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,477:1\n1#2:478\n48#3:479\n53#3:482\n60#4:480\n70#4:483\n53#4,3:485\n22#5:481\n33#6:484\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderKt\n*L\n476#1:479\n476#1:482\n476#1:480\n476#1:483\n476#1:485,3\n476#1:481\n476#1:484\n*E\n"})
public final class m {
    @NotNull
    public static final androidx.compose.ui.e g(@NotNull androidx.compose.ui.e eVar, @NotNull BorderStroke borderStroke, @NotNull androidx.compose.ui.graphics.x1 x1Var) {
        return j(eVar, borderStroke.getWidth(), borderStroke.getBrush(), x1Var);
    }

    @NotNull
    public static final androidx.compose.ui.e h(@NotNull androidx.compose.ui.e eVar, float f6, long j6, @NotNull androidx.compose.ui.graphics.x1 x1Var) {
        return j(eVar, f6, new SolidColor(j6, null), x1Var);
    }

    public static /* synthetic */ androidx.compose.ui.e i(androidx.compose.ui.e eVar, float f6, long j6, androidx.compose.ui.graphics.x1 x1Var, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            x1Var = androidx.compose.ui.graphics.q1.a();
        }
        return h(eVar, f6, j6, x1Var);
    }

    @NotNull
    public static final androidx.compose.ui.e j(@NotNull androidx.compose.ui.e eVar, float f6, @NotNull androidx.compose.ui.graphics.a0 a0Var, @NotNull androidx.compose.ui.graphics.x1 x1Var) {
        return eVar.then(new BorderModifierNodeElement(f6, a0Var, x1Var, null));
    }

    private static final h2.i k(float f6, h2.i iVar) {
        return new h2.i(f6, f6, iVar.j() - f6, iVar.d() - f6, q(iVar.getTopLeftCornerRadius(), f6), q(iVar.getTopRightCornerRadius(), f6), q(iVar.getBottomRightCornerRadius(), f6), q(iVar.getBottomLeftCornerRadius(), f6), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.graphics.k1 l(androidx.compose.ui.graphics.k1 k1Var, h2.i iVar, float f6, boolean z5) {
        k1Var.reset();
        androidx.compose.ui.graphics.k1.r(k1Var, iVar, null, 2, null);
        if (!z5) {
            androidx.compose.ui.graphics.k1 k1VarA = androidx.compose.ui.graphics.s.a();
            androidx.compose.ui.graphics.k1.r(k1VarA, k(f6, iVar), null, 2, null);
            k1Var.w(k1Var, k1VarA, androidx.compose.ui.graphics.o1.INSTANCE.a());
        }
        return k1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2.i m(f2.d dVar) {
        return dVar.q(new Function1() { // from class: androidx.compose.foundation.l
            public final Object invoke(Object obj) {
                return m.n((j2.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(j2.c cVar) {
        cVar.O0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2.i o(f2.d dVar, final androidx.compose.ui.graphics.a0 a0Var, long j6, long j7, boolean z5, float f6) {
        final long jC = z5 ? h2.e.INSTANCE.c() : j6;
        final long jB = z5 ? dVar.b() : j7;
        final j2.g stroke = z5 ? j2.j.f16865a : new Stroke(f6, 0.0f, 0, 0, null, 30, null);
        return dVar.q(new Function1() { // from class: androidx.compose.foundation.k
            public final Object invoke(Object obj) {
                return m.p(a0Var, jC, jB, stroke, (j2.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.graphics.a0 a0Var, long j6, long j7, j2.g gVar, j2.c cVar) {
        cVar.O0();
        j2.f.d2(cVar, a0Var, j6, j7, 0.0f, gVar, null, 0, 104, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long q(long j6, float f6) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j6 >> 32)) - f6);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j6 & 4294967295L)) - f6);
        return h2.a.b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L));
    }
}
