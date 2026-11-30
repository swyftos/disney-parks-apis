package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.w2;
import c1.b3;
import c1.b4;
import c1.g6;
import c1.o2;
import c1.oa;
import c1.qa;
import c1.s6;
import c1.z3;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.semantics.MAComposeSemanticsConstants;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.x2;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.m2;
import p0.n2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000e\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0017\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\u000e\u0010\u0019\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionMenuConfig;", "config", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "menuItemSelectionListener", "MAGenieIntroDateSelectionComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionMenuConfig;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Lkotlin/Function0;", "innerTextField", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDecorationModel;", MMEConstants.ML_MODEL, "MAGenieIntroDecorationBox", "(Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDecorationModel;Ln1/m;I)V", "item", "", "isSelected", "onClickAction", "enabled", "MAGenieIntroMenuItemComposable", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLkotlin/jvm/functions/Function0;ZLn1/m;II)V", "MAGenieIntroDateSelectionComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionMenuConfig;Ln1/m;I)V", "isMenuExpanded", "Lh2/k;", "size", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroDateSelectionComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroDateSelectionComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 15 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1282#2,6:296\n1282#2,6:302\n1282#2,6:312\n1282#2,6:318\n1282#2,6:411\n1282#2,6:417\n1282#2,6:424\n1282#2,6:436\n1282#2,6:442\n1282#2,6:448\n1282#2,6:466\n1282#2,6:473\n1282#2,6:482\n113#3:308\n113#3:309\n113#3:310\n113#3:311\n113#3:324\n113#3:362\n113#3:400\n113#3:405\n113#3:406\n113#3:423\n113#3:454\n113#3:459\n113#3:460\n188#3:462\n113#3:480\n113#3:481\n99#4:325\n96#4,9:326\n106#4:410\n80#5,6:335\n87#5,3:350\n90#5,2:359\n80#5,6:373\n87#5,3:388\n90#5,2:397\n94#5:403\n94#5:409\n391#6,9:341\n400#6:361\n391#6,9:379\n400#6:399\n401#6,2:401\n401#6,2:407\n4360#7,6:353\n4360#7,6:391\n87#8:363\n84#8,9:364\n94#8:404\n85#9:430\n117#9,2:431\n85#9:433\n117#9,2:434\n75#10:455\n57#11:456\n60#12:457\n53#12,3:463\n22#13:458\n55#14:461\n1869#15:472\n1870#15:479\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroDateSelectionComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionComposableKt\n*L\n77#1:296,6\n81#1:302,6\n104#1:312,6\n112#1:318,6\n246#1:411,6\n252#1:417,6\n291#1:424,6\n119#1:436,6\n122#1:442,6\n125#1:448,6\n162#1:466,6\n168#1:473,6\n279#1:482,6\n88#1:308\n89#1:309\n98#1:310\n99#1:311\n197#1:324\n203#1:362\n208#1:400\n223#1:405\n235#1:406\n263#1:423\n147#1:454\n155#1:459\n163#1:460\n163#1:462\n277#1:480\n278#1:481\n195#1:325\n195#1:326,9\n195#1:410\n195#1:335,6\n195#1:350,3\n195#1:359,2\n201#1:373,6\n201#1:388,3\n201#1:397,2\n201#1:403\n195#1:409\n195#1:341,9\n195#1:361\n201#1:379,9\n201#1:399\n201#1:401,2\n195#1:407,2\n195#1:353,6\n201#1:391,6\n201#1:363\n201#1:364,9\n201#1:404\n77#1:430\n77#1:431,2\n81#1:433\n81#1:434,2\n151#1:455\n152#1:456\n152#1:457\n163#1:463,3\n152#1:458\n163#1:461\n166#1:472\n166#1:479\n*E\n"})
public final class MAGenieIntroDateSelectionComposableKt {
    public static final void MAGenieIntroDateSelectionComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, @NotNull final Function1<? super TextWithAccessibility, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        String text;
        Intrinsics.checkNotNullParameter(mAGenieIntroDateSelectionMenuConfig, "config");
        Intrinsics.checkNotNullParameter(function1, "menuItemSelectionListener");
        n1.m mVarA = mVar.A(-1061259181);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAGenieIntroDateSelectionMenuConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1061259181, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposable (MAGenieIntroDateSelectionComposable.kt:73)");
            }
            final TextWithAccessibility selectedItem = mAGenieIntroDateSelectionMenuConfig.getSelectedItem();
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.i(h2.k.c(h2.k.b.b()), (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            final n1.b2 b2Var2 = (n1.b2) objN2;
            final String label = mAGenieIntroDateSelectionMenuConfig.getLabel();
            if (selectedItem == null || (text = selectedItem.getText()) == null) {
                text = "";
            }
            float fH = x3.h.h(MAGenieIntroDateSelectionComposable$lambda$1(b2Var) ? 0 : 3);
            final float fH2 = x3.h.h(1);
            float f = 3;
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.m.j(i3.h(eVar4, 0.0f, 1, (Object) null), fH2, new androidx.compose.ui.graphics.y1(MAHyperionColors.INSTANCE.getCoolGrey().getColor600-0d7_KjU(), (DefaultConstructorMarker) null), o0.h.e(x3.h.h(f), x3.h.h(f), fH, fH));
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.e0
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$6$0(b2Var, (g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarJ, true, (Function1) objN3);
            boolean zMAGenieIntroDateSelectionComposable$lambda$1 = MAGenieIntroDateSelectionComposable$lambda$1(b2Var);
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.f0
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$7$0(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN4);
            }
            final String str = text;
            b3.j(zMAGenieIntroDateSelectionComposable$lambda$1, (Function1) objN4, eVarE, v1.v.e(896950249, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.g0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8(str, label, b2Var2, selectedItem, mAGenieIntroDateSelectionMenuConfig, fH2, b2Var, function1, (o2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 3120, 0);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.h0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$9(eVar3, mAGenieIntroDateSelectionMenuConfig, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MAGenieIntroDateSelectionComposable$lambda$1(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void MAGenieIntroDateSelectionComposable$lambda$2(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final long MAGenieIntroDateSelectionComposable$lambda$4(n1.b2<h2.k> b2Var) {
        return ((h2.k) b2Var.getValue()).o();
    }

    private static final void MAGenieIntroDateSelectionComposable$lambda$5(n1.b2<h2.k> b2Var, long j) {
        b2Var.setValue(h2.k.c(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$6$0(n1.b2 b2Var, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v0(g0Var, MAGenieIntroDateSelectionComposable$lambda$1(b2Var) ? MAComposeSemanticsConstants.EXPANDED_STATE_DESCRIPTION : MAComposeSemanticsConstants.COLLAPSED_STATE_DESCRIPTION);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$7$0(n1.b2 b2Var, boolean z) {
        MAGenieIntroDateSelectionComposable$lambda$2(b2Var, !MAGenieIntroDateSelectionComposable$lambda$1(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8(final String str, final String str2, final n1.b2 b2Var, final TextWithAccessibility textWithAccessibility, final MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, final float f, final n1.b2 b2Var2, final Function1 function1, o2 o2Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(o2Var, "$this$ExposedDropdownMenuBox");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(896950249, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposable.<anonymous> (MAGenieIntroDateSelectionComposable.kt:116)");
            }
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.x
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$0$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function2 = (Function1) objN;
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.y
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$1$0(b2Var, (x2.r) obj);
                    }
                };
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(eVarH, (Function1) objN2);
            boolean zChanged = mVar.changed(str2) | mVar.changed(str);
            Object objN3 = mVar.N();
            if (zChanged || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.z
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$2$0(str2, str, (g3.g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            p0.s.h(str, function2, g3.u.c(eVarA, (Function1) objN3), false, true, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), (n2) null, (m2) null, false, 0, 0, (o3.e1) null, (Function1) null, (f0.m) null, (androidx.compose.ui.graphics.a0) null, v1.v.e(-593177434, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.a0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$3(textWithAccessibility, str2, mAGenieIntroDateSelectionMenuConfig, (Function2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 24624, 196608, 32712);
            n1.h0.c(g6.f().d((Object) null), v1.v.e(353273001, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.c0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$4(f, b2Var, b2Var2, mAGenieIntroDateSelectionMenuConfig, textWithAccessibility, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$1$0(n1.b2 b2Var, x2.r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "it");
        MAGenieIntroDateSelectionComposable$lambda$5(b2Var, x3.s.d(rVar.a()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$2$0(String str, String str2, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str + ", " + str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$3(TextWithAccessibility textWithAccessibility, String str, MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, Function2 function2, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(function2, "innerTextField");
        if ((i & 6) == 0) {
            i |= mVar.P(function2) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-593177434, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposable.<anonymous>.<anonymous> (MAGenieIntroDateSelectionComposable.kt:134)");
            }
            MAGenieIntroDecorationBox(function2, new MAGenieIntroDecorationModel(textWithAccessibility, str, mAGenieIntroDateSelectionMenuConfig.getTrailingIconAsset()), mVar, i & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$4(final float f, final n1.b2 b2Var, final n1.b2 b2Var2, final MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, final TextWithAccessibility textWithAccessibility, final Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(353273001, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposable.<anonymous>.<anonymous> (MAGenieIntroDateSelectionComposable.kt:146)");
            }
            b4.b((c1.l0) null, (qa) null, s6.b(z3.a.b(mVar, z3.b), (o0.a) null, o0.h.d(x3.h.h(0)), (o0.a) null, 5, (Object) null), v1.v.e(2043379069, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.d0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$4$0(f, b2Var, b2Var2, mAGenieIntroDateSelectionMenuConfig, textWithAccessibility, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 3072, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$4$0(float f, n1.b2 b2Var, final n1.b2 b2Var2, final MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, final TextWithAccessibility textWithAccessibility, final Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2043379069, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroDateSelectionComposable.kt:147)");
            }
            float f2 = 0;
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.m.j(p2.n(i3.w(androidx.compose.ui.e.a, ((x3.d) mVar.l(androidx.compose.ui.platform.g1.f())).w0(Float.intBitsToFloat((int) (MAGenieIntroDateSelectionComposable$lambda$4(b2Var) >> 32)))), x3.h.h(f2)), f, new androidx.compose.ui.graphics.y1(MAHyperionColors.INSTANCE.getCoolGrey().getColor600-0d7_KjU(), (DefaultConstructorMarker) null), androidx.compose.ui.graphics.q1.a());
            boolean zMAGenieIntroDateSelectionComposable$lambda$1 = MAGenieIntroDateSelectionComposable$lambda$1(b2Var2);
            long jB = x3.j.b((((long) Float.floatToRawIntBits(x3.h.h(f2))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(x3.h.h(-f)))));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.j0
                    public final Object invoke() {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$4$0$1$0(b2Var2);
                    }
                };
                mVar.G(objN);
            }
            c1.y.d(zMAGenieIntroDateSelectionComposable$lambda$1, (Function0) objN, eVarJ, jB, (w2) null, (androidx.compose.ui.window.r) null, v1.v.e(668144426, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.k0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$4$0$2(mAGenieIntroDateSelectionMenuConfig, textWithAccessibility, function1, b2Var2, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 1575984, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$4$0$1$0(n1.b2 b2Var) {
        MAGenieIntroDateSelectionComposable$lambda$2(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$4$0$2(MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, TextWithAccessibility textWithAccessibility, final Function1 function1, final n1.b2 b2Var, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$DropdownMenu");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(668144426, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroDateSelectionComposable.kt:165)");
            }
            for (final TextWithAccessibility textWithAccessibility2 : mAGenieIntroDateSelectionMenuConfig.getDateMenuItems()) {
                boolean zAreEqual = Intrinsics.areEqual(textWithAccessibility2, textWithAccessibility);
                boolean zChanged = mVar.changed(function1) | mVar.P(textWithAccessibility2);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.q
                        public final Object invoke() {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable$lambda$8$4$0$2$0$0$0(function1, textWithAccessibility2, b2Var);
                        }
                    };
                    mVar.G(objN);
                }
                MAGenieIntroMenuItemComposable(textWithAccessibility2, zAreEqual, (Function0) objN, false, mVar, 0, 8);
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$8$4$0$2$0$0$0(Function1 function1, TextWithAccessibility textWithAccessibility, n1.b2 b2Var) {
        function1.invoke(textWithAccessibility);
        MAGenieIntroDateSelectionComposable$lambda$2(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposable$lambda$9(androidx.compose.ui.e eVar, MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroDateSelectionComposable(eVar, mAGenieIntroDateSelectionMenuConfig, function1, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAGenieIntroDateSelectionComposablePreview(@NotNull MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, @Nullable n1.m mVar, final int i) {
        int i2;
        final MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig2;
        Intrinsics.checkNotNullParameter(mAGenieIntroDateSelectionMenuConfig, "config");
        n1.m mVarA = mVar.A(1897475667);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAGenieIntroDateSelectionMenuConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1897475667, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionComposablePreview (MAGenieIntroDateSelectionComposable.kt:287)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.r
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposablePreview$lambda$0$0((TextWithAccessibility) obj);
                    }
                };
                mVarA.G(objN);
            }
            mAGenieIntroDateSelectionMenuConfig2 = mAGenieIntroDateSelectionMenuConfig;
            MAGenieIntroDateSelectionComposable(null, mAGenieIntroDateSelectionMenuConfig2, (Function1) objN, mVarA, ((i2 << 3) & 112) | 384, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mAGenieIntroDateSelectionMenuConfig2 = mAGenieIntroDateSelectionMenuConfig;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.s
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposablePreview$lambda$1(mAGenieIntroDateSelectionMenuConfig2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposablePreview$lambda$0$0(TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionComposablePreview$lambda$1(MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig, int i, n1.m mVar, int i2) {
        MAGenieIntroDateSelectionComposablePreview(mAGenieIntroDateSelectionMenuConfig, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void MAGenieIntroDecorationBox(final Function2<? super n1.m, ? super Integer, Unit> function2, final MAGenieIntroDecorationModel mAGenieIntroDecorationModel, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        int i3;
        androidx.compose.ui.e eVar;
        f3 f3Var;
        n1.m mVarA = mVar.A(568484192);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.P(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mAGenieIntroDecorationModel) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(568484192, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDecorationBox (MAGenieIntroDateSelectionComposable.kt:193)");
            }
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = p2.r(eVar2, x3.h.h(16), 0.0f, x3.h.h(10), 0.0f, 10, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarB = c3.b(eVarJ, aVar.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            f3 f3Var2 = g3.a;
            if (mAGenieIntroDecorationModel.getSelectedItem() != null) {
                mVarA.s(-1118782386);
                androidx.compose.ui.e eVarD = f3.d(f3Var2, p2.r(eVar2, 0.0f, 0.0f, 0.0f, x3.h.h(8), 7, (Object) null), 1.0f, false, 2, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.k(), mVarA, 0);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarD);
                Function0 function0A2 = aVar2.a();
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
                z4.b(mVarA3, d0VarA, aVar2.e());
                z4.b(mVarA3, i0VarF2, aVar2.g());
                Function2 function2B2 = aVar2.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar2.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                eVar = eVar2;
                mVar2 = mVarA;
                f3Var = f3Var2;
                i3 = 18;
                oa.l(mAGenieIntroDecorationModel.getLabel(), p2.r(eVar2, 0.0f, x3.h.h(9), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 12, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 48, 0, 65532);
                function2.invoke(mVar2, Integer.valueOf(i2 & 14));
                mVar2.i();
                mVar2.q();
            } else {
                i3 = 18;
                eVar = eVar2;
                f3Var = f3Var2;
                mVarA.s(-1118153458);
                mVar2 = mVarA;
                oa.l(mAGenieIntroDecorationModel.getLabel(), f3.d(f3Var2, f3Var.b(p2.p(eVar, 0.0f, x3.h.h(17), 1, (Object) null), aVar.i()), 1.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 0, 0, 65532);
                mVar2.q();
            }
            MAAssetComposableKt.MAAssetComposable(f3Var.b(i3.r(eVar, x3.h.h(i3)), aVar.i()), mAGenieIntroDecorationModel.getTrailingIconAsset(), (String) null, (x2.h) null, mVar2, 0, 12);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.b0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroDecorationBox$lambda$1(function2, mAGenieIntroDecorationModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDecorationBox$lambda$1(Function2 function2, MAGenieIntroDecorationModel mAGenieIntroDecorationModel, int i, n1.m mVar, int i2) {
        MAGenieIntroDecorationBox(function2, mAGenieIntroDecorationModel, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0117  */
    /* JADX WARN: Code duplicated, block: B:81:0x011e  */
    /* JADX WARN: Code duplicated, block: B:84:0x012a  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    private static final void MAGenieIntroMenuItemComposable(final TextWithAccessibility textWithAccessibility, boolean z, Function0<Unit> function0, boolean z2, n1.m mVar, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        Function0<Unit> function1;
        int i5;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        final boolean z6;
        final Function0<Unit> function2;
        final boolean z7;
        w3 w3VarC;
        final boolean z8;
        Function0<Unit> function3;
        final boolean z9;
        boolean z10;
        boolean z11;
        boolean zP;
        Object objN;
        Object objN2;
        n1.m mVarA = mVar.A(-239914499);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                z3 = z;
                i3 |= mVarA.t(z3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function1 = function0;
                    if (mVarA.P(function1)) {
                        i5 = 256;
                    } else {
                        i5 = Gestures.TYPE_LONG_PRESS;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z4 = z2;
                        if (mVarA.t(z4)) {
                            i7 = 2048;
                        } else {
                            i7 = Defaults.RESPONSE_BODY_LIMIT;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i3 & 1)) {
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function3 = (Function0) objN2;
                        } else {
                            function3 = function1;
                        }
                        if (i6 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                        }
                        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                        if ((i3 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i3 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zP = z11 | z10 | mVarA.P(textWithAccessibility);
                        objN = mVarA.N();
                        if (zP || objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                                public final Object invoke(Object obj) {
                                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        c1.y.e(function3, g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        z6 = z8;
                        function2 = function3;
                        z7 = z9;
                    } else {
                        mVarA.n();
                        z6 = z3;
                        function2 = function1;
                        z7 = z4;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                            public final Object invoke(Object obj, Object obj2) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                z4 = z2;
                if ((i3 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function3 = (Function0) objN2;
                    } else {
                        function3 = function1;
                    }
                    if (i6 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                    }
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i3 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zP = z11 | z10 | mVarA.P(textWithAccessibility);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    c1.y.e(function3, g3.u.f(aVar2, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z6 = z8;
                    function2 = function3;
                    z7 = z9;
                } else {
                    mVarA.n();
                    z6 = z3;
                    function2 = function1;
                    z7 = z4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                        public final Object invoke(Object obj, Object obj2) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function1 = function0;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function3 = (Function0) objN2;
                    } else {
                        function3 = function1;
                    }
                    if (i6 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                    }
                    androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i3 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zP = z11 | z10 | mVarA.P(textWithAccessibility);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    c1.y.e(function3, g3.u.f(aVar3, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z6 = z8;
                    function2 = function3;
                    z7 = z9;
                } else {
                    mVarA.n();
                    z6 = z3;
                    function2 = function1;
                    z7 = z4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                        public final Object invoke(Object obj, Object obj2) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                if (i8 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function3 = (Function0) objN2;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                }
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i3 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zP = z11 | z10 | mVarA.P(textWithAccessibility);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                        public final Object invoke(Object obj) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                        public final Object invoke(Object obj) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                c1.y.e(function3, g3.u.f(aVar4, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z6 = z8;
                function2 = function3;
                z7 = z9;
            } else {
                mVarA.n();
                z6 = z3;
                function2 = function1;
                z7 = z4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z3 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                if (mVarA.P(function1)) {
                    i5 = 256;
                } else {
                    i5 = Gestures.TYPE_LONG_PRESS;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function3 = (Function0) objN2;
                    } else {
                        function3 = function1;
                    }
                    if (i6 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                    }
                    androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i3 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zP = z11 | z10 | mVarA.P(textWithAccessibility);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    c1.y.e(function3, g3.u.f(aVar5, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z6 = z8;
                    function2 = function3;
                    z7 = z9;
                } else {
                    mVarA.n();
                    z6 = z3;
                    function2 = function1;
                    z7 = z4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                        public final Object invoke(Object obj, Object obj2) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                if (i8 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function3 = (Function0) objN2;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                }
                androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i3 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zP = z11 | z10 | mVarA.P(textWithAccessibility);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                        public final Object invoke(Object obj) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                        public final Object invoke(Object obj) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                c1.y.e(function3, g3.u.f(aVar6, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z6 = z8;
                function2 = function3;
                z7 = z9;
            } else {
                mVarA.n();
                z6 = z3;
                function2 = function1;
                z7 = z4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (mVarA.t(z4)) {
                    i7 = 2048;
                } else {
                    i7 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                if (i8 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function3 = (Function0) objN2;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
                }
                androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i3 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zP = z11 | z10 | mVarA.P(textWithAccessibility);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                        public final Object invoke(Object obj) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                        public final Object invoke(Object obj) {
                            return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                c1.y.e(function3, g3.u.f(aVar7, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z6 = z8;
                function2 = function3;
                z7 = z9;
            } else {
                mVarA.n();
                z6 = z3;
                function2 = function1;
                z7 = z4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i3 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i3 & 1)) {
            if (i8 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN2);
                }
                function3 = (Function0) objN2;
            } else {
                function3 = function1;
            }
            if (i6 != 0) {
                z9 = true;
            } else {
                z9 = z4;
            }
            if (n1.w.P()) {
                n1.w.Y(-239914499, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable (MAGenieIntroDateSelectionComposable.kt:247)");
            }
            androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
            if ((i3 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i3 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            zP = z11 | z10 | mVarA.P(textWithAccessibility);
            objN = mVarA.N();
            if (zP) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$1$0(z9, z8, textWithAccessibility, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            c1.y.e(function3, g3.u.f(aVar8, false, (Function1) objN, 1, (Object) null), z9, p2.e(x3.h.h(0)), (f0.m) null, v1.v.e(1545238202, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2(textWithAccessibility, z8, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 199680 | ((i3 >> 3) & 896), 16);
            if (n1.w.P()) {
                n1.w.X();
            }
            z6 = z8;
            function2 = function3;
            z7 = z9;
        } else {
            mVarA.n();
            z6 = z3;
            function2 = function1;
            z7 = z4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$3(textWithAccessibility, z6, function2, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuItemComposable$lambda$1$0(boolean z, boolean z2, TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        if (z) {
            g3.d0.r0(g0Var, z2);
            g3.d0.q0(g0Var, g3.j.b.a());
        }
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        g3.d0.B(g0Var, MAComposeSemanticsConstants.SELECT_CLICK_LABEL, (Function0) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuItemComposable$lambda$2(TextWithAccessibility textWithAccessibility, boolean z, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$DropdownMenuItem");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1545238202, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemComposable.<anonymous> (MAGenieIntroDateSelectionComposable.kt:264)");
            }
            String text = textWithAccessibility.getText();
            j3.g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, z ? androidx.compose.ui.graphics.i0.b.k() : MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null);
            androidx.compose.ui.e eVarP = p2.p(p2.p(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), z ? MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU() : androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(16), 0.0f, 2, (Object) null), 0.0f, x3.h.h(12), 1, (Object) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.i0
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionComposableKt.MAGenieIntroMenuItemComposable$lambda$2$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(text, g3.u.c(eVarP, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuItemComposable$lambda$2$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuItemComposable$lambda$3(TextWithAccessibility textWithAccessibility, boolean z, Function0 function0, boolean z2, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroMenuItemComposable(textWithAccessibility, z, function0, z2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
