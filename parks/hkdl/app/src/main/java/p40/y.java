package p40;

import a50.BuildItineraryAttempt;
import a50.BuildItineraryV3Attempt;
import a50.BuildRecommendationsV3Attempt;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001GB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010!R(\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b$\u0010%\u0012\u0004\b*\u0010\u0005\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lp40/y;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "<init>", "()V", "", "P2", "H2", "O2", "N2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "w2", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Ly40/a;", "dateTimeUtils", "Ly40/a;", "M2", "()Ly40/a;", "setDateTimeUtils", "(Ly40/a;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lkotlin/Function0;", "itineraryAction", "Lkotlin/jvm/functions/Function0;", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenerateItineraryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenerateItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,275:1\n1563#2:276\n1634#2,3:277\n28#3,12:280\n28#3,12:292\n*S KotlinDebug\n*F\n+ 1 GenerateItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment\n*L\n195#1:276\n195#1:277,3\n247#1:280,12\n255#1:292,12\n*E\n"})
public final class y extends i40.b implements ErrorBannerFragment.d {

    @Inject
    public s9.a dateTimeUtils;
    private Function0<Unit> itineraryAction;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[m40.c.values().length];
            try {
                iArr[m40.c.Onboarding_ParkHopper.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m40.c.Onboarding_DayOf_NotOnboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m40.c.Onboarding_DayOf_Onboarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m40.c.Onboarding_PreArrival.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m40.c.Onboarding_RopeDrop.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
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

    private final void H2() {
        Function0<Unit> function0;
        androidx.lifecycle.r0<Long> r0VarY1;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        Long l = null;
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.S();
        }
        z40.a aVar2 = this.viewModel;
        m40.c cVar = (aVar2 == null || (r0VarL1 = aVar2.l1()) == null) ? null : (m40.c) r0VarL1.getValue();
        if ((cVar == null ? -1 : b.$EnumSwitchMapping$0[cVar.ordinal()]) == 1) {
            try {
                s9.a aVarM2 = M2();
                com.disney.wdpro.commons.x time = getTime();
                z40.a aVar3 = this.viewModel;
                if (aVar3 != null && (r0VarY1 = aVar3.y1()) != null) {
                    l = (Long) r0VarY1.getValue();
                }
                Intrinsics.checkNotNull(l);
                Date dateI = time.i(l.longValue());
                Intrinsics.checkNotNullExpressionValue(dateI, "getDate(...)");
                function0 = aVarM2.c(dateI, M2().f()) > 0 ? new Function0() { // from class: p40.u
                    public final Object invoke() {
                        return y.I2(this.a);
                    }
                } : new Function0() { // from class: p40.v
                    public final Object invoke() {
                        return y.J2(this.a);
                    }
                };
            } catch (Exception unused) {
                function0 = new Function0() { // from class: p40.w
                    public final Object invoke() {
                        return y.K2(this.a);
                    }
                };
            }
        } else {
            function0 = new Function0() { // from class: p40.x
                public final Object invoke() {
                    return y.L2(this.a);
                }
            };
        }
        this.itineraryAction = function0;
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I2(y yVar) {
        z40.a aVar = yVar.viewModel;
        if (aVar != null) {
            aVar.W();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J2(y yVar) {
        yVar.O2();
        z40.a aVar = yVar.viewModel;
        if (aVar != null) {
            aVar.W();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(y yVar) {
        yVar.O2();
        z40.a aVar = yVar.viewModel;
        if (aVar != null) {
            aVar.W();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L2(y yVar) {
        yVar.O2();
        z40.a aVar = yVar.viewModel;
        if (aVar != null) {
            aVar.W();
        }
        return Unit.INSTANCE;
    }

    private final void N2() {
        androidx.lifecycle.r0<Float> r0VarK1;
        androidx.lifecycle.r0<Long> r0VarO1;
        androidx.lifecycle.r0<Float> r0VarW1;
        androidx.lifecycle.r0<Long> r0VarX1;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        z40.a aVar = this.viewModel;
        m40.c cVar = (aVar == null || (r0VarL1 = aVar.l1()) == null) ? null : (m40.c) r0VarL1.getValue();
        int i = cVar == null ? -1 : b.$EnumSwitchMapping$0[cVar.ordinal()];
        if (i == 2 || i == 3 || i == 4) {
            s9.g gVar = s9.g.INSTANCE;
            qm.n nVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
            z40.a aVar2 = this.viewModel;
            Long l = (aVar2 == null || (r0VarO1 = aVar2.o1()) == null) ? null : (Long) r0VarO1.getValue();
            z40.a aVar3 = this.viewModel;
            Float f = (aVar3 == null || (r0VarK1 = aVar3.k1()) == null) ? null : (Float) r0VarK1.getValue();
            Intent intent = requireActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            gVar.a(nVar, "RecommenderOnboardingTime", l, f, intent);
        } else if (i == 5) {
            s9.g gVar2 = s9.g.INSTANCE;
            qm.n nVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(nVar2, "crashHelper");
            z40.a aVar4 = this.viewModel;
            Long l2 = (aVar4 == null || (r0VarX1 = aVar4.x1()) == null) ? null : (Long) r0VarX1.getValue();
            z40.a aVar5 = this.viewModel;
            Float f2 = (aVar5 == null || (r0VarW1 = aVar5.w1()) == null) ? null : (Float) r0VarW1.getValue();
            Intent intent2 = requireActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            gVar2.a(nVar2, "RecommenderRopeDropTime", l2, f2, intent2);
        }
        requireActivity().setResult(10);
        requireActivity().finish();
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    private final void O2() {
        Date dateW0;
        z40.a aVar = this.viewModel;
        if (aVar == null || (dateW0 = aVar.w0()) == null || !getTime().z(dateW0.getTime())) {
            return;
        }
        getSharedPreferences().edit().putBoolean("recommenderHasShownAllMustDos", false).apply();
    }

    private final void P2() {
        androidx.lifecycle.m0<a50.e<BuildItineraryV3Attempt>> m0VarK0;
        androidx.lifecycle.m0<a50.e<BuildItineraryAttempt>> m0VarJ0;
        androidx.lifecycle.m0<a50.e<BuildRecommendationsV3Attempt>> m0VarL0;
        z40.a aVar = this.viewModel;
        if (aVar != null && (m0VarL0 = aVar.l0()) != null) {
            m0VarL0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.r
                public final Object invoke(Object obj) {
                    return y.Q2(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (m0VarJ0 = aVar2.j0()) != null) {
            m0VarJ0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.s
                public final Object invoke(Object obj) {
                    return y.R2(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar3 = this.viewModel;
        if (aVar3 == null || (m0VarK0 = aVar3.k0()) == null) {
            return;
        }
        m0VarK0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.t
            public final Object invoke(Object obj) {
                return y.S2(this.a, (a50.e) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(y yVar, a50.e eVar) {
        String error = ((BuildRecommendationsV3Attempt) eVar.b()).getError();
        if (error == null || StringsKt.isBlank(error)) {
            yVar.N2();
        } else {
            View view = yVar.getView();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(y yVar, a50.e eVar) {
        String error = ((BuildItineraryAttempt) eVar.b()).getError();
        if (error == null || StringsKt.isBlank(error)) {
            yVar.N2();
        } else {
            View view = yVar.getView();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(y yVar, a50.e eVar) {
        String error = ((BuildItineraryV3Attempt) eVar.b()).getError();
        if (error == null || StringsKt.isBlank(error)) {
            yVar.N2();
        } else {
            View view = yVar.getView();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        return Unit.INSTANCE;
    }

    public final s9.a M2() {
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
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
        return inflater.inflate(b40.h.fragment_generate_itinerary, container, false);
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
        H2();
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        P2();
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
