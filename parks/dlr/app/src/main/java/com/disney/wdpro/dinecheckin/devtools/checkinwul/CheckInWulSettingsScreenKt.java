package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import c1.l9;
import c1.o5;
import c1.o6;
import c1.oa;
import c1.q3;
import c1.r6;
import c1.z3;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import d0.w0;
import j3.g3;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import o3.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.m2;
import p0.n2;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0092\u0001\u0010\u0011\u001a\u00020\b2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072K\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016²\u0006\u000e\u0010\r\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000f\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, d2 = {"", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/WulPresetRestaurant;", "toolboxPresets", "", "initialAnchor", "initialOffsetMeters", "initialBearingDegrees", "Lkotlin/Function0;", "", "onNavigateBack", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "anchor", "offsetMeters", "bearingDegrees", "onSave", "CheckInWulSettingsScreen", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Lx3/h;", "toolboxCardMaxHeight", "F", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInWulSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInWulSettingsScreen.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1282#2,6:206\n1282#2,6:212\n1282#2,6:218\n1282#2,6:234\n1282#2,6:282\n1282#2,6:293\n1282#2,6:299\n1282#2,6:305\n1282#2,6:311\n85#3:224\n117#3,2:225\n85#3:227\n117#3,2:228\n85#3:230\n117#3,2:231\n113#4:233\n113#4:240\n113#4:241\n113#4:242\n113#4:243\n113#4:317\n87#5:244\n84#5,9:245\n94#5:292\n80#6,6:254\n87#6,3:269\n90#6,2:278\n94#6:291\n391#7,9:260\n400#7:280\n401#7,2:289\n4360#8,6:272\n1869#9:281\n1870#9:288\n*S KotlinDebug\n*F\n+ 1 CheckInWulSettingsScreen.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsScreenKt\n*L\n56#1:206,6\n57#1:212,6\n58#1:218,6\n82#1:234,6\n123#1:282,6\n150#1:293,6\n166#1:299,6\n182#1:305,6\n195#1:311,6\n56#1:224\n56#1:225,2\n57#1:227\n57#1:228,2\n58#1:230\n58#1:231,2\n81#1:233\n89#1:240\n94#1:241\n103#1:242\n111#1:243\n38#1:317\n115#1:244\n115#1:245,9\n115#1:292\n115#1:254,6\n115#1:269,3\n115#1:278,2\n115#1:291\n115#1:260,9\n115#1:280\n115#1:289,2\n115#1:272,6\n121#1:281\n121#1:288\n*E\n"})
public final class CheckInWulSettingsScreenKt {
    private static final float toolboxCardMaxHeight = x3.h.h(320);

    public static final void CheckInWulSettingsScreen(@Nullable final List<WulPresetRestaurant> list, @NotNull final String str, @NotNull final String str2, @NotNull final String str3, @NotNull final Function0<Unit> function0, @NotNull final Function3<? super String, ? super String, ? super String, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "initialAnchor");
        Intrinsics.checkNotNullParameter(str2, "initialOffsetMeters");
        Intrinsics.checkNotNullParameter(str3, "initialBearingDegrees");
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Intrinsics.checkNotNullParameter(function3, "onSave");
        n1.m mVarA = mVar.A(604221793);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(604221793, i2, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen (CheckInWulSettingsScreen.kt:54)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(str, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.i(str2, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            final b2 b2Var2 = (b2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = j4.i(str3, (i4) null, 2, (Object) null);
                mVarA.G(objN3);
            }
            final b2 b2Var3 = (b2) objN3;
            final long jI = z3.a.a(mVarA, z3.b).i();
            final c1.e0 e0VarI = c1.f0.a.i(0L, jI, 0L, mVarA, c1.f0.l << 9, 5);
            mVar2 = mVarA;
            o6.h((androidx.compose.ui.e) null, (r6) null, v1.v.e(678663590, true, new Function2() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.g
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$9(function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, (Function3) null, (Function2) null, 0, false, (Function3) null, false, (x1) null, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 0L, 0L, 0L, 0L, 0L, v1.v.e(1319649055, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.h
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10(jI, list, e0VarI, function3, b2Var, b2Var2, b2Var3, (s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, 384, 12582912, 131067);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.i
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$11(list, str, str2, str3, function0, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String CheckInWulSettingsScreen$lambda$1(b2<String> b2Var) {
        return (String) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10(final long j, final List list, final c1.e0 e0Var, final Function3 function3, final b2 b2Var, final b2 b2Var2, final b2 b2Var3, s2 s2Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s2Var, "innerPadding");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1319649055, i2, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous> (CheckInWulSettingsScreen.kt:76)");
            }
            androidx.compose.ui.e eVarO = p2.o(p2.l(i3.f(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), s2Var), x3.h.h(16), x3.h.h(8));
            boolean zX = mVar.x(j) | mVar.P(list) | mVar.changed(e0Var) | mVar.changed(function3);
            Object objN = mVar.N();
            if (zX || objN == n1.m.a.a()) {
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.w
                    public final Object invoke(Object obj) {
                        return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0(j, list, e0Var, b2Var, b2Var2, b2Var3, function3, (LazyListScope) obj);
                    }
                };
                mVar.G(function1);
                objN = function1;
            }
            LazyDslKt.LazyColumn(eVarO, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar, 0, 510);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0(final long j, final List list, final c1.e0 e0Var, final b2 b2Var, final b2 b2Var2, final b2 b2Var3, final Function3 function3, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-172971020, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.p
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$0(j, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1717833173, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$1(list, j, e0Var, b2Var, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        ComposableSingletons$CheckInWulSettingsScreenKt composableSingletons$CheckInWulSettingsScreenKt = ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE;
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.m94getLambda$492167380$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.getLambda$733498413$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1959164206, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.r
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$2(b2Var, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.m89getLambda$1110137297$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.getLambda$115528496$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1341194289, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.s
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$3(b2Var2, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.m92getLambda$1728107214$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.m95getLambda$502441421$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-699678355, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.t
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$4(b2Var3, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.getLambda$525987438$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.getLambda$1751653231$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.m90getLambda$1317648272$dinecheckin_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-91982479, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.u
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$5(function3, b2Var, b2Var2, b2Var3, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$CheckInWulSettingsScreenKt.getLambda$1133683314$dinecheckin_release(), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$0(long j, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-172971020, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:83)");
            }
            oa.l(e3.h.a(R.string.dine_check_in_wul_settings_toolbox_title, mVar, 0), (androidx.compose.ui.e) null, j, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z3.a.c(mVar, z3.b).f(), mVar, 0, 0, 65530);
            l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(12)), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$1(final List list, final long j, final c1.e0 e0Var, final b2 b2Var, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1717833173, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:91)");
            }
            c1.k0.a(i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), (x1) null, z3.a.a(mVar, z3.b).n(), 0L, (androidx.compose.foundation.t) null, x3.h.h(2), v1.v.e(1616090638, true, new Function2() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.m
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$1$0(list, j, e0Var, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1769478, 26);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$1$0(List list, final long j, c1.e0 e0Var, final b2 b2Var, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1616090638, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:96)");
            }
            if (list == null) {
                mVar2.s(-1627072801);
                oa.l(e3.h.a(R.string.dine_check_in_wul_settings_toolbox_loading, mVar2, 0), p2.n(androidx.compose.ui.e.a, x3.h.h(16)), j, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z3.a.c(mVar2, z3.b).b(), mVar, 48, 0, 65528);
                mVar.q();
            } else if (list.isEmpty()) {
                mVar2.s(-1626626463);
                oa.l(e3.h.a(R.string.dine_check_in_wul_settings_toolbox_empty, mVar2, 0), p2.n(androidx.compose.ui.e.a, x3.h.h(16)), j, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z3.a.c(mVar2, z3.b).b(), mVar, 48, 0, 65528);
                mVar.q();
            } else {
                mVar2.s(-1626204243);
                androidx.compose.ui.e eVarI = l2.i(i3.k(i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, toolboxCardMaxHeight, 1, (Object) null), l2.d(0, mVar2, 0, 1), false, (w0) null, false, 14, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
                int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF = mVar2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarI);
                z2.g.a aVar = z2.g.k0;
                Function0 function0A = aVar.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A);
                } else {
                    mVar2.g();
                }
                n1.m mVarA = z4.a(mVar2);
                z4.b(mVarA, d0VarA, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                Function2 function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                mVar2.s(-187966911);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    final WulPresetRestaurant wulPresetRestaurant = (WulPresetRestaurant) it.next();
                    boolean zChanged = mVar2.changed(wulPresetRestaurant);
                    Object objN = mVar2.N();
                    if (zChanged || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.j
                            public final Object invoke() {
                                return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$1$0$0$0$0$0(wulPresetRestaurant, b2Var);
                            }
                        };
                        mVar2.G(objN);
                    }
                    c1.j0.h((Function0) objN, i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, e0Var, (s2) null, v1.v.e(339022037, true, new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$1$0$0$0$1(wulPresetRestaurant, j, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVar2, 54), mVar2, 805306416, 380);
                    mVar2 = mVar;
                }
                mVar.q();
                mVar.i();
                mVar.q();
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
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$1$0$0$0$0$0(WulPresetRestaurant wulPresetRestaurant, b2 b2Var) {
        b2Var.setValue(wulPresetRestaurant.getLatLon());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$1$0$0$0$1(WulPresetRestaurant wulPresetRestaurant, long j, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(339022037, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:126)");
            }
            oa.l(wulPresetRestaurant.getDisplayName(), i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), j, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z3.a.c(mVar, z3.b).a(), mVar, 48, 0, 65528);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$2(final b2 b2Var, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1959164206, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:147)");
            }
            String strCheckInWulSettingsScreen$lambda$1 = CheckInWulSettingsScreen$lambda$1(b2Var);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.v
                    public final Object invoke(Object obj) {
                        return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$2$0$0(b2Var, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            o5.e(strCheckInWulSettingsScreen$lambda$1, (Function1) objN, i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), false, false, (g3) null, (Function2) null, ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE.m91getLambda$1429565721$dinecheckin_release(), (Function2) null, (Function2) null, false, (e1) null, (n2) null, (m2) null, true, 0, 0, (f0.m) null, (x1) null, (l9) null, mVar, 12583344, 24576, 1032056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$2$0$0(b2 b2Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        b2Var.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$3(final b2 b2Var, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1341194289, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:163)");
            }
            String strCheckInWulSettingsScreen$lambda$4 = CheckInWulSettingsScreen$lambda$4(b2Var);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.l
                    public final Object invoke(Object obj) {
                        return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$3$0$0(b2Var, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            o5.e(strCheckInWulSettingsScreen$lambda$4, (Function1) objN, i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), false, false, (g3) null, (Function2) null, ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE.m93getLambda$2047535638$dinecheckin_release(), (Function2) null, (Function2) null, false, (e1) null, (n2) null, (m2) null, true, 0, 0, (f0.m) null, (x1) null, (l9) null, mVar, 12583344, 24576, 1032056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$3$0$0(b2 b2Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        b2Var.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$4(final b2 b2Var, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-699678355, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:179)");
            }
            String strCheckInWulSettingsScreen$lambda$7 = CheckInWulSettingsScreen$lambda$7(b2Var);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.o
                    public final Object invoke(Object obj) {
                        return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$4$0$0(b2Var, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            o5.e(strCheckInWulSettingsScreen$lambda$7, (Function1) objN, i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), false, false, (g3) null, (Function2) null, ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE.getLambda$1623876308$dinecheckin_release(), (Function2) null, (Function2) null, false, (e1) null, (n2) null, (m2) null, true, 0, 0, (f0.m) null, (x1) null, (l9) null, mVar, 12583344, 24576, 1032056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$4$0$0(b2 b2Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        b2Var.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$5(final Function3 function3, final b2 b2Var, final b2 b2Var2, final b2 b2Var3, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-91982479, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:193)");
            }
            boolean zChanged = mVar.changed(function3);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.n
                    public final Object invoke() {
                        return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$10$0$0$5$0$0(function3, b2Var, b2Var2, b2Var3);
                    }
                };
                mVar.G(objN);
            }
            c1.j0.c((Function0) objN, i3.h(androidx.compose.ui.e.a, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE.getLambda$1474003841$dinecheckin_release(), mVar, 805306416, 508);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$10$0$0$5$0$0(Function3 function3, b2 b2Var, b2 b2Var2, b2 b2Var3) {
        function3.invoke(CheckInWulSettingsScreen$lambda$1(b2Var), CheckInWulSettingsScreen$lambda$4(b2Var2), CheckInWulSettingsScreen$lambda$7(b2Var3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$11(List list, String str, String str2, String str3, Function0 function0, Function3 function3, int i, n1.m mVar, int i2) {
        CheckInWulSettingsScreen(list, str, str2, str3, function0, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final String CheckInWulSettingsScreen$lambda$4(b2<String> b2Var) {
        return (String) b2Var.getValue();
    }

    private static final String CheckInWulSettingsScreen$lambda$7(b2<String> b2Var) {
        return (String) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$9(final Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(678663590, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous> (CheckInWulSettingsScreen.kt:64)");
            }
            Function2<n1.m, Integer, Unit> lambda$1613632866$dinecheckin_release = ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE.getLambda$1613632866$dinecheckin_release();
            v1.b bVarE = v1.v.e(-1594374880, true, new Function2() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.f
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInWulSettingsScreenKt.CheckInWulSettingsScreen$lambda$9$0(function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54);
            z3 z3Var = z3.a;
            int i2 = z3.b;
            c1.d0.g(lambda$1613632866$dinecheckin_release, (androidx.compose.ui.e) null, bVarE, (Function3) null, z3Var.a(mVar, i2).j(), z3Var.a(mVar, i2).g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, mVar, 390, 74);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInWulSettingsScreen$lambda$9$0(Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1594374880, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsScreen.<anonymous>.<anonymous> (CheckInWulSettingsScreen.kt:67)");
            }
            q3.b(function0, (androidx.compose.ui.e) null, false, (f0.m) null, ComposableSingletons$CheckInWulSettingsScreenKt.INSTANCE.getLambda$886728196$dinecheckin_release(), mVar, 24576, 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }
}
