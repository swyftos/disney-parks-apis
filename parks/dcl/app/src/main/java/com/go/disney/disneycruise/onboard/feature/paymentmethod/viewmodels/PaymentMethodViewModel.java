package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import android.net.Uri;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewRM;
import com.go.disney.disneycruise.common.adapter.InfoTitleWithListViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.ListItemWithOrdinalViewRM;
import com.go.disney.disneycruise.common.adapter.PaymentInformationCardViewRM;
import com.go.disney.disneycruise.common.adapter.PaymentMethodCtaRM;
import com.go.disney.disneycruise.common.adapter.RichTextViewRM;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.CashState;
import com.go.disney.disneycruise.common.model.ChargingPrivilegesOffState;
import com.go.disney.disneycruise.common.model.ChargingPrivilegesOnState;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.ListItemOrdinalDescriptionWithTheme;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.common.model.PayerState;
import com.go.disney.disneycruise.common.model.PaymentInformationCardViewState;
import com.go.disney.disneycruise.common.model.PinLabelsModel;
import com.go.disney.disneycruise.common.model.PinScreenModel;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentMethodAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.ForbiddenError;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.InternalServerError;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodErrorState;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.UnknownError;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodError;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodLoading;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodPristine;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodSuccess;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodViewState;
import com.go.disney.disneycruise.onboard.model.paymentmethod.CardInfoActionModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.ChargingPrivilegesModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.CoveredPeopleModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PayForModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentCoverageModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentInformationModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentMethodScreenModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentTypeKt;
import com.go.disney.disneycruise.onboard.model.paymentmethod.TitleLinkModel;
import com.go.disney.disneycruise.pinentry.model.PinHalfStackData;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PaymentMethodViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020/H\u0002J\u0006\u00101\u001a\u00020/J\b\u00102\u001a\u00020/H\u0002J\u000e\u00103\u001a\u00020/2\u0006\u00104\u001a\u00020\u0011J\u0010\u00105\u001a\u00020/2\b\u00104\u001a\u0004\u0018\u00010\u0011J\u0006\u00106\u001a\u00020/J\u0006\u00107\u001a\u00020/J\u0006\u00108\u001a\u00020/J\u0006\u00109\u001a\u00020/J\u0006\u0010:\u001a\u00020/J\u0018\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J/\u0010@\u001a\u00020=2\b\b\u0002\u0010A\u001a\u00020B2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0002\u0010FJ\u0010\u0010G\u001a\u00020=2\u0006\u0010H\u001a\u00020IH\u0002J\u0010\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020LH\u0002J\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020=0<2\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010<H\u0002J\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00020=0<2\u0006\u0010Q\u001a\u00020RH\u0002J\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020=0<2\u0006\u0010T\u001a\u00020UH\u0002J\u0010\u0010V\u001a\u00020=2\u0006\u0010W\u001a\u00020\u0011H\u0002J\u0010\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u001cH\u0002J\u0010\u0010[\u001a\u00020\\2\u0006\u0010T\u001a\u00020UH\u0002J\u0010\u0010]\u001a\u00020^2\u0006\u0010T\u001a\u00020UH\u0002J\u0010\u0010_\u001a\u00020/2\b\u0010`\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010a\u001a\u00020/2\b\u0010`\u001a\u0004\u0018\u00010\u001eJ\u0006\u0010b\u001a\u00020/J\u0006\u0010c\u001a\u00020/R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00100#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000e0#¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130#¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150#¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170#¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%¨\u0006d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "paymentMethodAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentMethodAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentMethodAnalytics;)V", "_navigationListener", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "_pageTitle", "Lkotlin/Pair;", "", "_pinHalfStackData", "Lcom/go/disney/disneycruise/pinentry/model/PinHalfStackData;", "_alertMessageLiveData", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "_paymentMethodViewState", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;", "_pinScreenModel", "Lcom/go/disney/disneycruise/common/model/PinScreenModel;", "_pinScreenAccessibility", "_cardInfoActionModel", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CardInfoActionModel;", "inlineCTAAction", "Lcom/go/disney/disneycruise/common/model/Analytics;", "pinAuthenticatedAnalytics", "dismissAnalytics", "modifyPaymentUrl", "pageTitle", "Lkotlinx/coroutines/flow/Flow;", "getPageTitle", "()Lkotlinx/coroutines/flow/Flow;", "navigationListener", "getNavigationListener", "pinHalfStackData", "getPinHalfStackData", "alertMessageLiveData", "getAlertMessageLiveData", "paymentMethodViewState", "getPaymentMethodViewState", "getPaymentMethodError", "", "getPaymentMethod", "onPinScreenRequest", "fetchPaymentsMethod", "onNewUrl", "url", "onHyperlinkClicked", "postCardInfoAlert", "pinAuthSuccess", "postGuestServiceAlert", "resetAlert", "resetNavigation", "buildViewTypes", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "paymentMethodScreen", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;", "getDiverLineRM", "withOutMargin", "", "dividerHeight", "", "dividerColor", "(ZLjava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "getChargingPrivilegesSectionRM", "chargingPrivilegesModel", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ChargingPrivilegesModel;", "getPayForSectionRM", "payForModel", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PayForModel;", "getCoveredPeopleNames", "coveredPeople", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CoveredPeopleModel;", "getPaymentCoverageSectionRMs", "paymentCoverageModel", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentCoverageModel;", "getCashSectionRMs", "paymentInformationModel", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentInformationModel;", "getQuestionFieldRM", "question", "getCardInfoActionRM", "Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaRM;", "cardInfoActionModel", "getPaymentInformationRM", "Lcom/go/disney/disneycruise/common/adapter/PaymentInformationCardViewRM;", "getPaymentInformationViewState", "Lcom/go/disney/disneycruise/common/model/PaymentInformationCardViewState;", "trackAction", "mobileAnalytics", "trackState", "trackDismissAction", "retryPaymentMethod", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentMethodViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1557#2:426\n1628#2,3:427\n*S KotlinDebug\n*F\n+ 1 PaymentMethodViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodViewModel\n*L\n296#1:426\n296#1:427,3\n*E\n"})
public final class PaymentMethodViewModel extends ViewModel {
    private MutableLiveData<AlertMessageModel> _alertMessageLiveData;
    private CardInfoActionModel _cardInfoActionModel;
    private final MutableLiveData<NavigationEntry<?>> _navigationListener;
    private final MutableLiveData<Pair<String, String>> _pageTitle;
    private final MutableLiveData<PaymentMethodViewState> _paymentMethodViewState;
    private final MutableLiveData<PinHalfStackData> _pinHalfStackData;
    private PinScreenModel _pinScreenAccessibility;
    private PinScreenModel _pinScreenModel;
    private final Flow<AlertMessageModel> alertMessageLiveData;
    private Analytics dismissAnalytics;
    private Analytics inlineCTAAction;
    private String modifyPaymentUrl;
    private final Flow<NavigationEntry<?>> navigationListener;
    private final OnBoardDclRouter onBoardDclRouter;
    private final Flow<Pair<String, String>> pageTitle;
    private final PaymentMethodAnalytics paymentMethodAnalytics;
    private final Flow<PaymentMethodViewState> paymentMethodViewState;
    private Analytics pinAuthenticatedAnalytics;
    private final Flow<PinHalfStackData> pinHalfStackData;
    private final PaymentMethodRepository repository;
    private final ResourceProvider resourceProvider;

    @Inject
    public PaymentMethodViewModel(PaymentMethodRepository repository, OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, PaymentMethodAnalytics paymentMethodAnalytics) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(paymentMethodAnalytics, "paymentMethodAnalytics");
        this.repository = repository;
        this.onBoardDclRouter = onBoardDclRouter;
        this.resourceProvider = resourceProvider;
        this.paymentMethodAnalytics = paymentMethodAnalytics;
        MutableLiveData<NavigationEntry<?>> mutableLiveData = new MutableLiveData<>(null);
        this._navigationListener = mutableLiveData;
        MutableLiveData<Pair<String, String>> mutableLiveData2 = new MutableLiveData<>(null);
        this._pageTitle = mutableLiveData2;
        MutableLiveData<PinHalfStackData> mutableLiveData3 = new MutableLiveData<>();
        this._pinHalfStackData = mutableLiveData3;
        this._alertMessageLiveData = new MutableLiveData<>(null);
        MutableLiveData<PaymentMethodViewState> mutableLiveData4 = new MutableLiveData<>(PaymentMethodPristine.INSTANCE);
        this._paymentMethodViewState = mutableLiveData4;
        this.pageTitle = FlowLiveDataConversions.asFlow(mutableLiveData2);
        this.navigationListener = FlowLiveDataConversions.asFlow(mutableLiveData);
        this.pinHalfStackData = FlowLiveDataConversions.asFlow(mutableLiveData3);
        this.alertMessageLiveData = FlowLiveDataConversions.asFlow(this._alertMessageLiveData);
        this.paymentMethodViewState = FlowLiveDataConversions.asFlow(mutableLiveData4);
        fetchPaymentsMethod();
        getPaymentMethod();
        getPaymentMethodError();
    }

    public final Flow<Pair<String, String>> getPageTitle() {
        return this.pageTitle;
    }

    public final Flow<NavigationEntry<?>> getNavigationListener() {
        return this.navigationListener;
    }

    public final Flow<PinHalfStackData> getPinHalfStackData() {
        return this.pinHalfStackData;
    }

    public final Flow<AlertMessageModel> getAlertMessageLiveData() {
        return this.alertMessageLiveData;
    }

    public final Flow<PaymentMethodViewState> getPaymentMethodViewState() {
        return this.paymentMethodViewState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethodError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethodError$1", f = "PaymentMethodViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class C14211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14211(Continuation<? super C14211> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodViewModel.this.new C14211(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethodError$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodErrorState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethodError$1$1", f = "PaymentMethodViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01831 extends SuspendLambda implements Function2<PaymentMethodErrorState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01831(PaymentMethodViewModel paymentMethodViewModel, Continuation<? super C01831> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01831 c01831 = new C01831(this.this$0, continuation);
                c01831.L$0 = obj;
                return c01831;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PaymentMethodErrorState paymentMethodErrorState, Continuation<? super Unit> continuation) {
                return ((C01831) create(paymentMethodErrorState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodErrorState paymentMethodErrorState = (PaymentMethodErrorState) this.L$0;
                if ((paymentMethodErrorState instanceof ForbiddenError) || (paymentMethodErrorState instanceof InternalServerError) || (paymentMethodErrorState instanceof UnknownError)) {
                    this.this$0._paymentMethodViewState.setValue(new PaymentMethodError(ResourceProvider.getString$default(this.this$0.resourceProvider, R$string.common_page_load_error_message, null, 2, null), ResourceProvider.getString$default(this.this$0.resourceProvider, R$string.warning_icon, null, 2, null)));
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PaymentMethodErrorState> paymentMethodErrorState = PaymentMethodViewModel.this.repository.getPaymentMethodErrorState();
                C01831 c01831 = new C01831(PaymentMethodViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(paymentMethodErrorState, c01831, this) == coroutine_suspended) {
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

    private final void getPaymentMethodError() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C14211(null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethod$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethod$1", f = "PaymentMethodViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class C14201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14201(Continuation<? super C14201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodViewModel.this.new C14201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethod$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "paymentMethodScreen", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$getPaymentMethod$1$1", f = "PaymentMethodViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01821 extends SuspendLambda implements Function2<PaymentMethodScreenModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01821(PaymentMethodViewModel paymentMethodViewModel, Continuation<? super C01821> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01821 c01821 = new C01821(this.this$0, continuation);
                c01821.L$0 = obj;
                return c01821;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PaymentMethodScreenModel paymentMethodScreenModel, Continuation<? super Unit> continuation) {
                return ((C01821) create(paymentMethodScreenModel, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodScreenModel paymentMethodScreenModel = (PaymentMethodScreenModel) this.L$0;
                if (paymentMethodScreenModel == null) {
                    this.this$0._paymentMethodViewState.setValue(PaymentMethodLoading.INSTANCE);
                } else {
                    PaymentMethodViewModel paymentMethodViewModel = this.this$0;
                    paymentMethodViewModel._pageTitle.setValue(new Pair(paymentMethodScreenModel.getPageTitle(), paymentMethodScreenModel.getPageTitleAccessibility()));
                    paymentMethodViewModel._pinScreenModel = paymentMethodScreenModel.getPinScreen();
                    paymentMethodViewModel._pinScreenAccessibility = paymentMethodScreenModel.getPinScreenAccessibility();
                    PaymentInformationModel paymentInformation = paymentMethodScreenModel.getPaymentInformation();
                    paymentMethodViewModel._cardInfoActionModel = paymentInformation != null ? paymentInformation.getCardInfoAction() : null;
                    paymentMethodViewModel.dismissAnalytics = paymentMethodScreenModel.getDismissAnalytics();
                    Map<String, Analytics> functionalAnalytics = paymentMethodScreenModel.getFunctionalAnalytics();
                    paymentMethodViewModel.inlineCTAAction = functionalAnalytics != null ? functionalAnalytics.get("inlineCTAAction") : null;
                    Map<String, Analytics> functionalAnalytics2 = paymentMethodScreenModel.getFunctionalAnalytics();
                    paymentMethodViewModel.pinAuthenticatedAnalytics = functionalAnalytics2 != null ? functionalAnalytics2.get("pinAuthenticated") : null;
                    paymentMethodViewModel.trackState(paymentMethodScreenModel.getStateAnalytics());
                    paymentMethodViewModel._paymentMethodViewState.setValue(new PaymentMethodSuccess(paymentMethodViewModel.buildViewTypes(paymentMethodScreenModel)));
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PaymentMethodScreenModel> paymentMethodScreenFlow = PaymentMethodViewModel.this.repository.getPaymentMethodScreenFlow();
                C01821 c01821 = new C01821(PaymentMethodViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(paymentMethodScreenFlow, c01821, this) == coroutine_suspended) {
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

    private final void getPaymentMethod() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C14201(null), 3, null);
    }

    public final void onPinScreenRequest() {
        Map<String, AssemblyButtonModel> buttons;
        AssemblyButtonModel assemblyButtonModel;
        PinLabelsModel labels;
        PinLabelsModel labels2;
        PinLabelsModel labels3;
        PinScreenModel pinScreenModel = this._pinScreenModel;
        if (pinScreenModel != null) {
            MutableLiveData<PinHalfStackData> mutableLiveData = this._pinHalfStackData;
            PinLabelsModel labels4 = pinScreenModel.getLabels();
            String title = labels4 != null ? labels4.getTitle() : null;
            ResourceProvider resourceProvider = this.resourceProvider;
            int i = R$string.accessibility_label_comma_separate_heading;
            PinScreenModel pinScreenModel2 = this._pinScreenAccessibility;
            String title2 = (pinScreenModel2 == null || (labels3 = pinScreenModel2.getLabels()) == null) ? null : labels3.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String string = resourceProvider.getString(i, title2);
            PinLabelsModel labels5 = pinScreenModel.getLabels();
            String description = labels5 != null ? labels5.getDescription() : null;
            PinScreenModel pinScreenModel3 = this._pinScreenAccessibility;
            String description2 = (pinScreenModel3 == null || (labels2 = pinScreenModel3.getLabels()) == null) ? null : labels2.getDescription();
            PinLabelsModel labels6 = pinScreenModel.getLabels();
            String pinPlaceholder = labels6 != null ? labels6.getPinPlaceholder() : null;
            ResourceProvider resourceProvider2 = this.resourceProvider;
            int i2 = R$string.accessibility_input_comma_separate;
            PinScreenModel pinScreenModel4 = this._pinScreenAccessibility;
            String pinPlaceholder2 = (pinScreenModel4 == null || (labels = pinScreenModel4.getLabels()) == null) ? null : labels.getPinPlaceholder();
            if (pinPlaceholder2 == null) {
                pinPlaceholder2 = "";
            }
            String string2 = resourceProvider2.getString(i2, pinPlaceholder2);
            Map<String, AssemblyButtonModel> buttons2 = pinScreenModel.getButtons();
            AssemblyButtonModel assemblyButtonModel2 = buttons2 != null ? buttons2.get("ctaHelpButton") : null;
            ResourceProvider resourceProvider3 = this.resourceProvider;
            int i3 = R$string.accessibility_label_comma_separate_link;
            PinScreenModel pinScreenModel5 = this._pinScreenModel;
            String alt = (pinScreenModel5 == null || (buttons = pinScreenModel5.getButtons()) == null || (assemblyButtonModel = buttons.get("ctaHelpButton")) == null) ? null : assemblyButtonModel.getAlt();
            String string3 = resourceProvider3.getString(i3, alt != null ? alt : "");
            Map<String, AssemblyButtonModel> buttons3 = pinScreenModel.getButtons();
            AssemblyButtonModel assemblyButtonModel3 = buttons3 != null ? buttons3.get("ctaCancelButton") : null;
            Map<String, AssemblyButtonModel> buttons4 = pinScreenModel.getButtons();
            mutableLiveData.setValue(new PinHalfStackData(title, string, description, description2, pinPlaceholder, string2, assemblyButtonModel2, string3, assemblyButtonModel3, buttons4 != null ? buttons4.get("ctaConfirmButton") : null));
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$fetchPaymentsMethod$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel$fetchPaymentsMethod$1", f = "PaymentMethodViewModel.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodViewModel.this.new AnonymousClass1(continuation);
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
                PaymentMethodViewModel.this._paymentMethodViewState.setValue(PaymentMethodLoading.INSTANCE);
                PaymentMethodRepository paymentMethodRepository = PaymentMethodViewModel.this.repository;
                this.label = 1;
                if (paymentMethodRepository.fetchPaymentsMethod(this) == coroutine_suspended) {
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

    private final void fetchPaymentsMethod() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void onNewUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MutableLiveData<NavigationEntry<?>> mutableLiveData = this._navigationListener;
        OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableLiveData.setValue(onBoardDclRouter.getNavigationEntry(uri));
    }

    public final void onHyperlinkClicked(String url) {
        if (url != null) {
            trackAction(this.inlineCTAAction);
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) "any/onboardhybridflow", false, 2, (Object) null)) {
                postGuestServiceAlert();
            } else {
                onNewUrl(url);
            }
        }
    }

    public final void postCardInfoAlert() {
        AlertMessageModel alertMessage;
        AssemblyButtonModel ctaButton;
        CardInfoActionModel cardInfoActionModel = this._cardInfoActionModel;
        this.modifyPaymentUrl = (cardInfoActionModel == null || (ctaButton = cardInfoActionModel.getCtaButton()) == null) ? null : ctaButton.getAction();
        CardInfoActionModel cardInfoActionModel2 = this._cardInfoActionModel;
        if (cardInfoActionModel2 == null || (alertMessage = cardInfoActionModel2.getAlertMessage()) == null) {
            return;
        }
        this._alertMessageLiveData.setValue(alertMessage);
    }

    public final void pinAuthSuccess() {
        trackAction(this.pinAuthenticatedAnalytics);
        String str = this.modifyPaymentUrl;
        if (str != null) {
            onNewUrl(str);
        }
    }

    public final void postGuestServiceAlert() {
        AlertMessageModel helpAlertMessage;
        PinScreenModel pinScreenModel = this._pinScreenModel;
        if (pinScreenModel == null || (helpAlertMessage = pinScreenModel.getHelpAlertMessage()) == null) {
            return;
        }
        this._alertMessageLiveData.setValue(helpAlertMessage);
    }

    public final void resetAlert() {
        this._alertMessageLiveData.setValue(null);
    }

    public final void resetNavigation() {
        this._navigationListener.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerViewType> buildViewTypes(PaymentMethodScreenModel paymentMethodScreen) {
        PaymentMethodViewModel paymentMethodViewModel;
        ArrayList arrayList = new ArrayList();
        if (paymentMethodScreen != null) {
            PaymentInformationModel paymentInformation = paymentMethodScreen.getPaymentInformation();
            if (paymentInformation != null) {
                arrayList.add(getDiverLineRM(true, Integer.valueOf(R$dimen.margin24), Integer.valueOf(R$color.polaris_background_grey)));
                arrayList.add(getPaymentInformationRM(paymentInformation));
                if (StringsKt.equals$default(paymentInformation.getPaymentType(), PaymentTypeKt.PAYMENT_TYPE_CASH, false, 2, null)) {
                    if (paymentInformation.getCashInfoAction() != null) {
                        arrayList.addAll(getCashSectionRMs(paymentInformation));
                    }
                    arrayList.add(getDiverLineRM(true, Integer.valueOf(R$dimen.margin16), Integer.valueOf(R$color.polaris_background_grey)));
                    paymentMethodViewModel = this;
                } else {
                    CardInfoActionModel cardInfoAction = paymentInformation.getCardInfoAction();
                    if (cardInfoAction != null) {
                        arrayList.add(getCardInfoActionRM(cardInfoAction));
                    }
                    paymentMethodViewModel = this;
                    arrayList.add(getDiverLineRM$default(paymentMethodViewModel, true, null, null, 6, null));
                }
            } else {
                paymentMethodViewModel = this;
            }
            String questionTextField = paymentMethodScreen.getQuestionTextField();
            if (questionTextField != null) {
                arrayList.add(paymentMethodViewModel.getQuestionFieldRM(questionTextField));
            }
            PaymentCoverageModel paymentCoverage = paymentMethodScreen.getPaymentCoverage();
            if (paymentCoverage != null) {
                arrayList.addAll(paymentMethodViewModel.getPaymentCoverageSectionRMs(paymentCoverage));
                PayForModel payFor = paymentCoverage.getPayFor();
                if (payFor != null) {
                    arrayList.add(paymentMethodViewModel.getPayForSectionRM(payFor));
                }
                ChargingPrivilegesModel chargingPrivileges = paymentCoverage.getChargingPrivileges();
                if (chargingPrivileges != null) {
                    arrayList.add(paymentMethodViewModel.getChargingPrivilegesSectionRM(chargingPrivileges));
                }
            }
            arrayList.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(com.disney.wdpro.R$dimen.margin_xlarge), null, 2, null));
        }
        return arrayList;
    }

    static /* synthetic */ RecyclerViewType getDiverLineRM$default(PaymentMethodViewModel paymentMethodViewModel, boolean z, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = Integer.valueOf(R$color.luxlite_detail_grey);
        }
        return paymentMethodViewModel.getDiverLineRM(z, num, num2);
    }

    private final RecyclerViewType getDiverLineRM(boolean withOutMargin, Integer dividerHeight, Integer dividerColor) {
        return new ListItemDividerRM(withOutMargin, dividerColor, null, null, dividerHeight, 12, null);
    }

    private final RecyclerViewType getChargingPrivilegesSectionRM(ChargingPrivilegesModel chargingPrivilegesModel) {
        AssemblyButtonModel button;
        TitleLinkModel titleLink = chargingPrivilegesModel.getTitleLink();
        String title = titleLink != null ? titleLink.getTitle() : null;
        TitleLinkModel titleLink2 = chargingPrivilegesModel.getTitleLink();
        AssemblyButtonModel button2 = titleLink2 != null ? titleLink2.getButton() : null;
        List<RecyclerViewType> coveredPeopleNames = getCoveredPeopleNames(chargingPrivilegesModel.getCoveredPeople());
        TitleLinkModel titleLink3 = chargingPrivilegesModel.getTitleLink();
        String alt = (titleLink3 == null || (button = titleLink3.getButton()) == null) ? null : button.getAlt();
        TitleLinkModel titleLink4 = chargingPrivilegesModel.getTitleLink();
        return new InfoTitleWithListViewRM(title, button2, coveredPeopleNames, alt, titleLink4 != null ? titleLink4.getTitleAccessibility() : null, Integer.valueOf(R.id.charging_privileges_info_cta_icon), Integer.valueOf(R.id.charging_privileges_title_textView));
    }

    private final RecyclerViewType getPayForSectionRM(PayForModel payForModel) {
        AssemblyButtonModel button;
        TitleLinkModel titleLink = payForModel.getTitleLink();
        String title = titleLink != null ? titleLink.getTitle() : null;
        TitleLinkModel titleLink2 = payForModel.getTitleLink();
        AssemblyButtonModel button2 = titleLink2 != null ? titleLink2.getButton() : null;
        List<RecyclerViewType> coveredPeopleNames = getCoveredPeopleNames(payForModel.getCoveredPeople());
        TitleLinkModel titleLink3 = payForModel.getTitleLink();
        String alt = (titleLink3 == null || (button = titleLink3.getButton()) == null) ? null : button.getAlt();
        TitleLinkModel titleLink4 = payForModel.getTitleLink();
        return new InfoTitleWithListViewRM(title, button2, coveredPeopleNames, alt, titleLink4 != null ? titleLink4.getTitleAccessibility() : null, Integer.valueOf(R.id.pay_for_info_cta_icon), Integer.valueOf(R.id.pay_for_title_textView));
    }

    private final List<RecyclerViewType> getCoveredPeopleNames(List<CoveredPeopleModel> coveredPeople) {
        if (coveredPeople != null) {
            List<CoveredPeopleModel> list = coveredPeople;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ListItemWithOrdinalViewRM(new ListItemOrdinalDescriptionWithTheme(null, ((CoveredPeopleModel) it.next()).getName(), null, Integer.valueOf(R$style.TextAvenir_B_3_N), null, null, Integer.valueOf(R$dimen.margin16), Integer.valueOf(com.disney.wdpro.R$dimen.margin_normal), null, 309, null)));
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    private final List<RecyclerViewType> getPaymentCoverageSectionRMs(PaymentCoverageModel paymentCoverageModel) {
        RecyclerViewType diverLineRM$default = getDiverLineRM$default(this, false, null, null, 7, null);
        ContentModel content = paymentCoverageModel.getContent();
        String title = content != null ? content.getTitle() : null;
        if (title == null) {
            title = "";
        }
        String str = title;
        ContentModel contentAccessibility = paymentCoverageModel.getContentAccessibility();
        CommonTitleViewRM commonTitleViewRM = new CommonTitleViewRM(str, contentAccessibility != null ? contentAccessibility.getTitle() : null, Integer.valueOf(com.disney.wdpro.R$dimen.zero_dimen), null, Integer.valueOf(com.disney.wdpro.R$dimen.margin_xlarge), null, null, Integer.valueOf(com.disney.wdpro.R$dimen.margin_normal), null, Integer.valueOf(com.disney.wdpro.R$color.white), 360, null);
        ContentModel content2 = paymentCoverageModel.getContent();
        return CollectionsKt.listOf((Object[]) new RecyclerViewType[]{diverLineRM$default, commonTitleViewRM, new RichTextViewRM(content2 != null ? content2.getSubtitle() : null, Integer.valueOf(R$dimen.margin16), Integer.valueOf(R$dimen.margin16), Integer.valueOf(com.disney.wdpro.R$dimen.margin_2), Integer.valueOf(com.disney.wdpro.R$color.white))});
    }

    private final List<RecyclerViewType> getCashSectionRMs(PaymentInformationModel paymentInformationModel) {
        return CollectionsKt.listOf((Object[]) new RecyclerViewType[]{getDiverLineRM(false, Integer.valueOf(R$dimen.margin1), Integer.valueOf(R$color.luxlite_detail_grey)), new RichTextViewRM(paymentInformationModel.getCashInfoAction(), Integer.valueOf(R$dimen.margin32), Integer.valueOf(R$dimen.margin12), null, null, 24, null)});
    }

    private final RecyclerViewType getQuestionFieldRM(String question) {
        return new RichTextViewRM(question, Integer.valueOf(com.disney.wdpro.R$dimen.margin_normal), Integer.valueOf(com.disney.wdpro.R$dimen.margin_xlarge), Integer.valueOf(com.disney.wdpro.R$dimen.margin_2), null, 16, null);
    }

    private final PaymentMethodCtaRM getCardInfoActionRM(CardInfoActionModel cardInfoActionModel) {
        MediaModel media = cardInfoActionModel.getMedia();
        return new PaymentMethodCtaRM(media != null ? media.getUrl() : null, cardInfoActionModel.getCtaButton());
    }

    private final PaymentInformationCardViewRM getPaymentInformationRM(PaymentInformationModel paymentInformationModel) {
        return new PaymentInformationCardViewRM(getPaymentInformationViewState(paymentInformationModel));
    }

    private final PaymentInformationCardViewState getPaymentInformationViewState(PaymentInformationModel paymentInformationModel) {
        String chargingPrivilegesStatus = paymentInformationModel.getChargingPrivilegesStatus();
        if (chargingPrivilegesStatus != null && chargingPrivilegesStatus.length() != 0) {
            MediaModel media = paymentInformationModel.getMedia();
            return new ChargingPrivilegesOnState(media != null ? media.getUrl() : null, paymentInformationModel.getGuestName(), paymentInformationModel.getPaymentValue(), paymentInformationModel.getPaymentValueAccessibility(), paymentInformationModel.getPaymentExpirationDate(), paymentInformationModel.getPaymentExpirationDateAccessibility(), paymentInformationModel.getExpensesPaidStatus(), paymentInformationModel.getExpensesPaidStatusAccessibility(), paymentInformationModel.getChargingPrivilegesStatus(), paymentInformationModel.getChargingPrivilegesStatusAccessibility());
        }
        String expensesPaidStatus = paymentInformationModel.getExpensesPaidStatus();
        if (expensesPaidStatus != null && expensesPaidStatus.length() != 0) {
            MediaModel media2 = paymentInformationModel.getMedia();
            return new ChargingPrivilegesOffState(media2 != null ? media2.getUrl() : null, paymentInformationModel.getGuestName(), paymentInformationModel.getPaymentValue(), paymentInformationModel.getPaymentValueAccessibility(), paymentInformationModel.getPaymentExpirationDate(), paymentInformationModel.getPaymentExpirationDateAccessibility(), paymentInformationModel.getExpensesPaidStatus(), paymentInformationModel.getExpensesPaidStatusAccessibility());
        }
        String paymentExpirationDate = paymentInformationModel.getPaymentExpirationDate();
        if (paymentExpirationDate != null && paymentExpirationDate.length() != 0) {
            MediaModel media3 = paymentInformationModel.getMedia();
            return new PayerState(media3 != null ? media3.getUrl() : null, paymentInformationModel.getGuestName(), paymentInformationModel.getPaymentValue(), paymentInformationModel.getPaymentValueAccessibility(), paymentInformationModel.getPaymentExpirationDate(), paymentInformationModel.getPaymentExpirationDateAccessibility());
        }
        MediaModel media4 = paymentInformationModel.getMedia();
        return new CashState(media4 != null ? media4.getUrl() : null, paymentInformationModel.getGuestName(), paymentInformationModel.getPaymentValue(), paymentInformationModel.getPaymentValueAccessibility());
    }

    public final void trackAction(Analytics mobileAnalytics) {
        this.paymentMethodAnalytics.trackAction(mobileAnalytics);
    }

    public final void trackState(Analytics mobileAnalytics) {
        this.paymentMethodAnalytics.trackState(mobileAnalytics);
    }

    public final void trackDismissAction() {
        this.paymentMethodAnalytics.trackAction(this.dismissAnalytics);
    }

    public final void retryPaymentMethod() {
        this._paymentMethodViewState.setValue(PaymentMethodLoading.INSTANCE);
        fetchPaymentsMethod();
    }
}
