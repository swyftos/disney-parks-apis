package com.go.disney.disneycruise.onboard.folio.ui.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioHomeScreenErrorState;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioHomeScreenSuccessState;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioHomeScreenViewState;
import com.go.disney.disneycruise.onboard.folio.utils.FolioUtils;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FolioHomeScreenViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioHomeScreenViewModel;", "Landroidx/lifecycle/ViewModel;", "folioRepository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "folioDigitalReceiptsFeatureSettings", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioDigitalReceiptsFeatureSettings;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;Lcom/go/disney/disneycruise/onboard/folio/data/FolioDigitalReceiptsFeatureSettings;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "_folioHomeScreen", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioHomeScreenViewState;", "folioHomeScreen", "Landroidx/lifecycle/LiveData;", "getFolioHomeScreen", "()Landroidx/lifecycle/LiveData;", "folioHomeScreen$delegate", "Lkotlin/Lazy;", "getFolioHomeScreenFlowData", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolioHomeScreenViewModel extends ViewModel {
    private final MutableLiveData<FolioHomeScreenViewState> _folioHomeScreen;
    private final FolioDigitalReceiptsFeatureSettings folioDigitalReceiptsFeatureSettings;

    /* JADX INFO: renamed from: folioHomeScreen$delegate, reason: from kotlin metadata */
    private final Lazy folioHomeScreen;
    private final FolioRepository folioRepository;
    private final ResourceProvider resourceProvider;

    @Inject
    public FolioHomeScreenViewModel(FolioRepository folioRepository, FolioDigitalReceiptsFeatureSettings folioDigitalReceiptsFeatureSettings, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(folioDigitalReceiptsFeatureSettings, "folioDigitalReceiptsFeatureSettings");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.folioRepository = folioRepository;
        this.folioDigitalReceiptsFeatureSettings = folioDigitalReceiptsFeatureSettings;
        this.resourceProvider = resourceProvider;
        this._folioHomeScreen = new MutableLiveData<>();
        this.folioHomeScreen = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FolioHomeScreenViewModel.folioHomeScreen_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final LiveData<FolioHomeScreenViewState> getFolioHomeScreen() {
        return (LiveData) this.folioHomeScreen.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData folioHomeScreen_delegate$lambda$0(FolioHomeScreenViewModel folioHomeScreenViewModel) {
        folioHomeScreenViewModel.getFolioHomeScreenFlowData();
        return folioHomeScreenViewModel._folioHomeScreen;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel$getFolioHomeScreenFlowData$1, reason: invalid class name */
    /* JADX INFO: compiled from: FolioHomeScreenViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel$getFolioHomeScreenFlowData$1", f = "FolioHomeScreenViewModel.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FolioHomeScreenViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<FolioHomeScreenData> folioHomeScreenData = FolioHomeScreenViewModel.this.folioRepository.getFolioHomeScreenData();
                C01881 c01881 = new C01881(FolioHomeScreenViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(folioHomeScreenData, c01881, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel$getFolioHomeScreenFlowData$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FolioHomeScreenViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "folioHomeScreenData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel$getFolioHomeScreenFlowData$1$1", f = "FolioHomeScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01881 extends SuspendLambda implements Function2<FolioHomeScreenData, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FolioHomeScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01881(FolioHomeScreenViewModel folioHomeScreenViewModel, Continuation<? super C01881> continuation) {
                super(2, continuation);
                this.this$0 = folioHomeScreenViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01881 c01881 = new C01881(this.this$0, continuation);
                c01881.L$0 = obj;
                return c01881;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FolioHomeScreenData folioHomeScreenData, Continuation<? super Unit> continuation) {
                return ((C01881) create(folioHomeScreenData, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0056  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    FolioHomeScreenData folioHomeScreenData = (FolioHomeScreenData) this.L$0;
                    if (this.this$0.folioDigitalReceiptsFeatureSettings.isFolioDigitalReceiptsFeatureEnabled()) {
                        List<Order> orders = folioHomeScreenData != null ? folioHomeScreenData.getOrders() : null;
                        if (orders == null || orders.isEmpty()) {
                            this.this$0._folioHomeScreen.postValue(FolioHomeScreenErrorState.INSTANCE);
                        } else {
                            List<Order> orders2 = folioHomeScreenData != null ? folioHomeScreenData.getOrders() : null;
                            MutableLiveData mutableLiveData = this.this$0._folioHomeScreen;
                            Intrinsics.checkNotNull(folioHomeScreenData);
                            List<RecyclerViewType> purchaseItemRMs = FolioUtils.getPurchaseItemRMs(orders2, this.this$0.resourceProvider);
                            if (purchaseItemRMs == null) {
                                purchaseItemRMs = CollectionsKt.emptyList();
                            }
                            mutableLiveData.postValue(new FolioHomeScreenSuccessState(folioHomeScreenData, purchaseItemRMs));
                        }
                    } else {
                        this.this$0._folioHomeScreen.postValue(FolioHomeScreenErrorState.INSTANCE);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void getFolioHomeScreenFlowData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }
}
