package xx;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import c1.q3;
import c1.z3;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.hawkeye.ui.link.confirmation.FireworksGestureModel;
import com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import g3.u;
import j3.g3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aA\u0010\u0019\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001c\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;", "uiState", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "confirmationAsset", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/a;", "uiEvent", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;", "", "actionCallback", "Landroidx/compose/ui/e;", "modifier", "v", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d$b;", "state", "A", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d$b;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "s", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Landroidx/compose/ui/e;Ln1/m;II)V", "backgroundAssetType", "Lkotlin/Function0;", "closeCallback", "content", "q", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "o", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Landroidx/compose/ui/e;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeLinkingConfirmationComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLinkingConfirmationComposable.kt\ncom/disney/wdpro/hawkeye/ui/link/confirmation/composables/HawkeyeLinkingConfirmationComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,288:1\n1282#2,6:289\n1282#2,6:295\n1282#2,6:374\n1282#2,6:416\n1282#2,6:423\n1282#2,6:476\n1282#2,6:484\n1282#2,6:535\n1282#2,6:586\n87#3:301\n84#3,9:302\n87#3:338\n85#3,8:339\n87#3:380\n85#3,8:381\n94#3:433\n94#3:437\n87#3:439\n85#3,8:440\n94#3:493\n94#3:497\n80#4,6:311\n87#4,3:326\n90#4,2:335\n80#4,6:347\n87#4,3:362\n90#4,2:371\n80#4,6:389\n87#4,3:404\n90#4,2:413\n94#4:432\n94#4:436\n80#4,6:448\n87#4,3:463\n90#4,2:472\n94#4:492\n94#4:496\n80#4,6:507\n87#4,3:522\n90#4,2:531\n94#4:543\n80#4,6:555\n87#4,3:570\n90#4,2:579\n94#4:584\n80#4,6:603\n87#4,3:618\n90#4,2:627\n94#4:633\n391#5,9:317\n400#5:337\n391#5,9:353\n400#5:373\n391#5,9:395\n400#5:415\n401#5,2:430\n401#5,2:434\n391#5,9:454\n400#5:474\n401#5,2:490\n401#5,2:494\n391#5,9:513\n400#5:533\n401#5,2:541\n391#5,9:561\n400#5,3:581\n391#5,9:609\n400#5:629\n401#5,2:631\n4360#6,6:329\n4360#6,6:365\n4360#6,6:407\n4360#6,6:466\n4360#6,6:525\n4360#6,6:573\n4360#6,6:621\n113#7:422\n113#7:429\n113#7:438\n113#7:475\n113#7:482\n113#7:483\n113#7:534\n70#8:498\n68#8,8:499\n77#8:544\n70#8:545\n67#8,9:546\n77#8:585\n70#8:592\n66#8,10:593\n77#8:634\n1#9:630\n*S KotlinDebug\n*F\n+ 1 HawkeyeLinkingConfirmationComposable.kt\ncom/disney/wdpro/hawkeye/ui/link/confirmation/composables/HawkeyeLinkingConfirmationComposableKt\n*L\n69#1:289,6\n73#1:295,6\n130#1:374,6\n137#1:416,6\n148#1:423,6\n174#1:476,6\n196#1:484,6\n215#1:535,6\n274#1:586,6\n115#1:301\n115#1:302,9\n117#1:338\n117#1:339,8\n127#1:380\n127#1:381,8\n127#1:433\n117#1:437\n158#1:439\n158#1:440,8\n158#1:493\n115#1:497\n115#1:311,6\n115#1:326,3\n115#1:335,2\n117#1:347,6\n117#1:362,3\n117#1:371,2\n127#1:389,6\n127#1:404,3\n127#1:413,2\n127#1:432\n117#1:436\n158#1:448,6\n158#1:463,3\n158#1:472,2\n158#1:492\n115#1:496\n211#1:507,6\n211#1:522,3\n211#1:531,2\n211#1:543\n229#1:555,6\n229#1:570,3\n229#1:579,2\n229#1:584\n76#1:603,6\n76#1:618,3\n76#1:627,2\n76#1:633\n115#1:317,9\n115#1:337\n117#1:353,9\n117#1:373\n127#1:395,9\n127#1:415\n127#1:430,2\n117#1:434,2\n158#1:454,9\n158#1:474\n158#1:490,2\n115#1:494,2\n211#1:513,9\n211#1:533\n211#1:541,2\n229#1:561,9\n229#1:581,3\n76#1:609,9\n76#1:629\n76#1:631,2\n115#1:329,6\n117#1:365,6\n127#1:407,6\n158#1:466,6\n211#1:525,6\n229#1:573,6\n76#1:621,6\n140#1:422\n151#1:429\n161#1:438\n168#1:475\n183#1:482\n184#1:483\n214#1:534\n211#1:498\n211#1:499,8\n211#1:544\n229#1:545\n229#1:546,9\n229#1:585\n76#1:592\n76#1:593,10\n76#1:634\n*E\n"})
public final class r {
    /* JADX WARN: Code duplicated, block: B:100:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:101:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:106:0x041e  */
    /* JADX WARN: Code duplicated, block: B:109:0x048d  */
    /* JADX WARN: Code duplicated, block: B:110:0x048f  */
    /* JADX WARN: Code duplicated, block: B:117:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:120:0x0549  */
    /* JADX WARN: Code duplicated, block: B:121:0x054b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0559  */
    /* JADX WARN: Code duplicated, block: B:129:0x058b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0591  */
    /* JADX WARN: Code duplicated, block: B:134:0x059e  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143  */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0224  */
    /* JADX WARN: Code duplicated, block: B:89:0x0279  */
    /* JADX WARN: Code duplicated, block: B:94:0x0340  */
    /* JADX WARN: Code duplicated, block: B:97:0x03e1  */
    private static final void A(final com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState mediaState, final MAAssetType mAAssetType, final Function1<? super com.disney.wdpro.hawkeye.ui.link.confirmation.f.b, Unit> function1, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Object objN;
        n1.m.a aVar;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        boolean zP;
        Object objN2;
        boolean zP2;
        Object objN3;
        int iHashCode4;
        Function0 function0A4;
        n1.m mVarA4;
        Function2 function2B4;
        int i4;
        boolean z2;
        Object objN4;
        boolean z3;
        Object objN5;
        n1.m mVarA5 = mVar.A(-1600159633);
        if ((i & 6) == 0) {
            i3 = (mVarA5.P(mediaState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA5.P(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA5.P(function1) ? 256 : Uuid.SIZE_BITS;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA5.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA5.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (w.P()) {
                    w.Y(-1600159633, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.MainContent (HawkeyeLinkingConfirmationComposable.kt:112)");
                }
                b2.e.a aVar2 = b2.e.a;
                b2.e.b bVarG = aVar2.g();
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                d0 d0VarA = c0.a(jVar.k(), bVarG, mVarA5, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF = mVarA5.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA5, eVar2);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A);
                } else {
                    mVarA5.g();
                }
                mVarA = z4.a(mVarA5);
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                g0 g0Var = g0.a;
                androidx.compose.ui.e eVar4 = eVar2;
                androidx.compose.ui.e eVarC = f0.c(g0Var, eVar4, 2.0f, false, 2, (Object) null);
                d0 d0VarA2 = c0.a(jVar.d(), aVar2.k(), mVarA5, 6);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF2 = mVarA5.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA5, eVarC);
                function0A2 = aVar3.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A2);
                } else {
                    mVarA5.g();
                }
                mVarA2 = z4.a(mVarA5);
                z4.b(mVarA2, d0VarA2, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                s(mAAssetType, f0.c(g0Var, eVar4, 3.0f, false, 2, (Object) null), mVarA5, (i3 >> 3) & 14, 0);
                androidx.compose.ui.e eVarC2 = f0.c(g0Var, eVar4, 1.0f, false, 2, (Object) null);
                objN = mVarA5.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: xx.m
                        public final Object invoke(Object obj) {
                            return r.B((g3.g0) obj);
                        }
                    };
                    mVarA5.G(objN);
                }
                androidx.compose.ui.e eVarE3 = u.e(eVarC2, true, (Function1) objN);
                d0 d0VarA3 = c0.a(jVar.d(), aVar2.k(), mVarA5, 6);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF3 = mVarA5.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA5, eVarE3);
                function0A3 = aVar3.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A3);
                } else {
                    mVarA5.g();
                }
                mVarA3 = z4.a(mVarA5);
                z4.b(mVarA3, d0VarA3, aVar3.e());
                z4.b(mVarA3, i0VarF3, aVar3.g());
                function2B3 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE4, aVar3.f());
                String text = mediaState.getScreenTitle().getText();
                MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
                z3 z3Var = z3.a;
                int i6 = z3.b;
                g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 20, z3Var.a(mVarA5, i6).n(), (n3.m) null, (Integer) null, 24, (Object) null);
                u3.j.a aVar4 = u3.j.b;
                int iA = aVar4.a();
                zP = mVarA5.P(mediaState);
                objN2 = mVarA5.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: xx.n
                        public final Object invoke(Object obj) {
                            return r.C(mediaState, (g3.g0) obj);
                        }
                    };
                    mVarA5.G(objN2);
                }
                float f = 3;
                float f2 = 16;
                int i7 = i3;
                oa.l(text, i3.h(p2.r(u.f(eVar4, false, (Function1) objN2, 1, (Object) null), x3.h.h(f2), x3.h.h(f), x3.h.h(f2), 0.0f, 8, (Object) null), 0.0f, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, g3Var, mVarA5, 0, 0, 65020);
                String text2 = mediaState.getDescription().getText();
                g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, z3Var.a(mVarA5, i6).n(), (n3.m) null, (Integer) null, 24, (Object) null);
                int iA2 = aVar4.a();
                zP2 = mVarA5.P(mediaState);
                objN3 = mVarA5.N();
                if (zP2 || objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: xx.o
                        public final Object invoke(Object obj) {
                            return r.D(mediaState, (g3.g0) obj);
                        }
                    };
                    mVarA5.G(objN3);
                }
                oa.l(text2, i3.h(p2.q(u.f(eVar4, false, (Function1) objN3, 1, (Object) null), x3.h.h(f2), x3.h.h(12), x3.h.h(f2), x3.h.h(f)), 0.0f, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVarA5, 0, 0, 65020);
                mVarA5.i();
                mVarA5.i();
                androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarC3 = f0.c(g0Var, p2.n(i3.h(aVar5, 0.0f, 1, (Object) null), x3.h.h(f2)), 1.0f, false, 2, (Object) null);
                d0 d0VarA4 = c0.a(jVar.d(), aVar2.k(), mVarA5, 6);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF4 = mVarA5.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA5, eVarC3);
                function0A4 = aVar3.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A4);
                } else {
                    mVarA5.g();
                }
                mVarA4 = z4.a(mVarA5);
                z4.b(mVarA4, d0VarA4, aVar3.e());
                z4.b(mVarA4, i0VarF4, aVar3.g());
                function2B4 = aVar3.b();
                if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA4, eVarE5, aVar3.f());
                float f3 = 44;
                androidx.compose.ui.e eVarI = i3.i(i3.h(aVar5, 0.0f, 1, (Object) null), x3.h.h(f3));
                MAHyperionButtonType.SECONDARY secondary = MAHyperionButtonType.SECONDARY.INSTANCE;
                MAHyperionColorSelectionStates contentColorStates = secondary.getContentColorStates();
                MAHyperionColorSelectionStates backgroundColorStates = secondary.getBackgroundColorStates();
                androidx.compose.ui.graphics.i0.a aVar6 = androidx.compose.ui.graphics.i0.b;
                MAHyperionButtonType.OUTLINED outlined = new MAHyperionButtonType.OUTLINED(contentColorStates, backgroundColorStates, new MAHyperionColorSelectionStates(aVar6.i(), 0L, 0L, 6, (DefaultConstructorMarker) null));
                MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = new MAHyperionButtonTextContentConfiguration(mediaState.getPrimaryCtaContent().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
                String accessibilityText = mediaState.getPrimaryCtaContent().getAccessibilityText();
                i4 = i7 & 896;
                if (i4 == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN4 = mVarA5.N();
                if (z2 || objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: xx.p
                        public final Object invoke() {
                            return r.E(function1);
                        }
                    };
                    mVarA5.G(objN4);
                }
                int i8 = MAHyperionButtonType.OUTLINED.$stable;
                int i9 = MAHyperionButtonTextContentConfiguration.$stable;
                MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarI, outlined, (Function0) objN4, true, (MAHyperionButtonConfiguration) null, accessibilityText, mAHyperionButtonTextContentConfiguration, (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA5, (i8 << 3) | 3078 | (i9 << 18), 912);
                androidx.compose.ui.e eVarI2 = i3.i(p2.r(i3.h(aVar5, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), x3.h.h(f3));
                MAHyperionButtonType.OUTLINED outlined2 = new MAHyperionButtonType.OUTLINED(new MAHyperionColorSelectionStates(aVar6.k(), 0L, 0L, 6, (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(aVar6.i(), 0L, 0L, 6, (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(aVar6.k(), 0L, 0L, 6, (DefaultConstructorMarker) null));
                MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration2 = new MAHyperionButtonTextContentConfiguration(mediaState.getSecondaryCtaContent().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
                String accessibilityText2 = mediaState.getSecondaryCtaContent().getAccessibilityText();
                if (i4 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN5 = mVarA5.N();
                if (z3 || objN5 == aVar.a()) {
                    objN5 = new Function0() { // from class: xx.q
                        public final Object invoke() {
                            return r.F(function1);
                        }
                    };
                    mVarA5.G(objN5);
                }
                MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarI2, outlined2, (Function0) objN5, true, (MAHyperionButtonConfiguration) null, accessibilityText2, mAHyperionButtonTextContentConfiguration2, (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA5, (i8 << 3) | 3078 | (i9 << 18), 912);
                mVar2 = mVarA5;
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVar2 = mVarA5;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xx.e
                    public final Object invoke(Object obj, Object obj2) {
                        return r.G(mediaState, mAAssetType, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA5.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (w.P()) {
                w.Y(-1600159633, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.MainContent (HawkeyeLinkingConfirmationComposable.kt:112)");
            }
            b2.e.a aVar7 = b2.e.a;
            b2.e.b bVarG2 = aVar7.g();
            androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
            d0 d0VarA5 = c0.a(jVar2.k(), bVarG2, mVarA5, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF5 = mVarA5.f();
            androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA5, eVar2);
            z2.g.a aVar8 = z2.g.k0;
            function0A = aVar8.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A);
            } else {
                mVarA5.g();
            }
            mVarA = z4.a(mVarA5);
            z4.b(mVarA, d0VarA5, aVar8.e());
            z4.b(mVarA, i0VarF5, aVar8.g());
            function2B = aVar8.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE6, aVar8.f());
            g0 g0Var2 = g0.a;
            androidx.compose.ui.e eVar5 = eVar2;
            androidx.compose.ui.e eVarC4 = f0.c(g0Var2, eVar5, 2.0f, false, 2, (Object) null);
            d0 d0VarA6 = c0.a(jVar2.d(), aVar7.k(), mVarA5, 6);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF6 = mVarA5.f();
            androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA5, eVarC4);
            function0A2 = aVar8.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A2);
            } else {
                mVarA5.g();
            }
            mVarA2 = z4.a(mVarA5);
            z4.b(mVarA2, d0VarA6, aVar8.e());
            z4.b(mVarA2, i0VarF6, aVar8.g());
            function2B2 = aVar8.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE7, aVar8.f());
            s(mAAssetType, f0.c(g0Var2, eVar5, 3.0f, false, 2, (Object) null), mVarA5, (i3 >> 3) & 14, 0);
            androidx.compose.ui.e eVarC5 = f0.c(g0Var2, eVar5, 1.0f, false, 2, (Object) null);
            objN = mVarA5.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: xx.m
                    public final Object invoke(Object obj) {
                        return r.B((g3.g0) obj);
                    }
                };
                mVarA5.G(objN);
            }
            androidx.compose.ui.e eVarE8 = u.e(eVarC5, true, (Function1) objN);
            d0 d0VarA7 = c0.a(jVar2.d(), aVar7.k(), mVarA5, 6);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF7 = mVarA5.f();
            androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA5, eVarE8);
            function0A3 = aVar8.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A3);
            } else {
                mVarA5.g();
            }
            mVarA3 = z4.a(mVarA5);
            z4.b(mVarA3, d0VarA7, aVar8.e());
            z4.b(mVarA3, i0VarF7, aVar8.g());
            function2B3 = aVar8.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE9, aVar8.f());
            String text3 = mediaState.getScreenTitle().getText();
            MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            z3 z3Var2 = z3.a;
            int i10 = z3.b;
            g3 g3Var3 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight2, 20, z3Var2.a(mVarA5, i10).n(), (n3.m) null, (Integer) null, 24, (Object) null);
            u3.j.a aVar9 = u3.j.b;
            int iA3 = aVar9.a();
            zP = mVarA5.P(mediaState);
            objN2 = mVarA5.N();
            if (zP) {
                objN2 = new Function1() { // from class: xx.n
                    public final Object invoke(Object obj) {
                        return r.C(mediaState, (g3.g0) obj);
                    }
                };
                mVarA5.G(objN2);
            } else {
                objN2 = new Function1() { // from class: xx.n
                    public final Object invoke(Object obj) {
                        return r.C(mediaState, (g3.g0) obj);
                    }
                };
                mVarA5.G(objN2);
            }
            float f4 = 3;
            float f5 = 16;
            int i11 = i3;
            oa.l(text3, i3.h(p2.r(u.f(eVar5, false, (Function1) objN2, 1, (Object) null), x3.h.h(f5), x3.h.h(f4), x3.h.h(f5), 0.0f, 8, (Object) null), 0.0f, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA3), 0L, 0, false, 0, 0, (Function1) null, g3Var3, mVarA5, 0, 0, 65020);
            String text4 = mediaState.getDescription().getText();
            g3 g3Var4 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight2, 16, z3Var2.a(mVarA5, i10).n(), (n3.m) null, (Integer) null, 24, (Object) null);
            int iA4 = aVar9.a();
            zP2 = mVarA5.P(mediaState);
            objN3 = mVarA5.N();
            if (zP2) {
                objN3 = new Function1() { // from class: xx.o
                    public final Object invoke(Object obj) {
                        return r.D(mediaState, (g3.g0) obj);
                    }
                };
                mVarA5.G(objN3);
            } else {
                objN3 = new Function1() { // from class: xx.o
                    public final Object invoke(Object obj) {
                        return r.D(mediaState, (g3.g0) obj);
                    }
                };
                mVarA5.G(objN3);
            }
            oa.l(text4, i3.h(p2.q(u.f(eVar5, false, (Function1) objN3, 1, (Object) null), x3.h.h(f5), x3.h.h(12), x3.h.h(f5), x3.h.h(f4)), 0.0f, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA4), 0L, 0, false, 0, 0, (Function1) null, g3Var4, mVarA5, 0, 0, 65020);
            mVarA5.i();
            mVarA5.i();
            androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarC6 = f0.c(g0Var2, p2.n(i3.h(aVar10, 0.0f, 1, (Object) null), x3.h.h(f5)), 1.0f, false, 2, (Object) null);
            d0 d0VarA8 = c0.a(jVar2.d(), aVar7.k(), mVarA5, 6);
            iHashCode4 = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF8 = mVarA5.f();
            androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA5, eVarC6);
            function0A4 = aVar8.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A4);
            } else {
                mVarA5.g();
            }
            mVarA4 = z4.a(mVarA5);
            z4.b(mVarA4, d0VarA8, aVar8.e());
            z4.b(mVarA4, i0VarF8, aVar8.g());
            function2B4 = aVar8.b();
            if (mVarA4.z()) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            } else {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE10, aVar8.f());
            float f6 = 44;
            androidx.compose.ui.e eVarI3 = i3.i(i3.h(aVar10, 0.0f, 1, (Object) null), x3.h.h(f6));
            MAHyperionButtonType.SECONDARY secondary2 = MAHyperionButtonType.SECONDARY.INSTANCE;
            MAHyperionColorSelectionStates contentColorStates2 = secondary2.getContentColorStates();
            MAHyperionColorSelectionStates backgroundColorStates2 = secondary2.getBackgroundColorStates();
            androidx.compose.ui.graphics.i0.a aVar11 = androidx.compose.ui.graphics.i0.b;
            MAHyperionButtonType.OUTLINED outlined3 = new MAHyperionButtonType.OUTLINED(contentColorStates2, backgroundColorStates2, new MAHyperionColorSelectionStates(aVar11.i(), 0L, 0L, 6, (DefaultConstructorMarker) null));
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration3 = new MAHyperionButtonTextContentConfiguration(mediaState.getPrimaryCtaContent().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
            String accessibilityText3 = mediaState.getPrimaryCtaContent().getAccessibilityText();
            i4 = i11 & 896;
            if (i4 == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN4 = mVarA5.N();
            if (z2) {
                objN4 = new Function0() { // from class: xx.p
                    public final Object invoke() {
                        return r.E(function1);
                    }
                };
                mVarA5.G(objN4);
            } else {
                objN4 = new Function0() { // from class: xx.p
                    public final Object invoke() {
                        return r.E(function1);
                    }
                };
                mVarA5.G(objN4);
            }
            int i12 = MAHyperionButtonType.OUTLINED.$stable;
            int i13 = MAHyperionButtonTextContentConfiguration.$stable;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarI3, outlined3, (Function0) objN4, true, (MAHyperionButtonConfiguration) null, accessibilityText3, mAHyperionButtonTextContentConfiguration3, (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA5, (i12 << 3) | 3078 | (i13 << 18), 912);
            androidx.compose.ui.e eVarI4 = i3.i(p2.r(i3.h(aVar10, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f5), 0.0f, 0.0f, 13, (Object) null), x3.h.h(f6));
            MAHyperionButtonType.OUTLINED outlined4 = new MAHyperionButtonType.OUTLINED(new MAHyperionColorSelectionStates(aVar11.k(), 0L, 0L, 6, (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(aVar11.i(), 0L, 0L, 6, (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(aVar11.k(), 0L, 0L, 6, (DefaultConstructorMarker) null));
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration4 = new MAHyperionButtonTextContentConfiguration(mediaState.getSecondaryCtaContent().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
            String accessibilityText4 = mediaState.getSecondaryCtaContent().getAccessibilityText();
            if (i4 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN5 = mVarA5.N();
            if (z3) {
                objN5 = new Function0() { // from class: xx.q
                    public final Object invoke() {
                        return r.F(function1);
                    }
                };
                mVarA5.G(objN5);
            } else {
                objN5 = new Function0() { // from class: xx.q
                    public final Object invoke() {
                        return r.F(function1);
                    }
                };
                mVarA5.G(objN5);
            }
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarI4, outlined4, (Function0) objN5, true, (MAHyperionButtonConfiguration) null, accessibilityText4, mAHyperionButtonTextContentConfiguration4, (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA5, (i12 << 3) | 3078 | (i13 << 18), 912);
            mVar2 = mVarA5;
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA5;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xx.e
                public final Object invoke(Object obj, Object obj2) {
                    return r.G(mediaState, mAAssetType, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState mediaState, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mediaState.getScreenTitle().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState mediaState, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mediaState.getDescription().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(Function1 function1) {
        function1.invoke(com.disney.wdpro.hawkeye.ui.link.confirmation.f.b.C0095b.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Function1 function1) {
        function1.invoke(com.disney.wdpro.hawkeye.ui.link.confirmation.f.b.c.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState mediaState, MAAssetType mAAssetType, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        A(mediaState, mAAssetType, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(final MAAssetType.MALottieAsset mALottieAsset, final androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(13044300);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(mALottieAsset) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            if (w.P()) {
                w.Y(13044300, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.BackgroundLottieComposable (HawkeyeLinkingConfirmationComposable.kt:249)");
            }
            MALottieComposableKt.MALottieComposable(i3.f(eVar, 0.0f, 1, (Object) null), mALottieAsset == null ? new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.hawkeye_bluetooth_pairing_celebration_background_lottie, MAAssetType.MAVideoLoopMode.LOOP) : mALottieAsset, false, x2.h.a.b(), (Function3) null, (String) null, mVarA, 3072, 52);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xx.f
                public final Object invoke(Object obj, Object obj2) {
                    return r.p(mALottieAsset, eVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(MAAssetType.MALottieAsset mALottieAsset, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        o(mALottieAsset, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:76:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:81:0x019e  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    private static final void q(final MAAssetType mAAssetType, final Function0<Unit> function0, androidx.compose.ui.e eVar, Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        androidx.compose.ui.e eVar2;
        int i4;
        Function2<? super n1.m, ? super Integer, Unit> function3;
        int i5;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function2<? super n1.m, ? super Integer, Unit> function4;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function2<? super n1.m, ? super Integer, Unit> function2C;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        n1.m mVarA2 = mVar.A(-336390569);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(mAAssetType) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i3 |= mVarA2.P(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : Uuid.SIZE_BITS;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function2;
                    if (mVarA2.P(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        function2C = c.INSTANCE.c();
                    } else {
                        function2C = function3;
                    }
                    if (w.P()) {
                        w.Y(-336390569, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.CelebrationBackgroundComposable (HawkeyeLinkingConfirmationComposable.kt:227)");
                    }
                    d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar = z2.g.k0;
                    function0A = aVar.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    if (mAAssetType instanceof MAAssetType.MALottieAsset) {
                        mVarA2.s(1310966827);
                        o((MAAssetType.MALottieAsset) mAAssetType, eVar4, mVarA2, (i3 & 14) | ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE), 0);
                        mVarA2.q();
                    } else if (mAAssetType instanceof MAAssetType.MAImageAsset) {
                        mVarA2.s(1985386844);
                        MAAssetComposableKt.MAAssetComposable(i3.f(eVar4, 0.0f, 1, (Object) null), (MAAssetType.MAImageAsset) mAAssetType, (String) null, (x2.h) null, mVarA2, (i3 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, 12);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1310974108);
                        o(null, eVar4, mVarA2, ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) | 6, 0);
                        mVarA2.q();
                    }
                    function2C.invoke(mVarA2, Integer.valueOf((i3 >> 9) & 14));
                    q3.b(function1, (androidx.compose.ui.e) null, false, (f0.m) null, c.INSTANCE.d(), mVarA2, ((i3 >> 3) & 14) | 24576, 14);
                    mVarA2 = mVarA2;
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    function4 = function2C;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function4 = function3;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xx.l
                        public final Object invoke(Object obj, Object obj2) {
                            return r.r(mAAssetType, function0, eVar3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function2;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    function2C = c.INSTANCE.c();
                } else {
                    function2C = function3;
                }
                if (w.P()) {
                    w.Y(-336390569, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.CelebrationBackgroundComposable (HawkeyeLinkingConfirmationComposable.kt:227)");
                }
                d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI2, aVar2.e());
                z4.b(mVarA, i0VarF2, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar2.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                if (mAAssetType instanceof MAAssetType.MALottieAsset) {
                    mVarA2.s(1310966827);
                    o((MAAssetType.MALottieAsset) mAAssetType, eVar4, mVarA2, (i3 & 14) | ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE), 0);
                    mVarA2.q();
                } else if (mAAssetType instanceof MAAssetType.MAImageAsset) {
                    mVarA2.s(1985386844);
                    MAAssetComposableKt.MAAssetComposable(i3.f(eVar4, 0.0f, 1, (Object) null), (MAAssetType.MAImageAsset) mAAssetType, (String) null, (x2.h) null, mVarA2, (i3 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, 12);
                    mVarA2.q();
                } else {
                    mVarA2.s(1310974108);
                    o(null, eVar4, mVarA2, ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) | 6, 0);
                    mVarA2.q();
                }
                function2C.invoke(mVarA2, Integer.valueOf((i3 >> 9) & 14));
                q3.b(function1, (androidx.compose.ui.e) null, false, (f0.m) null, c.INSTANCE.d(), mVarA2, ((i3 >> 3) & 14) | 24576, 14);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                function4 = function2C;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function4 = function3;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xx.l
                    public final Object invoke(Object obj, Object obj2) {
                        return r.r(mAAssetType, function0, eVar3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function2;
                if (mVarA2.P(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    function2C = c.INSTANCE.c();
                } else {
                    function2C = function3;
                }
                if (w.P()) {
                    w.Y(-336390569, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.CelebrationBackgroundComposable (HawkeyeLinkingConfirmationComposable.kt:227)");
                }
                d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI3, aVar3.e());
                z4.b(mVarA, i0VarF3, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar3.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                if (mAAssetType instanceof MAAssetType.MALottieAsset) {
                    mVarA2.s(1310966827);
                    o((MAAssetType.MALottieAsset) mAAssetType, eVar4, mVarA2, (i3 & 14) | ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE), 0);
                    mVarA2.q();
                } else if (mAAssetType instanceof MAAssetType.MAImageAsset) {
                    mVarA2.s(1985386844);
                    MAAssetComposableKt.MAAssetComposable(i3.f(eVar4, 0.0f, 1, (Object) null), (MAAssetType.MAImageAsset) mAAssetType, (String) null, (x2.h) null, mVarA2, (i3 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, 12);
                    mVarA2.q();
                } else {
                    mVarA2.s(1310974108);
                    o(null, eVar4, mVarA2, ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) | 6, 0);
                    mVarA2.q();
                }
                function2C.invoke(mVarA2, Integer.valueOf((i3 >> 9) & 14));
                q3.b(function1, (androidx.compose.ui.e) null, false, (f0.m) null, c.INSTANCE.d(), mVarA2, ((i3 >> 3) & 14) | 24576, 14);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                function4 = function2C;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function4 = function3;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xx.l
                    public final Object invoke(Object obj, Object obj2) {
                        return r.r(mAAssetType, function0, eVar3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                function2C = c.INSTANCE.c();
            } else {
                function2C = function3;
            }
            if (w.P()) {
                w.Y(-336390569, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.CelebrationBackgroundComposable (HawkeyeLinkingConfirmationComposable.kt:227)");
            }
            d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVar4);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI4, aVar4.e());
            z4.b(mVarA, i0VarF4, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar4.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
            if (mAAssetType instanceof MAAssetType.MALottieAsset) {
                mVarA2.s(1310966827);
                o((MAAssetType.MALottieAsset) mAAssetType, eVar4, mVarA2, (i3 & 14) | ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE), 0);
                mVarA2.q();
            } else if (mAAssetType instanceof MAAssetType.MAImageAsset) {
                mVarA2.s(1985386844);
                MAAssetComposableKt.MAAssetComposable(i3.f(eVar4, 0.0f, 1, (Object) null), (MAAssetType.MAImageAsset) mAAssetType, (String) null, (x2.h) null, mVarA2, (i3 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, 12);
                mVarA2.q();
            } else {
                mVarA2.s(1310974108);
                o(null, eVar4, mVarA2, ((i3 >> 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) | 6, 0);
                mVarA2.q();
            }
            function2C.invoke(mVarA2, Integer.valueOf((i3 >> 9) & 14));
            q3.b(function1, (androidx.compose.ui.e) null, false, (f0.m) null, c.INSTANCE.d(), mVarA2, ((i3 >> 3) & 14) | 24576, 14);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            function4 = function2C;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            function4 = function3;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xx.l
                public final Object invoke(Object obj, Object obj2) {
                    return r.r(mAAssetType, function0, eVar3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(MAAssetType mAAssetType, Function0 function0, androidx.compose.ui.e eVar, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        q(mAAssetType, function0, eVar, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void s(MAAssetType mAAssetType, final androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        final MAAssetType mAAssetType2;
        n1.m mVarA = mVar.A(-1816437106);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(mAAssetType) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            if (w.P()) {
                w.Y(-1816437106, i3, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.ConfirmationAsset (HawkeyeLinkingConfirmationComposable.kt:209)");
            }
            androidx.compose.ui.e eVarH = i3.h(eVar, 0.0f, 1, (Object) null);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.b(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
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
            androidx.compose.ui.e eVarT = i3.t(eVar, x3.h.h(133), x3.h.h(246));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: xx.g
                    public final Object invoke(Object obj) {
                        return r.t((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mAAssetType2 = mAAssetType;
            MAAssetComposableKt.MAAssetComposable(u.e(eVarT, false, (Function1) objN), mAAssetType2, (String) null, x2.h.a.b(), mVarA, ((i3 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) | 3072, 4);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mAAssetType2 = mAAssetType;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xx.h
                public final Object invoke(Object obj, Object obj2) {
                    return r.u(mAAssetType2, eVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(MAAssetType mAAssetType, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        s(mAAssetType, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x0104  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:83:0x014a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0154  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void v(@NotNull final com.disney.wdpro.hawkeye.ui.link.confirmation.f.d dVar, @NotNull final MAAssetType mAAssetType, @Nullable final MAConsumeOnceEvent<FireworksGestureModel> mAConsumeOnceEvent, @NotNull final Function1<? super com.disney.wdpro.hawkeye.ui.link.confirmation.f.b, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        MAConsumeOnceEvent<FireworksGestureModel> mAConsumeOnceEvent2;
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        boolean z2;
        Object objN;
        Object objN2;
        Intrinsics.checkNotNullParameter(dVar, "uiState");
        Intrinsics.checkNotNullParameter(mAAssetType, "confirmationAsset");
        Intrinsics.checkNotNullParameter(function1, "actionCallback");
        n1.m mVarA = mVar.A(-1547340411);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            mAConsumeOnceEvent2 = mAConsumeOnceEvent;
            i3 |= mVarA.P(mAConsumeOnceEvent2) ? 256 : Uuid.SIZE_BITS;
        } else {
            mAConsumeOnceEvent2 = mAConsumeOnceEvent;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? ReaderJsonLexerKt.BATCH_SIZE : 8192;
            }
            i4 = i3;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(-1547340411, i4, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.HawkeyeLinkingConfirmation (HawkeyeLinkingConfirmationComposable.kt:64)");
                }
                if (dVar instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.a) {
                    mVarA.s(1066098369);
                    z2 = (i4 & 7168) == 2048;
                    objN2 = mVarA.N();
                    if (z2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: xx.d
                            public final Object invoke() {
                                return r.w(function1);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    q(null, (Function0) objN2, eVar3, null, mVarA, ((i4 >> 6) & 896) | 6, 8);
                    mVarA.q();
                } else {
                    if (dVar instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) {
                        mVarA.s(-935441124);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-935434124);
                    MAAssetType backgroundAsset = ((com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) dVar).getBackgroundAsset();
                    z2 = (i4 & 7168) == 2048;
                    objN = mVarA.N();
                    if (z2 || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: xx.i
                            public final Object invoke() {
                                return r.x(function1);
                            }
                        };
                        mVarA.G(objN);
                    }
                    final MAConsumeOnceEvent<FireworksGestureModel> mAConsumeOnceEvent3 = mAConsumeOnceEvent2;
                    q(backgroundAsset, (Function0) objN, eVar3, v.e(783695373, true, new Function2() { // from class: xx.j
                        public final Object invoke(Object obj, Object obj2) {
                            return r.y(mAConsumeOnceEvent3, dVar, mAAssetType, function1, eVar3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i4 >> 6) & 896) | 3072, 0);
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xx.k
                    public final Object invoke(Object obj, Object obj2) {
                        return r.z(dVar, mAAssetType, mAConsumeOnceEvent, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        eVar2 = eVar;
        i4 = i3;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(-1547340411, i4, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.HawkeyeLinkingConfirmation (HawkeyeLinkingConfirmationComposable.kt:64)");
            }
            if (dVar instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.a) {
                mVarA.s(1066098369);
                if ((i4 & 7168) == 2048) {
                }
                objN2 = mVarA.N();
                if (z2) {
                    objN2 = new Function0() { // from class: xx.d
                        public final Object invoke() {
                            return r.w(function1);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: xx.d
                        public final Object invoke() {
                            return r.w(function1);
                        }
                    };
                    mVarA.G(objN2);
                }
                q(null, (Function0) objN2, eVar3, null, mVarA, ((i4 >> 6) & 896) | 6, 8);
                mVarA.q();
            } else {
                if (dVar instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) {
                    mVarA.s(-935441124);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-935434124);
                MAAssetType backgroundAsset2 = ((com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) dVar).getBackgroundAsset();
                if ((i4 & 7168) == 2048) {
                }
                objN = mVarA.N();
                if (z2) {
                    objN = new Function0() { // from class: xx.i
                        public final Object invoke() {
                            return r.x(function1);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: xx.i
                        public final Object invoke() {
                            return r.x(function1);
                        }
                    };
                    mVarA.G(objN);
                }
                final MAConsumeOnceEvent mAConsumeOnceEvent4 = mAConsumeOnceEvent2;
                q(backgroundAsset2, (Function0) objN, eVar3, v.e(783695373, true, new Function2() { // from class: xx.j
                    public final Object invoke(Object obj, Object obj2) {
                        return r.y(mAConsumeOnceEvent4, dVar, mAAssetType, function1, eVar3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i4 >> 6) & 896) | 3072, 0);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xx.k
                public final Object invoke(Object obj, Object obj2) {
                    return r.z(dVar, mAAssetType, mAConsumeOnceEvent, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Function1 function1) {
        function1.invoke(com.disney.wdpro.hawkeye.ui.link.confirmation.f.b.a.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Function1 function1) {
        function1.invoke(com.disney.wdpro.hawkeye.ui.link.confirmation.f.b.a.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(MAConsumeOnceEvent mAConsumeOnceEvent, com.disney.wdpro.hawkeye.ui.link.confirmation.f.d dVar, MAAssetType mAAssetType, Function1 function1, androidx.compose.ui.e eVar, n1.m mVar, int i) {
        Unit unit;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(783695373, i, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.HawkeyeLinkingConfirmation.<anonymous> (HawkeyeLinkingConfirmationComposable.kt:75)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            FireworksGestureModel fireworksGestureModel = mAConsumeOnceEvent != null ? (FireworksGestureModel) mAConsumeOnceEvent.getPayloadIfNotHandled() : null;
            if (fireworksGestureModel == null) {
                mVar.s(104898901);
                mVar.q();
                unit = null;
            } else {
                mVar.s(104898902);
                MAAssetType assetType = fireworksGestureModel.getAssetType();
                if (assetType == null) {
                    mVar.s(-860573652);
                    mVar.q();
                    unit = null;
                } else {
                    mVar.s(-860573651);
                    MAAssetComposableKt.MAAssetComposable(i3.f(eVar, 0.0f, 1, (Object) null), assetType, fireworksGestureModel.getFireworksAccessibility(), (x2.h) null, mVar, 0, 8);
                    mVar.q();
                    unit = Unit.INSTANCE;
                }
                mVar.q();
            }
            if (unit == null) {
                mVar.s(105363468);
                com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState mediaState = (com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) dVar;
                com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState mediaState2 = (com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) (mediaState.getFireworkAsset() != null ? dVar : null);
                MAAssetType fireworkAsset = mediaState2 != null ? mediaState2.getFireworkAsset() : null;
                if (fireworkAsset == null) {
                    mVar.s(105363467);
                    mVar.q();
                } else {
                    mVar.s(105363468);
                    MAAssetComposableKt.MAAssetComposable(i3.f(eVar, 0.0f, 1, (Object) null), fireworkAsset, mediaState.getFireworksAccessibility(), (x2.h) null, mVar, 0, 8);
                    mVar.q();
                    Unit unit2 = Unit.INSTANCE;
                }
                mVar.q();
            } else {
                mVar.s(557572402);
                mVar.q();
            }
            A((com.disney.wdpro.hawkeye.ui.link.confirmation.f.d.MediaState) dVar, mAAssetType, function1, eVar, mVar, 0, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(com.disney.wdpro.hawkeye.ui.link.confirmation.f.d dVar, MAAssetType mAAssetType, MAConsumeOnceEvent mAConsumeOnceEvent, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        v(dVar, mAAssetType, mAConsumeOnceEvent, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
