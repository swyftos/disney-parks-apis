package com.go.disney.disneycruise.onboard.folio.ui.overview;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioDownloadState;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioTransactionViewState;
import com.go.disney.disneycruise.onboard.folio.data.model.GuestOrderData;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioOverviewTransactionState;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioUtils;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.FolioPayment;
import com.go.disney.disneycruise.onboard.model.folio.Modals;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: FolioOverviewViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 D2\u00020\u0001:\u0001DB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010J\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0007J\b\u0010#\u001a\u00020\u0016H\u0002J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'J\u001d\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b*J(\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010,2\b\u00100\u001a\u0004\u0018\u000101J\u001e\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010,2\u000e\u00104\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010,J\u000e\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u0018J\u0006\u00108\u001a\u00020%J\u0006\u00109\u001a\u00020%J\u0006\u0010:\u001a\u00020%J\u0006\u0010;\u001a\u00020%J\u0006\u0010<\u001a\u00020%J\u0006\u0010=\u001a\u00020%J\u0010\u0010>\u001a\u00020%2\b\u0010?\u001a\u0004\u0018\u00010@J\u000e\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u00020CR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006E"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewViewModel;", "Landroidx/lifecycle/ViewModel;", "folioRepository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "folioMetricsAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/analytics/FolioMetricsAnalytics;", "folioAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;Lcom/go/disney/disneycruise/onboard/folio/analytics/FolioMetricsAnalytics;Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "guestFolioDownloadLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", "getGuestFolioDownloadLiveData", "Landroidx/lifecycle/LiveData;", "guestFolioDownloadResultLiveData", "Lcom/go/disney/disneycruise/vo/Resource;", "Lokhttp3/ResponseBody;", "mFolioOverviewData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "_folioOverviewTransactionState", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioOverviewTransactionState;", "folioOverviewTransactionState", "getFolioOverviewTransactionState", "()Landroidx/lifecycle/LiveData;", "makeAnAppointmentContentAlert", "Lcom/go/disney/disneycruise/common/model/ContentAlert;", "getMakeAnAppointmentContentAlert", "()Lcom/go/disney/disneycruise/common/model/ContentAlert;", "isViewPDFEnabled", "", "getFolioOverviewData", "getEmptyStateOverviewData", "callGetGuestFolioDownload", "", "outputFile", "Ljava/io/File;", "savePDFileToDirectory", "responseBody", "savePDFileToDirectory$dcl_onboard_folio_release", "getGuestOrderData", "", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GuestOrderData;", "personalDetails", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "folioContent", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "getPaymentTransactions", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "paymentList", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioPayment;", "setFolioTransactionState", "state", "setPdfCached", "onDownLoadFolioButtonClick", "trackTapViewPDFButtonAction", "trackTapGuestServicesAction", "trackGuestServiceYesAction", "trackGuestServiceNoAction", "trackTapViewDetailsAction", "descriptionTitle", "", "trackTapAddTipAction", "order", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioOverviewViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioOverviewViewModel.kt\ncom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"})
public final class FolioOverviewViewModel extends ViewModel {
    public static final double ZERO_AMOUNT = 0.0d;
    private final MutableLiveData<FolioOverviewTransactionState> _folioOverviewTransactionState;
    private final FolioAnalytics folioAnalytics;
    private final FolioMetricsAnalytics folioMetricsAnalytics;
    private final LiveData<FolioOverviewTransactionState> folioOverviewTransactionState;
    private final FolioRepository folioRepository;
    private final MediatorLiveData<FolioDownloadState> guestFolioDownloadLiveData;
    private LiveData<Resource<ResponseBody>> guestFolioDownloadResultLiveData;
    private final MutableLiveData<FolioOverviewData> mFolioOverviewData;
    private final ResourceProvider resourceProvider;

    @Inject
    public FolioOverviewViewModel(FolioRepository folioRepository, FolioMetricsAnalytics folioMetricsAnalytics, FolioAnalytics folioAnalytics, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(folioMetricsAnalytics, "folioMetricsAnalytics");
        Intrinsics.checkNotNullParameter(folioAnalytics, "folioAnalytics");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.folioRepository = folioRepository;
        this.folioMetricsAnalytics = folioMetricsAnalytics;
        this.folioAnalytics = folioAnalytics;
        this.resourceProvider = resourceProvider;
        this.guestFolioDownloadLiveData = new MediatorLiveData<>();
        this.mFolioOverviewData = new MutableLiveData<>();
        MutableLiveData<FolioOverviewTransactionState> mutableLiveData = new MutableLiveData<>();
        this._folioOverviewTransactionState = mutableLiveData;
        this.folioOverviewTransactionState = mutableLiveData;
    }

    public final LiveData<FolioDownloadState> getGuestFolioDownloadLiveData() {
        return this.guestFolioDownloadLiveData;
    }

    public final LiveData<FolioOverviewTransactionState> getFolioOverviewTransactionState() {
        return this.folioOverviewTransactionState;
    }

    public final ContentAlert getMakeAnAppointmentContentAlert() {
        FolioContent folioContent;
        Modals modals;
        FolioOverviewData value = this.mFolioOverviewData.getValue();
        if (value == null || (folioContent = value.getFolioContent()) == null || (modals = folioContent.getModals()) == null) {
            return null;
        }
        return modals.getMakeAppointment();
    }

    public final boolean isViewPDFEnabled() {
        return !Intrinsics.areEqual(this.guestFolioDownloadLiveData.getValue(), FolioDownloadState.GuestFolioDownloadSuccess.INSTANCE);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel$getFolioOverviewData$1, reason: invalid class name */
    /* JADX INFO: compiled from: FolioOverviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel$getFolioOverviewData$1", f = "FolioOverviewViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FolioOverviewViewModel.this.new AnonymousClass1(continuation);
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
                Flow<FolioOverviewData> folioOverviewData = FolioOverviewViewModel.this.folioRepository.getFolioOverviewData();
                final FolioOverviewViewModel folioOverviewViewModel = FolioOverviewViewModel.this;
                FlowCollector<? super FolioOverviewData> flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel.getFolioOverviewData.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FolioOverviewData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FolioOverviewData folioOverviewData2, Continuation<? super Unit> continuation) {
                        MutableLiveData mutableLiveData = folioOverviewViewModel.mFolioOverviewData;
                        if ((folioOverviewData2 != null ? folioOverviewData2.getFolio() : null) == null || folioOverviewData2.getFolioContent() == null || folioOverviewData2.getPersonalDetails() == null) {
                            folioOverviewData2 = folioOverviewViewModel.getEmptyStateOverviewData();
                        }
                        mutableLiveData.postValue(folioOverviewData2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (folioOverviewData.collect(flowCollector, this) == coroutine_suspended) {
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

    public final LiveData<FolioOverviewData> getFolioOverviewData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        return this.mFolioOverviewData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FolioOverviewData getEmptyStateOverviewData() {
        FolioOverviewData folioOverviewData = new FolioOverviewData(null, null, null, null, 15, null);
        Double dValueOf = Double.valueOf(FolioConstants.AMOUNT_ZERO);
        folioOverviewData.setFolio(new Folio(null, null, dValueOf, dValueOf, dValueOf, 0L, 35, null));
        folioOverviewData.setFolioContent(new FolioContent(null, null, null, null, 0L, null, null, null, null, null, null, 2047, null));
        folioOverviewData.setPersonalDetails(CollectionsKt.emptyList());
        return folioOverviewData;
    }

    public final void callGetGuestFolioDownload(final File outputFile) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        LiveData<Resource<ResponseBody>> liveData = this.guestFolioDownloadResultLiveData;
        if (liveData != null) {
            this.guestFolioDownloadLiveData.removeSource(liveData);
        }
        LiveData<Resource<ResponseBody>> guestFolioDownload = this.folioRepository.getGuestFolioDownload();
        this.guestFolioDownloadResultLiveData = guestFolioDownload;
        if (guestFolioDownload != null) {
            MediatorLiveData<FolioDownloadState> mediatorLiveData = this.guestFolioDownloadLiveData;
            Intrinsics.checkNotNull(guestFolioDownload);
            mediatorLiveData.addSource(guestFolioDownload, new FolioOverviewViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FolioOverviewViewModel.callGetGuestFolioDownload$lambda$4$lambda$3(this.f$0, outputFile, (Resource) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit callGetGuestFolioDownload$lambda$4$lambda$3(FolioOverviewViewModel folioOverviewViewModel, File file, Resource resource) {
        Intrinsics.checkNotNull(resource);
        Status status = resource.status;
        if (status == Status.SUCCESS) {
            T t = resource.data;
            Intrinsics.checkNotNull(t);
            folioOverviewViewModel.savePDFileToDirectory$dcl_onboard_folio_release((ResponseBody) t, file);
        } else if (status == Status.ERROR) {
            folioOverviewViewModel.guestFolioDownloadLiveData.setValue(new FolioDownloadState.GuestFolioDownloadError(resource.message, false, 2, null));
            String str = resource.message;
            if (str != null) {
                FolioMetricsAnalytics folioMetricsAnalytics = folioOverviewViewModel.folioMetricsAnalytics;
                Intrinsics.checkNotNull(str);
                folioMetricsAnalytics.trackGetGuestFolioDownloadErrorEvent(str);
            }
        }
        return Unit.INSTANCE;
    }

    public final void savePDFileToDirectory$dcl_onboard_folio_release(ResponseBody responseBody, File outputFile) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        try {
            if (!outputFile.exists()) {
                outputFile.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
            InputStream inputStreamByteStream = responseBody.byteStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamByteStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.close();
                    inputStreamByteStream.close();
                    this.guestFolioDownloadLiveData.setValue(FolioDownloadState.GuestFolioDownloadSuccess.INSTANCE);
                    return;
                }
            }
        } catch (Exception e) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.setValue(Resource.error("Error code: 500", null));
            this.guestFolioDownloadLiveData.addSource(mutableLiveData, new FolioOverviewViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FolioOverviewViewModel.savePDFileToDirectory$lambda$6(this.f$0, e, (Resource) obj);
                }
            }));
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit savePDFileToDirectory$lambda$6(FolioOverviewViewModel folioOverviewViewModel, Exception exc, Resource resource) {
        folioOverviewViewModel.guestFolioDownloadLiveData.setValue(new FolioDownloadState.GuestFolioDownloadError(exc.getLocalizedMessage(), false));
        return Unit.INSTANCE;
    }

    public final List<GuestOrderData> getGuestOrderData(List<PersonDetail> personalDetails, FolioContent folioContent) {
        return FolioUtils.INSTANCE.getOverviewGuestOrderData(personalDetails, folioContent, this.resourceProvider);
    }

    public final List<FolioTransactionViewState> getPaymentTransactions(List<FolioPayment> paymentList) {
        return FolioUtils.INSTANCE.getOverviewPaymentTransactionViewStates(paymentList);
    }

    public final void setFolioTransactionState(FolioOverviewTransactionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._folioOverviewTransactionState.setValue(state);
    }

    public final void setPdfCached() {
        this.guestFolioDownloadLiveData.setValue(FolioDownloadState.GuestFolioDownloadHasCache.INSTANCE);
    }

    public final void onDownLoadFolioButtonClick() {
        this.guestFolioDownloadLiveData.setValue(FolioDownloadState.GuestFolioDownloadLoading.INSTANCE);
    }

    public final void trackTapViewPDFButtonAction() {
        this.folioAnalytics.trackTapViewPDFButtonAction();
    }

    public final void trackTapGuestServicesAction() {
        this.folioAnalytics.trackTapGuestServicesAction();
    }

    public final void trackGuestServiceYesAction() {
        this.folioAnalytics.trackGuestServiceYesAction();
    }

    public final void trackGuestServiceNoAction() {
        this.folioAnalytics.trackGuestServiceNoAction();
    }

    public final void trackTapViewDetailsAction(String descriptionTitle) {
        this.folioAnalytics.trackTapViewDetailsAction(descriptionTitle);
    }

    public final void trackTapAddTipAction(Order order) {
        Intrinsics.checkNotNullParameter(order, "order");
        FolioAnalytics folioAnalytics = this.folioAnalytics;
        PurchaseDetails purchaseDetails = order.getPurchaseDetails();
        String description = purchaseDetails != null ? purchaseDetails.getDescription() : null;
        FolioUtils folioUtils = FolioUtils.INSTANCE;
        PurchaseDetails purchaseDetails2 = order.getPurchaseDetails();
        folioAnalytics.trackTapAddTipAction(description, String.valueOf(folioUtils.getAnalyticsAssetTime(purchaseDetails2 != null ? purchaseDetails2.getServiceTime() : null)));
    }
}
