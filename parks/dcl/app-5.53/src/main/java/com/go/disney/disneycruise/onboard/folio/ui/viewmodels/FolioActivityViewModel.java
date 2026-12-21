package com.go.disney.disneycruise.onboard.folio.ui.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderResponseState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: FolioActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001f\u001a\u00020\u00192\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "folioAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;)V", "pageTitle", "", "_loaderListener", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "loaderListener", "Landroidx/lifecycle/LiveData;", "getLoaderListener", "()Landroidx/lifecycle/LiveData;", "_isInitialSyncCompleted", "isInitialSyncCompleted", "_orderResponseState", "Lcom/go/disney/disneycruise/onboard/folio/data/model/OrderResponseState;", "orderResponseState", "getOrderResponseState", "getFolioOrders", "", "trackCloseCtaAnalytics", "trackCloseCtaTransactionDetails", "trackActionFolioErrorPage", "actionName", "linkCategory", "setPageTitle", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioActivityViewModel extends ViewModel {
    private final MutableLiveData<Boolean> _isInitialSyncCompleted;
    private final MutableLiveData<Boolean> _loaderListener;
    private final MutableLiveData<OrderResponseState> _orderResponseState;
    private final FolioAnalytics folioAnalytics;
    private final LiveData<Boolean> isInitialSyncCompleted;
    private final LiveData<Boolean> loaderListener;
    private final LiveData<OrderResponseState> orderResponseState;
    private String pageTitle;
    private final FolioRepository repository;

    @Inject
    public FolioActivityViewModel(FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        Intrinsics.checkNotNullParameter(folioRepository, "repository");
        Intrinsics.checkNotNullParameter(folioAnalytics, "folioAnalytics");
        this.repository = folioRepository;
        this.folioAnalytics = folioAnalytics;
        Boolean bool = Boolean.FALSE;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(bool);
        this._loaderListener = mutableLiveData;
        this.loaderListener = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(bool);
        this._isInitialSyncCompleted = mutableLiveData2;
        this.isInitialSyncCompleted = mutableLiveData2;
        MutableLiveData<OrderResponseState> mutableLiveData3 = new MutableLiveData<>();
        this._orderResponseState = mutableLiveData3;
        this.orderResponseState = mutableLiveData3;
        getFolioOrders();
    }

    public final LiveData<Boolean> getLoaderListener() {
        return this.loaderListener;
    }

    public final LiveData<Boolean> isInitialSyncCompleted() {
        return this.isInitialSyncCompleted;
    }

    public final LiveData<OrderResponseState> getOrderResponseState() {
        return this.orderResponseState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel$getFolioOrders$1, reason: invalid class name */
    /* JADX INFO: compiled from: FolioActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel$getFolioOrders$1", f = "FolioActivityViewModel.kt", i = {}, l = {DelegateType.MAGIC_BAND_PURCHASED}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FolioActivityViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FolioRepository folioRepository = FolioActivityViewModel.this.repository;
                MutableLiveData<OrderResponseState> mutableLiveData = FolioActivityViewModel.this._orderResponseState;
                this.label = 1;
                if (folioRepository.fetchFolioOrders(mutableLiveData, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FolioActivityViewModel.this._loaderListener.postValue(Boxing.boxBoolean(false));
            FolioActivityViewModel.this._isInitialSyncCompleted.postValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    private final void getFolioOrders() {
        this._loaderListener.postValue(Boolean.TRUE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void trackCloseCtaAnalytics() {
        this.folioAnalytics.trackDismissAction();
    }

    public final void trackCloseCtaTransactionDetails() {
        FolioAnalytics folioAnalytics = this.folioAnalytics;
        String str = this.pageTitle;
        folioAnalytics.trackCloseCtaAnalytics(AnalyticsConstants.DRG_RECEIPT, str != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(str) : null, "Dismiss");
    }

    public static /* synthetic */ void trackActionFolioErrorPage$default(FolioActivityViewModel folioActivityViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        folioActivityViewModel.trackActionFolioErrorPage(str, str2);
    }

    public final void trackActionFolioErrorPage(String actionName, String linkCategory) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.folioAnalytics.trackActionFolioErrorPage(actionName, linkCategory);
    }

    public final void setPageTitle(String pageTitle) {
        this.pageTitle = pageTitle;
    }
}
