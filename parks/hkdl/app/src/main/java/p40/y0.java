package p40;

import a50.JoinVirtualQueueAttempt;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueuePtrHeader;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0003:\u0001IB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010!R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lp40/y0;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "<init>", "()V", "", "F2", "E2", "I2", "handleContinue", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueuePtrHeader;", "headerView", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueuePtrHeader;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lb50/n;", "binding$delegate", "Ly40/d;", "C2", "()Lb50/n;", "binding", "", "hasRanCurrentPageActivate", "Z", "isVQJoined", "Ll40/f;", "joinVQAnalytics", "Ll40/f;", "D2", "()Ll40/f;", "setJoinVQAnalytics", "(Ll40/f;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Deprecated(message = "Join Virtual Queue flow is deprecated and will be removed in future releases.")
@Instrumented
@SourceDebugExtension({"SMAP\nJoinVirtualQueueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinVirtualQueueFragment.kt\ncom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,538:1\n1400#2,2:539\n13805#2,2:549\n1563#3:541\n1634#3,3:542\n1869#3,2:545\n1869#3,2:547\n37#4,2:551\n*S KotlinDebug\n*F\n+ 1 JoinVirtualQueueFragment.kt\ncom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment\n*L\n270#1:539,2\n400#1:549,2\n484#1:541\n484#1:542,3\n497#1:545,2\n512#1:547,2\n413#1:551,2\n*E\n"})
public final class y0 extends i40.b implements ErrorBannerFragment.d {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private boolean hasRanCurrentPageActivate;
    private JoinVirtualQueuePtrHeader headerView;
    private boolean isVQJoined;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(y0.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentJoinVqBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.n> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.n.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentJoinVqBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.n invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.n.a(view);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final b50.n C2() {
        return (b50.n) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final void E2() {
        androidx.lifecycle.r0<Set<String>> r0VarC1;
        Set<String> set;
        z40.a aVar;
        z40.a aVar2 = this.viewModel;
        if (aVar2 == null || (r0VarC1 = aVar2.C1()) == null || (set = (Set) r0VarC1.getValue()) == null || (aVar = this.viewModel) == null) {
            return;
        }
        aVar.i0(set);
    }

    private final void F2() {
        androidx.lifecycle.m0<a50.e<JoinVirtualQueueAttempt>> m0VarA0;
        androidx.lifecycle.r0<i50.n[]> r0VarV;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarV = aVar.V()) != null) {
            r0VarV.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.w0
                public final Object invoke(Object obj) {
                    return y0.G2(this.a, (i50.n[]) obj);
                }
            }));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 == null || (m0VarA0 = aVar2.A0()) == null) {
            return;
        }
        m0VarA0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.x0
            public final Object invoke(Object obj) {
                return y0.H2(this.a, (a50.e) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(y0 y0Var, i50.n[] nVarArr) {
        androidx.lifecycle.r0<i50.n[]> r0VarV;
        i50.n[] nVarArr2;
        androidx.lifecycle.r0<Facility> r0VarA1;
        Facility facility;
        androidx.lifecycle.r0<Facility> r0VarA2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarY1;
        androidx.lifecycle.r0<List<i50.m>> r0VarU0;
        List list;
        androidx.lifecycle.r0<i50.n[]> r0VarV2;
        u1 prePlanningFragment = y0Var.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            if (prePlanningFragment.a3(y0Var)) {
                z40.a aVar = y0Var.viewModel;
                if (((aVar == null || (r0VarV2 = aVar.V()) == null) ? null : (i50.n[]) r0VarV2.getValue()) != null) {
                    z40.a aVar2 = y0Var.viewModel;
                    if (aVar2 != null && (r0VarV = aVar2.V()) != null && (nVarArr2 = (i50.n[]) r0VarV.getValue()) != null) {
                        u1 prePlanningFragment2 = y0Var.getPrePlanningFragment();
                        if (prePlanningFragment2 != null) {
                            prePlanningFragment2.hideLoader();
                        }
                        if (nVarArr2.length == 0) {
                            y0Var.I2();
                        } else {
                            y0Var.C2().joinQueueGroup.setVisibility(0);
                            z40.a aVar3 = y0Var.viewModel;
                            if (aVar3 != null && (r0VarU0 = aVar3.U0()) != null && (list = (List) r0VarU0.getValue()) != null) {
                                list.size();
                            }
                            z40.a aVar4 = y0Var.viewModel;
                            if (aVar4 == null || (r0VarY1 = aVar4.y1()) == null || ((Long) r0VarY1.getValue()) == null) {
                                y0Var.getTime().o().getTime();
                            }
                            z40.a aVar5 = y0Var.viewModel;
                            if (((aVar5 == null || (r0VarA2 = aVar5.A1()) == null || (facility2 = (Facility) r0VarA2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, Constants.SEMICOLON_STRING, (String) null, 2, (Object) null)) != null) {
                                y0Var.v2();
                                throw null;
                            }
                            z40.a aVar6 = y0Var.viewModel;
                            if (aVar6 != null && (r0VarA1 = aVar6.A1()) != null && (facility = (Facility) r0VarA1.getValue()) != null) {
                                facility.getAncestorThemePark();
                            }
                            y0Var.I2();
                        }
                    }
                } else {
                    u1 prePlanningFragment3 = y0Var.getPrePlanningFragment();
                    if (prePlanningFragment3 != null) {
                        if (prePlanningFragment3.getPreviousPage() > prePlanningFragment3.getCurrentPage()) {
                            prePlanningFragment3.onBackPressed();
                        } else {
                            y0Var.handleContinue();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H2(y0 y0Var, a50.e eVar) {
        JoinVirtualQueueAttempt joinVirtualQueueAttempt = eVar != null ? (JoinVirtualQueueAttempt) eVar.a() : null;
        if (joinVirtualQueueAttempt != null) {
            joinVirtualQueueAttempt.a();
        }
        if (joinVirtualQueueAttempt != null) {
            joinVirtualQueueAttempt.getVirtualQueuePositionsResponse();
        }
        y0Var.v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    private final void I2() {
        C2().joinQueueGroup.setVisibility(4);
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        D2();
        Intrinsics.checkNotNullExpressionValue(y0.class.getSimpleName(), "getSimpleName(...)");
        throw null;
    }

    private final void handleContinue() {
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        u1 prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            u1.c3(prePlanningFragment2, false, 1, null);
        }
    }

    public final l40.f D2() {
        Intrinsics.throwUninitializedPropertyAccessException("joinVQAnalytics");
        return null;
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_join_vq, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        this.hasRanCurrentPageActivate = false;
        if (this.isVQJoined) {
            this.isVQJoined = false;
            C2().pullToRefreshContainer.setEnabled(false);
            C2().pullToRefreshContainer.H();
            E2();
            C2().pullToRefreshContainer.E();
        }
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        F2();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        JoinVirtualQueuePtrHeader joinVirtualQueuePtrHeader = new JoinVirtualQueuePtrHeader(contextRequireContext);
        this.headerView = joinVirtualQueuePtrHeader;
        v2();
        joinVirtualQueuePtrHeader.setRecommenderThemer(null);
        PtrDisneyContainer ptrDisneyContainer = C2().pullToRefreshContainer;
        JoinVirtualQueuePtrHeader joinVirtualQueuePtrHeader2 = this.headerView;
        if (joinVirtualQueuePtrHeader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            joinVirtualQueuePtrHeader2 = null;
        }
        ptrDisneyContainer.f(joinVirtualQueuePtrHeader2);
        PtrDisneyContainer ptrDisneyContainer2 = C2().pullToRefreshContainer;
        JoinVirtualQueuePtrHeader joinVirtualQueuePtrHeader3 = this.headerView;
        if (joinVirtualQueuePtrHeader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            joinVirtualQueuePtrHeader3 = null;
        }
        ptrDisneyContainer2.setHeaderView(joinVirtualQueuePtrHeader3);
        C2().pullToRefreshContainer.setEnabled(true);
        PtrDisneyContainer ptrDisneyContainer3 = C2().pullToRefreshContainer;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
