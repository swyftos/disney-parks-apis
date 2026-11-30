package fx;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.h1;
import c1.j8;
import c1.k8;
import c1.oa;
import c1.u8;
import c1.v7;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.p;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.ma_loader.R;
import d0.w0;
import g3.g0;
import g3.u;
import gx.SettingsModalItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001ah\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "data", "", "n", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;Ln1/m;II)V", "", "title", "", "isChecked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "onCheckedChange", "isEnabled", "description", "isLoading", "s", "(Landroidx/compose/ui/e;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;ZLjava/lang/String;ZLn1/m;II)V", "z", "(Landroidx/compose/ui/e;ZZZLn1/m;I)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeSettingsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/ui/composables/HawkeyeSettingsComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,313:1\n113#2:314\n113#2:315\n113#2:408\n113#2:429\n113#2:430\n113#2:443\n113#2:518\n113#2:525\n113#2:526\n113#2:527\n113#2:532\n113#2:533\n1282#3,6:316\n1282#3,6:322\n1282#3,6:402\n1282#3,6:409\n1282#3,6:419\n1282#3,6:431\n1282#3,6:437\n1282#3,6:519\n99#4:328\n96#4,9:329\n106#4:428\n80#5,6:338\n87#5,3:353\n90#5,2:362\n80#5,6:375\n87#5,3:390\n90#5,2:399\n94#5:417\n94#5:427\n80#5,6:454\n87#5,3:469\n90#5,2:478\n80#5,6:491\n87#5,3:506\n90#5,2:515\n94#5:530\n94#5:536\n391#6,9:344\n400#6:364\n391#6,9:381\n400#6:401\n401#6,2:415\n401#6,2:425\n391#6,9:460\n400#6:480\n391#6,9:497\n400#6:517\n401#6,2:528\n401#6,2:534\n4360#7,6:356\n4360#7,6:393\n4360#7,6:472\n4360#7,6:509\n87#8:365\n84#8,9:366\n94#8:418\n87#8:481\n84#8,9:482\n94#8:531\n70#9:444\n67#9,9:445\n77#9:537\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/ui/composables/HawkeyeSettingsComposableKt\n*L\n59#1:314\n146#1:315\n177#1:408\n209#1:429\n213#1:430\n238#1:443\n71#1:518\n88#1:525\n101#1:526\n113#1:527\n119#1:532\n120#1:533\n147#1:316,6\n154#1:322,6\n162#1:402,6\n178#1:409,6\n193#1:419,6\n215#1:431,6\n237#1:437,6\n72#1:519,6\n144#1:328\n144#1:329,9\n144#1:428\n144#1:338,6\n144#1:353,3\n144#1:362,2\n157#1:375,6\n157#1:390,3\n157#1:399,2\n157#1:417\n144#1:427\n62#1:454,6\n62#1:469,3\n62#1:478,2\n63#1:491,6\n63#1:506,3\n63#1:515,2\n63#1:530\n62#1:536\n144#1:344,9\n144#1:364\n157#1:381,9\n157#1:401\n157#1:415,2\n144#1:425,2\n62#1:460,9\n62#1:480\n63#1:497,9\n63#1:517\n63#1:528,2\n62#1:534,2\n144#1:356,6\n157#1:393,6\n62#1:472,6\n63#1:509,6\n157#1:365\n157#1:366,9\n157#1:418\n63#1:481\n63#1:482,9\n63#1:531\n62#1:444\n62#1:445,9\n62#1:537\n*E\n"})
public final class n {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.e eVar, boolean z, boolean z2, boolean z3, int i, n1.m mVar, int i2) {
        z(eVar, z, z2, z3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void n(@Nullable androidx.compose.ui.e eVar, @Nullable final p.HawkeyeSettingsState hawkeyeSettingsState, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(267585217);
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
            i3 |= mVarA.changed(hawkeyeSettingsState) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            final androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(267585217, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.settings.ui.composables.HawkeyeSettingsComposable (HawkeyeSettingsComposable.kt:52)");
            }
            if (hawkeyeSettingsState == null) {
                if (w.P()) {
                    w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fx.a
                        public final Object invoke(Object obj, Object obj2) {
                            return n.o(eVar4, hawkeyeSettingsState, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float f = 16;
            eVar3 = eVar4;
            v7.c(f2.e.a(i3.f(eVar4, 0.0f, 1, (Object) null), o0.h.f(x3.h.h(f), x3.h.h(f), 0.0f, 0.0f, 12, (Object) null)), (x1) null, k0.d(4294967295L), 0L, (t) null, 0.0f, v.e(-779027203, true, new Function2() { // from class: fx.e
                public final Object invoke(Object obj, Object obj2) {
                    return n.p(eVar4, hawkeyeSettingsState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1573248, 58);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 != null) {
            w3VarC2.a(new Function2() { // from class: fx.f
                public final Object invoke(Object obj, Object obj2) {
                    return n.r(eVar3, hawkeyeSettingsState, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.e eVar, p.HawkeyeSettingsState hawkeyeSettingsState, int i, int i2, n1.m mVar, int i3) {
        n(eVar, hawkeyeSettingsState, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.e eVar, p.HawkeyeSettingsState hawkeyeSettingsState, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-779027203, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.settings.ui.composables.HawkeyeSettingsComposable.<anonymous> (HawkeyeSettingsComposable.kt:61)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarI = q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA, d0VarI, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarI = l2.i(eVar, l2.d(0, mVar, 0, 1), false, (w0) null, false, 14, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarI);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 16;
            androidx.compose.ui.e eVarN = p2.n(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(f));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: fx.g
                    public final Object invoke(Object obj) {
                        return n.q((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF2 = u.f(eVarN, false, (Function1) objN, 1, (Object) null);
            String text = hawkeyeSettingsState.getTitle().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, eVarF2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar, 0, 0, 65020);
            h1.b((androidx.compose.ui.e) null, 0L, 0.0f, 0.0f, mVar, 0, 15);
            oa.l(hawkeyeSettingsState.getDescription().getText(), p2.o(aVar, x3.h.h(f), x3.h.h(20)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar, 48, 0, 65532);
            n1.m mVar2 = mVar;
            mVar2.s(1802497254);
            for (SettingsModalItem settingsModalItem : hawkeyeSettingsState.d()) {
                mVar2.R(1802501545, Integer.valueOf(settingsModalItem.hashCode()));
                h1.b(p2.p(androidx.compose.ui.e.a, x3.h.h(f), 0.0f, 2, (Object) null), 0L, 0.0f, 0.0f, mVar2, 6, 14);
                String text2 = settingsModalItem.getTitle().getText();
                TextWithAccessibility description = settingsModalItem.getDescription();
                s(null, text2, settingsModalItem.getIsChecked(), settingsModalItem.b(), settingsModalItem.getIsEnabled(), description != null ? description.getText() : null, settingsModalItem.getIsLoading(), mVar, 0, 1);
                mVar2 = mVar;
                mVar2.W();
            }
            mVar2.q();
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            l3.a(i3.i(aVar4, x3.h.h(80)), mVar2, 6);
            mVar2.i();
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(i3.h(i3.i(p2.q(wVar.h(aVar4, b2.e.a.b()), x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(24)), x3.h.h(44)), 0.0f, 1, (Object) null), MAHyperionButtonType.PRIMARY.INSTANCE, hawkeyeSettingsState.b(), true, (MAHyperionButtonConfiguration) null, hawkeyeSettingsState.getCloseCta().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(hawkeyeSettingsState.getCloseCta().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVar, (MAHyperionButtonType.PRIMARY.$stable << 3) | 3072 | (MAHyperionButtonTextContentConfiguration.$stable << 18), 912);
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
    public static final Unit q(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.e eVar, p.HawkeyeSettingsState hawkeyeSettingsState, int i, int i2, n1.m mVar, int i3) {
        n(eVar, hawkeyeSettingsState, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void s(androidx.compose.ui.e eVar, final String str, final boolean z, final Function1<? super Boolean, Unit> function1, final boolean z2, String str2, final boolean z3, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        String str3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final String str4;
        androidx.compose.ui.e eVar4;
        n1.m mVarA = mVar.A(1057147362);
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
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.t(z) ? 256 : Uuid.SIZE_BITS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.t(z2) ? ReaderJsonLexerKt.BATCH_SIZE : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= 196608;
            str3 = str2;
        } else {
            str3 = str2;
            if ((i & 196608) == 0) {
                i3 |= mVarA.changed(str3) ? 131072 : 65536;
            }
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.t(z3) ? 1048576 : 524288;
        }
        if (mVarA.e((i3 & 599187) != 599186, i3 & 1)) {
            androidx.compose.ui.e eVar5 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            final String str5 = i5 != 0 ? null : str3;
            if (w.P()) {
                w.Y(1057147362, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.settings.ui.composables.MAHawkeyeSettingsItem (HawkeyeSettingsComposable.kt:142)");
            }
            androidx.compose.ui.e eVarN = p2.n(eVar5, x3.h.h(16));
            int i6 = i3 & 896;
            boolean z4 = ((458752 & i3) == 131072) | ((i3 & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) == 32) | (i6 == 256);
            Object objN = mVarA.N();
            if (z4 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: fx.h
                    public final Object invoke(Object obj) {
                        return n.t(str5, str, z, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = u.e(eVarN, true, (Function1) objN);
            boolean z5 = ((i3 & 7168) == 2048) | (i6 == 256);
            Object objN2 = mVarA.N();
            if (z5 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: fx.i
                    public final Object invoke() {
                        return n.u(function1, z);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarE, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarI = aVar.i();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarJ);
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
            z4.b(mVarA2, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVar6 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD = f3.d(g3Var, eVar6, 1.0f, false, 2, (Object) null);
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarD);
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
            z4.b(mVarA3, eVarE3, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            Object objN3 = mVarA.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: fx.j
                    public final Object invoke(Object obj) {
                        return n.v((g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarC = u.c(eVar6, (Function1) objN3);
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            int i7 = i3 >> 3;
            androidx.compose.ui.e eVar7 = eVar5;
            String str6 = str5;
            int i8 = i3;
            oa.l(str, eVarC, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, x3.w.i(24), 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, i7 & 14, 6, 64508);
            mVar2 = mVarA;
            if (str6 == null) {
                mVar2.s(101988131);
                mVar2.q();
                eVar4 = eVar6;
            } else {
                mVar2.s(101988132);
                androidx.compose.ui.e eVarR = p2.r(eVar6, 0.0f, x3.h.h(2), 0.0f, 0.0f, 13, (Object) null);
                eVar4 = eVar6;
                Object objN4 = mVar2.N();
                if (objN4 == aVar3.a()) {
                    objN4 = new Function1() { // from class: fx.k
                        public final Object invoke(Object obj) {
                            return n.w((g0) obj);
                        }
                    };
                    mVar2.G(objN4);
                }
                oa.l(str6, u.c(eVarR, (Function1) objN4), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, x3.w.i(21), 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 0, 6, 64508);
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            androidx.compose.ui.e eVarC2 = g3Var.c(eVar4);
            Object objN5 = mVar2.N();
            if (objN5 == aVar3.a()) {
                objN5 = new Function1() { // from class: fx.l
                    public final Object invoke(Object obj) {
                        return n.x((g0) obj);
                    }
                };
                mVar2.G(objN5);
            }
            z(u.c(eVarC2, (Function1) objN5), z3, z, z2, mVar2, ((i8 >> 15) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) | i6 | (i7 & 7168));
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar7;
            str4 = str6;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            str4 = str3;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: fx.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.y(eVar3, str, z, function1, z2, str4, z3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, String str2, boolean z, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        if (str != null && str.length() != 0) {
            str2 = str2 + " " + str;
        }
        g3.d0.f0(g0Var, str2);
        g3.d0.v0(g0Var, z ? "On" : "Off");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.ui.e eVar, String str, boolean z, Function1 function1, boolean z2, String str2, boolean z3, int i, int i2, n1.m mVar, int i3) {
        s(eVar, str, z, function1, z2, str2, z3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void z(final androidx.compose.ui.e eVar, final boolean z, final boolean z2, final boolean z3, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(1448519054);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z2) ? 256 : Uuid.SIZE_BITS;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.t(z3) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(1448519054, i2, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.settings.ui.composables.MALoaderSwitch (HawkeyeSettingsComposable.kt:207)");
            }
            float fH = x3.h.h(30);
            if (z) {
                mVarA.s(1294891938);
                androidx.compose.ui.e eVarR = i3.r(p2.r(eVar, x3.h.h(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), fH);
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: fx.b
                        public final Object invoke(Object obj) {
                            return n.A((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                MAAssetComposableKt.MAAssetComposable(u.c(eVarR, (Function1) objN), new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), "Loading", (x2.h) null, mVarA, 384, 8);
                mVarA.q();
            } else {
                mVarA.s(1295316607);
                j8 j8VarA = k8.a.a(k0.d(4294901758L), k0.d(4278221244L), 1.0f, k0.d(4294901758L), k0.d(4286156441L), 1.0f, 0L, 0L, 0L, 0L, mVarA, 224694, k8.b, 960);
                androidx.compose.ui.e eVarI = i3.i(eVar, fH);
                Object objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: fx.c
                        public final Object invoke(Object obj) {
                            return n.B((g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                u8.i(z2, (Function1) null, p2.r(u.c(eVarI, (Function1) objN2), x3.h.h(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), z3, (f0.m) null, j8VarA, mVarA, ((i2 >> 6) & 14) | 48 | (i2 & 7168), 16);
                mVarA = mVarA;
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: fx.d
                public final Object invoke(Object obj, Object obj2) {
                    return n.C(eVar, z, z2, z3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
