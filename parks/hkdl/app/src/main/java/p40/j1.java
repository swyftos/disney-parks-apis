package p40;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001KB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010(R(\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010\u0005\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006L"}, d2 = {"Lp40/j1;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "<init>", "()V", "", "F2", "D2", "E2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Lt40/n;", "event", "onGetParkExperiencesComplete", "(Lt40/n;)V", "onResume", "w2", "Lt40/o;", "onGetPriorityExperiencesEvent", "(Lt40/o;)V", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Ls40/a;", "facilityManager", "Ls40/a;", "C2", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "Ll40/c;", "experiencesAnalytics", "Ll40/c;", "B2", "()Ll40/c;", "setExperiencesAnalytics", "(Ll40/c;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpeningFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpeningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/OpeningFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n28#2,12:190\n28#2,12:202\n1563#3:214\n1634#3,3:215\n*S KotlinDebug\n*F\n+ 1 OpeningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/OpeningFragment\n*L\n151#1:190,12\n159#1:202,12\n68#1:214\n68#1:215,3\n*E\n"})
public final class j1 extends i40.b implements ErrorBannerFragment.d {

    @Inject
    public SharedPreferences sharedPreferences;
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
                iArr[m40.c.Onboarding_DayOf_NotOnboarded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m40.c.Onboarding_DayOf_Onboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m40.c.Preferences.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m40.c.Onboarding_PreArrival.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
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

    private final void D2() {
        androidx.lifecycle.r0<List<i50.m>> r0VarU0;
        List list;
        E2();
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        int i = b.$EnumSwitchMapping$0[t2(this.viewModel).ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            B2();
            Intrinsics.checkNotNullExpressionValue(j1.class.getSimpleName(), "getSimpleName(...)");
            z40.a aVar = this.viewModel;
            if (aVar == null || (r0VarU0 = aVar.U0()) == null || (list = (List) r0VarU0.getValue()) == null) {
                throw null;
            }
            list.size();
            throw null;
        }
    }

    private final void E2() {
        getSharedPreferences().edit().putString("recommenderLastUserId", ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).apply();
    }

    private final void F2() {
        androidx.lifecycle.r0<w40.g> r0VarR1;
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarR1 = aVar.r1()) == null) {
            return;
        }
        r0VarR1.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.i1
            public final Object invoke(Object obj) {
                return j1.G2(this.a, (w40.g) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(j1 j1Var, w40.g gVar) {
        androidx.lifecycle.r0<i50.a[]> r0VarB0;
        i50.a[] aVarArr;
        androidx.lifecycle.r0<w40.g> r0VarR1;
        w40.g gVar2;
        androidx.lifecycle.r0<String> r0VarB1;
        androidx.lifecycle.r0<w40.g> r0VarR2;
        z40.a aVar = j1Var.viewModel;
        if (((aVar == null || (r0VarR2 = aVar.r1()) == null) ? null : (w40.g) r0VarR2.getValue()) != null) {
            z40.a aVar2 = j1Var.viewModel;
            if (aVar2 != null && (r0VarR1 = aVar2.r1()) != null && (gVar2 = (w40.g) r0VarR1.getValue()) != null) {
                List<w40.h> listA = gVar2.a();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                Iterator<T> it = listA.iterator();
                while (it.hasNext()) {
                    String facilityId = ((w40.h) it.next()).getFacilityId();
                    Intrinsics.checkNotNull(facilityId);
                    arrayList.add(facilityId);
                }
                if (!arrayList.isEmpty()) {
                    j1Var.C2();
                    z40.a aVar3 = j1Var.viewModel;
                    if (aVar3 == null || (r0VarB1 = aVar3.B1()) == null) {
                        throw null;
                    }
                    throw null;
                }
            }
        } else {
            z40.a aVar4 = j1Var.viewModel;
            if (((aVar4 == null || (r0VarB0 = aVar4.b0()) == null || (aVarArr = (i50.a[]) r0VarB0.getValue()) == null) ? 0 : aVarArr.length) > 0) {
                u1 prePlanningFragment = j1Var.getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    prePlanningFragment.hideLoader();
                }
                u1 prePlanningFragment2 = j1Var.getPrePlanningFragment();
                if (prePlanningFragment2 != null) {
                    u1.c3(prePlanningFragment2, false, 1, null);
                }
            } else {
                u1 prePlanningFragment3 = j1Var.getPrePlanningFragment();
                if (prePlanningFragment3 != null) {
                    prePlanningFragment3.hideLoader();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final l40.c B2() {
        Intrinsics.throwUninitializedPropertyAccessException("experiencesAnalytics");
        return null;
    }

    public final s40.a C2() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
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
        return inflater.inflate(b40.h.fragment_opening, container, false);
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
        D2();
    }

    @Subscribe
    public final void onGetParkExperiencesComplete(t40.n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onGetPriorityExperiencesEvent(t40.o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        D2();
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        F2();
    }

    @Override // i40.b
    public void w2() {
        if (isHidden() || !isAdded()) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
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
