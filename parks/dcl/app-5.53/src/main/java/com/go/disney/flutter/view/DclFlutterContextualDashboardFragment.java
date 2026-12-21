package com.go.disney.flutter.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.engines.ContextualDashboardEngine;
import com.go.disney.flutter.engines.FlutterEngineBase;
import com.go.disney.flutter.listeners.ContextualDashboardListener;
import com.go.disney.flutter.workers.WarmUpWorker;
import io.flutter.embedding.engine.FlutterEngineCache;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DclFlutterContextualDashboardFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0014J\b\u0010\u001d\u001a\u00020\u0012H\u0014J\b\u0010\u001e\u001a\u00020\u0012H\u0014J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0012H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment;", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "<init>", "()V", "contextualDashboardListener", "Lcom/go/disney/flutter/listeners/ContextualDashboardListener;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "isViewCreated", "", "workManager", "Landroidx/work/WorkManager;", "warmWorker", "Landroidx/work/OneTimeWorkRequest;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onDataRefreshStarted", "onDataRefresh", "onDataRefreshFailure", "onErrorBannerDismiss", "onErrorBannerRetry", "addContextualObservers", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDclFlutterContextualDashboardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFlutterContextualDashboardFragment.kt\ncom/go/disney/flutter/view/DclFlutterContextualDashboardFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n*L\n1#1,165:1\n27#2:166\n27#2:167\n27#2:168\n27#2:169\n27#2:170\n27#2:171\n*S KotlinDebug\n*F\n+ 1 DclFlutterContextualDashboardFragment.kt\ncom/go/disney/flutter/view/DclFlutterContextualDashboardFragment\n*L\n129#1:166\n134#1:167\n139#1:168\n144#1:169\n149#1:170\n154#1:171\n*E\n"})
public class DclFlutterContextualDashboardFragment extends DclFlutterBaseFragment implements ErrorBanner.OnInteractionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ContextualDashboardListener contextualDashboardListener;
    private boolean isViewCreated;
    private NetworkConnectionHelper networkConnectionHelper;
    private ShipNetworkViewModel shipNetworkViewModel;
    private OneTimeWorkRequest warmWorker;
    private WorkManager workManager;

    /* JADX INFO: compiled from: DclFlutterContextualDashboardFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment$Companion;", "", "<init>", "()V", "EXTRA_CACHED_ENGINE_ID", "", "EXTRA_ENGINE_TYPE", "TAG", "newInstance", "Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "cacheId", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DclFlutterContextualDashboardFragment newInstance(EngineType flutterEngineEnum, String cacheId) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            DclFlutterContextualDashboardFragment dclFlutterContextualDashboardFragment = new DclFlutterContextualDashboardFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("engineType", flutterEngineEnum);
            bundle.putString("cached_engine_id", cacheId);
            dclFlutterContextualDashboardFragment.setArguments(bundle);
            return dclFlutterContextualDashboardFragment;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.shipNetworkViewModel = ViewModelProviders.of(this, getCommonComponent().provideViewModelFactory()).get(ShipNetworkViewModel.class);
        this.networkConnectionHelper = getCommonComponent().provideNetworkConnectionHelper();
        this.workManager = WorkManager.getInstance(requireActivity().getApplicationContext());
        this.warmWorker = new OneTimeWorkRequest.Builder(WarmUpWorker.class).build();
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$onCreateView$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclFlutterContextualDashboardFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$onCreateView$1", f = "DclFlutterContextualDashboardFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFlutterContextualDashboardFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DclFlutterContextualDashboardFragment dclFlutterContextualDashboardFragment = DclFlutterContextualDashboardFragment.this;
            FlutterEngineBase flutterManager = dclFlutterContextualDashboardFragment.getFlutterManager();
            Intrinsics.checkNotNull(flutterManager, "null cannot be cast to non-null type com.go.disney.flutter.engines.ContextualDashboardEngine");
            dclFlutterContextualDashboardFragment.contextualDashboardListener = (ContextualDashboardEngine) flutterManager;
            ContextualDashboardListener contextualDashboardListener = DclFlutterContextualDashboardFragment.this.contextualDashboardListener;
            if (contextualDashboardListener != null) {
                contextualDashboardListener.initComponents();
            }
            DclFlutterContextualDashboardFragment.this.addContextualObservers();
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        WorkRequest workRequest = null;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        if (!this.isViewCreated) {
            ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
            if (contextualDashboardListener != null) {
                contextualDashboardListener.nativeReady();
            }
            getFlutterManager().refreshInitialPage();
            this.isViewCreated = true;
        }
        if (FlutterEngineCache.getInstance().get("DclEngine") == null) {
            getMickeyLoader().setVisibility(0);
            WorkManager workManager = this.workManager;
            if (workManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workManager");
                workManager = null;
            }
            WorkRequest workRequest2 = this.warmWorker;
            if (workRequest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("warmWorker");
                workRequest2 = null;
            }
            workManager.enqueue(workRequest2);
            WorkManager workManager2 = this.workManager;
            if (workManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workManager");
                workManager2 = null;
            }
            WorkRequest workRequest3 = this.warmWorker;
            if (workRequest3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("warmWorker");
            } else {
                workRequest = workRequest3;
            }
            workManager2.getWorkInfoByIdLiveData(workRequest.getId()).observe(this, new DclFlutterContextualDashboardFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return DclFlutterContextualDashboardFragment.onCreateView$lambda$0(this.f$0, (WorkInfo) obj);
                }
            }));
        }
        return getCustomFlutterView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(DclFlutterContextualDashboardFragment dclFlutterContextualDashboardFragment, WorkInfo workInfo) {
        if (workInfo.getState().isFinished()) {
            ContextualDashboardListener contextualDashboardListener = dclFlutterContextualDashboardFragment.contextualDashboardListener;
            if (contextualDashboardListener != null) {
                contextualDashboardListener.updateSpotlightUi();
            }
            dclFlutterContextualDashboardFragment.renderEngine(true);
            dclFlutterContextualDashboardFragment.getMickeyLoader().setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        ContextualDashboardPreferences contextualDashboardPreferences;
        super.onResume();
        ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
        if (contextualDashboardListener == null || (contextualDashboardPreferences = contextualDashboardListener.getContextualDashboardPreferences()) == null || !contextualDashboardPreferences.getIsPendingV2()) {
            return;
        }
        ContextualDashboardListener contextualDashboardListener2 = this.contextualDashboardListener;
        if (contextualDashboardListener2 != null) {
            contextualDashboardListener2.updateSpotlightUi();
        }
        renderEngine(true);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshStarted() {
        ContextualDashboardPreferences contextualDashboardPreferences;
        super.onDataRefreshStarted();
        ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
        if (contextualDashboardListener != null && (contextualDashboardPreferences = contextualDashboardListener.getContextualDashboardPreferences()) != null && contextualDashboardPreferences.getIsPendingV2()) {
            getFlutterManager().refreshInitialPage();
        }
        ContextualDashboardListener contextualDashboardListener2 = this.contextualDashboardListener;
        if (contextualDashboardListener2 != null) {
            contextualDashboardListener2.updateSpotlightUi();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefresh() {
        super.onDataRefresh();
        ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
        if (contextualDashboardListener != null) {
            contextualDashboardListener.updateMyPlansUi();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshFailure() {
        super.onDataRefreshFailure();
        showGeneralServiceErrorBanner();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
        ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
        if (contextualDashboardListener != null) {
            contextualDashboardListener.updateIsShowBanner(false);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
        if (contextualDashboardListener != null) {
            contextualDashboardListener.updateIsShowBanner(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addContextualObservers() {
        final ContextualDashboardListener contextualDashboardListener = this.contextualDashboardListener;
        if (contextualDashboardListener != null) {
            ShipNetworkViewModel shipNetworkViewModel = this.shipNetworkViewModel;
            ShipNetworkViewModel shipNetworkViewModel2 = null;
            if (shipNetworkViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
                shipNetworkViewModel = null;
            }
            shipNetworkViewModel.getShipTime().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$addContextualObservers$lambda$13$$inlined$observe$1
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) {
                    String str = (String) t;
                    if (str != null) {
                        contextualDashboardListener.updateTime(str);
                    }
                }
            });
            ShipNetworkViewModel shipNetworkViewModel3 = this.shipNetworkViewModel;
            if (shipNetworkViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
            } else {
                shipNetworkViewModel2 = shipNetworkViewModel3;
            }
            shipNetworkViewModel2.isShipTimeErrorState().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$addContextualObservers$lambda$13$$inlined$observe$2
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) {
                    Boolean bool = (Boolean) t;
                    if (bool != null) {
                        contextualDashboardListener.updateTimeState(bool.booleanValue());
                    }
                }
            });
            contextualDashboardListener.getItineraryItemsListLiveData().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$addContextualObservers$lambda$13$$inlined$observe$3
                public final void onChanged(T t) {
                    List<MyPlansFlutterData> list = (List) t;
                    if (list != null) {
                        contextualDashboardListener.updateItinerary(list);
                    }
                }
            });
            contextualDashboardListener.getSpotlightItemsListLiveData().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$addContextualObservers$lambda$13$$inlined$observe$4
                public final void onChanged(T t) {
                    List<? extends SpotlightItem> list = (List) t;
                    if (list != null) {
                        contextualDashboardListener.updateSpotlight(list);
                    }
                }
            });
            contextualDashboardListener.getChatCount().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$addContextualObservers$lambda$13$$inlined$observe$5
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) {
                    Integer num = (Integer) t;
                    if (num != null) {
                        contextualDashboardListener.updateChatMessages(num.intValue());
                    }
                }
            });
            contextualDashboardListener.getIsShowBanner().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterContextualDashboardFragment$addContextualObservers$lambda$13$$inlined$observe$6
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) {
                    ContextualDashboardPreferences contextualDashboardPreferences;
                    Boolean bool = (Boolean) t;
                    if (bool == null || !bool.booleanValue()) {
                        return;
                    }
                    ContextualDashboardListener contextualDashboardListener2 = this.this$0.contextualDashboardListener;
                    if (contextualDashboardListener2 != null && (contextualDashboardPreferences = contextualDashboardListener2.getContextualDashboardPreferences()) != null) {
                        contextualDashboardPreferences.setIsPendingV2(true);
                    }
                    this.this$0.showGeneralServiceErrorBanner();
                }
            });
        }
    }
}
