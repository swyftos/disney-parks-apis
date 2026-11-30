package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.SolidColor;
import g2.Stroke;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u001d\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/t;", "border", "Landroidx/compose/ui/graphics/x1;", "shape", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/t;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/Modifier;", "Lu3/h;", "width", "Landroidx/compose/ui/graphics/i0;", "color", "h", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/a0;", "brush", "j", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/Modifier;", "Lc2/d;", "Lc2/i;", "m", "(Lc2/d;)Lc2/i;", "Le2/e;", "topLeft", "Le2/k;", "borderSize", "", "fillArea", "", "strokeWidthPx", "o", "(Lc2/d;Landroidx/compose/ui/graphics/a0;JJZF)Lc2/i;", "Landroidx/compose/ui/graphics/k1;", "targetPath", "Le2/i;", "roundedRect", "strokeWidth", "l", "(Landroidx/compose/ui/graphics/k1;Le2/i;FZ)Landroidx/compose/ui/graphics/k1;", "widthPx", "k", "(FLe2/i;)Le2/i;", "Le2/a;", "value", "q", "(JF)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,477:1\n1#2:478\n48#3:479\n53#3:482\n60#4:480\n70#4:483\n53#4,3:485\n22#5:481\n33#6:484\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderKt\n*L\n476#1:479\n476#1:482\n476#1:480\n476#1:483\n476#1:485,3\n476#1:481\n476#1:484\n*E\n"})
public final class m {
    public static final Modifier g(Modifier modifier, BorderStroke borderStroke, androidx.compose.ui.graphics.x1 x1Var) {
        return j(modifier, borderStroke.getWidth(), borderStroke.getBrush(), x1Var);
    }

    public static final Modifier h(Modifier modifier, float f6, long j6, androidx.compose.ui.graphics.x1 x1Var) {
        return j(modifier, f6, new SolidColor(j6, null), x1Var);
    }

    public static /* synthetic */ Modifier i(Modifier modifier, float f6, long j6, androidx.compose.ui.graphics.x1 x1Var, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            x1Var = androidx.compose.ui.graphics.q1.a();
        }
        return h(modifier, f6, j6, x1Var);
    }

    public static final Modifier j(Modifier modifier, float f6, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var) {
        return modifier.then(new BorderModifierNodeElement(f6, a0Var, x1Var, null));
    }

    private static final e2.i k(float f6, e2.i iVar) {
        return new e2.i(f6, f6, iVar.j() - f6, iVar.d() - f6, q(iVar.getTopLeftCornerRadius(), f6), q(iVar.getTopRightCornerRadius(), f6), q(iVar.getBottomRightCornerRadius(), f6), q(iVar.getBottomLeftCornerRadius(), f6), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.graphics.k1 l(androidx.compose.ui.graphics.k1 k1Var, e2.i iVar, float f6, boolean z6) {
        k1Var.reset();
        androidx.compose.ui.graphics.k1.t(k1Var, iVar, null, 2, null);
        if (!z6) {
            androidx.compose.ui.graphics.k1 k1VarA = androidx.compose.ui.graphics.s.a();
            androidx.compose.ui.graphics.k1.t(k1VarA, k(f6, iVar), null, 2, null);
            k1Var.v(k1Var, k1VarA, androidx.compose.ui.graphics.o1.INSTANCE.a());
        }
        return k1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2.i m(c2.d dVar) {
        return dVar.q(new Function1() { // from class: androidx.compose.foundation.l
            public final Object invoke(Object obj) {
                return m.n((g2.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(g2.c cVar) {
        cVar.M0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2.i o(c2.d dVar, final androidx.compose.ui.graphics.a0 a0Var, long j6, long j7, boolean z6, float f6) {
        final long jC = z6 ? e2.e.INSTANCE.c() : j6;
        final long jB = z6 ? dVar.b() : j7;
        final g2.g stroke = z6 ? g2.j.f15662a : new Stroke(f6, 0.0f, 0, 0, null, 30, null);
        return dVar.q(new Function1() { // from class: androidx.compose.foundation.k
            public final Object invoke(Object obj) {
                return m.p(a0Var, jC, jB, stroke, (g2.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.graphics.a0 a0Var, long j6, long j7, g2.g gVar, g2.c cVar) {
        cVar.M0();
        g2.f.F1(cVar, a0Var, j6, j7, 0.0f, gVar, null, 0, 104, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long q(long j6, float f6) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j6 >> 32)) - f6);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j6 & 4294967295L)) - f6);
        return e2.a.b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L));
    }
}
