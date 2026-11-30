package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.z;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import c1.h1;
import c1.oa;
import c1.t3;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPayments;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.pam.R;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import d0.w0;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentScreen;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "addPaymentModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentViewModel;", "getAddPaymentModelFactory$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setAddPaymentModelFactory$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "addPaymentViewModel", "getAddPaymentViewModel", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentViewModel;", "addPaymentViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionAddPaymentScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionAddPaymentScreen.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentScreen\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,165:1\n10#2,3:166\n13#2:170\n10#3:169\n87#4:171\n84#4,9:172\n94#4:228\n80#5,6:181\n87#5,3:196\n90#5,2:205\n94#5:227\n391#6,9:187\n400#6:207\n401#6,2:225\n4360#7,6:199\n113#8:208\n113#8:209\n113#8:210\n113#8:217\n113#8:218\n1282#9,6:211\n1282#9,6:219\n168#10,13:229\n204#10,13:242\n*S KotlinDebug\n*F\n+ 1 OrionAddPaymentScreen.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentScreen\n*L\n51#1:166,3\n51#1:170\n51#1:169\n68#1:171\n68#1:172,9\n68#1:228\n68#1:181,6\n68#1:196,3\n68#1:205,2\n68#1:227\n68#1:187,9\n68#1:207\n68#1:225,2\n68#1:199,6\n71#1:208\n72#1:209\n79#1:210\n92#1:217\n96#1:218\n80#1:211,6\n98#1:219,6\n81#1:229,13\n99#1:242,13\n*E\n"})
public final class OrionAddPaymentScreen extends Fragment implements TraceFieldInterface {

    @NotNull
    public static final String TAG = "PAYMENT_SCREEN";
    public Trace _nr_trace;

    @Inject
    public MAViewModelFactory<OrionAddPaymentViewModel> addPaymentModelFactory;

    /* JADX INFO: renamed from: addPaymentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy addPaymentViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.c
        public final Object invoke() {
            return OrionAddPaymentScreen.addPaymentViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static List<? extends MAAssetType> list = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentScreen$Companion;", "", "<init>", "()V", "TAG", "", "list", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getIcons", "", "icons", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void getIcons(@NotNull List<? extends MAAssetType> icons) {
            Intrinsics.checkNotNullParameter(icons, "icons");
            setList(icons);
        }

        @NotNull
        public final List<MAAssetType> getList() {
            return OrionAddPaymentScreen.list;
        }

        public final void setList(@NotNull List<? extends MAAssetType> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            OrionAddPaymentScreen.list = list;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionAddPaymentViewModel addPaymentViewModel_delegate$lambda$0(OrionAddPaymentScreen orionAddPaymentScreen) {
        return (OrionAddPaymentViewModel) v1.d(orionAddPaymentScreen, orionAddPaymentScreen.getAddPaymentModelFactory$orion_pam_payments_release()).a(OrionAddPaymentViewModel.class);
    }

    private final OrionAddPaymentViewModel getAddPaymentViewModel() {
        return (OrionAddPaymentViewModel) this.addPaymentViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(final List list2, final AddPaymentState addPaymentState, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-2120092594, i, -1, "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen.onCreateView.<anonymous>.<anonymous> (OrionAddPaymentScreen.kt:67)");
            }
            e.a aVar = e.a;
            e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            final g0 g0Var = g0.a;
            float f = 16;
            h1.b(p2.n(i3.i(aVar, x3.h.h(1)), x3.h.h(f)), 0L, 0.0f, 0.0f, mVar, 6, 14);
            j.f fVarH = jVar.h();
            e eVarN = p2.n(g0Var.b(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.g()), x3.h.h(f));
            Object objN = mVar.N();
            m.a aVar4 = m.a;
            if (objN == aVar4.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.a
                    public final Object invoke(Object obj) {
                        return OrionAddPaymentScreen.onCreateView$lambda$0$0$0$0$0(g0Var, (LazyListScope) obj);
                    }
                };
                mVar.G(objN);
            }
            LazyDslKt.LazyRow(eVarN, (LazyListState) null, (s2) null, false, fVarH, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar, 24576, 494);
            l3.a(i3.i(aVar, x3.h.h(8)), mVar, 6);
            e eVarH = i3.h(i3.i(aVar, x3.h.h(220)), 0.0f, 1, (Object) null);
            boolean zP = mVar.P(list2) | mVar.P(addPaymentState);
            Object objN2 = mVar.N();
            if (zP || objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.b
                    public final Object invoke(Object obj) {
                        return OrionAddPaymentScreen.onCreateView$lambda$0$0$0$1$0(list2, g0Var, addPaymentState, (LazyListScope) obj);
                    }
                };
                mVar.G(objN2);
            }
            LazyDslKt.LazyColumn(eVarH, (LazyListState) null, (s2) null, false, (j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN2, mVar, 6, 510);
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
    public static final Unit onCreateView$lambda$0$0$0$0$0(final f0 f0Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        final List<? extends MAAssetType> list2 = list;
        final OrionAddPaymentScreen$onCreateView$lambda$0$0$0$0$0$$inlined$items$default$1 orionAddPaymentScreen$onCreateView$lambda$0$0$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen$onCreateView$lambda$0$0$0$0$0$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m146invoke(MAAssetType mAAssetType) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m146invoke((MAAssetType) obj);
            }
        };
        lazyListScope.items(list2.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen$onCreateView$lambda$0$0$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return orionAddPaymentScreen$onCreateView$lambda$0$0$0$0$0$$inlined$items$default$1.invoke(list2.get(i));
            }
        }, v.c(802480018, true, new Function4<i0.h, Integer, m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen$onCreateView$lambda$0$0$0$0$0$$inlined$items$default$4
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
                    w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                MAAssetType mAAssetType = (MAAssetType) list2.get(i);
                mVar.s(-1445604222);
                float f = 4;
                MAAssetComposableKt.MAAssetComposable(f0Var.b(p2.r(k.b(i3.w(e.a, x3.h.h(35)), 1.45f, false, 2, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), b2.e.a.g()), mAAssetType, (String) null, (x2.h) null, mVar, 0, 12);
                mVar.q();
                if (w.P()) {
                    w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$1$0(final List list2, final f0 f0Var, final AddPaymentState addPaymentState, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        lazyListScope.items(list2.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen$onCreateView$lambda$0$0$0$1$0$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                list2.get(i);
                return null;
            }
        }, v.c(2039820996, true, new Function4<i0.h, Integer, m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen$onCreateView$lambda$0$0$0$1$0$$inlined$itemsIndexed$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, m mVar, int i2) {
                int i3;
                e eVar;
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
                OrionPayments orionPayments = (OrionPayments) list2.get(i);
                mVar.s(1500311250);
                j.f fVarH = j.a.h();
                f0 f0Var2 = f0Var;
                e eVar2 = e.a;
                b2.e.a aVar = b2.e.a;
                e eVarH = i3.h(f0Var2.b(eVar2, aVar.g()), 0.0f, 1, (Object) null);
                Object objN = mVar.N();
                if (objN == m.a.a()) {
                    objN = new Function0<Unit>() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen$onCreateView$1$1$1$2$1$1$1$1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m145invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m145invoke();
                            return Unit.INSTANCE;
                        }
                    };
                    mVar.G(objN);
                }
                e eVarP = p2.p(z.j(eVarH, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null), 0.0f, x3.h.h(i == 0 ? 5 : 12), 1, (Object) null);
                d0 d0VarB = c3.b(fVarH, aVar.l(), mVar, 6);
                int iHashCode = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarP);
                g.a aVar2 = g.k0;
                Function0 function0A = aVar2.a();
                if (mVar.B() == null) {
                    h.d();
                }
                mVar.k();
                if (mVar.z()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarB, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                oa.l(orionPayments.getTitle(), g3.a.b(p2.p(eVar2, x3.h.h(16), 0.0f, 2, (Object) null), aVar.i()), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor800-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar, 0, 0, 65020);
                MAAssetType icon = orionPayments.getIcon();
                if (icon == null) {
                    mVar.s(-464910958);
                    mVar.q();
                    eVar = eVar2;
                } else {
                    mVar.s(-464910957);
                    float f = 12;
                    eVar = eVar2;
                    MAAssetComposableKt.MAAssetComposable(i3.w(i3.i(p2.r(eVar, 0.0f, x3.h.h(f), x3.h.h(f), 0.0f, 9, (Object) null), x3.h.h(24)), x3.h.h(35)), icon, (String) null, (x2.h) null, mVar, 6, 12);
                    mVar.q();
                }
                float f2 = 12;
                t3.c(e3.d.c(R.drawable.ic_forward, mVar, 0), addPaymentState.getForwardAccessibility().getAccessibilityText(), p2.n(eVar, x3.h.h(f2)), k0.d(4290954955L), mVar, 3456, 0);
                mVar.i();
                h1.b(i3.i(androidx.compose.foundation.h.d(p2.p(eVar, x3.h.h(f2), 0.0f, 2, (Object) null), androidx.compose.ui.graphics.i0.q(androidx.compose.ui.graphics.i0.b.a(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (x1) null, 2, (Object) null), x3.h.h(1)), 0L, 0.0f, 0.0f, mVar, 6, 14);
                mVar.q();
                if (w.P()) {
                    w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    @NotNull
    public final MAViewModelFactory<OrionAddPaymentViewModel> getAddPaymentModelFactory$orion_pam_payments_release() {
        MAViewModelFactory<OrionAddPaymentViewModel> mAViewModelFactory = this.addPaymentModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addPaymentModelFactory");
        return null;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionAddPaymentScreen#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionAddPaymentScreen#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPamPaymentsSheetActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity");
        orionPamPaymentsSheetActivityRequireActivity.getPaymentsSubComponent$orion_pam_payments_release().getOrionPamAddPaymentBuilder().build().inject(this);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        ComposeView composeView = new ComposeView(rVarRequireActivity, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        final AddPaymentState addPaymentState = getAddPaymentViewModel().getAddPaymentState();
        final List<OrionPayments> availableCards = addPaymentState.getAvailableCards();
        composeView.setContent(v.c(-2120092594, true, new Function2() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.d
            public final Object invoke(Object obj, Object obj2) {
                return OrionAddPaymentScreen.onCreateView$lambda$0$0(availableCards, addPaymentState, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return composeView;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setAddPaymentModelFactory$orion_pam_payments_release(@NotNull MAViewModelFactory<OrionAddPaymentViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.addPaymentModelFactory = mAViewModelFactory;
    }
}
