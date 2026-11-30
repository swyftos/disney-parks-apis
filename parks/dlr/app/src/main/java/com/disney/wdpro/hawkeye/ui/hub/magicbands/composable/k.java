package com.disney.wdpro.hawkeye.ui.hub.magicbands.composable;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d0.w0;
import g3.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u001ag\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000426\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "learnMoreTitle", "", "Lcr/a$c;", "learnMoreSectionItems", "Lkotlin/Function2;", "Lyq/a;", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "destination", "", "cta", "", "learnMoreListener", "i", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "title", "r", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;II)V", "data", "n", "(Landroidx/compose/ui/e;Lcr/a$c;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeLearnMoreComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLearnMoreComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeLearnMoreComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,137:1\n1282#2,6:138\n1282#2,6:145\n1282#2,6:167\n113#3:144\n113#3:164\n113#3:165\n113#3:166\n113#3:173\n113#3:248\n113#3:249\n113#3:254\n113#3:255\n113#3:256\n168#4,13:151\n99#5:174\n96#5,9:175\n106#5:260\n80#6,6:184\n87#6,3:199\n90#6,2:208\n80#6,6:221\n87#6,3:236\n90#6,2:245\n94#6:252\n94#6:259\n391#7,9:190\n400#7:210\n391#7,9:227\n400#7:247\n401#7,2:250\n401#7,2:257\n4360#8,6:202\n4360#8,6:239\n87#9:211\n84#9,9:212\n94#9:253\n*S KotlinDebug\n*F\n+ 1 HawkeyeLearnMoreComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeLearnMoreComposableKt\n*L\n43#1:138,6\n95#1:145,6\n53#1:167,6\n93#1:144\n49#1:164\n50#1:165\n51#1:166\n100#1:173\n112#1:248\n122#1:249\n128#1:254\n130#1:255\n131#1:256\n59#1:151,13\n100#1:174\n100#1:175,9\n100#1:260\n100#1:184,6\n100#1:199,3\n100#1:208,2\n101#1:221,6\n101#1:236,3\n101#1:245,2\n101#1:252\n100#1:259\n100#1:190,9\n100#1:210\n101#1:227,9\n101#1:247\n101#1:250,2\n100#1:257,2\n100#1:202,6\n101#1:239,6\n101#1:211\n101#1:212,9\n101#1:253\n*E\n"})
public final class k {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeLearnMoreComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLearnMoreComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeLearnMoreComposableKt$HawkeyeLearnMore$1$1$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
    static final class a implements Function0<Unit> {
        final /* synthetic */ cr.a.c $it;
        final /* synthetic */ Function2<yq.a, String, Unit> $learnMoreListener;

        a(cr.a.c cVar, Function2<? super yq.a, ? super String, Unit> function2) {
            this.$it = cVar;
            this.$learnMoreListener = function2;
        }

        public final void a() {
            yq.a aVarA = this.$it.a();
            if (aVarA != null) {
                this.$learnMoreListener.invoke(aVarA, this.$it.e().getText());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,171:1\n*E\n"})
    public static final class b implements Function1 {
        public static final b INSTANCE = new b();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(cr.a.c cVar) {
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,177:1\n*E\n"})
    public static final class c implements Function1<Integer, Object> {
        final /* synthetic */ Function1 $contentType;
        final /* synthetic */ List $items;

        public c(Function1 function1, List list) {
            this.$contentType = function1;
            this.$items = list;
        }

        public final Object a(int i) {
            return this.$contentType.invoke(this.$items.get(i));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 HawkeyeLearnMoreComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeLearnMoreComposableKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,180:1\n60#2,3:181\n63#2:185\n64#2,3:192\n113#3:184\n1282#4,6:186\n*S KotlinDebug\n*F\n+ 1 HawkeyeLearnMoreComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeLearnMoreComposableKt\n*L\n62#1:184\n63#1:186,6\n*E\n"})
    public static final class d implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $learnMoreListener$inlined;

        public d(List list, Function2 function2) {
            this.$items = list;
            this.$learnMoreListener$inlined = function2;
        }

        public final void a(i0.h hVar, int i, n1.m mVar, int i2) {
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
            if (n1.w.P()) {
                n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            cr.a.c cVar = (cr.a.c) this.$items.get(i);
            mVar.s(2104180540);
            androidx.compose.ui.e eVarR = p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, x3.h.h(9), 7, (Object) null);
            boolean zP = mVar.P(cVar) | mVar.changed(this.$learnMoreListener$inlined);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new a(cVar, this.$learnMoreListener$inlined);
                mVar.G(objN);
            }
            k.n(androidx.compose.foundation.z.j(eVarR, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null), cVar, mVar, 0, 0);
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void i(@Nullable androidx.compose.ui.e eVar, @NotNull final TextWithAccessibility textWithAccessibility, @NotNull final List<cr.a.c> list, @NotNull final Function2<? super yq.a, ? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(textWithAccessibility, "learnMoreTitle");
        Intrinsics.checkNotNullParameter(list, "learnMoreSectionItems");
        Intrinsics.checkNotNullParameter(function2, "learnMoreListener");
        n1.m mVarA = mVar.A(44824679);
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
            i3 |= mVarA.P(textWithAccessibility) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(list) ? 256 : Uuid.SIZE_BITS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(44824679, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeLearnMore (HawkeyeLearnMoreComposable.kt:39)");
            }
            boolean zP = mVarA.P(textWithAccessibility) | mVarA.P(list) | ((i3 & 7168) == 2048);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.c
                    public final Object invoke(Object obj) {
                        return k.j(list, textWithAccessibility, function2, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            LazyDslKt.LazyColumn(eVar4, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar2, i3 & 14, DineAdapterConstants.CHECK_IN_VIEW_TYPE);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.d
                public final Object invoke(Object obj, Object obj2) {
                    return k.m(eVar3, textWithAccessibility, list, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(List list, final TextWithAccessibility textWithAccessibility, Function2 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(192821746, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.h
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return k.k(textWithAccessibility, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        lazyListScope.items(list.size(), (Function1) null, new c(b.INSTANCE, list), v1.v.c(802480018, true, new d(list, function2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(TextWithAccessibility textWithAccessibility, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(192821746, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeLearnMore.<anonymous>.<anonymous>.<anonymous> (HawkeyeLearnMoreComposable.kt:44)");
            }
            androidx.compose.ui.e eVarR = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(14), x3.h.h(24), 0.0f, x3.h.h(9), 4, (Object) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.j
                    public final Object invoke(Object obj) {
                        return k.l((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            r(g3.u.f(eVarR, false, (Function1) objN, 1, (Object) null), textWithAccessibility, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.e eVar, TextWithAccessibility textWithAccessibility, List list, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        i(eVar, textWithAccessibility, list, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void n(@Nullable androidx.compose.ui.e eVar, @NotNull final cr.a.c cVar, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(cVar, "data");
        n1.m mVarA = mVar.A(686577892);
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
            i3 |= mVarA.P(cVar) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            final androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(686577892, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeLearnMoreSectionItem (HawkeyeLearnMoreComposable.kt:90)");
            }
            float fH = x3.h.h(6);
            boolean zP = mVarA.P(cVar);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.e
                    public final Object invoke(Object obj) {
                        return k.o(cVar, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            eVar3 = eVar4;
            v7.c(g3.u.c(eVar4, (Function1) objN), (x1) null, 0L, 0L, (androidx.compose.foundation.t) null, fH, v1.v.e(484355104, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.f
                public final Object invoke(Object obj, Object obj2) {
                    return k.p(eVar4, cVar, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1769472, 30);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.g
                public final Object invoke(Object obj, Object obj2) {
                    return k.q(eVar3, cVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(cr.a.c cVar, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, cVar.e().getAccessibilityText() + ". " + cVar.b().getAccessibilityText());
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.e eVar, cr.a.c cVar, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(484355104, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeLearnMoreSectionItem.<anonymous> (HawkeyeLearnMoreComposable.kt:99)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(aVar, 0.0f, 0.0f, 0.0f, x3.h.h(f), 7, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarB = c3.b(eVarJ, aVar2.l(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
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
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.ui.e eVarD = f3.d(g3.a, eVar, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarD);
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
            String text = cVar.e().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, p2.r(aVar, x3.h.h(f), x3.h.h(f), 0.0f, 0.0f, 12, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar, 0, 0, 65532);
            oa.l(cVar.b().getText(), p2.r(aVar, x3.h.h(f), x3.h.h(4), 0.0f, 0.0f, 12, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar, 0, 0, 65532);
            mVar.i();
            MAAssetComposableKt.MAAssetComposable(p2.r(i3.r(aVar, x3.h.h(73)), 0.0f, x3.h.h(f), x3.h.h(20), 0.0f, 9, (Object) null), cVar.c(), (String) null, (x2.h) null, mVar, 6, 12);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.e eVar, cr.a.c cVar, int i, int i2, n1.m mVar, int i3) {
        n(eVar, cVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void r(@Nullable androidx.compose.ui.e eVar, @NotNull final TextWithAccessibility textWithAccessibility, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        n1.m mVarA = mVar.A(-1387478144);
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
            i3 |= mVarA.P(textWithAccessibility) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1387478144, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeLearnMoreTitleItem (HawkeyeLearnMoreComposable.kt:73)");
            }
            mVar2 = mVarA;
            oa.l(textWithAccessibility.getText(), eVar3, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 18, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 27, 8, (Object) null), mVar2, (i3 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.i
                public final Object invoke(Object obj, Object obj2) {
                    return k.s(eVar3, textWithAccessibility, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.e eVar, TextWithAccessibility textWithAccessibility, int i, int i2, n1.m mVar, int i3) {
        r(eVar, textWithAccessibility, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
