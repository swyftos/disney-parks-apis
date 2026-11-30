package com.disney.wdpro.ma.orion.compose.ui.party.screen;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import d0.w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$EmptyPartyScreen;", "data", "", "MAUnableToContinueScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$EmptyPartyScreen;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "Message", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "PreviewMAUnableToContinueScreenComposable", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAUnableToContinueScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAUnableToContinueScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MAUnableToContinueScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,92:1\n1282#2,6:93\n1282#2,6:100\n113#3:99\n113#3:106\n*S KotlinDebug\n*F\n+ 1 MAUnableToContinueScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MAUnableToContinueScreenComposableKt\n*L\n39#1:93,6\n61#1:100,6\n59#1:99\n43#1:106\n*E\n"})
public final class MAUnableToContinueScreenComposableKt {
    public static final void MAUnableToContinueScreenComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAModifyYourPartyScreen.EmptyPartyScreen emptyPartyScreen, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(emptyPartyScreen, "data");
        n1.m mVarA = mVar.A(-114041330);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(emptyPartyScreen) : mVarA.P(emptyPartyScreen) ? 32 : 16;
        }
        boolean z = false;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            final androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-114041330, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAUnableToContinueScreenComposable (MAUnableToContinueScreenComposable.kt:32)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.f(eVar4, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
            b2.e.b bVarG = b2.e.a.g();
            boolean z2 = (i3 & 14) == 4;
            if ((i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(emptyPartyScreen))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objN = mVarA.N();
            if (z3 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.g0
                    public final Object invoke(Object obj) {
                        return MAUnableToContinueScreenComposableKt.MAUnableToContinueScreenComposable$lambda$0$0(emptyPartyScreen, eVar4, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            eVar3 = eVar4;
            LazyDslKt.LazyColumn(eVarD, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, bVarG, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 196608, 478);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.h0
                public final Object invoke(Object obj, Object obj2) {
                    return MAUnableToContinueScreenComposableKt.MAUnableToContinueScreenComposable$lambda$1(eVar3, emptyPartyScreen, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAUnableToContinueScreenComposable$lambda$0$0(final MAModifyYourPartyScreen.EmptyPartyScreen emptyPartyScreen, final androidx.compose.ui.e eVar, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(377219289, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.e0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAUnableToContinueScreenComposableKt.MAUnableToContinueScreenComposable$lambda$0$0$0(eVar, emptyPartyScreen, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.items$default(lazyListScope, emptyPartyScreen.getMessages().size(), (Function1) null, (Function1) null, v1.v.c(342157744, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.f0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MAUnableToContinueScreenComposableKt.MAUnableToContinueScreenComposable$lambda$0$0$1(emptyPartyScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAUnableToContinueScreenComposable$lambda$0$0$0(androidx.compose.ui.e eVar, MAModifyYourPartyScreen.EmptyPartyScreen emptyPartyScreen, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(377219289, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAUnableToContinueScreenComposable.<anonymous>.<anonymous>.<anonymous> (MAUnableToContinueScreenComposable.kt:40)");
            }
            MAAssetComposableKt.MAAssetComposable(p2.r(eVar, 0.0f, x3.h.h(70), 0.0f, x3.h.h(12), 5, (Object) null), emptyPartyScreen.getIcon(), (String) null, (x2.h) null, mVar, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAUnableToContinueScreenComposable$lambda$0$0$1(MAModifyYourPartyScreen.EmptyPartyScreen emptyPartyScreen, i0.h hVar, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= mVar.w(i) ? 32 : 16;
        }
        if (mVar.e((i2 & 145) != 144, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(342157744, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAUnableToContinueScreenComposable.<anonymous>.<anonymous>.<anonymous> (MAUnableToContinueScreenComposable.kt:47)");
            }
            Message(emptyPartyScreen.getMessages().get(i), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAUnableToContinueScreenComposable$lambda$1(androidx.compose.ui.e eVar, MAModifyYourPartyScreen.EmptyPartyScreen emptyPartyScreen, int i, int i2, n1.m mVar, int i3) {
        MAUnableToContinueScreenComposable(eVar, emptyPartyScreen, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void Message(final TextWithAccessibility textWithAccessibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-488043368);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-488043368, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.Message (MAUnableToContinueScreenComposable.kt:54)");
            }
            androidx.compose.ui.e eVarN = p2.n(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(16));
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.i0
                    public final Object invoke(Object obj) {
                        return MAUnableToContinueScreenComposableKt.Message$lambda$0$0(textWithAccessibility, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(textWithAccessibility.getText(), g3.u.f(eVarN, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 18, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 0, 0, 65020);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.j0
                public final Object invoke(Object obj, Object obj2) {
                    return MAUnableToContinueScreenComposableKt.Message$lambda$1(textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Message$lambda$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Message$lambda$1(TextWithAccessibility textWithAccessibility, int i, n1.m mVar, int i2) {
        Message(textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewMAUnableToContinueScreenComposable(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1925097688);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1925097688, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.PreviewMAUnableToContinueScreenComposable (MAUnableToContinueScreenComposable.kt:76)");
            }
            MAUnableToContinueScreenComposable(null, new MAModifyYourPartyScreen.EmptyPartyScreen(new TextWithAccessibility("Confirm Your Party", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 56.0f, new MAColorType.MAIntColor(androidx.compose.ui.graphics.k0.j(MAHyperionColors.INSTANCE.getCoolGrey().getColor600-0d7_KjU()))), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), CollectionsKt.listOf(new TextWithAccessibility("Unable to display linked tickets or passes for your party", (String) null, 2, (DefaultConstructorMarker) null))), mVarA, MAModifyYourPartyScreen.EmptyPartyScreen.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.k0
                public final Object invoke(Object obj, Object obj2) {
                    return MAUnableToContinueScreenComposableKt.PreviewMAUnableToContinueScreenComposable$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMAUnableToContinueScreenComposable$lambda$0(int i, n1.m mVar, int i2) {
        PreviewMAUnableToContinueScreenComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
