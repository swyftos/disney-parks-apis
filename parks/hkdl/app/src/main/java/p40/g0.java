package p40;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import i50.NextAvailEAExperience;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001cB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0013\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b+\u0010*R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lp40/g0;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "Lr40/c;", "<init>", "()V", "", "M2", "", "Li50/t;", "availableExperiences", "I2", "([Li50/t;)V", "uAvailableExperiences", "K2", "([Li50/t;[Li50/t;)V", "", "unavailableExperiences", "L2", "([Li50/t;[Ljava/lang/String;)V", "handleContinue", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Ljs/n;", "facilityStatusRepository", "Ljs/n;", "G2", "()Ljs/n;", "setFacilityStatusRepository", "(Ljs/n;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ls50/c;", "adapter", "Ls50/c;", "Lb50/i;", "binding$delegate", "Ly40/d;", "D2", "()Lb50/i;", "binding", "Ll40/b;", "eaExperiencesAnalytics", "Ll40/b;", "E2", "()Ll40/b;", "setEaExperiencesAnalytics", "(Ll40/b;)V", "Lm60/e;", "linkedGuestUtils", "Lm60/e;", "H2", "()Lm60/e;", "setLinkedGuestUtils", "(Lm60/e;)V", "Ls40/a;", "facilityManager", "Ls40/a;", "F2", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetFlexExpeditedAccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetFlexExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,446:1\n1#2:447\n1400#3,2:448\n3919#3:463\n4434#3,2:464\n774#4:450\n865#4,2:451\n1878#4,3:453\n774#4:456\n865#4,2:457\n1563#4:459\n1634#4,3:460\n37#5,2:466\n*S KotlinDebug\n*F\n+ 1 GetFlexExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment\n*L\n183#1:448,2\n407#1:463\n407#1:464,2\n231#1:450\n231#1:451,2\n233#1:453,3\n299#1:456\n299#1:457,2\n360#1:459\n360#1:460,3\n410#1:466,2\n*E\n"})
public final class g0 extends i40.b implements ErrorBannerFragment.d, r40.c {
    private s50.c adapter;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);

    @Inject
    public js.n facilityStatusRepository;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(g0.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.i> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.i.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.i invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.i.a(view);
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

    private final b50.i D2() {
        return (b50.i) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final void I2(final NextAvailEAExperience[] availableExperiences) {
        androidx.lifecycle.r0<String[]> r0VarG0;
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        D2().getExpeditedAccessGroup.setVisibility(0);
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarG0 = aVar.g0()) != null) {
            r0VarG0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.d0
                public final Object invoke(Object obj) {
                    return g0.J2(this.a, availableExperiences, (String[]) obj);
                }
            }));
        }
        if (!(availableExperiences.length == 0)) {
            D2().getRoot().setVisibility(0);
        } else {
            if (getPrePlanningFragment() != null) {
                v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
            E2();
            Intrinsics.checkNotNullExpressionValue(g0.class.getSimpleName(), "getSimpleName(...)");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J2(g0 g0Var, NextAvailEAExperience[] nextAvailEAExperienceArr, String[] strArr) {
        g0Var.K2(nextAvailEAExperienceArr, null);
        g0Var.L2(nextAvailEAExperienceArr, strArr);
        return Unit.INSTANCE;
    }

    private final void K2(NextAvailEAExperience[] availableExperiences, NextAvailEAExperience[] uAvailableExperiences) {
        b50.t tVarM2;
        TextView textView;
        androidx.lifecycle.r0<Facility> r0VarA1;
        Facility facility;
        androidx.lifecycle.r0<Facility> r0VarA2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarY1;
        androidx.lifecycle.r0<List<i50.m>> r0VarU0;
        List list;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarU0 = aVar.U0()) != null && (list = (List) r0VarU0.getValue()) != null) {
            List list2 = list;
            new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                r2();
                throw null;
            }
            H2();
            throw null;
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 == null || (r0VarY1 = aVar2.y1()) == null || ((Long) r0VarY1.getValue()) == null) {
            getTime().o().getTime();
        }
        z40.a aVar3 = this.viewModel;
        if (((aVar3 == null || (r0VarA2 = aVar3.A1()) == null || (facility2 = (Facility) r0VarA2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, Constants.SEMICOLON_STRING, (String) null, 2, (Object) null)) != null) {
            v2();
            throw null;
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 != null && (r0VarA1 = aVar4.A1()) != null && (facility = (Facility) r0VarA1.getValue()) != null) {
            facility.getAncestorThemePark();
        }
        z40.a aVar5 = this.viewModel;
        if (aVar5 != null && aVar5.n0() != null) {
            r2();
            z40.a aVar6 = this.viewModel;
            if (aVar6 == null) {
                throw null;
            }
            z40.a.H0(aVar6, null, 1, null);
            throw null;
        }
        E2();
        Intrinsics.checkNotNullExpressionValue(g0.class.getSimpleName(), "getSimpleName(...)");
        z40.a aVar7 = this.viewModel;
        if (aVar7 != null) {
            aVar7.u0();
        }
        u1 prePlanningFragment = getPrePlanningFragment();
        String.valueOf((prePlanningFragment == null || (tVarM2 = prePlanningFragment.M2()) == null || (textView = tVarM2.fragmentNameDisplay) == null) ? null : textView.getText());
        throw null;
    }

    private final void L2(NextAvailEAExperience[] availableExperiences, String[] unavailableExperiences) {
        String[] strArr = null;
        if (unavailableExperiences != null) {
            ArrayList arrayList = new ArrayList();
            if (unavailableExperiences.length > 0) {
                String str = unavailableExperiences[0];
                F2();
                throw null;
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        }
        s50.c cVar = this.adapter;
        if (cVar != null) {
            cVar.N(availableExperiences, strArr);
        }
    }

    private final void M2() {
        androidx.lifecycle.r0<NextAvailEAExperience[]> r0VarE0;
        dp.g gVarA = G2().a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "retrieveWaitTimesForDestination(...)");
        gu.j0.a(gVarA).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.e0
            public final Object invoke(Object obj) {
                return g0.N2(this.a, (dp.g) obj);
            }
        }));
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarE0 = aVar.e0()) == null) {
            return;
        }
        r0VarE0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.f0
            public final Object invoke(Object obj) {
                return g0.O2(this.a, (NextAvailEAExperience[]) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(g0 g0Var, dp.g gVar) {
        s50.c cVar = g0Var.adapter;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(g0 g0Var, NextAvailEAExperience[] nextAvailEAExperienceArr) {
        u1 prePlanningFragment = g0Var.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.a3(g0Var)) {
            u1 prePlanningFragment2 = g0Var.getPrePlanningFragment();
            i40.b conflictFragment = prePlanningFragment2 != null ? prePlanningFragment2.getConflictFragment() : null;
            q qVar = conflictFragment instanceof q ? (q) conflictFragment : null;
            if ((qVar != null ? qVar.F2() : null) != q.c.EAFlex) {
                if (nextAvailEAExperienceArr != null) {
                    g0Var.I2(nextAvailEAExperienceArr);
                } else {
                    g0Var.handleContinue();
                }
            }
        }
        return Unit.INSTANCE;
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

    public final l40.b E2() {
        Intrinsics.throwUninitializedPropertyAccessException("eaExperiencesAnalytics");
        return null;
    }

    public final s40.a F2() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final js.n G2() {
        js.n nVar = this.facilityStatusRepository;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRepository");
        return null;
    }

    public final m60.e H2() {
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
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
        return inflater.inflate(b40.h.fragment_get_genie_plus_expedited_access, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        M2();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        m60.m mVarA = m60.g.a(getResources());
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        s50.c cVar = new s50.c(rVarRequireActivity, this);
        this.adapter = cVar;
        k60.d dVar = new k60.d(cVar);
        D2().rvContent.setItemAnimator(mVarA);
        D2().rvContent.setLayoutManager(linearLayoutManager);
        D2().rvContent.setAdapter(this.adapter);
        D2().rvContent.s(dVar);
        Button button = D2().continueButton;
        v2();
        x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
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
