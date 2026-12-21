package com.go.disney.disneycruise.athome.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.MagicBandHalfStackUIUtils;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.AtHomeMagicBandGuideViewState;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.MBGuideError;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.MBGuideSuccess;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.deeplink.manager.LocalActionEntry;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment;
import com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModel;
import com.go.disney.disneycruise.widget.ErrorBanner;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0014\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0002J\b\u0010&\u001a\u00020\u0017H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment;", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenFragment;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandViewModelFactory;)V", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandGuideViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandGuideViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "localActionObserver", "Landroidx/lifecycle/Observer;", "Lcom/go/disney/disneycruise/deeplink/manager/LocalActionEntry;", "errorBannerInteractionListener", "com/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment$errorBannerInteractionListener$1", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment$errorBannerInteractionListener$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "observeMDXDeeplinkUrl", "showHalfStack", "localActionURL", "", "provideViewModel", "Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "onNetworkConnectivityLost", "observeLocalActionLiveData", "observeMagicBandViewState", "showServiceErrorBanner", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomeMagicBandGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeMagicBandGuideFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n11#2,3:169\n14#2:173\n11#3:172\n1#4:174\n*S KotlinDebug\n*F\n+ 1 AtHomeMagicBandGuideFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment\n*L\n42#1:169,3\n42#1:173\n42#1:172\n*E\n"})
public final class AtHomeMagicBandGuideFragment extends GenericServiceDrivenFragment {

    @Inject
    public AtHomeMagicBandViewModelFactory viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return AtHomeMagicBandGuideFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final Observer<LocalActionEntry> localActionObserver = new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$$ExternalSyntheticLambda1
        public final void onChanged(Object obj) {
            AtHomeMagicBandGuideFragment.localActionObserver$lambda$2(this.f$0, (LocalActionEntry) obj);
        }
    };
    private final AtHomeMagicBandGuideFragment$errorBannerInteractionListener$1 errorBannerInteractionListener = new ErrorBanner.OnInteractionListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$errorBannerInteractionListener$1
        @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
        public void onErrorBannerDismiss() {
        }

        @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
        public void onErrorBannerRetry() {
            this.this$0.getViewModel().fetchMagicBandGuide();
        }
    };

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    @JvmStatic
    public static final AtHomeMagicBandGuideFragment newInstance(Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
    }

    public final AtHomeMagicBandViewModelFactory getViewModelFactory() {
        AtHomeMagicBandViewModelFactory atHomeMagicBandViewModelFactory = this.viewModelFactory;
        if (atHomeMagicBandViewModelFactory != null) {
            return atHomeMagicBandViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(AtHomeMagicBandViewModelFactory atHomeMagicBandViewModelFactory) {
        Intrinsics.checkNotNullParameter(atHomeMagicBandViewModelFactory, "<set-?>");
        this.viewModelFactory = atHomeMagicBandViewModelFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AtHomeMagicBandGuideViewModel getViewModel() {
        return (AtHomeMagicBandGuideViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtHomeMagicBandGuideViewModel viewModel_delegate$lambda$0(AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment) {
        return (AtHomeMagicBandGuideViewModel) ViewModelProviders.of(atHomeMagicBandGuideFragment, atHomeMagicBandGuideFragment.getViewModelFactory()).get(AtHomeMagicBandGuideViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void localActionObserver$lambda$2(AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment, LocalActionEntry localActionEntry) {
        String action = localActionEntry != null ? localActionEntry.getAction() : null;
        if (Intrinsics.areEqual(action, "openExternalUrl")) {
            String url = localActionEntry.getUrl();
            if (url != null) {
                Utils.openInBrowserDialog(url, atHomeMagicBandGuideFragment.getContext());
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(action, "magic-bands/halfstack")) {
            atHomeMagicBandGuideFragment.getViewModel().onClickManageHalfStack();
        }
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
        super.onCreate(savedInstanceState);
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        GenericServiceDrivenFragment.setBottomPadding$default(this, 0, 0, 0, (int) getResources().getDimension(R$dimen.margin40), 7, null);
        observeLocalActionLiveData();
        observeMDXDeeplinkUrl();
        observeMagicBandViewState();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1", f = "AtHomeMagicBandGuideFragment.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeMagicBandGuideFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1$1", f = "AtHomeMagicBandGuideFragment.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
        static final class C00021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AtHomeMagicBandGuideFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00021(AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment, Continuation<? super C00021> continuation) {
                super(2, continuation);
                this.this$0 = atHomeMagicBandGuideFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00021(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1$1$1", f = "AtHomeMagicBandGuideFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nAtHomeMagicBandGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeMagicBandGuideFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment$observeMDXDeeplinkUrl$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
            static final class C00031 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AtHomeMagicBandGuideFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00031(AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment, Continuation<? super C00031> continuation) {
                    super(2, continuation);
                    this.this$0 = atHomeMagicBandGuideFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00031 c00031 = new C00031(this.this$0, continuation);
                    c00031.L$0 = obj;
                    return c00031;
                }

                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    if (str != null) {
                        this.this$0.showHalfStack(str);
                    }
                    return Unit.INSTANCE;
                }
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<String> magicBandHalfStackAction = this.this$0.getViewModel().getMagicBandHalfStackAction();
                    C00031 c00031 = new C00031(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(magicBandHalfStackAction, c00031, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner viewLifecycleOwner = AtHomeMagicBandGuideFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Lifecycle.State state = Lifecycle.State.CREATED;
                C00021 c00021 = new C00021(AtHomeMagicBandGuideFragment.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, c00021, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void observeMDXDeeplinkUrl() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showHalfStack(String localActionURL) {
        MagicBandHalfStackFragment.Companion companion = MagicBandHalfStackFragment.INSTANCE;
        MagicBandHalfStackUIUtils magicBandHalfStackUIUtils = MagicBandHalfStackUIUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MagicBandHalfStackFragment.Companion.newInstance$default(companion, 0, false, false, null, magicBandHalfStackUIUtils.getMagicBandHalfStackDto(contextRequireContext, localActionURL), 15, null).show(getChildFragmentManager(), AtHomeMagicBandGuideFragment.class.getSimpleName());
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment
    public GenericServiceDrivenViewModel provideViewModel() {
        return getViewModel();
    }

    private final void observeLocalActionLiveData() {
        getViewModel().getLocalActionLiveData().observe(getViewLifecycleOwner(), this.localActionObserver);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMagicBandViewState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMagicBandViewState$1", f = "AtHomeMagicBandGuideFragment.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    static final class C05001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05001(Continuation<? super C05001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeMagicBandGuideFragment.this.new C05001(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMagicBandViewState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMagicBandViewState$1$1", f = "AtHomeMagicBandGuideFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
        static final class C00041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AtHomeMagicBandGuideFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00041(AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment, Continuation<? super C00041> continuation) {
                super(2, continuation);
                this.this$0 = atHomeMagicBandGuideFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00041(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMagicBandViewState$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomeMagicBandGuideViewState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment$observeMagicBandViewState$1$1$1", f = "AtHomeMagicBandGuideFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00051 extends SuspendLambda implements Function2<AtHomeMagicBandGuideViewState, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AtHomeMagicBandGuideFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00051(AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment, Continuation<? super C00051> continuation) {
                    super(2, continuation);
                    this.this$0 = atHomeMagicBandGuideFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00051 c00051 = new C00051(this.this$0, continuation);
                    c00051.L$0 = obj;
                    return c00051;
                }

                public final Object invoke(AtHomeMagicBandGuideViewState atHomeMagicBandGuideViewState, Continuation<? super Unit> continuation) {
                    return create(atHomeMagicBandGuideViewState, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    AtHomeMagicBandGuideViewState atHomeMagicBandGuideViewState = (AtHomeMagicBandGuideViewState) this.L$0;
                    if (Intrinsics.areEqual(atHomeMagicBandGuideViewState, MBGuideSuccess.INSTANCE)) {
                        this.this$0.setBackArrow(R.color.white);
                        this.this$0.hideServiceErrorBanner();
                    } else if (Intrinsics.areEqual(atHomeMagicBandGuideViewState, MBGuideError.INSTANCE)) {
                        this.this$0.setBackgroundColor(R.color.white);
                        this.this$0.setBackArrow(R$color.polaris_active_teal);
                        this.this$0.showServiceErrorBanner();
                    }
                    return Unit.INSTANCE;
                }
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<AtHomeMagicBandGuideViewState> mbGuideViewState = this.this$0.getViewModel().getMbGuideViewState();
                    C00051 c00051 = new C00051(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(mbGuideViewState, c00051, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner viewLifecycleOwner = AtHomeMagicBandGuideFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Lifecycle.State state = Lifecycle.State.CREATED;
                C00041 c00041 = new C00041(AtHomeMagicBandGuideFragment.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, c00041, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void observeMagicBandViewState() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05001(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showServiceErrorBanner() {
        showServiceErrorBanner(R$string.banner_general_service_error_message, R$string.banner_general_service_error_title, this.errorBannerInteractionListener);
    }

    /* JADX INFO: compiled from: AtHomeMagicBandGuideFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\f\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeMagicBandGuideFragment;", "args", "Landroid/os/Bundle;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AtHomeMagicBandGuideFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @JvmStatic
        public final AtHomeMagicBandGuideFragment newInstance(Bundle args) {
            AtHomeMagicBandGuideFragment atHomeMagicBandGuideFragment = new AtHomeMagicBandGuideFragment();
            if (args != null) {
                args.putString("presentation", "stack");
            }
            atHomeMagicBandGuideFragment.setArguments(args);
            return atHomeMagicBandGuideFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance$default(this, null, 1, null)).withContainerId(com.go.disney.disneycruise.athome.R.id.fragment_container).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
