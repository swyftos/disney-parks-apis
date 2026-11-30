package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020.2\u0006\u00104\u001a\u000205H\u0002J\u0018\u00106\u001a\u00020.2\u0006\u00104\u001a\u0002072\u0006\u00101\u001a\u000202H\u0002J\b\u00108\u001a\u00020.H\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012j\u0002`\u00158\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"¨\u0006:²\u0006\f\u0010;\u001a\u0004\u0018\u00010<X\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "somethingWentWrongDebugHelper", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "getSomethingWentWrongDebugHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "setSomethingWentWrongDebugHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "ptrHeader", "Lcom/disney/wdpro/ma/orion/ui/experiences/views/OrionExperiencesPtrHeader;", "handleTitleEvent", "state", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceState;", "handleStateEvents", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$ModifyExperienceScreenEventStates;", "initDependencyInjection", "Companion", "orion-ui_release", "screenState", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,154:1\n106#2,15:155\n1282#3,6:170\n85#4:176\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragment\n*L\n44#1:155,15\n79#1:170,6\n76#1:176\n*E\n"})
public final class OrionFlexModsModifyExperienceFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String FLEX_MODS_MODIFY_EXPERIENCE_CONFIG_KEY = "flexModsModifyExperienceConfigKey";
    public Trace _nr_trace;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    public SomethingWentWrongDebugHelper somethingWentWrongDebugHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "FLEX_MODS_MODIFY_EXPERIENCE_CONFIG_KEY", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionFlexModsModifyExperienceFragment newInstance(@NotNull OrionFlexModsModifyExperienceNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment = new OrionFlexModsModifyExperienceFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionFlexModsModifyExperienceFragment.FLEX_MODS_MODIFY_EXPERIENCE_CONFIG_KEY, config);
            orionFlexModsModifyExperienceFragment.setArguments(bundle);
            return orionFlexModsModifyExperienceFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$initViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$initViewModel$1", f = "OrionFlexModsModifyExperienceFragment.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionExperiencesPtrHeader $ptrHeader;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionExperiencesPtrHeader orionExperiencesPtrHeader, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ptrHeader = orionExperiencesPtrHeader;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsModifyExperienceFragment.this.new AnonymousClass1(this.$ptrHeader, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.h0<OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates> screenEvent = OrionFlexModsModifyExperienceFragment.this.getViewModel().getScreenEvent();
                final OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment = OrionFlexModsModifyExperienceFragment.this;
                final OrionExperiencesPtrHeader orionExperiencesPtrHeader = this.$ptrHeader;
                zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment.initViewModel.1.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates modifyExperienceScreenEventStates, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        orionFlexModsModifyExperienceFragment.handleStateEvents(modifyExperienceScreenEventStates, orionExperiencesPtrHeader);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (screenEvent.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$initViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$initViewModel$2", f = "OrionFlexModsModifyExperienceFragment.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsModifyExperienceFragment.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceState> screenTitleEvent = OrionFlexModsModifyExperienceFragment.this.getViewModel().getScreenTitleEvent();
                final OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment = OrionFlexModsModifyExperienceFragment.this;
                zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment.initViewModel.2.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceState modifyExperienceState, Continuation<? super Unit> continuation) {
                        orionFlexModsModifyExperienceFragment.handleTitleEvent(modifyExperienceState);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (screenTitleEvent.collect(jVar, this) == coroutine_suspended) {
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

    public OrionFlexModsModifyExperienceFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.j
            public final Object invoke() {
                return this.a.getViewModelFactory$orion_ui_release();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m313invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m314invoke() {
                return (x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(OrionFlexModsModifyExperienceFragmentViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m315invoke() {
                return s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function3 = function2;
                if (function3 != null && (aVar = (z5.a) function3.invoke()) != null) {
                    return aVar;
                }
                androidx.lifecycle.s sVarA = s0.a(lazy);
                androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
            }
        }, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionFlexModsModifyExperienceFragmentViewModel getViewModel() {
        return (OrionFlexModsModifyExperienceFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleStateEvents(OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates state, OrionExperiencesPtrHeader ptrHeader) throws NoWhenBranchMatchedException {
        if (state instanceof OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates.ModifyExperienceError) {
            OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates.ModifyExperienceError modifyExperienceError = (OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates.ModifyExperienceError) state;
            getBannerFactory$orion_ui_release().showBannerForMessageType(modifyExperienceError.getErrorType(), modifyExperienceError.getThrowable(), modifyExperienceError.getBannerActionListener());
        } else {
            if (!(state instanceof OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates.ScreenContentReceived)) {
                throw new NoWhenBranchMatchedException();
            }
            ptrHeader.setScreenContent(((OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceScreenEventStates.ScreenContentReceived) state).getPtrStates());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTitleEvent(OrionFlexModsModifyExperienceFragmentViewModel.ModifyExperienceState state) {
        getHeaderHelper().setTitle(state.getTitle());
    }

    private final void initDependencyInjection() {
        OrionFlexModsModifyExperienceSubcomponentBuilderProvider orionFlexModsModifyExperienceSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionFlexModsModifyExperienceSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceSubcomponentBuilderProvider");
        orionFlexModsModifyExperienceSubcomponentBuilderProviderRequireActivity.getFlexModsModifySubcomponentBuilder().add(new OrionFlexModsModifyExperienceModule(this)).build().inject(this);
    }

    private final void initViewModel(OrionFlexModsModifyExperienceNavData navData, OrionExperiencesPtrHeader ptrHeader) {
        androidx.lifecycle.f0.a(this).b(new AnonymousClass1(ptrHeader, null));
        androidx.lifecycle.f0.a(this).b(new AnonymousClass2(null));
        getViewModel().getWaitTimeReceiver().observe(getViewLifecycleOwner(), new OrionFlexModsModifyExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.n
            public final Object invoke(Object obj) {
                return OrionFlexModsModifyExperienceFragment.initViewModel$lambda$0(this.a, (Boolean) obj);
            }
        }));
        getViewModel().initFlow(navData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$0(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment, Boolean bool) {
        if (bool.booleanValue()) {
            orionFlexModsModifyExperienceFragment.getViewModel().loadAvailability(true, false);
        }
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final OrionFlexModsModifyExperienceFragment newInstance(@NotNull OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData) {
        return INSTANCE.newInstance(orionFlexModsModifyExperienceNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(OrionFlexModsModifyExperienceFragment orionFlexModsModifyExperienceFragment, final PtrDisneyContainer ptrDisneyContainer, final Ref.BooleanRef booleanRef, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(263720106, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment.onCreateView.<anonymous> (OrionFlexModsModifyExperienceFragment.kt:75)");
            }
            OrionFlexModsModifyExperienceFragmentViewModel.UiState uiStateOnCreateView$lambda$0$0 = onCreateView$lambda$0$0(w1.c.c(orionFlexModsModifyExperienceFragment.getViewModel().getComposeScreenState(), (Object) null, mVar, 48));
            boolean zP = mVar.P(ptrDisneyContainer);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.l
                    public final Object invoke() {
                        return OrionFlexModsModifyExperienceFragment.onCreateView$lambda$0$1$0(ptrDisneyContainer);
                    }
                };
                mVar.G(objN);
            }
            OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable(null, uiStateOnCreateView$lambda$0$0, (Function0) objN, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.m
                public final Object invoke(Object obj) {
                    return OrionFlexModsModifyExperienceFragment.onCreateView$lambda$0$2(booleanRef, ((Boolean) obj).booleanValue());
                }
            }, orionFlexModsModifyExperienceFragment.getSomethingWentWrongDebugHelper$orion_ui_release(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final OrionFlexModsModifyExperienceFragmentViewModel.UiState onCreateView$lambda$0$0(v4<? extends OrionFlexModsModifyExperienceFragmentViewModel.UiState> v4Var) {
        return (OrionFlexModsModifyExperienceFragmentViewModel.UiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$0(PtrDisneyContainer ptrDisneyContainer) {
        ptrDisneyContainer.setEnablePtr(true);
        ptrDisneyContainer.refreshComplete();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$2(Ref.BooleanRef booleanRef, boolean z) {
        booleanRef.element = z;
        return Unit.INSTANCE;
    }

    @NotNull
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final SomethingWentWrongDebugHelper getSomethingWentWrongDebugHelper$orion_ui_release() {
        SomethingWentWrongDebugHelper somethingWentWrongDebugHelper = this.somethingWentWrongDebugHelper;
        if (somethingWentWrongDebugHelper != null) {
            return somethingWentWrongDebugHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("somethingWentWrongDebugHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexModsModifyExperienceFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexModsModifyExperienceFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initDependencyInjection();
        Bundle arguments = getArguments();
        if (arguments == null || (orionFlexModsModifyExperienceNavData = (OrionFlexModsModifyExperienceNavData) arguments.getParcelable(FLEX_MODS_MODIFY_EXPERIENCE_CONFIG_KEY)) == null) {
            TraceMachine.exitMethod();
            return null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        OrionExperiencesPtrHeader orionExperiencesPtrHeader = new OrionExperiencesPtrHeader(contextRequireContext);
        initViewModel(orionFlexModsModifyExperienceNavData, orionExperiencesPtrHeader);
        View viewInflate = inflater.inflate(R.layout.fragment_orion_modify, container, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        final PtrDisneyContainer ptrDisneyContainerFindViewById = viewGroup.findViewById(R.id.experiencesPtr);
        ptrDisneyContainerFindViewById.addPtrUIHandler(orionExperiencesPtrHeader);
        ptrDisneyContainerFindViewById.setHeaderView(orionExperiencesPtrHeader);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ptrDisneyContainerFindViewById.setPtrHandler(new e80.b() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragment.onCreateView.1
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                return booleanRef.element;
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                ptrDisneyContainerFindViewById.setEnabled(false);
                ptrDisneyContainerFindViewById.showLoadingHeader();
                this.getViewModel().loadAvailability(false, false);
            }

            public void onRefreshFinish() {
                ptrDisneyContainerFindViewById.setEnabled(true);
            }
        });
        ((ViewGroup) viewGroup.findViewById(R.id.composeViewContainer)).addView(MAFragmentComposeExtensionsKt.setContent(this, v1.v.c(263720106, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.k
            public final Object invoke(Object obj, Object obj2) {
                return OrionFlexModsModifyExperienceFragment.onCreateView$lambda$0(this.a, ptrDisneyContainerFindViewById, booleanRef, (n1.m) obj, ((Integer) obj2).intValue());
            }
        })));
        TraceMachine.exitMethod();
        return viewGroup;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setSomethingWentWrongDebugHelper$orion_ui_release(@NotNull SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        Intrinsics.checkNotNullParameter(somethingWentWrongDebugHelper, "<set-?>");
        this.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionFlexModsModifyExperienceFragmentViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
