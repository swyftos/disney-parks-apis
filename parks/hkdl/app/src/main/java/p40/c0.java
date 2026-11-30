package p40;

import android.annotation.SuppressLint;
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
import i50.V3EAExperience;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated(message = "Get Expedited Access is deprecated and will be removed in future releases.")
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001_B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\u0006J-\u0010\r\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b'\u0010&R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lp40/c0;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "Lr40/c;", "<init>", "()V", "", "I2", "", "Li50/k;", "eaExperiences", "uEAExperiences", "N2", "([Li50/k;[Li50/k;)V", "M2", "handleContinue", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Ljs/n;", "facilityStatusRepository", "Ljs/n;", "G2", "()Ljs/n;", "setFacilityStatusRepository", "(Ljs/n;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ls50/c;", "adapter", "Ls50/c;", "Lb50/i;", "binding$delegate", "Ly40/d;", "D2", "()Lb50/i;", "binding", "Ll40/b;", "eaExperiencesAnalytics", "Ll40/b;", "E2", "()Ll40/b;", "setEaExperiencesAnalytics", "(Ll40/b;)V", "Ls40/a;", "facilityManager", "Ls40/a;", "F2", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "Lm60/e;", "linkedGuestUtils", "Lm60/e;", "H2", "()Lm60/e;", "setLinkedGuestUtils", "(Lm60/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetExpeditedAccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,366:1\n1400#2,2:367\n13805#2,2:373\n1563#3:369\n1634#3,3:370\n774#3:375\n865#3,2:376\n37#4,2:378\n37#4,2:380\n*S KotlinDebug\n*F\n+ 1 GetExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment\n*L\n161#1:367,2\n247#1:373,2\n291#1:369\n291#1:370,3\n250#1:375\n250#1:376,2\n258#1:378,2\n261#1:380,2\n*E\n"})
public final class c0 extends i40.b implements ErrorBannerFragment.d, r40.c {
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
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(c0.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", 0))};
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

    @SuppressLint({"NotifyDataSetChanged"})
    private final void I2() {
        androidx.lifecycle.r0<i50.k[]> r0VarU;
        dp.g gVarA = G2().a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "retrieveWaitTimesForDestination(...)");
        gu.j0.a(gVarA).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.z
            public final Object invoke(Object obj) {
                return c0.J2(this.a, (dp.g) obj);
            }
        }));
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarU = aVar.U()) == null) {
            return;
        }
        r0VarU.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.a0
            public final Object invoke(Object obj) {
                return c0.K2(this.a, (i50.k[]) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J2(c0 c0Var, dp.g gVar) {
        s50.c cVar = c0Var.adapter;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(final c0 c0Var, i50.k[] kVarArr) {
        androidx.lifecycle.r0<i50.k[]> r0VarU;
        final i50.k[] kVarArr2;
        z40.a aVar;
        androidx.lifecycle.r0<String[]> r0VarH1;
        androidx.lifecycle.r0<i50.k[]> r0VarU2;
        u1 prePlanningFragment = c0Var.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.a3(c0Var)) {
            z40.a aVar2 = c0Var.viewModel;
            if (((aVar2 == null || (r0VarU2 = aVar2.U()) == null) ? null : (i50.k[]) r0VarU2.getValue()) != null) {
                z40.a aVar3 = c0Var.viewModel;
                if (aVar3 != null && (r0VarU = aVar3.U()) != null && (kVarArr2 = (i50.k[]) r0VarU.getValue()) != null && (aVar = c0Var.viewModel) != null && (r0VarH1 = aVar.H1()) != null) {
                    r0VarH1.observe(c0Var.getViewLifecycleOwner(), new c(new Function1() { // from class: p40.b0
                        public final Object invoke(Object obj) {
                            return c0.L2(this.a, kVarArr2, (String[]) obj);
                        }
                    }));
                }
            } else {
                c0Var.handleContinue();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L2(c0 c0Var, i50.k[] kVarArr, String[] strArr) {
        androidx.lifecycle.r0<String[]> r0VarH1;
        String[] strArr2;
        androidx.lifecycle.r0<String[]> r0VarH2;
        z40.a aVar = c0Var.viewModel;
        if (((aVar == null || (r0VarH2 = aVar.H1()) == null) ? null : (String[]) r0VarH2.getValue()) != null) {
            z40.a aVar2 = c0Var.viewModel;
            if (aVar2 != null && (r0VarH1 = aVar2.H1()) != null && (strArr2 = (String[]) r0VarH1.getValue()) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new ArrayList();
                for (String str : strArr2) {
                    ((List) objectRef.element).add(new V3EAExperience(str, null, null, null, null, null, null, 126, null));
                }
                Iterable iterable = (Iterable) objectRef.element;
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                if (it.hasNext()) {
                    i50.k kVar = (i50.k) it.next();
                    c0Var.F2();
                    kVar.getFacilityId();
                    throw null;
                }
                List mutableList = CollectionsKt.toMutableList(arrayList);
                objectRef.element = mutableList;
                if (kVarArr.length == 0 && mutableList.isEmpty()) {
                    c0Var.M2();
                } else {
                    u1 prePlanningFragment = c0Var.getPrePlanningFragment();
                    if (prePlanningFragment != null) {
                        prePlanningFragment.hideLoader();
                    }
                    c0Var.D2().getExpeditedAccessGroup.setVisibility(0);
                    c0Var.N2(kVarArr, (i50.k[]) ((Collection) objectRef.element).toArray(new i50.k[0]));
                    s50.c cVar = c0Var.adapter;
                    if (cVar != null) {
                        cVar.M(kVarArr, (i50.k[]) ((Collection) objectRef.element).toArray(new i50.k[0]));
                    }
                }
            }
        } else if (kVarArr.length == 0) {
            c0Var.M2();
        } else {
            u1 prePlanningFragment2 = c0Var.getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.hideLoader();
            }
            c0Var.D2().getExpeditedAccessGroup.setVisibility(0);
            c0Var.N2(kVarArr, null);
            s50.c cVar2 = c0Var.adapter;
            if (cVar2 != null) {
                cVar2.M(kVarArr, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void M2() {
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        E2();
        Intrinsics.checkNotNullExpressionValue(c0.class.getSimpleName(), "getSimpleName(...)");
        throw null;
    }

    private final void N2(i50.k[] eaExperiences, i50.k[] uEAExperiences) {
        String ancestorThemePark;
        b50.t tVarM2;
        TextView textView;
        androidx.lifecycle.r0<Facility> r0VarA1;
        Facility facility;
        androidx.lifecycle.r0<Facility> r0VarA2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarY1;
        Long l;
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
        long time = (aVar2 == null || (r0VarY1 = aVar2.y1()) == null || (l = (Long) r0VarY1.getValue()) == null) ? getTime().o().getTime() : l.longValue();
        z40.a aVar3 = this.viewModel;
        if (((aVar3 == null || (r0VarA2 = aVar3.A1()) == null || (facility2 = (Facility) r0VarA2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, Constants.SEMICOLON_STRING, (String) null, 2, (Object) null)) != null) {
            v2();
            throw null;
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 == null || (r0VarA1 = aVar4.A1()) == null || (facility = (Facility) r0VarA1.getValue()) == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        String str = ancestorThemePark;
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
        u1 prePlanningFragment = getPrePlanningFragment();
        String strValueOf = String.valueOf((prePlanningFragment == null || (tVarM2 = prePlanningFragment.M2()) == null || (textView = tVarM2.fragmentNameDisplay) == null) ? null : textView.getText());
        E2();
        String simpleName = c0.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        l40.b.a(null, "tools/experience/buildmyday/selectexpaccess", simpleName, eaExperiences, null, uEAExperiences, null, 0, "", time, str, "Onboarding", null, strValueOf, String.valueOf((Object) null), 2048, null);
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
        return inflater.inflate(b40.h.fragment_get_expedited_access, container, false);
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
        I2();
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
