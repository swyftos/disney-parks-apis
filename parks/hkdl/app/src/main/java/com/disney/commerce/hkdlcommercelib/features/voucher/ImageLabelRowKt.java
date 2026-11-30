package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"ImageLabelRow", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "imageRes", C4Constants.LogDomain.DEFAULT, "label", C4Constants.LogDomain.DEFAULT, "onClickRow", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nImageLabelRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageLabelRow.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/ImageLabelRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,58:1\n113#2:59\n113#2:103\n113#2:104\n1282#3,6:60\n99#4:66\n96#4,9:67\n106#4:108\n80#5,6:76\n87#5,3:91\n90#5,2:100\n94#5:107\n391#6,9:82\n400#6:102\n401#6,2:105\n4360#7,6:94\n*S KotlinDebug\n*F\n+ 1 ImageLabelRow.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/ImageLabelRowKt\n*L\n33#1:59\n42#1:103\n47#1:104\n35#1:60,6\n30#1:66\n30#1:67,9\n30#1:108\n30#1:76,6\n30#1:91,3\n30#1:100,2\n30#1:107\n30#1:82,9\n30#1:102\n30#1:105,2\n30#1:94,6\n*E\n"})
public final class ImageLabelRowKt {
    public static final void ImageLabelRow(final Modifier modifier, final int i, final String str, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(function0, "onClickRow");
        Composer composerD = composer.D(1172774503);
        if ((i2 & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.z(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerD.R(function0) ? 2048 : 1024;
        }
        int i4 = i3;
        if (composerD.g((i4 & 1171) != 1170, i4 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1172774503, i4, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.ImageLabelRow (ImageLabelRow.kt:28)");
            }
            y1.e.a aVar = y1.e.a;
            y1.e.c cVarI = aVar.i();
            float f = 16;
            Modifier modifierR = o2.r(modifier, u3.h.h(f), BitmapDescriptorFactory.HUE_RED, u3.h.h(f), u3.h.h(12), 2, (Object) null);
            boolean z = (i4 & 7168) == 2048;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.o
                    public final Object invoke() {
                        return ImageLabelRowKt.ImageLabelRow$lambda$0$0(function0);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = androidx.compose.foundation.z.f(modifierR, (e0.m) null, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, (Function0) objO, 28, (Object) null);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), cVarI, composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            Modifier.a aVar3 = Modifier.a;
            float f2 = 20;
            androidx.compose.foundation.d1.c(b3.d.c(i, composerD, (i4 >> 3) & 14), "Voucher icon", f3Var.b(g3.t(aVar3, u3.h.h(f2), u3.h.h(f2)), aVar.i()), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 48, 120);
            j3.a(g3.r(aVar3, u3.h.h(8)), composerD, 6);
            composer2 = composerD;
            af.g(str, (Modifier) null, b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer2, ((i4 >> 6) & 14) | 1597440, 48, 258858);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p
                public final Object invoke(Object obj, Object obj2) {
                    return ImageLabelRowKt.ImageLabelRow$lambda$2(modifier, i, str, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageLabelRow$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageLabelRow$lambda$2(Modifier modifier, int i, String str, Function0 function0, int i2, Composer composer, int i3) {
        ImageLabelRow(modifier, i, str, function0, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }
}
