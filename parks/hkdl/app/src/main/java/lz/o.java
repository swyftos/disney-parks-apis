package lz;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.facilityui.fragments.v2;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.widget.Loader;
import iu.c2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.a$d;
import s1.v;
import tu.MobileOrderListAppBarModel;
import tu.s;
import wu.q0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 :2\u00020\u0001:\u0002;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\fR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R(\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u00107\u001a\b\u0012\u0004\u0012\u00020%008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106¨\u0006="}, d2 = {"Llz/o;", "Luy/d;", "<init>", "()V", "Llz/p$a;", "event", "", "d3", "(Llz/p$a;)V", "Landroid/os/Bundle;", "savedInstanceState", "q3", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "A2", "outState", "onSaveInstanceState", "Liu/c2;", "genericMapViewModel$delegate", "Lkotlin/Lazy;", "Z2", "()Liu/c2;", "genericMapViewModel", "Llz/p;", "viewModel$delegate", "a3", "()Llz/p;", "viewModel", "Lcom/disney/wdpro/facilityui/fragments/v2;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/v2;", "Llz/o$b;", "listener", "Llz/o$b;", "Lpu/i;", "viewModelFactoryGenericMap", "Lpu/i;", "c3", "()Lpu/i;", "setViewModelFactoryGenericMap", "(Lpu/i;)V", "viewModelFactory", "b3", "setViewModelFactory", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,220:1\n65#2,2:221\n50#2:223\n67#2:224\n40#2,3:225\n43#2:229\n40#2,3:230\n43#2:234\n40#3:228\n40#3:233\n1282#4,6:235\n1282#4,6:241\n1282#4,6:247\n1282#4,6:253\n1282#4,6:259\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment\n*L\n79#1:221,2\n79#1:223\n79#1:224\n41#1:225,3\n41#1:229\n46#1:230,3\n46#1:234\n41#1:228\n46#1:233\n100#1:235,6\n97#1:241,6\n105#1:247,6\n118#1:253,6\n138#1:259,6\n*E\n"})
public final class o extends uy.d {
    private b listener;
    private v2 mapFragment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: genericMapViewModel$delegate, reason: from kotlin metadata */
    private final Lazy genericMapViewModel = mv.k.a(new Function0() { // from class: lz.i
        public final Object invoke() {
            return o.Y2(this.a);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = mv.k.a(new Function0() { // from class: lz.j
        public final Object invoke() {
            return o.r3(this.a);
        }
    });

    /* JADX INFO: renamed from: lz.o$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Llz/o$a;", "", "<init>", "()V", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "()Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "FRAGMENT_RESTORED", "Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FragmentNavigationEntry a() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new o()).withAnimations(new p70.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Llz/o$b;", "", "Lmz/a;", "L0", "()Lmz/a;", "", "w0", "()V", "y0", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        mz.a L0();

        void w0();

        void y0();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderHomeMapFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment\n*L\n1#1,67:1\n79#2:68\n*E\n"})
    public static final class c implements Function1<p.a, Unit> {
        public c() {
        }

        public final void a(p.a aVar) {
            o.this.d3(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2 Y2(o oVar) {
        r rVarRequireActivity = oVar.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        oVar.c3();
        return v1.d(rVarRequireActivity, (u1.c) null).a(c2.class);
    }

    private final c2 Z2() {
        return (c2) this.genericMapViewModel.getValue();
    }

    private final p a3() {
        return (p) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d3(p.a event) {
        v2 v2Var;
        if (event instanceof p.a.C0056a) {
            p.a.C0056a c0056a = (p.a.C0056a) event;
            final String strD = c0056a.getFilter().d();
            if (strD != null) {
                uy.d.v2(this, c0056a.a(), c0056a.getHeader(), new Function0() { // from class: lz.l
                    public final Object invoke() {
                        return o.e3(this.a, strD);
                    }
                }, null, 8, null);
                return;
            }
            return;
        }
        if (event instanceof p.a.c) {
            b bVar = this.listener;
            if (bVar != null) {
                bVar.w0();
                return;
            }
            return;
        }
        if (!(event instanceof p.a.b) || (v2Var = this.mapFragment) == null) {
            return;
        }
        v2Var.recenterToGuestLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(final o oVar, String str) {
        oVar.a3().J(str, new Function0() { // from class: lz.e
            public final Object invoke() {
                return o.f3(this.a);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(o oVar) {
        c2.J0(oVar.Z2(), (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(final o oVar, Loader loader, ComposeView composeView, ComposeView composeView2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1515247158, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.onViewCreated.<anonymous> (MobileOrderHomeMapFragment.kt:85)");
            }
            p.MobileOrderHomeMapState mobileOrderHomeMapState = (p.MobileOrderHomeMapState) d0.a(oVar.a3().H(), (CoroutineContext) null, composer, 0, 1).getValue();
            loader.setVisibility(mobileOrderHomeMapState.getLoading() ? 0 : 8);
            composeView.setVisibility((mobileOrderHomeMapState.getLoading() || mobileOrderHomeMapState.getErrorScreenModel() != null) ? 8 : 0);
            composeView2.setVisibility(mobileOrderHomeMapState.getErrorScreenModel() == null ? 8 : 0);
            String viewFiltersText = mobileOrderHomeMapState.getViewFiltersText();
            String hideFiltersText = mobileOrderHomeMapState.getHideFiltersText();
            String showListText = mobileOrderHomeMapState.getShowListText();
            String quickFiltersText = mobileOrderHomeMapState.getQuickFiltersText();
            List<wu.n> listF = mobileOrderHomeMapState.f();
            boolean zR = composer.R(oVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: lz.m
                    public final Object invoke() {
                        return o.h3(this.a);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zR2 = composer.R(oVar);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function0() { // from class: lz.n
                    public final Object invoke() {
                        return o.i3(this.a);
                    }
                };
                composer.I(objO2);
            }
            Function0 function1 = (Function0) objO2;
            boolean zR3 = composer.R(oVar);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                objO3 = new Function1() { // from class: lz.b
                    public final Object invoke(Object obj) {
                        return o.j3(this.a, (wu.n) obj);
                    }
                };
                composer.I(objO3);
            }
            Function1 function2 = (Function1) objO3;
            boolean zR4 = composer.R(oVar);
            Object objO4 = composer.O();
            if (zR4 || objO4 == Composer.a.a()) {
                objO4 = new Function1() { // from class: lz.c
                    public final Object invoke(Object obj) {
                        return o.l3(this.a, ((Boolean) obj).booleanValue());
                    }
                };
                composer.I(objO4);
            }
            q0.m(viewFiltersText, hideFiltersText, showListText, function0, quickFiltersText, (i2.d) null, function1, listF, function2, (Function1) objO4, (String) null, composer, 0, 0, 1056);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h3(o oVar) {
        oVar.a3().K();
        b bVar = oVar.listener;
        if (bVar != null) {
            bVar.w0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i3(o oVar) {
        b bVar = oVar.listener;
        if (bVar != null) {
            bVar.y0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(final o oVar, wu.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "toggleFilterModel");
        if (oVar.z2(nVar)) {
            oVar.a3().E(nVar);
        } else {
            String strD = nVar.d();
            if (strD != null) {
                oVar.a3().J(strD, new Function0() { // from class: lz.d
                    public final Object invoke() {
                        return o.k3(this.a);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k3(o oVar) {
        c2.J0(oVar.Z2(), (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l3(o oVar, boolean z) {
        oVar.a3().L(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m3(o oVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1116106579, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.onViewCreated.<anonymous> (MobileOrderHomeMapFragment.kt:124)");
            }
            vu.e errorScreenModel = ((p.MobileOrderHomeMapState) d0.a(oVar.a3().H(), (CoroutineContext) null, composer, 0, 1).getValue()).getErrorScreenModel();
            if (errorScreenModel == null) {
                composer.v(1705821593);
            } else {
                composer.v(1705821594);
                vu.d.d((Modifier) null, errorScreenModel, composer, vu.e.$stable << 3, 1);
            }
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n3(final o oVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1328509271, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.onViewCreated.<anonymous>.<anonymous> (MobileOrderHomeMapFragment.kt:132)");
            }
            p.MobileOrderHomeMapState mobileOrderHomeMapState = (p.MobileOrderHomeMapState) d0.a(oVar.a3().H(), (CoroutineContext) null, composer, 0, 1).getValue();
            String screenTitle = mobileOrderHomeMapState.getScreenTitle();
            int appBarNavigationIcon = mobileOrderHomeMapState.getAppBarNavigationIcon();
            String screenTitleContentDescription = mobileOrderHomeMapState.getScreenTitleContentDescription();
            String appBarIconContentDescription = mobileOrderHomeMapState.getAppBarIconContentDescription();
            boolean zR = composer.R(oVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: lz.k
                    public final Object invoke() {
                        return o.o3(this.a);
                    }
                };
                composer.I(objO);
            }
            s.g(new MobileOrderListAppBarModel(appBarNavigationIcon, screenTitle, null, null, (Function0) objO, appBarIconContentDescription, screenTitleContentDescription, null, null, 396, null), composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o3(o oVar) {
        b bVar = oVar.listener;
        if (bVar != null) {
            bVar.w0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p3(o oVar) {
        c2.J0(oVar.Z2(), (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private final void q3(Bundle savedInstanceState) {
        if ((savedInstanceState != null ? savedInstanceState.getBoolean("wasRestored") : false) || isStateSaved()) {
            return;
        }
        v2 v2VarB = v2.a.b(v2.Companion, false, false, false, false, false, false, false, (String) null, (Float) null, 511, (Object) null);
        this.mapFragment = v2VarB;
        if (v2VarB != null) {
            getParentFragmentManager().r().w(rx.f.restaurants_map_fragment_container, v2VarB, v2.class.getName()).k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p r3(o oVar) {
        r rVarRequireActivity = oVar.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        oVar.b3();
        return (p) v1.d(rVarRequireActivity, (u1.c) null).a(p.class);
    }

    @Override // uy.d
    public void A2() {
        a3().F();
    }

    public final pu.i<p> b3() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final pu.i<c2> c3() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactoryGenericMap");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uy.d
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        com.google.common.base.p.F(context instanceof gz.s.b, "activity must implement " + b.class.getName(), new Object[0]);
        this.listener = (b) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b bVar = this.listener;
        if (bVar != null) {
            bVar.L0();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(rx.h.opp_dine_restaurants_map_fragment, container, false);
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("wasRestored", true);
        super.onSaveInstanceState(outState);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        x2();
        m0<p.a> m0VarG = a3().G();
        mv.a.a(this, m0VarG);
        m0VarG.observe(this, new a$d(new c()));
        q3(savedInstanceState);
        ComposeView composeViewFindViewById = view.findViewById(rx.f.map_app_bar);
        final ComposeView composeViewFindViewById2 = view.findViewById(rx.f.compose_view_filters);
        final Loader loaderFindViewById = view.findViewById(rx.f.opp_home_screen_loader);
        final ComposeView composeViewFindViewById3 = view.findViewById(rx.f.error_screen_view);
        composeViewFindViewById2.setContent(v.c(1515247158, true, new Function2() { // from class: lz.a
            public final Object invoke(Object obj, Object obj2) {
                return o.g3(this.a, loaderFindViewById, composeViewFindViewById2, composeViewFindViewById3, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        composeViewFindViewById3.setContent(v.c(-1116106579, true, new Function2() { // from class: lz.f
            public final Object invoke(Object obj, Object obj2) {
                return o.m3(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        if (composeViewFindViewById != null) {
            composeViewFindViewById.setContent(v.c(-1328509271, true, new Function2() { // from class: lz.g
                public final Object invoke(Object obj, Object obj2) {
                    return o.n3(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
        Z2().o1("MapOnly");
        a3().I(new Function0() { // from class: lz.h
            public final Object invoke() {
                return o.p3(this.a);
            }
        });
    }
}
