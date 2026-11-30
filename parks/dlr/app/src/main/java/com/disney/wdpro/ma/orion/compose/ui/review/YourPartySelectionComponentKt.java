package com.disney.wdpro.ma.orion.compose.ui.review;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.platform.g1;
import c1.h1;
import c1.oa;
import com.disney.wdpro.ma.compose.party.MAPartyMemberComposableKt;
import com.disney.wdpro.ma.compose.party.MAPartyMemberData;
import com.disney.wdpro.ma.compose.party.preview.PartyMemberDataProvider;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableDefaults;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.review.preview.MinimumHeightState;
import com.disney.wdpro.ma.orion.compose.ui.review.preview.YourPartySelectionDataProviderKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.ui.R;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import d0.w0;
import g3.d0;
import g3.g0;
import g3.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aK\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0019\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001f\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionData;", "data", "", "YourPartySelectionCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionData;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "eligiblePartyHeader", "Lkotlin/Function0;", "changePartyCtaListener", "changePartyCta", "", "Lcom/disney/wdpro/ma/orion/compose/ui/review/PartyGuestModel;", "eligiblePartyMembers", "", "guestNameAccessibilityTemplate", "Lx3/h;", "avatarSize", "ShowEligibleParty-aoAMqTM", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Ljava/lang/String;FLn1/m;I)V", "ShowEligibleParty", "partyMembers", "EligiblePartyGuestList-6a0pyJM", "(Ljava/util/List;Ljava/lang/String;FLn1/m;II)V", "EligiblePartyGuestList", "ineligiblePartyHeader", "ineligiblePartyMembers", "ShowInEligiblePartyGuest--jt2gSs", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Ljava/lang/String;FLn1/m;II)V", "ShowInEligiblePartyGuest", "YourPartySelectionComponentPreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionData;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nYourPartySelectionComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YourPartySelectionComponent.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionComponentKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 11 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,356:1\n113#2:357\n113#2:358\n113#2:359\n113#2:397\n113#2:398\n113#2:441\n123#2:459\n113#2:460\n113#2:461\n113#2:462\n113#2:463\n113#2:464\n113#2:485\n113#2:486\n113#2:487\n113#2:488\n113#2:489\n113#2:490\n113#2:491\n113#2:492\n113#2:532\n87#3,6:360\n94#3:396\n87#3,6:493\n94#3:542\n80#4,6:366\n87#4,3:381\n90#4,2:390\n94#4:395\n80#4,6:408\n87#4,3:423\n90#4,2:432\n94#4:450\n80#4,6:499\n87#4,3:514\n90#4,2:523\n94#4:541\n391#5,9:372\n400#5,3:392\n391#5,9:414\n400#5:434\n401#5,2:448\n391#5,9:505\n400#5:525\n401#5,2:539\n4360#6,6:384\n4360#6,6:426\n4360#6,6:517\n99#7:399\n97#7,8:400\n106#7:451\n1282#8,6:435\n1282#8,6:442\n1282#8,6:453\n1282#8,6:465\n1282#8,3:478\n1285#8,3:482\n1282#8,6:526\n1282#8,6:533\n75#9:452\n607#10:471\n604#10,6:472\n605#11:481\n204#12,13:543\n204#12,13:556\n*S KotlinDebug\n*F\n+ 1 YourPartySelectionComponent.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionComponentKt\n*L\n68#1:357\n70#1:358\n75#1:359\n114#1:397\n115#1:398\n137#1:441\n170#1:459\n172#1:460\n175#1:461\n176#1:462\n179#1:463\n182#1:464\n233#1:485\n234#1:486\n235#1:487\n238#1:488\n244#1:489\n245#1:490\n246#1:491\n247#1:492\n265#1:532\n72#1:360,6\n72#1:396\n240#1:493,6\n240#1:542\n72#1:366,6\n72#1:381,3\n72#1:390,2\n72#1:395\n111#1:408,6\n111#1:423,3\n111#1:432,2\n111#1:450\n240#1:499,6\n240#1:514,3\n240#1:523,2\n240#1:541\n72#1:372,9\n72#1:392,3\n111#1:414,9\n111#1:434\n111#1:448,2\n240#1:505,9\n240#1:525\n240#1:539,2\n72#1:384,6\n111#1:426,6\n240#1:517,6\n111#1:399\n111#1:400,8\n111#1:451\n123#1:435,6\n133#1:442,6\n165#1:453,6\n184#1:465,6\n229#1:478,3\n229#1:482,3\n254#1:526,6\n268#1:533,6\n164#1:452\n229#1:471\n229#1:472,6\n229#1:481\n185#1:543,13\n269#1:556,13\n*E\n"})
public final class YourPartySelectionComponentKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: EligiblePartyGuestList-6a0pyJM, reason: not valid java name */
    public static final void m329EligiblePartyGuestList6a0pyJM(@NotNull final List<PartyGuestModel> list, @Nullable String str, final float f, @Nullable m mVar, final int i, final int i2) {
        int i3;
        String str2;
        boolean z;
        m mVar2;
        final String str3;
        w3 w3VarC;
        Object objN;
        m.a aVar;
        final androidx.compose.ui.e eVarW;
        final androidx.compose.ui.e eVarW2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        final String str4;
        int i4;
        Intrinsics.checkNotNullParameter(list, "partyMembers");
        m mVarA = mVar.A(-1571203468);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= mVarA.changed(str2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (mVarA.u(f)) {
                    i4 = 256;
                } else {
                    i4 = Gestures.TYPE_LONG_PRESS;
                }
                i3 |= i4;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i5 != 0) {
                    str2 = "{guestName}, {guestPosition} of {guestCount}";
                }
                if (w.P()) {
                    w.Y(-1571203468, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.EligiblePartyGuestList (YourPartySelectionComponent.kt:162)");
                }
                x3.d dVar = (x3.d) mVarA.l(g1.f());
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new MinimumHeightState(null, 1, null);
                    mVarA.G(objN);
                }
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarMinimumHeightModifier = YourPartySelectionDataProviderKt.minimumHeightModifier(aVar2, (MinimumHeightState) objN, dVar);
                float f2 = 8;
                eVarW = i3.w(p2.r(eVarMinimumHeightModifier, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), x3.h.h(2 * f));
                eVarW2 = i3.w(p2.r(eVarMinimumHeightModifier, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), x3.h.h(70));
                androidx.compose.ui.e eVarR = p2.r(aVar2, 0.0f, x3.h.h(20), 0.0f, 0.0f, 13, (Object) null);
                s2 s2VarG = p2.g(x3.h.h(4), 0.0f, 2, (Object) null);
                boolean zP = mVarA.P(list) | mVarA.changed(eVarW) | mVarA.changed(eVarW2);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zP | z2;
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z5 | z3;
                Object objN2 = mVarA.N();
                if (!z4 || objN2 == aVar.a()) {
                    str4 = str2;
                    obj = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.a
                        public final Object invoke(Object obj2) {
                            return YourPartySelectionComponentKt.EligiblePartyGuestList_6a0pyJM$lambda$1$0(list, eVarW, eVarW2, str4, f, (LazyListScope) obj2);
                        }
                    };
                    mVarA.G(obj);
                } else {
                    obj = objN2;
                    str4 = str2;
                }
                mVar2 = mVarA;
                LazyDslKt.LazyRow(eVarR, (LazyListState) null, s2VarG, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) obj, mVar2, 390, 506);
                if (w.P()) {
                    w.X();
                }
                str3 = str4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str3 = str2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.b
                    public final Object invoke(Object obj2, Object obj3) {
                        return YourPartySelectionComponentKt.EligiblePartyGuestList_6a0pyJM$lambda$2(list, str3, f, i, i2, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str2 = str;
        if ((i & 384) == 0) {
            if (mVarA.u(f)) {
                i4 = 256;
            } else {
                i4 = Gestures.TYPE_LONG_PRESS;
            }
            i3 |= i4;
        }
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i5 != 0) {
                str2 = "{guestName}, {guestPosition} of {guestCount}";
            }
            if (w.P()) {
                w.Y(-1571203468, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.EligiblePartyGuestList (YourPartySelectionComponent.kt:162)");
            }
            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
            objN = mVarA.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = new MinimumHeightState(null, 1, null);
                mVarA.G(objN);
            }
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarMinimumHeightModifier2 = YourPartySelectionDataProviderKt.minimumHeightModifier(aVar3, (MinimumHeightState) objN, dVar2);
            float f3 = 8;
            eVarW = i3.w(p2.r(eVarMinimumHeightModifier2, 0.0f, x3.h.h(f3), 0.0f, 0.0f, 13, (Object) null), x3.h.h(2 * f));
            eVarW2 = i3.w(p2.r(eVarMinimumHeightModifier2, 0.0f, x3.h.h(f3), 0.0f, 0.0f, 13, (Object) null), x3.h.h(70));
            androidx.compose.ui.e eVarR2 = p2.r(aVar3, 0.0f, x3.h.h(20), 0.0f, 0.0f, 13, (Object) null);
            s2 s2VarG2 = p2.g(x3.h.h(4), 0.0f, 2, (Object) null);
            boolean zP2 = mVarA.P(list) | mVarA.changed(eVarW) | mVarA.changed(eVarW2);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = zP2 | z2;
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z6 | z3;
            Object objN3 = mVarA.N();
            if (z4) {
                str4 = str2;
                obj = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.a
                    public final Object invoke(Object obj2) {
                        return YourPartySelectionComponentKt.EligiblePartyGuestList_6a0pyJM$lambda$1$0(list, eVarW, eVarW2, str4, f, (LazyListScope) obj2);
                    }
                };
                mVarA.G(obj);
            } else {
                str4 = str2;
                obj = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.a
                    public final Object invoke(Object obj2) {
                        return YourPartySelectionComponentKt.EligiblePartyGuestList_6a0pyJM$lambda$1$0(list, eVarW, eVarW2, str4, f, (LazyListScope) obj2);
                    }
                };
                mVarA.G(obj);
            }
            mVar2 = mVarA;
            LazyDslKt.LazyRow(eVarR2, (LazyListState) null, s2VarG2, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) obj, mVar2, 390, 506);
            if (w.P()) {
                w.X();
            }
            str3 = str4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str3 = str2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.b
                public final Object invoke(Object obj2, Object obj3) {
                    return YourPartySelectionComponentKt.EligiblePartyGuestList_6a0pyJM$lambda$2(list, str3, f, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EligiblePartyGuestList_6a0pyJM$lambda$1$0(final List list, final androidx.compose.ui.e eVar, final androidx.compose.ui.e eVar2, final String str, final float f, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        lazyListScope.items(list.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionComponentKt$EligiblePartyGuestList_6a0pyJM$lambda$1$0$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, v.c(2039820996, true, new Function4<i0.h, Integer, m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionComponentKt$EligiblePartyGuestList_6a0pyJM$lambda$1$0$$inlined$itemsIndexed$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, m mVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final PartyGuestModel partyGuestModel = (PartyGuestModel) list.get(i);
                mVar.s(468015349);
                final int i4 = i + 1;
                androidx.compose.ui.e eVar3 = YourPartySelectionDataProviderKt.isWordInTextLarge(partyGuestModel.getDisplayedText()) ? eVar : eVar2;
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                boolean zChanged = mVar.changed(str) | mVar.P(partyGuestModel) | mVar.w(i4) | mVar.P(list);
                Object objN = mVar.N();
                if (zChanged || objN == m.a.a()) {
                    final String str2 = str;
                    final List list2 = list;
                    objN = new Function1<g0, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionComponentKt$EligiblePartyGuestList$1$1$1$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((g0) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(g0 g0Var) {
                            Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                            d0.f0(g0Var, StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str2, "{guestName}", partyGuestModel.getContentDescription(), false, 4, (Object) null), "{guestPosition}", String.valueOf(i4), false, 4, (Object) null), "{guestCount}", String.valueOf(list2.size()), false, 4, (Object) null));
                        }
                    };
                    mVar.G(objN);
                }
                androidx.compose.ui.e eVarR = p2.r(u.f(aVar, false, (Function1) objN, 1, (Object) null), x3.h.h(12), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                x2.d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVar, 54);
                int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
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
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                MAAssetComposableKt.MAAssetComposable(i3.r(aVar, f), partyGuestModel.getGuestImage(), (String) null, (x2.h) null, mVar, 0, 12);
                oa.l(YourPartySelectionDataProviderKt.sanitizeForDisplay(partyGuestModel.getDisplayedText()), eVar3, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), x3.w.i(14), (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), x3.w.i(21), 0, false, 0, 0, (Function1) null, MAHyperionTheme.INSTANCE.getTypography(mVar, MAHyperionTheme.$stable).getAvenirRoman400(mVar, MAHyperionTypography.$stable), mVar, 3072, 6, 63984);
                mVar.i();
                mVar.q();
                if (w.P()) {
                    w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EligiblePartyGuestList_6a0pyJM$lambda$2(List list, String str, float f, int i, int i2, m mVar, int i3) {
        m329EligiblePartyGuestList6a0pyJM(list, str, f, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ShowEligibleParty-aoAMqTM, reason: not valid java name */
    private static final void m330ShowEligiblePartyaoAMqTM(final TextWithAccessibility textWithAccessibility, final Function0<Unit> function0, TextWithAccessibility textWithAccessibility2, final List<PartyGuestModel> list, final String str, final float f, m mVar, final int i) {
        int i2;
        TextWithAccessibility textWithAccessibility3;
        m mVar2;
        m mVarA = mVar.A(-1705340787);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            textWithAccessibility3 = textWithAccessibility2;
            i2 |= mVarA.P(textWithAccessibility3) ? 256 : Gestures.TYPE_LONG_PRESS;
        } else {
            textWithAccessibility3 = textWithAccessibility2;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(list) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.u(f) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (w.P()) {
                w.Y(-1705340787, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.ShowEligibleParty (YourPartySelectionComponent.kt:109)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f2 = 16;
            androidx.compose.ui.e eVarH = i3.h(p2.r(aVar, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null), 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j.f fVarH = androidx.compose.foundation.layout.j.a.h();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarB = c3.b(fVarH, aVar2.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.ui.e eVarB = g3.a.b(aVar, aVar2.i());
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.d
                    public final Object invoke(Object obj) {
                        return YourPartySelectionComponentKt.ShowEligibleParty_aoAMqTM$lambda$0$0$0(textWithAccessibility, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            oa.l(textWithAccessibility.getText(), u.f(eVarB, false, (Function1) objN, 1, (Object) null), MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), x3.w.i(16), (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, x3.w.i(24), 0, false, 0, 0, (Function1) null, MAHyperionTheme.INSTANCE.getTypography(mVarA, MAHyperionTheme.$stable).getAvenirHeavy700(mVarA, MAHyperionTypography.$stable), mVarA, 3072, 6, 64496);
            MAHyperionButtonConfiguration mAHyperionButtonConfiguration = new MAHyperionButtonConfiguration((s2) null, o0.h.a(50), x3.h.h(2), 1, (DefaultConstructorMarker) null);
            MAHyperionButtonType.SECONDARY secondary = MAHyperionButtonType.SECONDARY.INSTANCE;
            String accessibilityText = textWithAccessibility3.getAccessibilityText();
            String accessibilityText2 = textWithAccessibility3.getAccessibilityText();
            MAHyperionButtonComposableDefaults mAHyperionButtonComposableDefaults = MAHyperionButtonComposableDefaults.INSTANCE;
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = new MAHyperionButtonTextContentConfiguration(accessibilityText2, mAHyperionButtonComposableDefaults.getFontWeight(), 14, mAHyperionButtonComposableDefaults.getFontFamily());
            boolean z = (i2 & 112) == 32;
            Object objN2 = mVarA.N();
            if (z || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.e
                    public final Object invoke() {
                        return YourPartySelectionComponentKt.ShowEligibleParty_aoAMqTM$lambda$0$1$0(function0);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable((androidx.compose.ui.e) null, secondary, (Function0) objN2, true, mAHyperionButtonConfiguration, accessibilityText, mAHyperionButtonTextContentConfiguration, (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVar2, (MAHyperionButtonType.SECONDARY.$stable << 3) | 3072 | (MAHyperionButtonConfiguration.$stable << 12) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 897);
            mVar2.i();
            m329EligiblePartyGuestList6a0pyJM(list, str, f, mVar2, (i2 >> 9) & 1022, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            final TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.f
                public final Object invoke(Object obj, Object obj2) {
                    return YourPartySelectionComponentKt.ShowEligibleParty_aoAMqTM$lambda$1(textWithAccessibility, function0, textWithAccessibility4, list, str, f, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEligibleParty_aoAMqTM$lambda$0$0$0(TextWithAccessibility textWithAccessibility, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEligibleParty_aoAMqTM$lambda$0$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEligibleParty_aoAMqTM$lambda$1(TextWithAccessibility textWithAccessibility, Function0 function0, TextWithAccessibility textWithAccessibility2, List list, String str, float f, int i, m mVar, int i2) {
        m330ShowEligiblePartyaoAMqTM(textWithAccessibility, function0, textWithAccessibility2, list, str, f, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x017c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:69:0x0234  */
    /* JADX WARN: Code duplicated, block: B:70:0x0237  */
    /* JADX WARN: Code duplicated, block: B:73:0x0241  */
    /* JADX WARN: Code duplicated, block: B:74:0x0244  */
    /* JADX WARN: Code duplicated, block: B:81:0x0257  */
    /* JADX WARN: Code duplicated, block: B:84:0x0283  */
    /* JADX WARN: Code duplicated, block: B:86:0x0288  */
    /* JADX WARN: Code duplicated, block: B:89:0x0292  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ShowInEligiblePartyGuest--jt2gSs, reason: not valid java name */
    public static final void m331ShowInEligiblePartyGuestjt2gSs(@NotNull final TextWithAccessibility textWithAccessibility, @NotNull final List<PartyGuestModel> list, @Nullable String str, final float f, @Nullable m mVar, final int i, final int i2) {
        int i3;
        String str2;
        boolean z;
        final String str3;
        w3 w3VarC;
        String str4;
        Object objN;
        m.a aVar;
        String str5;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        boolean zP;
        Object objN2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN3;
        final String str6;
        int i4;
        Intrinsics.checkNotNullParameter(textWithAccessibility, "ineligiblePartyHeader");
        Intrinsics.checkNotNullParameter(list, "ineligiblePartyMembers");
        m mVarA2 = mVar.A(1574750279);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(list) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= mVarA2.changed(str2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if (mVarA2.u(f)) {
                    i4 = 2048;
                } else {
                    i4 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i5 != 0) {
                    str4 = "{guestName}, {guestPosition} of {guestCount}";
                } else {
                    str4 = str2;
                }
                if (w.P()) {
                    w.Y(1574750279, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.ShowInEligiblePartyGuest (YourPartySelectionComponent.kt:226)");
                }
                LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA2, 0, 3);
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                YourPartySelectionDataProviderKt.disableScrolling(lazyListStateC, (p0) objN);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                float f2 = 20;
                float f3 = 16;
                androidx.compose.ui.e eVarR = p2.r(aVar2, x3.h.h(f3), x3.h.h(f2), x3.h.h(f3), 0.0f, 8, (Object) null);
                MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                str5 = str4;
                h1.b(eVarR, mAHyperionColors.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVarA2, 384, 8);
                androidx.compose.ui.e eVarQ = p2.q(i3.h(aVar2, 0.0f, 1, (Object) null), x3.h.h(f3), x3.h.h(f2), x3.h.h(f3), x3.h.h(f3));
                x2.d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarQ);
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
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                zP = mVarA2.P(textWithAccessibility);
                objN2 = mVarA2.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.g
                        public final Object invoke(Object obj) {
                            return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$0$0$0(textWithAccessibility, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                oa.l(textWithAccessibility.getText(), u.f(aVar2, false, (Function1) objN2, 1, (Object) null), mAHyperionColors.getSlate().getColor900-0d7_KjU(), x3.w.i(20), (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, x3.w.i(28), 0, false, 0, 0, (Function1) null, MAHyperionTheme.INSTANCE.getTypography(mVarA2, MAHyperionTheme.$stable).getAvenirHeavy700(mVarA2, MAHyperionTypography.$stable), mVarA2, 3072, 6, 64496);
                androidx.compose.ui.e eVarR2 = p2.r(aVar2, 0.0f, 0.0f, 0.0f, x3.h.h(f3), 7, (Object) null);
                boolean zP2 = mVarA2.P(list);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zP2 | z2;
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z5 | z3;
                objN3 = mVarA2.N();
                if (!z4 || objN3 == aVar.a()) {
                    str6 = str5;
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.h
                        public final Object invoke(Object obj) {
                            return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$0$1$0(list, str6, f, (LazyListScope) obj);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    str6 = str5;
                }
                LazyDslKt.LazyColumn(eVarR2, lazyListStateC, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN3, mVarA2, 6, 508);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                str3 = str6;
            } else {
                mVarA2.n();
                str3 = str2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.i
                    public final Object invoke(Object obj, Object obj2) {
                        return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$1(textWithAccessibility, list, str3, f, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        if ((i & 3072) == 0) {
            if (mVarA2.u(f)) {
                i4 = 2048;
            } else {
                i4 = Defaults.RESPONSE_BODY_LIMIT;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i5 != 0) {
                str4 = "{guestName}, {guestPosition} of {guestCount}";
            } else {
                str4 = str2;
            }
            if (w.P()) {
                w.Y(1574750279, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.ShowInEligiblePartyGuest (YourPartySelectionComponent.kt:226)");
            }
            LazyListState lazyListStateC2 = androidx.compose.foundation.lazy.b.c(0, 0, mVarA2, 0, 3);
            objN = mVarA2.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                mVarA2.G(objN);
            }
            YourPartySelectionDataProviderKt.disableScrolling(lazyListStateC2, (p0) objN);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            float f4 = 20;
            float f5 = 16;
            androidx.compose.ui.e eVarR3 = p2.r(aVar4, x3.h.h(f5), x3.h.h(f4), x3.h.h(f5), 0.0f, 8, (Object) null);
            MAHyperionColors mAHyperionColors2 = MAHyperionColors.INSTANCE;
            str5 = str4;
            h1.b(eVarR3, mAHyperionColors2.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVarA2, 384, 8);
            androidx.compose.ui.e eVarQ2 = p2.q(i3.h(aVar4, 0.0f, 1, (Object) null), x3.h.h(f5), x3.h.h(f4), x3.h.h(f5), x3.h.h(f5));
            x2.d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarQ2);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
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
            z4.b(mVarA, d0VarA2, aVar5.e());
            z4.b(mVarA, i0VarF2, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar5.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            zP = mVarA2.P(textWithAccessibility);
            objN2 = mVarA2.N();
            if (zP) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.g
                    public final Object invoke(Object obj) {
                        return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$0$0$0(textWithAccessibility, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.g
                    public final Object invoke(Object obj) {
                        return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$0$0$0(textWithAccessibility, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            oa.l(textWithAccessibility.getText(), u.f(aVar4, false, (Function1) objN2, 1, (Object) null), mAHyperionColors2.getSlate().getColor900-0d7_KjU(), x3.w.i(20), (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, x3.w.i(28), 0, false, 0, 0, (Function1) null, MAHyperionTheme.INSTANCE.getTypography(mVarA2, MAHyperionTheme.$stable).getAvenirHeavy700(mVarA2, MAHyperionTypography.$stable), mVarA2, 3072, 6, 64496);
            androidx.compose.ui.e eVarR4 = p2.r(aVar4, 0.0f, 0.0f, 0.0f, x3.h.h(f5), 7, (Object) null);
            boolean zP3 = mVarA2.P(list);
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = zP3 | z2;
            if ((i3 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z6 | z3;
            objN3 = mVarA2.N();
            if (z4) {
                str6 = str5;
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.h
                    public final Object invoke(Object obj) {
                        return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$0$1$0(list, str6, f, (LazyListScope) obj);
                    }
                };
                mVarA2.G(objN3);
            } else {
                str6 = str5;
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.h
                    public final Object invoke(Object obj) {
                        return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$0$1$0(list, str6, f, (LazyListScope) obj);
                    }
                };
                mVarA2.G(objN3);
            }
            LazyDslKt.LazyColumn(eVarR4, lazyListStateC2, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN3, mVarA2, 6, 508);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            str3 = str6;
        } else {
            mVarA2.n();
            str3 = str2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.i
                public final Object invoke(Object obj, Object obj2) {
                    return YourPartySelectionComponentKt.ShowInEligiblePartyGuest__jt2gSs$lambda$1(textWithAccessibility, list, str3, f, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowInEligiblePartyGuest__jt2gSs$lambda$0$0$0(TextWithAccessibility textWithAccessibility, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowInEligiblePartyGuest__jt2gSs$lambda$0$1$0(final List list, final String str, final float f, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        lazyListScope.items(list.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionComponentKt$ShowInEligiblePartyGuest__jt2gSs$lambda$0$1$0$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, v.c(2039820996, true, new Function4<i0.h, Integer, m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionComponentKt$ShowInEligiblePartyGuest__jt2gSs$lambda$0$1$0$$inlined$itemsIndexed$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, m mVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                PartyGuestModel partyGuestModel = (PartyGuestModel) list.get(i);
                mVar.s(-257755272);
                int i4 = i + 1;
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(partyGuestModel.getDisplayedText(), (String) null, 2, (DefaultConstructorMarker) null);
                u3.j.a aVar = u3.j.b;
                int iF = aVar.f();
                MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
                MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                float f2 = 24;
                float f3 = 16;
                MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), new MAPadding(x3.h.h(f2), 0.0f, x3.h.h(f3), 0.0f, 10, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                String messageText = partyGuestModel.getMessageText();
                if (messageText == null) {
                    messageText = "";
                }
                MAPartyMemberComposableKt.MAPartyMemberComposable((androidx.compose.ui.e) null, new MAPartyMemberData(mATextStyleConfig, new MATextStyleConfig(new TextWithAccessibility(messageText, (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), new MAPadding(x3.h.h(4), 0.0f, x3.h.h(f3), 0.0f, 10, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new PartyMemberDataProvider.MAPartyMemberContainer(new MAPadding(0.0f, x3.h.h(f3), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "{guestName}", partyGuestModel.getContentDescription(), false, 4, (Object) null), "{guestPosition}", String.valueOf(i4), false, 4, (Object) null), "{guestCount}", String.valueOf(list.size()), false, 4, (Object) null)), new MAImageConfig(new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR), f, false, new MAPadding(x3.h.h(f2), 0.0f, 0.0f, 0.0f, 14, (DefaultConstructorMarker) null), 4, (DefaultConstructorMarker) null)), mVar, MAPartyMemberData.$stable << 3, 1);
                mVar.q();
                if (w.P()) {
                    w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowInEligiblePartyGuest__jt2gSs$lambda$1(TextWithAccessibility textWithAccessibility, List list, String str, float f, int i, int i2, m mVar, int i3) {
        m331ShowInEligiblePartyGuestjt2gSs(textWithAccessibility, list, str, f, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void YourPartySelectionComponentPreview(@NotNull final YourPartySelectionData yourPartySelectionData, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(yourPartySelectionData, "data");
        m mVarA = mVar.A(-2043016953);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(yourPartySelectionData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-2043016953, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionComponentPreview (YourPartySelectionComponent.kt:352)");
            }
            YourPartySelectionCompose(null, yourPartySelectionData, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.c
                public final Object invoke(Object obj, Object obj2) {
                    return YourPartySelectionComponentKt.YourPartySelectionComponentPreview$lambda$0(yourPartySelectionData, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit YourPartySelectionComponentPreview$lambda$0(YourPartySelectionData yourPartySelectionData, int i, m mVar, int i2) {
        YourPartySelectionComponentPreview(yourPartySelectionData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void YourPartySelectionCompose(@Nullable androidx.compose.ui.e eVar, @NotNull final YourPartySelectionData yourPartySelectionData, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        m mVar2;
        final androidx.compose.ui.e eVar3;
        float f;
        Intrinsics.checkNotNullParameter(yourPartySelectionData, "data");
        m mVarA = mVar.A(1791888965);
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
            i3 |= mVarA.P(yourPartySelectionData) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(1791888965, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionCompose (YourPartySelectionComponent.kt:65)");
            }
            float fH = yourPartySelectionData.getUsesAdmissionTypeIcons() ? x3.h.h(42) : x3.h.h(56);
            androidx.compose.ui.e eVarR = p2.r(i3.h(eVar3, 0.0f, 1, (Object) null), 0.0f, x3.h.h(24), 0.0f, 0.0f, 13, (Object) null);
            x2.d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (yourPartySelectionData.getEligiblePartyMembers().isEmpty()) {
                f = fH;
                mVar2 = mVarA;
                mVar2.s(-1386416151);
                mVar2.q();
            } else {
                mVarA.s(-1386844354);
                f = fH;
                mVar2 = mVarA;
                m330ShowEligiblePartyaoAMqTM(yourPartySelectionData.getEligiblePartyHeader(), yourPartySelectionData.getChangePartyCtaListener(), yourPartySelectionData.getChangePartyCta(), yourPartySelectionData.getEligiblePartyMembers(), yourPartySelectionData.getGuestNameAccessibilityTemplate(), f, mVar2, 0);
                mVar2.q();
            }
            if (yourPartySelectionData.getIneligiblePartyMembers().isEmpty()) {
                mVar2.s(-1390943949);
            } else {
                mVar2.s(-1386280340);
                m mVar3 = mVar2;
                m331ShowInEligiblePartyGuestjt2gSs(yourPartySelectionData.getIneligiblePartyHeader(), yourPartySelectionData.getIneligiblePartyMembers(), yourPartySelectionData.getGuestNameAccessibilityTemplate(), f, mVar3, 0, 0);
                mVar2 = mVar3;
            }
            mVar2.q();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.j
                public final Object invoke(Object obj, Object obj2) {
                    return YourPartySelectionComponentKt.YourPartySelectionCompose$lambda$1(eVar3, yourPartySelectionData, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit YourPartySelectionCompose$lambda$1(androidx.compose.ui.e eVar, YourPartySelectionData yourPartySelectionData, int i, int i2, m mVar, int i3) {
        YourPartySelectionCompose(eVar, yourPartySelectionData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
