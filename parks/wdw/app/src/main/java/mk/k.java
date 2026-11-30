package mk;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import gl.Elevation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\f\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lmk/l;", "model", "Landroidx/compose/ui/e;", "modifier", C4Constants.LogDomain.DEFAULT, "c", "(Lmk/l;Landroidx/compose/ui/e;Ln1/m;II)V", "Lj2/f;", "Landroidx/compose/ui/graphics/x1;", "shape", "Lgl/c;", "elevation", "f", "(Lj2/f;Landroidx/compose/ui/graphics/x1;Lgl/c;)V", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaSurface.kt\ncom/disney/components/atoms/VistaSurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 14 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,261:1\n113#2:262\n123#2:310\n123#2:311\n123#2:312\n123#2:313\n1282#3,6:263\n70#4:269\n67#4,9:270\n77#4:309\n80#5,6:279\n87#5,3:294\n90#5,2:303\n94#5:308\n391#6,9:285\n400#6,3:305\n4360#7,6:297\n57#8:314\n61#8:317\n60#9:315\n70#9:318\n53#9,3:321\n60#9:326\n70#9:329\n60#9:331\n70#9:334\n60#9:336\n70#9:339\n60#9:341\n70#9:344\n22#10:316\n22#10:319\n22#10:327\n22#10:332\n22#10:337\n22#10:342\n33#11:320\n233#12:324\n48#13:325\n53#13:328\n48#13:330\n53#13:333\n48#13:335\n53#13:338\n48#13:340\n53#13:343\n36#14,5:345\n*S KotlinDebug\n*F\n+ 1 VistaSurface.kt\ncom/disney/components/atoms/VistaSurfaceKt\n*L\n51#1:262\n132#1:310\n133#1:311\n134#1:312\n135#1:313\n59#1:263,6\n71#1:269\n71#1:270,9\n71#1:309\n71#1:279,6\n71#1:294,3\n71#1:303,2\n71#1:308\n71#1:285,9\n71#1:305,3\n71#1:297,6\n141#1:314\n142#1:317\n141#1:315\n142#1:318\n154#1:321,3\n193#1:326\n193#1:329\n194#1:331\n194#1:334\n195#1:336\n195#1:339\n196#1:341\n196#1:344\n141#1:316\n142#1:319\n193#1:327\n194#1:332\n195#1:337\n196#1:342\n154#1:320\n157#1:324\n193#1:325\n193#1:328\n194#1:330\n194#1:333\n195#1:335\n195#1:338\n196#1:340\n196#1:343\n216#1:345,5\n*E\n"})
public final class k {
    public static final void c(@NotNull final VistaSurfaceModel vistaSurfaceModel, @Nullable final androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVarB;
        Intrinsics.checkNotNullParameter(vistaSurfaceModel, "model");
        n1.m mVarA = mVar.A(1142365301);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? mVarA.changed(vistaSurfaceModel) : mVarA.P(vistaSurfaceModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        boolean z = true;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            if (w.P()) {
                w.Y(1142365301, i3, -1, "com.disney.components.atoms.VistaSurface (VistaSurface.kt:47)");
            }
            long backgroundColor = vistaSurfaceModel.getBackgroundColor();
            final Elevation elevation = vistaSurfaceModel.getElevation();
            final o0.g cornerRadius = vistaSurfaceModel.getCornerRadius();
            if (cornerRadius == null) {
                cornerRadius = o0.h.d(x3.h.h(0));
            }
            mVarA.s(-1698563884);
            if (elevation.getBlur() <= 0.0f && elevation.getSpread() <= 0.0f) {
                if (elevation.getX() == 0.0f) {
                    if (elevation.getY() == 0.0f) {
                        z = false;
                    }
                }
            }
            if (z) {
                mVarA.s(573999280);
                boolean zChanged = mVarA.changed(cornerRadius) | mVarA.P(elevation);
                Object objN = mVarA.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: mk.i
                        public final Object invoke(Object obj) {
                            return k.d(cornerRadius, elevation, (j2.f) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                eVarB = androidx.compose.ui.draw.b.b(eVar, (Function1) objN);
                mVarA.q();
            } else {
                mVarA.s(571576630);
                mVarA.q();
                eVarB = eVar;
            }
            mVarA.q();
            androidx.compose.ui.e eVarA = f2.e.a(androidx.compose.foundation.h.c(eVarB, backgroundColor, cornerRadius), cornerRadius);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            Function2<n1.m, Integer, Unit> function2B2 = vistaSurfaceModel.b();
            if (function2B2 == null) {
                mVarA.s(-1508113474);
            } else {
                mVarA.s(782635171);
                function2B2.invoke(mVarA, 0);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mk.j
                public final Object invoke(Object obj, Object obj2) {
                    return k.e(vistaSurfaceModel, eVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit d(x1 x1Var, Elevation elevation, j2.f fVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        f(fVar, x1Var, elevation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(VistaSurfaceModel vistaSurfaceModel, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        c(vistaSurfaceModel, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void f(j2.f fVar, x1 x1Var, Elevation elevation) throws NoWhenBranchMatchedException {
        float fT1 = fVar.T1(x3.h.h(elevation.getBlur()));
        float fT2 = fVar.T1(x3.h.h(elevation.getSpread()));
        float fT3 = fVar.T1(x3.h.h(elevation.getX()));
        float fT4 = fVar.T1(x3.h.h(elevation.getY()));
        float f = 2 * fT2;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (fVar.b() >> 32)) + f, 0.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) + f, 0.0f);
        if (fCoerceAtLeast <= 0.0f || fCoerceAtLeast2 <= 0.0f) {
            return;
        }
        g1.c cVarA = x1Var.a(h2.k.d((((long) Float.floatToRawIntBits(fCoerceAtLeast)) << 32) | (((long) Float.floatToRawIntBits(fCoerceAtLeast2)) & 4294967295L)), fVar.getLayoutDirection(), fVar);
        Canvas canvasD = androidx.compose.ui.graphics.c.d(fVar.D0().d());
        Paint paint = new Paint();
        paint.setColor(k0.j(elevation.getColor()));
        paint.setAntiAlias(true);
        if (fT1 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(fT1, BlurMaskFilter.Blur.NORMAL));
        }
        canvasD.save();
        canvasD.translate(fT3 - fT2, fT4 - fT2);
        if (cVarA instanceof g1.c) {
            h2.i iVarB = cVarA.b();
            float[] fArr = {Float.intBitsToFloat((int) (iVarB.h() >> 32)), Float.intBitsToFloat((int) (iVarB.h() & 4294967295L)), Float.intBitsToFloat((int) (iVarB.i() >> 32)), Float.intBitsToFloat((int) (iVarB.i() & 4294967295L)), Float.intBitsToFloat((int) (iVarB.c() >> 32)), Float.intBitsToFloat((int) (iVarB.c() & 4294967295L)), Float.intBitsToFloat((int) (iVarB.b() >> 32)), Float.intBitsToFloat((int) (4294967295L & iVarB.b()))};
            Path path = new Path();
            path.addRoundRect(new RectF(iVarB.e(), iVarB.g(), iVarB.f(), iVarB.a()), fArr, Path.Direction.CW);
            canvasD.drawPath(path, paint);
        } else if (cVarA instanceof g1.b) {
            h2.g gVarB = ((g1.b) cVarA).b();
            canvasD.drawRect(gVarB.i(), gVarB.l(), gVarB.j(), gVarB.e(), paint);
        } else {
            if (!(cVarA instanceof g1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.graphics.n nVarB = ((g1.a) cVarA).b();
            if (!(nVarB instanceof androidx.compose.ui.graphics.n)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            canvasD.drawPath(nVarB.y(), paint);
        }
        canvasD.restore();
    }
}
