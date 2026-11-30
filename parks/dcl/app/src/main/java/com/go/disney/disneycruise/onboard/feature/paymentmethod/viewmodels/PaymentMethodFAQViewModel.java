package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import android.net.Uri;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.common.adapter.AccordionListViewRM;
import com.go.disney.disneycruise.common.adapter.AccordionViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.RichTextViewRM;
import com.go.disney.disneycruise.common.model.AccordionViewState;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.Expanded;
import com.go.disney.disneycruise.common.model.GenericPageModel;
import com.go.disney.disneycruise.common.model.ItemModel;
import com.go.disney.disneycruise.common.model.PinScreenModel;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentContentPageAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodError;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodSuccess;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodViewState;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentMethodScreenModel;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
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
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020&H\u0002J\u0010\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010,\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010.J\b\u0010/\u001a\u00020&H\u0002J\u000e\u00100\u001a\u00020&2\u0006\u0010+\u001a\u00020\u000fJ\u0006\u00101\u001a\u00020&J\u0006\u00102\u001a\u00020&J\u0016\u00103\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00106\u001a\u000207H\u0002J\u001c\u00108\u001a\b\u0012\u0004\u0012\u000209042\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;04H\u0002J/\u0010<\u001a\u0002052\b\b\u0002\u0010=\u001a\u00020>2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0002\u0010BJ\u0010\u0010C\u001a\u00020&2\b\u0010D\u001a\u0004\u0018\u00010\u0013J\u0010\u0010E\u001a\u00020&2\b\u0010F\u001a\u0004\u0018\u00010\u0013J\u0006\u0010G\u001a\u00020&J\u0006\u0010H\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00180\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\rX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00180\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001e¨\u0006I"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodFAQViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "paymentContentPageAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentContentPageAnalytics;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentContentPageAnalytics;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "_pinScreenModel", "Lcom/go/disney/disneycruise/common/model/PinScreenModel;", "dismissAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "inlineCTAAnalytics", "_alertMessageLiveData", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "_navigationListener", "Lcom/disney/wdpro/aligator/NavigationEntry;", "_faqScreenViewState", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;", "pageTitle", "Lkotlinx/coroutines/flow/Flow;", "getPageTitle", "()Lkotlinx/coroutines/flow/Flow;", "alertMessageLiveData", "getAlertMessageLiveData", "navigationListener", "getNavigationListener", "faqScreenViewState", "getFaqScreenViewState", "getFAQViewState", "", "setFaqErrorState", "getPinScreenModel", "getInlineCTAAnalyticsDataPoint", "onHyperlinkClicked", "url", "onToggleAccordionView", "accordionViewState", "Lcom/go/disney/disneycruise/common/model/AccordionViewState;", "postGuestServiceAlert", "onNewUrl", "resetAlert", "resetNavigation", "buildViewTypes", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "faqScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;", "getAccordionViewRMs", "Lcom/go/disney/disneycruise/common/adapter/AccordionViewRM;", OnBoardMetricsAnalyticsConstants.ITEMS, "Lcom/go/disney/disneycruise/common/model/ItemModel;", "getDiverLineRM", "withOutMargin", "", "dividerHeight", "", "dividerColor", "(ZLjava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "trackState", "mobileAnalytics", "trackAction", "analytics", "trackDismissAnalytics", "trackInlineCTAAction", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentMethodFAQViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodFAQViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodFAQViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1#2:202\n1557#3:203\n1628#3,3:204\n*S KotlinDebug\n*F\n+ 1 PaymentMethodFAQViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodFAQViewModel\n*L\n164#1:203\n164#1:204,3\n*E\n"})
public final class PaymentMethodFAQViewModel extends ViewModel {
    private MutableLiveData<AlertMessageModel> _alertMessageLiveData;
    private final MutableLiveData<PaymentMethodViewState> _faqScreenViewState;
    private final MutableLiveData<NavigationEntry<?>> _navigationListener;
    private final MutableLiveData<Pair<String, String>> _pageTitle;
    private PinScreenModel _pinScreenModel;
    private final Flow<AlertMessageModel> alertMessageLiveData;
    private Analytics dismissAnalytics;
    private final Flow<PaymentMethodViewState> faqScreenViewState;
    private Analytics inlineCTAAnalytics;
    private final Flow<NavigationEntry<?>> navigationListener;
    private final OnBoardDclRouter onBoardDclRouter;
    private final Flow<Pair<String, String>> pageTitle;
    private final PaymentContentPageAnalytics paymentContentPageAnalytics;
    private final PaymentMethodRepository repository;
    private final ResourceProvider resourceProvider;

    @Inject
    public PaymentMethodFAQViewModel(PaymentMethodRepository repository, OnBoardDclRouter onBoardDclRouter, PaymentContentPageAnalytics paymentContentPageAnalytics, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        Intrinsics.checkNotNullParameter(paymentContentPageAnalytics, "paymentContentPageAnalytics");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.repository = repository;
        this.onBoardDclRouter = onBoardDclRouter;
        this.paymentContentPageAnalytics = paymentContentPageAnalytics;
        this.resourceProvider = resourceProvider;
        MutableLiveData<Pair<String, String>> mutableLiveData = new MutableLiveData<>(null);
        this._pageTitle = mutableLiveData;
        this._alertMessageLiveData = new MutableLiveData<>(null);
        MutableLiveData<NavigationEntry<?>> mutableLiveData2 = new MutableLiveData<>(null);
        this._navigationListener = mutableLiveData2;
        MutableLiveData<PaymentMethodViewState> mutableLiveData3 = new MutableLiveData<>();
        this._faqScreenViewState = mutableLiveData3;
        this.pageTitle = FlowLiveDataConversions.asFlow(mutableLiveData);
        this.alertMessageLiveData = FlowLiveDataConversions.asFlow(this._alertMessageLiveData);
        this.navigationListener = FlowLiveDataConversions.asFlow(mutableLiveData2);
        this.faqScreenViewState = FlowLiveDataConversions.asFlow(mutableLiveData3);
        getPinScreenModel();
        getInlineCTAAnalyticsDataPoint();
        getFAQViewState();
    }

    public final Flow<Pair<String, String>> getPageTitle() {
        return this.pageTitle;
    }

    public final Flow<AlertMessageModel> getAlertMessageLiveData() {
        return this.alertMessageLiveData;
    }

    public final Flow<NavigationEntry<?>> getNavigationListener() {
        return this.navigationListener;
    }

    public final Flow<PaymentMethodViewState> getFaqScreenViewState() {
        return this.faqScreenViewState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getFAQViewState$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getFAQViewState$1", f = "PaymentMethodFAQViewModel.kt", i = {}, l = {EACTags.ADDRESS}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getFAQViewState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "faqScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getFAQViewState$1$1", f = "PaymentMethodFAQViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01781 extends SuspendLambda implements Function2<GenericPageModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01781(PaymentMethodFAQViewModel paymentMethodFAQViewModel, Continuation<? super C01781> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01781 c01781 = new C01781(this.this$0, continuation);
                c01781.L$0 = obj;
                return c01781;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(GenericPageModel genericPageModel, Continuation<? super Unit> continuation) {
                return ((C01781) create(genericPageModel, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String title;
                String title2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GenericPageModel genericPageModel = (GenericPageModel) this.L$0;
                if (genericPageModel == null) {
                    this.this$0.setFaqErrorState();
                } else {
                    PaymentMethodFAQViewModel paymentMethodFAQViewModel = this.this$0;
                    ContentModel content = genericPageModel.getContent();
                    if (content != null && (title = content.getTitle()) != null) {
                        MutableLiveData mutableLiveData = paymentMethodFAQViewModel._pageTitle;
                        ContentModel contentAccessibility = genericPageModel.getContentAccessibility();
                        if (contentAccessibility == null || (title2 = contentAccessibility.getTitle()) == null) {
                            title2 = title;
                        }
                        mutableLiveData.setValue(new Pair(title, title2));
                        paymentMethodFAQViewModel.dismissAnalytics = genericPageModel.getDismissAnalytics();
                        paymentMethodFAQViewModel.trackState(genericPageModel.getStateAnalytics());
                    }
                    paymentMethodFAQViewModel._faqScreenViewState.setValue(new PaymentMethodSuccess(paymentMethodFAQViewModel.buildViewTypes(genericPageModel)));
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
                Flow<GenericPageModel> faqScreenFlow = PaymentMethodFAQViewModel.this.repository.getFaqScreenFlow();
                C01781 c01781 = new C01781(PaymentMethodFAQViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(faqScreenFlow, c01781, this) == coroutine_suspended) {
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

    private final void getFAQViewState() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFaqErrorState() {
        this._faqScreenViewState.setValue(new PaymentMethodError(ResourceProvider.getString$default(this.resourceProvider, R$string.common_page_load_error_message, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R$string.warning_icon, null, 2, null)));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getPinScreenModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getPinScreenModel$1", f = "PaymentMethodFAQViewModel.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    static final class C14191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14191(Continuation<? super C14191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQViewModel.this.new C14191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getPinScreenModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "paymentMethodScreen", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getPinScreenModel$1$1", f = "PaymentMethodFAQViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01801 extends SuspendLambda implements Function2<PaymentMethodScreenModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01801(PaymentMethodFAQViewModel paymentMethodFAQViewModel, Continuation<? super C01801> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01801 c01801 = new C01801(this.this$0, continuation);
                c01801.L$0 = obj;
                return c01801;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PaymentMethodScreenModel paymentMethodScreenModel, Continuation<? super Unit> continuation) {
                return ((C01801) create(paymentMethodScreenModel, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodScreenModel paymentMethodScreenModel = (PaymentMethodScreenModel) this.L$0;
                if (paymentMethodScreenModel != null) {
                    this.this$0._pinScreenModel = paymentMethodScreenModel.getPinScreen();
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
                Flow<PaymentMethodScreenModel> paymentMethodScreenFlow = PaymentMethodFAQViewModel.this.repository.getPaymentMethodScreenFlow();
                C01801 c01801 = new C01801(PaymentMethodFAQViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(paymentMethodScreenFlow, c01801, this) == coroutine_suspended) {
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

    private final void getPinScreenModel() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C14191(null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getInlineCTAAnalyticsDataPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getInlineCTAAnalyticsDataPoint$1", f = "PaymentMethodFAQViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class C14181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14181(Continuation<? super C14181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQViewModel.this.new C14181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getInlineCTAAnalyticsDataPoint$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "paymentMethodScreenAnalytics", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel$getInlineCTAAnalyticsDataPoint$1$1", f = "PaymentMethodFAQViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01791 extends SuspendLambda implements Function2<PaymentMethodScreenModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01791(PaymentMethodFAQViewModel paymentMethodFAQViewModel, Continuation<? super C01791> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01791 c01791 = new C01791(this.this$0, continuation);
                c01791.L$0 = obj;
                return c01791;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PaymentMethodScreenModel paymentMethodScreenModel, Continuation<? super Unit> continuation) {
                return ((C01791) create(paymentMethodScreenModel, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodScreenModel paymentMethodScreenModel = (PaymentMethodScreenModel) this.L$0;
                if (paymentMethodScreenModel != null) {
                    PaymentMethodFAQViewModel paymentMethodFAQViewModel = this.this$0;
                    Map<String, Analytics> functionalAnalytics = paymentMethodScreenModel.getFunctionalAnalytics();
                    paymentMethodFAQViewModel.inlineCTAAnalytics = functionalAnalytics != null ? functionalAnalytics.get("inlineCTAAction") : null;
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
                Flow<PaymentMethodScreenModel> paymentMethodScreenFlow = PaymentMethodFAQViewModel.this.repository.getPaymentMethodScreenFlow();
                C01791 c01791 = new C01791(PaymentMethodFAQViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(paymentMethodScreenFlow, c01791, this) == coroutine_suspended) {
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

    private final void getInlineCTAAnalyticsDataPoint() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C14181(null), 3, null);
    }

    public final void onHyperlinkClicked(String url) {
        if (url != null) {
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) "any/onboardhybridflow", false, 2, (Object) null)) {
                postGuestServiceAlert();
            } else {
                onNewUrl(url);
            }
        }
    }

    public final void onToggleAccordionView(AccordionViewState accordionViewState) {
        if (accordionViewState != null) {
            if (!(accordionViewState instanceof Expanded)) {
                accordionViewState = null;
            }
            if (accordionViewState != null) {
                this.paymentContentPageAnalytics.trackFaqScreenDropDownAction(accordionViewState.getTitle());
            }
        }
    }

    private final void postGuestServiceAlert() {
        AlertMessageModel helpAlertMessage;
        PinScreenModel pinScreenModel = this._pinScreenModel;
        if (pinScreenModel == null || (helpAlertMessage = pinScreenModel.getHelpAlertMessage()) == null) {
            return;
        }
        this._alertMessageLiveData.setValue(helpAlertMessage);
    }

    public final void onNewUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MutableLiveData<NavigationEntry<?>> mutableLiveData = this._navigationListener;
        OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableLiveData.setValue(onBoardDclRouter.getNavigationEntry(uri));
    }

    public final void resetAlert() {
        this._alertMessageLiveData.setValue(null);
    }

    public final void resetNavigation() {
        this._navigationListener.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerViewType> buildViewTypes(GenericPageModel faqScreen) {
        ArrayList arrayList = new ArrayList();
        ContentModel content = faqScreen.getContent();
        arrayList.add(new RichTextViewRM(content != null ? content.getSubtitle() : null, Integer.valueOf(R$dimen.margin_normal), Integer.valueOf(R$dimen.margin_xlarge), Integer.valueOf(R$dimen.margin_2), null, 16, null));
        arrayList.add(getDiverLineRM$default(this, true, null, null, 6, null));
        List<ItemModel> items = faqScreen.getItems();
        if (items != null) {
            arrayList.add(new AccordionListViewRM(getAccordionViewRMs(items)));
        }
        return arrayList;
    }

    private final List<AccordionViewRM> getAccordionViewRMs(List<ItemModel> items) {
        List<ItemModel> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ItemModel itemModel : list) {
            ContentModel content = itemModel.getContent();
            String subtitle = null;
            String title = content != null ? content.getTitle() : null;
            ContentModel contentAccessibility = itemModel.getContentAccessibility();
            String title2 = contentAccessibility != null ? contentAccessibility.getTitle() : null;
            ContentModel content2 = itemModel.getContent();
            if (content2 != null) {
                subtitle = content2.getSubtitle();
            }
            arrayList.add(new AccordionViewRM(title, title2, subtitle, false, 8, null));
        }
        return arrayList;
    }

    static /* synthetic */ RecyclerViewType getDiverLineRM$default(PaymentMethodFAQViewModel paymentMethodFAQViewModel, boolean z, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = Integer.valueOf(R$color.luxlite_detail_grey);
        }
        return paymentMethodFAQViewModel.getDiverLineRM(z, num, num2);
    }

    private final RecyclerViewType getDiverLineRM(boolean withOutMargin, Integer dividerHeight, Integer dividerColor) {
        return new ListItemDividerRM(withOutMargin, dividerColor, null, null, dividerHeight, 12, null);
    }

    public final void trackState(Analytics mobileAnalytics) {
        this.paymentContentPageAnalytics.trackState(mobileAnalytics);
    }

    public final void trackAction(Analytics analytics) {
        this.paymentContentPageAnalytics.trackAction(analytics);
    }

    public final void trackDismissAnalytics() {
        this.paymentContentPageAnalytics.trackAction(this.dismissAnalytics);
    }

    public final void trackInlineCTAAction() {
        this.paymentContentPageAnalytics.trackAction(this.inlineCTAAnalytics);
    }
}
