package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001b\u00101\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00066²\u0006\u000e\u00105\u001a\u0004\u0018\u0001048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/d;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "band", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "", "t0", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b;", "state", "r0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b;)V", "Landroidx/appcompat/app/d;", "activity", "initDependencyInjection", "(Landroidx/appcompat/app/d;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "q0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "o0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "p0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p;", "viewModel", "Companion", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "screenState", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeComposeSettingsModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeComposeSettingsModalFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeComposeSettingsModalFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,106:1\n106#2,15:107\n85#3:122\n*S KotlinDebug\n*F\n+ 1 HawkeyeComposeSettingsModalFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeComposeSettingsModalFragment\n*L\n39#1:107,15\n50#1:122\n*E\n"})
public final class d extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String HAWKEYE_ANALYTICS_DATA = "HAWKEYE_ANALYTICS_DATA";

    @NotNull
    private static final String HAWKEYE_GUEST = "HAWKEYE_GUEST";

    @NotNull
    private static final String HAWKEYE_MAGIC_BAND_PLUS = "HAWKEYE_MAGIC_BAND_PLUS";
    public Trace _nr_trace;

    @Inject
    public MABannerFactory bannerFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<p> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.settings.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/d$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "band", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/d;", "a", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/d;", "", d.HAWKEYE_MAGIC_BAND_PLUS, "Ljava/lang/String;", d.HAWKEYE_GUEST, d.HAWKEYE_ANALYTICS_DATA, "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final d a(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo band, @NotNull HawkeyeHubGuest guest, @NotNull HawkeyeSettingsModalAnalyticsData analyticsData) {
            Intrinsics.checkNotNullParameter(band, "band");
            Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
            Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putParcelable(d.HAWKEYE_MAGIC_BAND_PLUS, band);
            bundle.putParcelable(d.HAWKEYE_GUEST, guest);
            bundle.putParcelable(d.HAWKEYE_ANALYTICS_DATA, analyticsData);
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeComposeSettingsModalFragment$initializeViewModel$1", f = "HawkeyeComposeSettingsModalFragment.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements po0.j {
            final /* synthetic */ d this$0;

            a(d dVar) {
                this.this$0 = dVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(p.b bVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                this.this$0.r0(bVar);
                return Unit.INSTANCE;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h0<p.b> screenEvent = d.this.p0().getScreenEvent();
                a aVar = new a(d.this);
                this.label = 1;
                if (screenEvent.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class c extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m432invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.settings.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class C0069d extends Lambda implements Function0<x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0069d(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x1 m433invoke() {
            return (x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final w1 m434invoke() {
            return s0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lz5/a;", "invoke", "()Lz5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<z5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @NotNull
        public final z5.a invoke() {
            z5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (z5.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.s sVarA = s0.a(this.$owner$delegate);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public d() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.b
            public final Object invoke() {
                return d.w0(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new C0069d(new c(this)));
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(p.class), new e(lazy), new f(null, lazy), function0);
    }

    private final void initDependencyInjection(androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.hub.manage.settings.di.HawkeyeSettingsModalActivitySubcomponentProvider");
        ((qx.b) activity).b0().a().a(new rx.d(activity, getViewLifecycleOwner().getLifecycle())).build().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p p0() {
        return (p) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r0(p.b state) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(state, p.b.a.INSTANCE)) {
            requireActivity().onBackPressed();
        } else {
            if (!(state instanceof p.b.SettingsModalError)) {
                throw new NoWhenBranchMatchedException();
            }
            o0().showBanner(new MABannerConfig("NEED TO USE CMS FOR ERROR MESSAGES", "Something went wrong", new MABannerConfig.CtaConfig(false, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.c
                public final Object invoke(Object obj) {
                    return d.s0(this.a, (MABannerAction) obj);
                }
            }, 1, (DefaultConstructorMarker) null), (Throwable) null, 8, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(d dVar, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        androidx.fragment.app.r activity = dVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void t0(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo band, HawkeyeHubGuest guest, HawkeyeSettingsModalAnalyticsData analyticsData) {
        f0.a(this).b(new b(null));
        p0().T(band, guest, analyticsData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(d dVar, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1909663652, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeComposeSettingsModalFragment.onCreateView.<anonymous> (HawkeyeComposeSettingsModalFragment.kt:49)");
            }
            sx.n.n(null, v0(w1.c.c(dVar.p0().getComposeScreenState(), (Object) null, mVar, 48)), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final p.HawkeyeSettingsState v0(v4<p.HawkeyeSettingsState> v4Var) {
        return (p.HawkeyeSettingsState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c w0(d dVar) {
        return dVar.q0();
    }

    @NotNull
    public final MABannerFactory o0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Bundle arguments;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo;
        Bundle arguments2;
        HawkeyeHubGuest hawkeyeHubGuest;
        Bundle arguments3;
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData;
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeComposeSettingsModalFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeComposeSettingsModalFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        androidx.appcompat.app.d dVar = rVarRequireActivity instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) rVarRequireActivity : null;
        if (dVar != null && (arguments = getArguments()) != null && (hawkeyeMagicBandPlusBaseInfo = (HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo) arguments.getParcelable(HAWKEYE_MAGIC_BAND_PLUS)) != null && (arguments2 = getArguments()) != null && (hawkeyeHubGuest = (HawkeyeHubGuest) arguments2.getParcelable(HAWKEYE_GUEST)) != null && (arguments3 = getArguments()) != null && (hawkeyeSettingsModalAnalyticsData = (HawkeyeSettingsModalAnalyticsData) arguments3.getParcelable(HAWKEYE_ANALYTICS_DATA)) != null) {
            initDependencyInjection(dVar);
            t0(hawkeyeMagicBandPlusBaseInfo, hawkeyeHubGuest, hawkeyeSettingsModalAnalyticsData);
        }
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v1.v.c(1909663652, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.a
            public final Object invoke(Object obj, Object obj2) {
                return d.u0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return content;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @NotNull
    public final MAViewModelFactory<p> q0() {
        MAViewModelFactory<p> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
