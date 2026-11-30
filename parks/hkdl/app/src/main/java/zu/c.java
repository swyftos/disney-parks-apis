package zu;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import b1.y5;
import k1.d3;
import k1.k2;
import k3.z2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lzu/d;", "iconModel", "", "iconSizeDp", "", "c", "(Lzu/d;ILandroidx/compose/runtime/Composer;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAffiliationTagIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AffiliationTagIcon.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/AffiliationTagIconKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,113:1\n75#2:114\n75#2:117\n75#2:128\n1#3:115\n113#4:116\n113#4:124\n113#4:126\n113#4:127\n1282#5,6:118\n404#6:125\n*S KotlinDebug\n*F\n+ 1 AffiliationTagIcon.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/AffiliationTagIconKt\n*L\n31#1:114\n33#1:117\n55#1:128\n31#1:116\n39#1:124\n52#1:126\n53#1:127\n38#1:118,6\n42#1:125\n*E\n"})
public final class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(final d dVar, final int i, Composer composer, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        Intrinsics.checkNotNullParameter(dVar, "iconModel");
        Composer composerD = composer.D(999790312);
        if ((i2 & 6) == 0) {
            i3 = (composerD.changed(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.z(i) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(999790312, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.AffiliationTagIcon (AffiliationTagIcon.kt:27)");
            }
            if (dVar instanceof d.a) {
                composerD.v(-844837072);
                float fV1 = ((u3.d) composerD.p(g1.f())).V1(u3.h.h(i)) / ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources().getDisplayMetrics().scaledDensity;
                d.a aVar = (d.a) dVar;
                if (aVar.getIconCode() > 0) {
                    composerD.v(-844587956);
                    Modifier.a aVar2 = Modifier.a;
                    Object objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: zu.a
                            public final Object invoke(Object obj) {
                                return c.d((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierR = o2.r(d3.u.c(aVar2, (Function1) objO), 0.0f, 0.0f, u3.h.h(4), 0.0f, 11, (Object) null);
                    int iconCode = aVar.getIconCode();
                    if (iconCode < 0 || iconCode > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + iconCode);
                    }
                    y5.l(String.valueOf((char) iconCode), modifierR, androidx.compose.ui.graphics.k0.b(Color.parseColor(aVar.getColor())), u3.w.e(fV1), (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.a(), composerD, 0, 1572864, 65520);
                    composerD = composerD;
                } else {
                    composerD.v(-845963302);
                }
                composerD.t();
                composerD.t();
            } else {
                if (!(dVar instanceof d.b)) {
                    composerD.v(-1274180197);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-844152189);
                d.b bVar = (d.b) dVar;
                if (StringsKt.isBlank(bVar.b())) {
                    composerD.v(-845963302);
                } else {
                    composerD.v(-844089507);
                    bb.t.a(rb.g.a(new rb.f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(bVar.b()), true).a(), bVar.a(), o2.r(g3.r(Modifier.a, u3.h.h(i)), 0.0f, 0.0f, u3.h.h(4), 0.0f, 11, (Object) null), (Function1) null, (Function1) null, (y1.e) null, u2.h.a.e(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, composerD, 1572864, 0, 1976);
                }
                composerD.t();
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zu.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.e(dVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(d dVar, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        c(dVar, i, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }
}
