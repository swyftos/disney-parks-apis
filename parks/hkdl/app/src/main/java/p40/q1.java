package p40;

import a50.ValidatePartyAttempt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.squareup.otto.Subscribe;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 d2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b(\u0010\u000fJ\u0019\u0010)\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b)\u0010\u000fR\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00106R\u001b\u0010U\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010c¨\u0006f"}, d2 = {"Lp40/q1;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "<init>", "()V", "", "O2", "Landroid/view/View;", "view", "G2", "(Landroid/view/View;)V", "", VirtualQueueConstants.PARK_ID_PARAM, "P2", "(Ljava/lang/String;)V", "Q2", "J2", "W2", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt40/n;", "event", "onGetParkExperiencesComplete", "(Lt40/n;)V", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "", "hasOnboarded", "Z", "showParkHopToggle", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Le60/b;", "parkTimeViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "L2", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setParkTimeViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "parkTimeViewModel$delegate", "Lkotlin/Lazy;", "K2", "()Le60/b;", "parkTimeViewModel", "Ljava/util/Date;", "operationalDate", "Ljava/util/Date;", "waitingForResponse", "Lb50/q;", "binding$delegate", "Ly40/d;", "H2", "()Lb50/q;", "binding", "Ll40/i;", "selectParkAnalytics", "Ll40/i;", "M2", "()Ll40/i;", "setSelectParkAnalytics", "(Ll40/i;)V", "Ll40/c;", "experiencesAnalytics", "Ll40/c;", "I2", "()Ll40/c;", "setExperiencesAnalytics", "(Ll40/c;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkTimeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkTimeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkTimeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,390:1\n106#2,15:391\n295#3,2:406\n*S KotlinDebug\n*F\n+ 1 ParkTimeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkTimeFragment\n*L\n78#1:391,15\n318#1:406,2\n*E\n"})
public final class q1 extends i40.b implements ErrorBannerFragment.d {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding;
    private boolean hasOnboarded;
    private Date operationalDate;

    /* JADX INFO: renamed from: parkTimeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy parkTimeViewModel;

    @Inject
    public MAViewModelFactory<e60.b> parkTimeViewModelFactory;
    private boolean showParkHopToggle = true;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean waitingForResponse;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(q1.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentParkTimeBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.q> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.q.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentParkTimeBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.q invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.q.a(view);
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class d extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m292invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<androidx.lifecycle.x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.x1 m293invoke() {
            return (androidx.lifecycle.x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<androidx.lifecycle.w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.w1 m294invoke() {
            return androidx.fragment.app.r0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lt5/a;", "invoke", "()Lt5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<t5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        public final t5.a invoke() {
            t5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (t5.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.s sVarA = androidx.fragment.app.r0.a(this.$owner$delegate);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
        }
    }

    public q1() {
        Function0 function0 = new Function0() { // from class: p40.k1
            public final Object invoke() {
                return q1.N2(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new e(new d(this)));
        this.parkTimeViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(e60.b.class), new f(lazy), new g(null, lazy), function0);
        this.binding = C0145e.a(this, b.INSTANCE);
    }

    private final void G2(View view) {
        String name;
        androidx.lifecycle.r0<Facility> r0VarA1;
        Facility facility;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        z40.a aVar = this.viewModel;
        m40.c cVar = (aVar == null || (r0VarL1 = aVar.l1()) == null) ? null : (m40.c) r0VarL1.getValue();
        if (cVar == null || cVar != m40.c.Onboarding_ParkHopper) {
            return;
        }
        M2();
        String simpleName = q1.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        z40.a aVar2 = this.viewModel;
        if (aVar2 == null || (r0VarA1 = aVar2.A1()) == null || (facility = (Facility) r0VarA1.getValue()) == null || (name = facility.getName()) == null) {
            name = "";
        }
        String str = name;
        com.disney.wdpro.commons.x time = getTime();
        Date date = this.operationalDate;
        l40.i.a(null, simpleName, str, s9.b.d(time, date != null ? Long.valueOf(date.getTime()) : null), null, null, 24, null);
        view.setVisibility(0);
    }

    private final b50.q H2() {
        return (b50.q) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final void J2() {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        z40.a aVar = this.viewModel;
        if (((aVar == null || (r0VarL1 = aVar.l1()) == null) ? null : (m40.c) r0VarL1.getValue()) == m40.c.Onboarding_ParkHopper) {
            u1 prePlanningFragment = getPrePlanningFragment();
            if ((prePlanningFragment != null ? prePlanningFragment.getCurrentFragment() : null) instanceof q1) {
                ConstraintLayout root = H2().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                G2(root);
            }
        }
    }

    private final e60.b K2() {
        return (e60.b) this.parkTimeViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.u1.c N2(q1 q1Var) {
        return q1Var.L2();
    }

    private final void O2() {
        z40.a aVar = this.viewModel;
        this.operationalDate = aVar != null ? aVar.w0() : null;
    }

    private final void P2(String parkId) {
        androidx.lifecycle.r0<String> r0VarE1;
        O2();
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarE1 = aVar.e1()) != null) {
        }
        H2().continueButton.setEnabled(!(parkId == null || StringsKt.isBlank(parkId)));
    }

    private final void Q2() {
        androidx.lifecycle.r0<Boolean> r0VarE1;
        androidx.lifecycle.m0<a50.e<ValidatePartyAttempt>> m0VarR0;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        androidx.lifecycle.r0<Boolean> r0VarW0;
        K2().getState().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.l1
            public final Object invoke(Object obj) {
                return q1.R2(this.a, (e60.a) obj);
            }
        }));
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarW0 = aVar.W0()) != null) {
            r0VarW0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.m1
                public final Object invoke(Object obj) {
                    return q1.S2(this.a, (Boolean) obj);
                }
            }));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (r0VarF1 = aVar2.f1()) != null) {
            r0VarF1.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.n1
                public final Object invoke(Object obj) {
                    return q1.T2(this.a, (List) obj);
                }
            }));
        }
        z40.a aVar3 = this.viewModel;
        if (aVar3 != null && (m0VarR0 = aVar3.R0()) != null) {
            m0VarR0.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.o1
                public final Object invoke(Object obj) {
                    return q1.U2(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 == null || (r0VarE1 = aVar4.E1()) == null) {
            return;
        }
        r0VarE1.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.p1
            public final Object invoke(Object obj) {
                return q1.V2(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(q1 q1Var, e60.a aVar) {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        if (aVar instanceof e60.a.C0023a) {
            q1Var.H2().getRoot().setVisibility(0);
            u1 prePlanningFragment = q1Var.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.hideLoader();
            }
            z40.a aVar2 = q1Var.viewModel;
            if (((aVar2 == null || (r0VarL1 = aVar2.l1()) == null) ? null : (m40.c) r0VarL1.getValue()) == m40.c.Onboarding_ParkHopper) {
                u1 prePlanningFragment2 = q1Var.getPrePlanningFragment();
                if ((prePlanningFragment2 != null ? prePlanningFragment2.getCurrentFragment() : null) instanceof q1) {
                    ConstraintLayout root = q1Var.H2().getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    q1Var.G2(root);
                }
            }
        } else {
            q1Var.J2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(q1 q1Var, Boolean bool) {
        androidx.lifecycle.r0<Boolean> r0VarW0;
        z40.a aVar = q1Var.viewModel;
        q1Var.hasOnboarded = (aVar == null || (r0VarW0 = aVar.W0()) == null) ? false : Intrinsics.areEqual(r0VarW0.getValue(), Boolean.TRUE);
        q1Var.P2(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(q1 q1Var, List list) {
        if (q1Var.waitingForResponse) {
            q1Var.waitingForResponse = false;
            if (list == null || (list.isEmpty() && q1Var.s2() != DestinationCode.DLR)) {
                q1Var.v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
            ConstraintLayout root = q1Var.H2().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            q1Var.G2(root);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(q1 q1Var, a50.e eVar) {
        androidx.lifecycle.r0<List<i50.m>> r0VarU0;
        List list;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        androidx.lifecycle.r0<List<i50.m>> r0VarU1;
        ValidatePartyAttempt validatePartyAttempt = (ValidatePartyAttempt) eVar.b();
        u1 prePlanningFragment = q1Var.getPrePlanningFragment();
        if (prePlanningFragment != null && !prePlanningFragment.a3(q1Var)) {
            return Unit.INSTANCE;
        }
        Object[] objArr = (Object[]) validatePartyAttempt.a().getValue();
        List<? extends i50.m> list2 = null;
        if (objArr != null && objArr.length != 0) {
            u1 prePlanningFragment2 = q1Var.getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                z40.a aVar = q1Var.viewModel;
                if (aVar != null && (r0VarU1 = aVar.U0()) != null) {
                    list2 = (List) r0VarU1.getValue();
                }
                prePlanningFragment2.o3(list2, (i50.a[]) validatePartyAttempt.a().getValue());
            }
            return Unit.INSTANCE;
        }
        w40.g gVar = (w40.g) validatePartyAttempt.b().getValue();
        if (gVar == null || gVar.a().isEmpty()) {
            u1 prePlanningFragment3 = q1Var.getPrePlanningFragment();
            if (prePlanningFragment3 != null) {
                prePlanningFragment3.hideLoader();
            }
            Object[] objArr2 = (Object[]) validatePartyAttempt.a().getValue();
            if (objArr2 == null || objArr2.length == 0) {
                u1 prePlanningFragment4 = q1Var.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    u1.J2(prePlanningFragment4, null, 1, null);
                }
                q1Var.v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
        } else {
            z40.a aVar2 = q1Var.viewModel;
            if (((aVar2 == null || (r0VarL1 = aVar2.l1()) == null) ? null : (m40.c) r0VarL1.getValue()) != m40.c.Onboarding_ParkHopper) {
                q1Var.I2();
                Intrinsics.checkNotNullExpressionValue(q1.class.getName(), "getName(...)");
                z40.a aVar3 = q1Var.viewModel;
                if (aVar3 == null || (r0VarU0 = aVar3.U0()) == null || (list = (List) r0VarU0.getValue()) == null) {
                    throw null;
                }
                list.size();
                throw null;
            }
            u1 prePlanningFragment5 = q1Var.getPrePlanningFragment();
            if (prePlanningFragment5 != null) {
                prePlanningFragment5.hideLoader();
            }
            u1 prePlanningFragment6 = q1Var.getPrePlanningFragment();
            if (prePlanningFragment6 != null) {
                u1.c3(prePlanningFragment6, false, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(q1 q1Var, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        q1Var.showParkHopToggle = bool.booleanValue();
        return Unit.INSTANCE;
    }

    private final void W2() {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        Object next;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        z40.a aVar = this.viewModel;
        List list = (aVar == null || (r0VarF1 = aVar.f1()) == null) ? null : (List) r0VarF1.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((i50.m) next).getIsPrimaryGuest(), Boolean.TRUE));
            i50.m mVar = (i50.m) next;
            if (mVar != null) {
                mVar.getGuestId();
            }
        }
        if (list != null) {
            z40.a aVar2 = this.viewModel;
            if (((aVar2 == null || (r0VarL1 = aVar2.l1()) == null) ? null : (m40.c) r0VarL1.getValue()) == m40.c.Onboarding_ParkHopper) {
                M2();
                Intrinsics.checkNotNullExpressionValue(q1.class.getSimpleName(), "getSimpleName(...)");
                throw null;
            }
            M2();
            Intrinsics.checkNotNullExpressionValue(q1.class.getSimpleName(), "getSimpleName(...)");
            list.size();
            throw null;
        }
    }

    public final l40.c I2() {
        Intrinsics.throwUninitializedPropertyAccessException("experiencesAnalytics");
        return null;
    }

    public final MAViewModelFactory<e60.b> L2() {
        MAViewModelFactory<e60.b> mAViewModelFactory = this.parkTimeViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkTimeViewModelFactory");
        return null;
    }

    public final l40.i M2() {
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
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
        return inflater.inflate(b40.h.fragment_park_time, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        W2();
    }

    @Subscribe
    public final void onGetParkExperiencesComplete(t40.n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        throw null;
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q2();
        Button button = H2().continueButton;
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
