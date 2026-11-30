package tk;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\f\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ltk/l;", "model", "Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "c", "(Ltk/l;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Lg2/f;", "Landroidx/compose/ui/graphics/x1;", "shape", "Lom/c;", "elevation", "f", "(Lg2/f;Landroidx/compose/ui/graphics/x1;Lom/c;)V", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaSurface.kt\ncom/disney/components/atoms/VistaSurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 14 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,261:1\n113#2:262\n123#2:310\n123#2:311\n123#2:312\n123#2:313\n1282#3,6:263\n70#4:269\n67#4,9:270\n77#4:309\n80#5,6:279\n87#5,3:294\n90#5,2:303\n94#5:308\n391#6,9:285\n400#6,3:305\n4360#7,6:297\n57#8:314\n61#8:317\n60#9:315\n70#9:318\n53#9,3:321\n60#9:326\n70#9:329\n60#9:331\n70#9:334\n60#9:336\n70#9:339\n60#9:341\n70#9:344\n22#10:316\n22#10:319\n22#10:327\n22#10:332\n22#10:337\n22#10:342\n33#11:320\n233#12:324\n48#13:325\n53#13:328\n48#13:330\n53#13:333\n48#13:335\n53#13:338\n48#13:340\n53#13:343\n36#14,5:345\n*S KotlinDebug\n*F\n+ 1 VistaSurface.kt\ncom/disney/components/atoms/VistaSurfaceKt\n*L\n51#1:262\n132#1:310\n133#1:311\n134#1:312\n135#1:313\n59#1:263,6\n71#1:269\n71#1:270,9\n71#1:309\n71#1:279,6\n71#1:294,3\n71#1:303,2\n71#1:308\n71#1:285,9\n71#1:305,3\n71#1:297,6\n141#1:314\n142#1:317\n141#1:315\n142#1:318\n154#1:321,3\n193#1:326\n193#1:329\n194#1:331\n194#1:334\n195#1:336\n195#1:339\n196#1:341\n196#1:344\n141#1:316\n142#1:319\n193#1:327\n194#1:332\n195#1:337\n196#1:342\n154#1:320\n157#1:324\n193#1:325\n193#1:328\n194#1:330\n194#1:333\n195#1:335\n195#1:338\n196#1:340\n196#1:343\n216#1:345,5\n*E\n"})
public final class k {
    public static final void c(final VistaSurfaceModel vistaSurfaceModel, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifierB;
        Intrinsics.checkNotNullParameter(vistaSurfaceModel, "model");
        Composer composerD = composer.D(1142365301);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerD.changed(vistaSurfaceModel) : composerD.R(vistaSurfaceModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(modifier) ? 32 : 16;
        }
        boolean z = true;
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1142365301, i3, -1, "com.disney.components.atoms.VistaSurface (VistaSurface.kt:47)");
            }
            long backgroundColor = vistaSurfaceModel.getBackgroundColor();
            final om.c elevation = vistaSurfaceModel.getElevation();
            final n0.g cornerRadius = vistaSurfaceModel.getCornerRadius();
            if (cornerRadius == null) {
                cornerRadius = n0.h.d(u3.h.h(0));
            }
            composerD.v(-1698563884);
            if (elevation.a() <= BitmapDescriptorFactory.HUE_RED && elevation.c() <= BitmapDescriptorFactory.HUE_RED) {
                if (elevation.d() == BitmapDescriptorFactory.HUE_RED) {
                    if (elevation.e() == BitmapDescriptorFactory.HUE_RED) {
                        z = false;
                    }
                }
            }
            if (z) {
                composerD.v(573999280);
                boolean zChanged = composerD.changed(cornerRadius) | composerD.R(elevation);
                Object objO = composerD.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: tk.i
                        public final Object invoke(Object obj) {
                            return k.d(cornerRadius, elevation, (g2.f) obj);
                        }
                    };
                    composerD.I(objO);
                }
                modifierB = androidx.compose.ui.draw.b.b(modifier, (Function1) objO);
                composerD.t();
            } else {
                composerD.v(571576630);
                composerD.t();
                modifierB = modifier;
            }
            composerD.t();
            Modifier modifierA = c2.e.a(androidx.compose.foundation.h.c(modifierB, backgroundColor, cornerRadius), cornerRadius);
            d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            v vVar = v.a;
            Function2<Composer, Integer, Unit> function2B2 = vistaSurfaceModel.b();
            if (function2B2 == null) {
                composerD.v(-1508113474);
            } else {
                composerD.v(782635171);
                function2B2.invoke(composerD, 0);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tk.j
                public final Object invoke(Object obj, Object obj2) {
                    return k.e(vistaSurfaceModel, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit d(x1 x1Var, om.c cVar, g2.f fVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        f(fVar, x1Var, cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(VistaSurfaceModel vistaSurfaceModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        c(vistaSurfaceModel, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void f(g2.f fVar, x1 x1Var, om.c cVar) throws NoWhenBranchMatchedException {
        float fV1 = fVar.V1(u3.h.h(cVar.a()));
        float fV2 = fVar.V1(u3.h.h(cVar.c()));
        float fV3 = fVar.V1(u3.h.h(cVar.d()));
        float fV4 = fVar.V1(u3.h.h(cVar.e()));
        float f = 2 * fV2;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (fVar.b() >> 32)) + f, BitmapDescriptorFactory.HUE_RED);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) + f, BitmapDescriptorFactory.HUE_RED);
        if (fCoerceAtLeast <= BitmapDescriptorFactory.HUE_RED || fCoerceAtLeast2 <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        g1.c cVarA = x1Var.a(e2.k.d((((long) Float.floatToRawIntBits(fCoerceAtLeast)) << 32) | (((long) Float.floatToRawIntBits(fCoerceAtLeast2)) & 4294967295L)), fVar.getLayoutDirection(), fVar);
        Canvas canvasD = androidx.compose.ui.graphics.c.d(fVar.E0().e());
        Paint paint = new Paint();
        paint.setColor(k0.k(cVar.b()));
        paint.setAntiAlias(true);
        if (fV1 > BitmapDescriptorFactory.HUE_RED) {
            paint.setMaskFilter(new BlurMaskFilter(fV1, BlurMaskFilter.Blur.NORMAL));
        }
        canvasD.save();
        canvasD.translate(fV3 - fV2, fV4 - fV2);
        if (cVarA instanceof g1.c) {
            e2.i iVarB = cVarA.b();
            float[] fArr = {Float.intBitsToFloat((int) (iVarB.h() >> 32)), Float.intBitsToFloat((int) (iVarB.h() & 4294967295L)), Float.intBitsToFloat((int) (iVarB.i() >> 32)), Float.intBitsToFloat((int) (iVarB.i() & 4294967295L)), Float.intBitsToFloat((int) (iVarB.c() >> 32)), Float.intBitsToFloat((int) (iVarB.c() & 4294967295L)), Float.intBitsToFloat((int) (iVarB.b() >> 32)), Float.intBitsToFloat((int) (4294967295L & iVarB.b()))};
            Path path = new Path();
            path.addRoundRect(new RectF(iVarB.e(), iVarB.g(), iVarB.f(), iVarB.a()), fArr, Path.Direction.CW);
            canvasD.drawPath(path, paint);
        } else if (cVarA instanceof g1.b) {
            e2.g gVarB = ((g1.b) cVarA).b();
            canvasD.drawRect(gVarB.i(), gVarB.l(), gVarB.j(), gVarB.e(), paint);
        } else {
            if (!(cVarA instanceof g1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.graphics.n nVarB = ((g1.a) cVarA).b();
            if (!(nVarB instanceof androidx.compose.ui.graphics.n)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            canvasD.drawPath(nVarB.x(), paint);
        }
        canvasD.restore();
    }
}
