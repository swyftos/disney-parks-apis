package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"DashedSpacer", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDashedSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashedSpacer.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/DashedSpacerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,39:1\n113#2:40\n1282#3,6:41\n61#4:47\n57#4:54\n70#5:48\n53#5,3:51\n60#5:55\n53#5,3:58\n22#6:49\n22#6:56\n30#7:50\n30#7:57\n*S KotlinDebug\n*F\n+ 1 DashedSpacer.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/DashedSpacerKt\n*L\n21#1:40\n23#1:41,6\n25#1:47\n29#1:54\n25#1:48\n28#1:51,3\n29#1:55\n29#1:58,3\n25#1:49\n29#1:56\n28#1:50\n29#1:57\n*E\n"})
public final class DashedSpacerKt {
    public static final void DashedSpacer(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerD = composer.D(-955292721);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-955292721, i2, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.DashedSpacer (DashedSpacer.kt:16)");
            }
            final long jA = b3.a.a(j70.c.hyperion_cool_gray_100, composerD, 0);
            Modifier modifierH = g3.h(g3.i(modifier, u3.h.h(1)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            boolean zA = composerD.A(jA);
            Object objO = composerD.O();
            if (zA || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.a
                    public final Object invoke(Object obj) {
                        return DashedSpacerKt.DashedSpacer$lambda$0$0(jA, (g2.f) obj);
                    }
                };
                composerD.I(objO);
            }
            j3.a(androidx.compose.ui.draw.b.b(modifierH, (Function1) objO), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.b
                public final Object invoke(Object obj, Object obj2) {
                    return DashedSpacerKt.DashedSpacer$lambda$1(modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashedSpacer$lambda$0$0(long j, g2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) / 2;
        g2.f.Z0(fVar, j, e2.e.e((((long) Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), e2.e.e((4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32))) << 32)), 4.0f, 0, androidx.compose.ui.graphics.l1.a.a(new float[]{10.0f, 10.0f}, BitmapDescriptorFactory.HUE_RED), BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, 0, 464, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashedSpacer$lambda$1(Modifier modifier, int i, Composer composer, int i2) {
        DashedSpacer(modifier, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
