package com.disney.commerce.hkdlcommercelib.view.utils;

import android.graphics.BlurMaskFilter;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.b;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.h1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.view.utils.DropShadowModifierKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import e2.k;
import g2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aK\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/h;", "blur", "offsetY", "offsetX", "spread", "dropShadow-ymrBvOg", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;JFFFF)Landroidx/compose/ui/Modifier;", "dropShadow", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDropShadowModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropShadowModifier.kt\ncom/disney/commerce/hkdlcommercelib/view/utils/DropShadowModifierKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,41:1\n113#2:42\n113#2:43\n113#2:44\n113#2:45\n57#3:46\n61#3:49\n60#4:47\n70#4:50\n53#4,3:52\n22#5:48\n33#6:51\n233#7:55\n*S KotlinDebug\n*F\n+ 1 DropShadowModifier.kt\ncom/disney/commerce/hkdlcommercelib/view/utils/DropShadowModifierKt\n*L\n18#1:42\n19#1:43\n20#1:44\n21#1:45\n23#1:46\n23#1:49\n23#1:47\n23#1:50\n23#1:52,3\n23#1:48\n23#1:51\n35#1:55\n*E\n"})
public final class DropShadowModifierKt {
    /* JADX INFO: renamed from: dropShadow-ymrBvOg, reason: not valid java name */
    public static final Modifier m248dropShadowymrBvOg(Modifier modifier, final x1 x1Var, final long j, final float f, final float f2, final float f3, final float f4) {
        Intrinsics.checkNotNullParameter(modifier, "$this$dropShadow");
        Intrinsics.checkNotNullParameter(x1Var, "shape");
        return b.b(modifier, new Function1() { // from class: sk.a
            public final Object invoke(Object obj) {
                return DropShadowModifierKt.dropShadow_ymrBvOg$lambda$0(f4, x1Var, j, f, f3, f2, (f) obj);
            }
        });
    }

    /* JADX INFO: renamed from: dropShadow-ymrBvOg$default, reason: not valid java name */
    public static /* synthetic */ Modifier m249dropShadowymrBvOg$default(Modifier modifier, x1 x1Var, long j, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 2) != 0) {
            j = i0.p(i0.b.a(), 0.25f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null);
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = h.h(4);
        }
        float f5 = f;
        if ((i & 8) != 0) {
            f2 = h.h(4);
        }
        float f6 = f2;
        if ((i & 16) != 0) {
            f3 = h.h(0);
        }
        return m248dropShadowymrBvOg(modifier, x1Var, j2, f5, f6, f3, (i & 32) != 0 ? h.h(0) : f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dropShadow_ymrBvOg$lambda$0(float f, x1 x1Var, long j, float f2, float f3, float f4, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32)) + fVar.V1(f);
        g1 g1VarA = x1Var.a(k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) + fVar.V1(f))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), fVar.getLayoutDirection(), fVar);
        i1 i1VarA = m.a();
        i1VarA.o(j);
        if (fVar.V1(f2) > BitmapDescriptorFactory.HUE_RED) {
            i1VarA.r().setMaskFilter(new BlurMaskFilter(fVar.V1(f2), BlurMaskFilter.Blur.NORMAL));
        }
        c0 c0VarE = fVar.E0().e();
        c0VarE.u();
        c0VarE.d(fVar.V1(f3), fVar.V1(f4));
        h1.b(c0VarE, g1VarA, i1VarA);
        c0VarE.n();
        return Unit.INSTANCE;
    }
}
