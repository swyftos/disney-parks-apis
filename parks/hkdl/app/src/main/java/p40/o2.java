package p40;

import a50.GetDateAndParkAttempt;
import a50.OnboardingFlowV3Attempt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001OB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u0019\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b+\u0010*R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R(\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070:8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lp40/o2;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "Lb60/l;", "<init>", "()V", "", "U2", "", "R2", "()Z", "i3", "h3", "Y2", "M2", "S2", "T2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "w2", "onStart", "onResume", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "waitingForResponse", "Z", "isPaused", "continueIfAuthenticated", "Lkotlin/Function0;", "primaryAction", "Lkotlin/jvm/functions/Function0;", "Q2", "()Lkotlin/jvm/functions/Function0;", "X2", "(Lkotlin/jvm/functions/Function0;)V", "Lb50/v;", "binding$delegate", "Ly40/d;", "O2", "()Lb50/v;", "binding", "Ll40/a;", "createPartyAnalytics", "Ll40/a;", "P2", "()Ll40/a;", "setCreatePartyAnalytics", "(Ll40/a;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWelcomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WelcomeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/WelcomeFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,484:1\n28#2,12:485\n28#2,12:497\n*S KotlinDebug\n*F\n+ 1 WelcomeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/WelcomeFragment\n*L\n248#1:485,12\n257#1:497,12\n*E\n"})
public final class o2 extends i40.b implements ErrorBannerFragment.d, b60.l {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private boolean continueIfAuthenticated;
    private boolean isPaused;
    public Function0<Unit> primaryAction;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean waitingForResponse;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(o2.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentWelcomeBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.v> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.v.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentWelcomeBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.v invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.v.a(view);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.WelcomeFragment$onStart$1", f = "WelcomeFragment.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayInMs;
        int label;
        final /* synthetic */ o2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j, o2 o2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$delayInMs = j;
            this.this$0 = o2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$delayInMs, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayInMs;
                this.label = 1;
                if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = this.this$0.O2().welcomeGenieLamp;
            Intrinsics.checkNotNullExpressionValue(view, "welcomeGenieLamp");
            s9.n.a(view);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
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

    private final void M2() {
        View view;
        if (R2() && (view = getView()) != null) {
            view.setVisibility(8);
        }
        X2(new Function0() { // from class: p40.e2
            public final Object invoke() {
                return o2.N2(this.a);
            }
        });
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.Z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(o2 o2Var) {
        o2Var.i3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b50.v O2() {
        return (b50.v) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final boolean R2() {
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            return prePlanningFragment.getHasSeenWelcomePage();
        }
        return false;
    }

    private final void S2() {
        this.waitingForResponse = true;
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.o0();
        }
    }

    private final void T2() {
        this.waitingForResponse = true;
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        P2();
        Intrinsics.checkNotNullExpressionValue(o2.class.getSimpleName(), "getSimpleName(...)");
        throw null;
    }

    private final void U2() {
        u1 prePlanningFragment;
        u1 prePlanningFragment2 = getPrePlanningFragment();
        if ((prePlanningFragment2 == null || !prePlanningFragment2.W2()) && (prePlanningFragment = getPrePlanningFragment()) != null) {
            prePlanningFragment.K2(new Function0() { // from class: p40.f2
                public final Object invoke() {
                    return o2.V2(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(o2 o2Var) {
        if (o2Var.isPaused) {
            o2Var.Q2().invoke();
        } else {
            u1 prePlanningFragment = o2Var.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.e3(o2Var);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(o2 o2Var) {
        if (o2Var.R2()) {
            if (((com.disney.wdpro.commons.f) o2Var).authenticationManager.isUserAuthenticated()) {
                o2Var.Q2().invoke();
            } else {
                o2Var.continueIfAuthenticated = true;
                r40.a activity = o2Var.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.interfaces.ActivityActions");
                activity.e0().o(LightBoxNavigationEntry.INSTANCE.getBuilderForSignIn(o2Var).build());
            }
        }
        if (o2Var.continueIfAuthenticated && ((com.disney.wdpro.commons.f) o2Var).authenticationManager.isUserAuthenticated()) {
            o2Var.continueIfAuthenticated = false;
            if (o2Var.R2()) {
                o2Var.Q2().invoke();
            } else {
                o2Var.U2();
            }
        }
        return Unit.INSTANCE;
    }

    private final void Y2() {
        androidx.lifecycle.r0<q.c> r0VarD0;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        androidx.lifecycle.m0<a50.e<GetDateAndParkAttempt>> m0VarQ0;
        androidx.lifecycle.m0<a50.e<OnboardingFlowV3Attempt>> m0VarD0;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarL1 = aVar.l1()) != null) {
            r0VarL1.observe(getViewLifecycleOwner(), new d(new Function1() { // from class: p40.g2
                public final Object invoke(Object obj) {
                    return o2.Z2(this.a, (m40.c) obj);
                }
            }));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (m0VarD0 = aVar2.D0()) != null) {
            m0VarD0.observe(getViewLifecycleOwner(), new d(new Function1() { // from class: p40.h2
                public final Object invoke(Object obj) {
                    return o2.d3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar3 = this.viewModel;
        if (aVar3 != null && (m0VarQ0 = aVar3.q0()) != null) {
            m0VarQ0.observe(getViewLifecycleOwner(), new d(new Function1() { // from class: p40.i2
                public final Object invoke(Object obj) {
                    return o2.e3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 != null && (r0VarF1 = aVar4.f1()) != null) {
            r0VarF1.observe(getViewLifecycleOwner(), new d(new Function1() { // from class: p40.j2
                public final Object invoke(Object obj) {
                    return o2.f3(this.a, (List) obj);
                }
            }));
        }
        z40.a aVar5 = this.viewModel;
        if (aVar5 == null || (r0VarD0 = aVar5.d0()) == null) {
            return;
        }
        r0VarD0.observe(getViewLifecycleOwner(), new d(new Function1() { // from class: p40.k2
            public final Object invoke(Object obj) {
                return o2.g3(this.a, (q.c) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(final o2 o2Var, m40.c cVar) {
        Function0<Unit> function0;
        if (cVar == m40.c.Onboarding_DayOf_NotOnboarded || cVar == m40.c.Onboarding_DayOf_Onboarded || cVar == m40.c.Onboarding_PreArrival) {
            function0 = cVar != m40.c.Onboarding_PreArrival ? new Function0() { // from class: p40.l2
                public final Object invoke() {
                    return o2.a3(this.a);
                }
            } : new Function0() { // from class: p40.m2
                public final Object invoke() {
                    return o2.b3(this.a);
                }
            };
        } else {
            function0 = new Function0() { // from class: p40.n2
                public final Object invoke() {
                    return o2.c3(this.a);
                }
            };
        }
        o2Var.X2(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(o2 o2Var) {
        o2Var.M2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(o2 o2Var) {
        o2Var.i3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(o2 o2Var) {
        o2Var.h3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d3(o2 o2Var, a50.e eVar) {
        u1 prePlanningFragment = o2Var.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.a3(o2Var)) {
            OnboardingFlowV3Attempt onboardingFlowV3Attempt = (OnboardingFlowV3Attempt) eVar.b();
            String error = onboardingFlowV3Attempt.getError();
            if (error == null || error.length() == 0) {
                o2Var.Q2().invoke();
            } else {
                onboardingFlowV3Attempt.getError();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e3(o2 o2Var, a50.e eVar) throws NoWhenBranchMatchedException {
        i40.b conflictFragment;
        u1 prePlanningFragment;
        i40.b conflictFragment2;
        if (o2Var.waitingForResponse) {
            o2Var.waitingForResponse = false;
            GetDateAndParkAttempt getDateAndParkAttempt = (GetDateAndParkAttempt) eVar.b();
            Object[] objArr = (Object[]) getDateAndParkAttempt.a().getValue();
            if (objArr == null || objArr.length == 0) {
                u1 prePlanningFragment2 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment2 != null) {
                    prePlanningFragment2.hideLoader();
                }
                u1 prePlanningFragment3 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment3 != null && (conflictFragment = prePlanningFragment3.getConflictFragment()) != null && conflictFragment.isVisible() && (prePlanningFragment = o2Var.getPrePlanningFragment()) != null && (conflictFragment2 = prePlanningFragment.getConflictFragment()) != null) {
                    conflictFragment2.w2();
                }
                u1 prePlanningFragment4 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    u1.c3(prePlanningFragment4, false, 1, null);
                }
            } else if (getDateAndParkAttempt.a().getValue() != null) {
                View view = o2Var.getView();
                if (view != null) {
                    view.setVisibility(8);
                }
                u1 prePlanningFragment5 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment5 != null) {
                    Object value = getDateAndParkAttempt.a().getValue();
                    Intrinsics.checkNotNull(value);
                    prePlanningFragment5.E2((i50.a[]) value);
                }
            } else {
                View view2 = o2Var.getView();
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                u1 prePlanningFragment6 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment6 != null) {
                    u1.J2(prePlanningFragment6, null, 1, null);
                }
                u1 prePlanningFragment7 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment7 != null) {
                    prePlanningFragment7.hideLoader();
                }
                u1 prePlanningFragment8 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment8 != null) {
                    prePlanningFragment8.k3();
                }
                u1 prePlanningFragment9 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment9 != null) {
                    prePlanningFragment9.d3();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(o2 o2Var, List list) {
        if (o2Var.waitingForResponse) {
            o2Var.waitingForResponse = false;
            if (list == null || (list.isEmpty() && o2Var.s2() != DestinationCode.DLR)) {
                View view = o2Var.getView();
                if (view != null) {
                    view.setVisibility(0);
                }
                u1 prePlanningFragment = o2Var.getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    u1.J2(prePlanningFragment, null, 1, null);
                }
                u1 prePlanningFragment2 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment2 != null) {
                    prePlanningFragment2.hideLoader();
                }
                u1 prePlanningFragment3 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment3 != null) {
                    prePlanningFragment3.k3();
                }
                u1 prePlanningFragment4 = o2Var.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    prePlanningFragment4.d3();
                }
                o2Var.v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
            u1 prePlanningFragment5 = o2Var.getPrePlanningFragment();
            if (prePlanningFragment5 != null) {
                prePlanningFragment5.hideLoader();
            }
            u1 prePlanningFragment6 = o2Var.getPrePlanningFragment();
            if (prePlanningFragment6 != null) {
                u1.c3(prePlanningFragment6, false, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(o2 o2Var, q.c cVar) {
        if (o2Var.waitingForResponse) {
            o2Var.waitingForResponse = false;
            View view = o2Var.getView();
            if (view != null) {
                view.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    private final void h3() {
        View view;
        if (R2() && (view = getView()) != null) {
            view.setVisibility(8);
        }
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.D2();
        }
        u1 prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            prePlanningFragment2.V2();
        }
        T2();
    }

    private final void i3() {
        View view;
        if (R2() && (view = getView()) != null) {
            view.setVisibility(8);
        }
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.W2()) {
            u1 prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.D2();
            }
            u1 prePlanningFragment3 = getPrePlanningFragment();
            if (prePlanningFragment3 != null) {
                prePlanningFragment3.V2();
            }
            S2();
        }
    }

    public final l40.a P2() {
        Intrinsics.throwUninitializedPropertyAccessException("createPartyAnalytics");
        return null;
    }

    public final Function0<Unit> Q2() {
        Function0<Unit> function0 = this.primaryAction;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("primaryAction");
        return null;
    }

    public final void X2(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.primaryAction = function0;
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
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.viewModel = (z40.a) androidx.lifecycle.v1.d(activity, getViewModelFactory()).a(z40.a.class);
        }
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_welcome, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
        requireActivity().finish();
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        U2();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (R2() && ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            Q2().invoke();
            return;
        }
        View view = getView();
        if (view != null) {
            s9.n.c(view, 750L, null, new Function0() { // from class: p40.d2
                public final Object invoke() {
                    return o2.W2(this.a);
                }
            }, 2, null);
        }
    }

    public void onStart() {
        if (v80.b.k(requireContext()).l()) {
            androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(300L, this, null), 3, (Object) null);
        }
        super/*com.disney.wdpro.commons.f*/.onStart();
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Y2();
        TextView textView = O2().welcomeHeader;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    @Override // i40.b
    public void w2() {
        u1 prePlanningFragment;
        FragmentManager parentFragmentManager;
        if (isHidden() || (prePlanningFragment = getPrePlanningFragment()) == null || (parentFragmentManager = prePlanningFragment.getParentFragmentManager()) == null) {
            return;
        }
        androidx.fragment.app.m0 m0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction()");
        m0VarR.u(this);
        m0VarR.k();
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
