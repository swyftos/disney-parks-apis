package com.disney.wdpro.photopasslib.ui.viewer;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.u;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.LoaderKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import d0.w0;
import i1.h7;
import i1.jg;
import i1.l7;
import i1.q0;
import i1.r0;
import i1.s0;
import i1.y0;
import j3.m0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u001ac\u0010\u000b\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0016\u0010\u0015\u001a+\u0010\u0017\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopasscommons/ext/m;", "", "uiState", "termsAndConditionsLink", "Lkotlin/Function0;", "", "onCancelClick", "Lkotlin/Function1;", "onContinueClick", "onBackClick", "onError", "PhotoPassEzPrintScreen", "(Lcom/disney/wdpro/photopasscommons/ext/m;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "EzPrintToolbar", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "eid", "EzPrintContent", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "EzPrintDisclaimerBox", "(Ln1/m;I)V", "EzPrintDisclaimerContent", "(Ljava/lang/String;Ln1/m;I)V", "EzPrintDisclaimerLink", "EzPrintButtons", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "PhotoPassEzPrintScreenPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassEzPrintScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassEzPrintScreen.kt\ncom/disney/wdpro/photopasslib/ui/viewer/PhotoPassEzPrintScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,328:1\n87#2:329\n84#2,9:330\n94#2:375\n87#2:417\n84#2,9:418\n87#2:455\n84#2,9:456\n94#2:498\n94#2:508\n87#2:509\n84#2,9:510\n94#2:550\n80#3,6:339\n87#3,3:354\n90#3,2:363\n94#3:374\n80#3,6:386\n87#3,3:401\n90#3,2:410\n94#3:415\n80#3,6:427\n87#3,3:442\n90#3,2:451\n80#3,6:465\n87#3,3:480\n90#3,2:489\n94#3:497\n94#3:507\n80#3,6:519\n87#3,3:534\n90#3,2:543\n94#3:549\n80#3,6:585\n87#3,3:600\n90#3,2:609\n94#3:615\n391#4,9:345\n400#4:365\n401#4,2:372\n391#4,9:392\n400#4,3:412\n391#4,9:433\n400#4:453\n391#4,9:471\n400#4:491\n401#4,2:495\n401#4,2:505\n391#4,9:525\n400#4:545\n401#4,2:547\n391#4,9:591\n400#4:611\n401#4,2:613\n4360#5,6:357\n4360#5,6:404\n4360#5,6:445\n4360#5,6:483\n4360#5,6:537\n4360#5,6:603\n1282#6,6:366\n1282#6,6:499\n1282#6,6:573\n70#7:376\n67#7,9:377\n77#7:416\n113#8:454\n113#8:492\n113#8:493\n113#8:494\n113#8:546\n113#8:551\n113#8:552\n113#8:612\n75#9:553\n1574#10:554\n1394#10,6:555\n1394#10,6:561\n1394#10,6:567\n99#11,6:579\n106#11:616\n29#12:617\n*S KotlinDebug\n*F\n+ 1 PhotoPassEzPrintScreen.kt\ncom/disney/wdpro/photopasslib/ui/viewer/PhotoPassEzPrintScreenKt\n*L\n69#1:329\n69#1:330,9\n69#1:375\n129#1:417\n129#1:418,9\n132#1:455\n132#1:456,9\n132#1:498\n129#1:508\n171#1:509\n171#1:510,9\n171#1:550\n69#1:339,6\n69#1:354,3\n69#1:363,2\n69#1:374\n92#1:386,6\n92#1:401,3\n92#1:410,2\n92#1:415\n129#1:427,6\n129#1:442,3\n129#1:451,2\n132#1:465,6\n132#1:480,3\n132#1:489,2\n132#1:497\n129#1:507\n171#1:519,6\n171#1:534,3\n171#1:543,2\n171#1:549\n270#1:585,6\n270#1:600,3\n270#1:609,2\n270#1:615\n69#1:345,9\n69#1:365\n69#1:372,2\n92#1:392,9\n92#1:412,3\n129#1:433,9\n129#1:453\n132#1:471,9\n132#1:491\n132#1:495,2\n129#1:505,2\n171#1:525,9\n171#1:545\n171#1:547,2\n270#1:591,9\n270#1:611\n270#1:613,2\n69#1:357,6\n92#1:404,6\n129#1:445,6\n132#1:483,6\n171#1:537,6\n270#1:603,6\n74#1:366,6\n164#1:499,6\n259#1:573,6\n92#1:376\n92#1:377,9\n92#1:416\n130#1:454\n148#1:492\n153#1:493\n158#1:494\n184#1:546\n206#1:551\n217#1:552\n284#1:612\n225#1:553\n231#1:554\n232#1:555,6\n236#1:561,6\n246#1:567,6\n270#1:579,6\n270#1:616\n260#1:617\n*E\n"})
public final class PhotoPassEzPrintScreenKt {
    private static final void EzPrintButtons(Function0<Unit> function0, Function0<Unit> function1, n1.m mVar, final int i) {
        int i2;
        final Function0<Unit> function2;
        final Function0<Unit> function3;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-14747569);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-14747569, i2, -1, "com.disney.wdpro.photopasslib.ui.viewer.EzPrintButtons (PhotoPassEzPrintScreen.kt:268)");
            }
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(e3.e.a(R.dimen.ez_prints_buttons_container_horizontal_padding, mVarA, 0));
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarO = p2.o(i3.h(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.ez_prints_buttons_container_horizontal_padding, mVarA, 0), e3.e.a(R.dimen.ez_prints_buttons_container_vertical_padding, mVarA, 0));
            d0 d0VarB = c3.b(fVarR, cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarO);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVarI = i3.i(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), e3.e.a(R.dimen.ez_prints_disclaimer_button_height, mVarA, 0));
            o0.g gVarD = o0.h.d(e3.e.a(R.dimen.background_btn_rounded_corner_radius, mVarA, 0));
            t tVarA = u.a(x3.h.h(1), e3.a.a(R.color.blue_200, mVarA, 0));
            r0 r0Var = r0.a;
            long jI = androidx.compose.ui.graphics.i0.b.i();
            int i3 = r0.r;
            mVar2 = mVarA;
            q0 q0VarU = r0Var.u(jI, 0L, 0L, 0L, mVar2, (i3 << 12) | 6, 14);
            ComposableSingletons$PhotoPassEzPrintScreenKt composableSingletons$PhotoPassEzPrintScreenKt = ComposableSingletons$PhotoPassEzPrintScreenKt.INSTANCE;
            y0.k(function0, eVarI, false, gVarD, q0VarU, (s0) null, tVarA, (s2) null, (f0.m) null, composableSingletons$PhotoPassEzPrintScreenKt.getLambda$618870713$photopass_release(), mVar2, (i2 & 14) | 805306368, 420);
            function3 = function1;
            function2 = function0;
            y0.f(function3, i3.i(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), e3.e.a(R.dimen.ez_prints_disclaimer_button_height, mVar2, 0)), false, o0.h.d(e3.e.a(R.dimen.background_btn_rounded_corner_radius, mVar2, 0)), r0Var.b(e3.a.a(R.color.blue_650, mVar2, 0), 0L, 0L, 0L, mVar2, i3 << 12, 14), (s0) null, (t) null, (s2) null, (f0.m) null, composableSingletons$PhotoPassEzPrintScreenKt.m477getLambda$726623109$photopass_release(), mVar2, ((i2 >> 3) & 14) | 805306368, 484);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            function2 = function0;
            function3 = function1;
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.r
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.EzPrintButtons$lambda$1(function2, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintButtons$lambda$1(Function0 function0, Function0 function1, int i, n1.m mVar, int i2) {
        EzPrintButtons(function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EzPrintContent(final String str, final String str2, Function0<Unit> function0, final Function1<? super String, Unit> function1, n1.m mVar, final int i) {
        int i2;
        final Function0<Unit> function2 = function0;
        n1.m mVarA = mVar.A(1177708392);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(1177708392, i2, -1, "com.disney.wdpro.photopasslib.ui.viewer.EzPrintContent (PhotoPassEzPrintScreen.kt:127)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            l3.a(i3.i(aVar, x3.h.h(8)), mVarA, 6);
            androidx.compose.ui.e eVarP = p2.p(l2.i(f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null), e3.e.a(R.dimen.ez_prints_padding_sides, mVarA, 0), 0.0f, 2, (Object) null);
            d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarP);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA2, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            int i3 = i2;
            d1.c(e3.d.c(R.drawable.gift_products, mVarA, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_title_screen, mVarA, 0)), i3.i(i3.h(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.ez_prints_image_height, mVarA, 0)), aVar2.m(), (x2.h) null, 0.0f, (j0) null, mVarA, 3072, 112);
            l3.a(i3.i(aVar, x3.h.h(3)), mVarA, 6);
            EzPrintDisclaimerBox(mVarA, 0);
            l3.a(i3.i(aVar, x3.h.h(10)), mVarA, 6);
            EzPrintDisclaimerContent(str2, mVarA, (i3 >> 3) & 14);
            l3.a(i3.i(aVar, x3.h.h(24)), mVarA, 6);
            mVarA.i();
            boolean z = ((i3 & 7168) == 2048) | ((i3 & 14) == 4);
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.viewer.p
                    public final Object invoke() {
                        return PhotoPassEzPrintScreenKt.EzPrintContent$lambda$0$1$0(function1, str);
                    }
                };
                mVarA.G(objN);
            }
            function2 = function0;
            EzPrintButtons(function2, (Function0) objN, mVarA, (i3 >> 6) & 14);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.q
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.EzPrintContent$lambda$1(str, str2, function2, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintContent$lambda$0$1$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintContent$lambda$1(String str, String str2, Function0 function0, Function1 function1, int i, n1.m mVar, int i2) {
        EzPrintContent(str, str2, function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EzPrintDisclaimerBox(n1.m mVar, final int i) {
        n1.m mVar2;
        n1.m mVarA = mVar.A(-698894658);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-698894658, i, -1, "com.disney.wdpro.photopasslib.ui.viewer.EzPrintDisclaimerBox (PhotoPassEzPrintScreen.kt:169)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarO = p2.o(androidx.compose.foundation.h.d(f2.e.a(i3.h(aVar, 0.0f, 1, (Object) null), o0.h.d(e3.e.a(R.dimen.margin_small, mVarA, 0))), e3.a.a(R.color.pp_missing_photos_banner_background, mVarA, 0), (x1) null, 2, (Object) null), e3.e.a(R.dimen.ez_prints_box_padding_horizontal, mVarA, 0), e3.e.a(R.dimen.ez_prints_box_padding_vertical, mVarA, 0));
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarO);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_disclaimer_title, mVarA, 0));
            n3.m mVarC = n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_black_900, (e0) null, 0, 0, 14, (Object) null)});
            PhotoPassTheme photoPassTheme = PhotoPassTheme.INSTANCE;
            mVar2 = mVarA;
            jg.j(strAsPhotoPassGlueText, p2.r(aVar, 0.0f, 0.0f, 0.0f, x3.h.h(6), 7, (Object) null), e3.a.a(R.color.pp_missing_photos_banner_header, mVarA, 0), (p0.i3) null, photoPassTheme.getTypography(mVarA, 6).mo447getContentLargeXSAIIZE(), (z) null, (e0) null, mVarC, 0L, (u3.k) null, (u3.j) null, x3.w.h(e3.e.a(R.dimen.ez_prints_disclaimer_title_line_height, mVarA, 0)), 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 48, 0, 259944);
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_disclaimer_subtitle, mVar2, 0)), (androidx.compose.ui.e) null, e3.a.a(R.color.pp_missing_photos_banner_subheader, mVar2, 0), (p0.i3) null, photoPassTheme.getTypography(mVar2, 6).mo448getContentMediumXSAIIZE(), (z) null, (e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_roman, (e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, x3.w.h(e3.e.a(R.dimen.ez_prints_disclaimer_line_height, mVar2, 0)), 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 0, 0, 259946);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.m
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.EzPrintDisclaimerBox$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintDisclaimerBox$lambda$1(int i, n1.m mVar, int i2) {
        EzPrintDisclaimerBox(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EzPrintDisclaimerContent(final String str, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-1083190655);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1083190655, i2, -1, "com.disney.wdpro.photopasslib.ui.viewer.EzPrintDisclaimerContent (PhotoPassEzPrintScreen.kt:196)");
            }
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_disclaimer_content_title, mVarA, 0));
            n3.m mVarC = n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_black_900, (e0) null, 0, 0, 14, (Object) null)});
            PhotoPassTheme photoPassTheme = PhotoPassTheme.INSTANCE;
            int i3 = i2;
            jg.j(strAsPhotoPassGlueText, (androidx.compose.ui.e) null, e3.a.a(R.color.pp_missing_photos_banner_header, mVarA, 0), (p0.i3) null, photoPassTheme.getTypography(mVarA, 6).mo447getContentLargeXSAIIZE(), (z) null, (e0) null, mVarC, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 0, 0, 261994);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            l3.a(i3.i(aVar, x3.h.h(4)), mVarA, 6);
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_disclaimer_content, mVarA, 0)), (androidx.compose.ui.e) null, e3.a.a(R.color.pp_missing_photos_banner_subheader, mVarA, 0), (p0.i3) null, photoPassTheme.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE(), (z) null, (e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_roman, (e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 0, 0, 261994);
            mVarA = mVarA;
            l3.a(i3.i(aVar, x3.h.h(2)), mVarA, 6);
            EzPrintDisclaimerLink(str, mVarA, i3 & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.i
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.EzPrintDisclaimerContent$lambda$0(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintDisclaimerContent$lambda$0(String str, int i, n1.m mVar, int i2) {
        EzPrintDisclaimerContent(str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EzPrintDisclaimerLink(final String str, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-388361802);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-388361802, i2, -1, "com.disney.wdpro.photopasslib.ui.viewer.EzPrintDisclaimerLink (PhotoPassEzPrintScreen.kt:223)");
            }
            final Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_disclaimer_content_link, mVarA, 0));
            String strAsPhotoPassGlueText2 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_disclaimer_link, mVarA, 0));
            int iIndexOf$default = StringsKt.indexOf$default(strAsPhotoPassGlueText, strAsPhotoPassGlueText2, 0, false, 6, (Object) null);
            int length = strAsPhotoPassGlueText2.length() + iIndexOf$default;
            mVarA.s(446477267);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(new j3.p2(e3.a.a(R.color.pp_missing_photos_banner_subheader, mVarA, 0), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65534, (DefaultConstructorMarker) null));
            try {
                String strSubstring = strAsPhotoPassGlueText.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bVar.n(strSubstring);
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                bVar.u("URL", str);
                int iW2 = bVar.w(new j3.p2(e3.a.a(R.color.blue_650, mVarA, 0), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, u3.k.b.d(), (v1) null, (m0) null, (j2.g) null, 61438, (DefaultConstructorMarker) null));
                try {
                    String strSubstring2 = strAsPhotoPassGlueText.substring(iIndexOf$default, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    bVar.n(strSubstring2);
                    bVar.s(iW2);
                    bVar.r();
                    if (length < strAsPhotoPassGlueText.length()) {
                        mVarA.s(-1256627367);
                        int iW3 = bVar.w(new j3.p2(e3.a.a(R.color.pp_missing_photos_banner_subheader, mVarA, 0), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65534, (DefaultConstructorMarker) null));
                        try {
                            String strSubstring3 = strAsPhotoPassGlueText.substring(length);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            bVar.n(strSubstring3);
                            bVar.s(iW3);
                        } catch (Throwable th) {
                            bVar.s(iW3);
                            throw th;
                        }
                    } else {
                        mVarA.s(-1266137361);
                    }
                    mVarA.q();
                    j3.e eVarX = bVar.x();
                    mVarA.q();
                    n3.m mVarC = n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_roman, (e0) null, 0, 0, 14, (Object) null)});
                    long jMo448getContentMediumXSAIIZE = PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE();
                    androidx.compose.ui.e eVarR = p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, e3.e.a(R.dimen.ez_prints_padding_bottom, mVarA, 0), 7, (Object) null);
                    boolean zP = mVarA.P(context) | ((i2 & 14) == 4);
                    Object objN = mVarA.N();
                    if (zP || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.viewer.k
                            public final Object invoke() {
                                return PhotoPassEzPrintScreenKt.EzPrintDisclaimerLink$lambda$1$0(context, str);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVar2 = mVarA;
                    jg.k(eVarX, androidx.compose.foundation.z.j(eVarR, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null), 0L, (p0.i3) null, jMo448getContentMediumXSAIIZE, (z) null, (e0) null, mVarC, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (j3.g3) null, mVar2, 0, 0, 524140);
                    if (w.P()) {
                        w.X();
                    }
                } catch (Throwable th2) {
                    bVar.s(iW2);
                    throw th2;
                }
            } catch (Throwable th3) {
                bVar.s(iW);
                throw th3;
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.l
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.EzPrintDisclaimerLink$lambda$2(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintDisclaimerLink$lambda$1$0(Context context, String str) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintDisclaimerLink$lambda$2(String str, int i, n1.m mVar, int i2) {
        EzPrintDisclaimerLink(str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EzPrintToolbar(final Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-15752195);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-15752195, i2, -1, "com.disney.wdpro.photopasslib.ui.viewer.EzPrintToolbar (PhotoPassEzPrintScreen.kt:90)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = p2.p(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_toolbar_height, mVarA, 0)), e3.e.a(R.dimen.ez_prints_padding_sides, mVarA, 0), 0.0f, 2, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarP);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            l7.c(function0, wVar.h(i3.r(aVar, e3.e.a(R.dimen.pp_toolbar_icons_size, mVarA, 0)), aVar2.h()), false, (h7) null, (f0.m) null, (x1) null, ComposableSingletons$PhotoPassEzPrintScreenKt.INSTANCE.getLambda$978342105$photopass_release(), mVarA, (i2 & 14) | 1572864, 60);
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_ezprints_title_screen, mVarA, 0)), wVar.h(aVar, aVar2.e()), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA, 0), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo454getToolbarTitleXSAIIZE(), (z) null, (e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_black_900, (e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 0, 0, 260968);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.j
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.EzPrintToolbar$lambda$1(function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EzPrintToolbar$lambda$1(Function0 function0, int i, n1.m mVar, int i2) {
        EzPrintToolbar(function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PhotoPassEzPrintScreen(@NotNull final com.disney.wdpro.photopasscommons.ext.m<String> mVar, @NotNull final String str, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function0<Unit> function2, @NotNull final Function0<Unit> function3, @Nullable n1.m mVar2, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(mVar, "uiState");
        Intrinsics.checkNotNullParameter(str, "termsAndConditionsLink");
        Intrinsics.checkNotNullParameter(function0, "onCancelClick");
        Intrinsics.checkNotNullParameter(function1, "onContinueClick");
        Intrinsics.checkNotNullParameter(function2, "onBackClick");
        Intrinsics.checkNotNullParameter(function3, "onError");
        n1.m mVarA = mVar2.A(-132854121);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (w.P()) {
                w.Y(-132854121, i2, -1, "com.disney.wdpro.photopasslib.ui.viewer.PhotoPassEzPrintScreen (PhotoPassEzPrintScreen.kt:67)");
            }
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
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
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            EzPrintToolbar(function2, mVarA, (i2 >> 12) & 14);
            if (mVar instanceof com.disney.wdpro.photopasscommons.ext.m.b) {
                mVarA.s(2001005231);
                LoaderKt.DisneyLoader(mVarA, 0);
                mVarA.q();
            } else if (mVar instanceof com.disney.wdpro.photopasscommons.ext.m.a) {
                mVarA.s(1901677183);
                Unit unit = Unit.INSTANCE;
                boolean z = (i2 & 458752) == 131072;
                Object objN = mVarA.N();
                if (z || objN == n1.m.a.a()) {
                    objN = new PhotoPassEzPrintScreenKt$PhotoPassEzPrintScreen$1$1$1(function3, null);
                    mVarA.G(objN);
                }
                z0.g(unit, (Function2) objN, mVarA, 6);
                mVarA.q();
            } else {
                if (!(mVar instanceof com.disney.wdpro.photopasscommons.ext.m.c)) {
                    mVarA.s(2001003813);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1901793898);
                EzPrintContent((String) ((com.disney.wdpro.photopasscommons.ext.m.c) mVar).a(), str, function0, function1, mVarA, i2 & 8176);
                mVarA.q();
            }
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.o
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.PhotoPassEzPrintScreen$lambda$1(mVar, str, function0, function1, function2, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PhotoPassEzPrintScreen$lambda$1(com.disney.wdpro.photopasscommons.ext.m mVar, String str, Function0 function0, Function1 function1, Function0 function2, Function0 function3, int i, n1.m mVar2, int i2) throws NoWhenBranchMatchedException {
        PhotoPassEzPrintScreen(mVar, str, function0, function1, function2, function3, mVar2, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassEzPrintScreenPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2051063509);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-2051063509, i, -1, "com.disney.wdpro.photopasslib.ui.viewer.PhotoPassEzPrintScreenPreview (PhotoPassEzPrintScreen.kt:315)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassEzPrintScreenKt.INSTANCE.getLambda$1291005782$photopass_release(), mVarA, 384, 3);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.viewer.n
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEzPrintScreenKt.PhotoPassEzPrintScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassEzPrintScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassEzPrintScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
