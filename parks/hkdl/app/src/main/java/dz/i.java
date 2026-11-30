package dz;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.google.common.base.p;
import java.util.List;
import k1.n3;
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
import mv.a$a;
import mv.k;
import s1.v;
import tu.MobileOrderListAppBarModel;
import wu.m;
import wu.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002-.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Ldz/i;", "Luy/d;", "<init>", "()V", "Ldz/j$b;", "event", "", "U2", "(Ldz/j$b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "A2", "Ldz/i$b;", "listener", "Ldz/i$b;", "Ldz/j;", "viewModel$delegate", "Lkotlin/Lazy;", "S2", "()Ldz/j;", "viewModel", "Lpu/i;", "viewModelFactory", "Lpu/i;", "T2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeFiltersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeFiltersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,144:1\n65#2,2:145\n50#2:147\n67#2:148\n40#2,3:149\n43#2:153\n40#3:152\n1282#4,6:154\n1282#4,6:160\n1282#4,6:166\n1282#4,6:172\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeFiltersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment\n*L\n69#1:145,2\n69#1:147\n69#1:148\n39#1:149,3\n39#1:153\n39#1:152\n79#1:154,6\n94#1:160,6\n98#1:166,6\n86#1:172,6\n*E\n"})
public final class i extends uy.d {
    private b listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: dz.a
        public final Object invoke() {
            return i.c3(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: dz.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ldz/i$a;", "", "<init>", "()V", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "()Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FragmentNavigationEntry a() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new i()).withAnimations(new p70.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Ldz/i$b;", "", "Lfz/a;", "K0", "()Lfz/a;", "", "T", "()V", "b0", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        fz.a K0();

        void T();

        void b0();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderHomeFiltersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment\n*L\n1#1,67:1\n69#2:68\n*E\n"})
    public static final class c implements Function1<j.b, Unit> {
        public c() {
        }

        public final void a(j.b bVar) {
            i.this.U2(bVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    private final j S2() {
        return (j) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U2(final j.b event) {
        b bVar;
        if (event instanceof j.b.a) {
            j.b.a aVar = (j.b.a) event;
            uy.d.v2(this, aVar.a(), aVar.getHeader(), new Function0() { // from class: dz.c
                public final Object invoke() {
                    return i.V2(this.a, event);
                }
            }, null, 8, null);
        } else {
            if (!(event instanceof j.b.C0032b) || (bVar = this.listener) == null) {
                return;
            }
            bVar.T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(i iVar, j.b bVar) {
        iVar.S2().M(((j.b.a) bVar).getFilter());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(final i iVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1134671575, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.onViewCreated.<anonymous> (MobileOrderHomeFiltersFragment.kt:71)");
            }
            n3 n3VarB = d0.b(iVar.S2().J(), new j.MobileOrderFiltersState(null, null, null, null, 15, null), (CoroutineContext) null, composer, 0, 2);
            List<m> listB = ((j.MobileOrderFiltersState) n3VarB.getValue()).b();
            String titleFiltersApplied = ((j.MobileOrderFiltersState) n3VarB.getValue()).getTitleFiltersApplied();
            String titleFiltersAppliedContentDescription = ((j.MobileOrderFiltersState) n3VarB.getValue()).getTitleFiltersAppliedContentDescription();
            String closeButtonContentDescription = ((j.MobileOrderFiltersState) n3VarB.getValue()).getCloseButtonContentDescription();
            boolean zR = composer.R(iVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: dz.d
                    public final Object invoke() {
                        return i.X2(this.a);
                    }
                };
                composer.I(objO);
            }
            MobileOrderListAppBarModel mobileOrderListAppBarModel = new MobileOrderListAppBarModel(0, titleFiltersApplied, null, null, (Function0) objO, closeButtonContentDescription, titleFiltersAppliedContentDescription, null, v.e(-1961119869, true, new Function2() { // from class: dz.e
                public final Object invoke(Object obj, Object obj2) {
                    return i.Y2(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), 141, null);
            String applyFilterCtaText = iVar.S2().getApplyFilterCtaText();
            boolean zR2 = composer.R(iVar);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function0() { // from class: dz.f
                    public final Object invoke() {
                        return i.a3(this.a);
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zR3 = composer.R(iVar);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                objO3 = new Function2() { // from class: dz.g
                    public final Object invoke(Object obj, Object obj2) {
                        return i.b3(this.a, (m) obj, (n) obj2);
                    }
                };
                composer.I(objO3);
            }
            ez.h.f(mobileOrderListAppBarModel, null, listB, applyFilterCtaText, function0, (Function2) objO3, composer, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(i iVar) {
        iVar.S2().O();
        b bVar = iVar.listener;
        if (bVar != null) {
            bVar.b0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(final i iVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1961119869, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.onViewCreated.<anonymous>.<anonymous> (MobileOrderHomeFiltersFragment.kt:83)");
            }
            String resetFiltersCtaText = iVar.S2().getResetFiltersCtaText();
            boolean zR = composer.R(iVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: dz.h
                    public final Object invoke() {
                        return i.Z2(this.a);
                    }
                };
                composer.I(objO);
            }
            ez.m.e(null, resetFiltersCtaText, (Function0) objO, composer, 0, 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(i iVar) {
        iVar.S2().N();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(i iVar) {
        iVar.S2().E();
        com.disney.wdpro.aligator.c cVarS2 = iVar.s2();
        if (cVarS2 != null) {
            cVarS2.j();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(i iVar, m mVar, n nVar) {
        Intrinsics.checkNotNullParameter(mVar, "<unused var>");
        Intrinsics.checkNotNullParameter(nVar, "filterToggle");
        if (iVar.z2(nVar)) {
            iVar.S2().F(nVar);
        } else {
            iVar.S2().M(nVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j c3(i iVar) {
        r rVarRequireActivity = iVar.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        iVar.T2();
        return (j) v1.d(rVarRequireActivity, (u1.c) null).a(j.class);
    }

    @Override // uy.d
    public void A2() {
        S2().G();
    }

    public final pu.i<j> T2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uy.d
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        p.F(context instanceof b, "activity must implement " + b.class.getName(), new Object[0]);
        this.listener = (b) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.K0();
        }
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(rx.h.opp_fragment_home_filters, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<j.b> m0VarK = S2().K();
        mv.a.a(this, m0VarK);
        m0VarK.observe(this, new a$a(new c()));
        view.findViewById(rx.f.compose_filter_sheet).setContent(v.c(1134671575, true, new Function2() { // from class: dz.b
            public final Object invoke(Object obj, Object obj2) {
                return i.W2(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        S2().H();
    }
}
