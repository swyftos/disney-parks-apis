package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.GenericPageModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.ModifyPaymentSuccess;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.ModifyPaymentViewState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PaymentMethodModifyViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodModifyViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;)V", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "_subTitle", "_modifyPaymentViewState", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/ModifyPaymentViewState;", "pageTitle", "Lkotlinx/coroutines/flow/Flow;", "getPageTitle", "()Lkotlinx/coroutines/flow/Flow;", "subTitle", "getSubTitle", "modifyPaymentViewState", "getModifyPaymentViewState", "getPaymentMethodModifyScreen", "", "fetchSessionForPayment", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PaymentMethodModifyViewModel extends ViewModel {
    private final MutableLiveData<ModifyPaymentViewState> _modifyPaymentViewState;
    private final MutableLiveData<Pair<String, String>> _pageTitle;
    private final MutableLiveData<String> _subTitle;
    private final Flow<ModifyPaymentViewState> modifyPaymentViewState;
    private final Flow<Pair<String, String>> pageTitle;
    private final PaymentMethodRepository repository;
    private final Flow<String> subTitle;

    @Inject
    public PaymentMethodModifyViewModel(PaymentMethodRepository paymentMethodRepository) {
        Intrinsics.checkNotNullParameter(paymentMethodRepository, "repository");
        this.repository = paymentMethodRepository;
        MutableLiveData<Pair<String, String>> mutableLiveData = new MutableLiveData<>((Object) null);
        this._pageTitle = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>((Object) null);
        this._subTitle = mutableLiveData2;
        MutableLiveData<ModifyPaymentViewState> mutableLiveData3 = new MutableLiveData<>((Object) null);
        this._modifyPaymentViewState = mutableLiveData3;
        this.pageTitle = FlowLiveDataConversions.asFlow(mutableLiveData);
        this.subTitle = FlowLiveDataConversions.asFlow(mutableLiveData2);
        this.modifyPaymentViewState = FlowLiveDataConversions.asFlow(mutableLiveData3);
        getPaymentMethodModifyScreen();
        fetchSessionForPayment();
    }

    public final Flow<Pair<String, String>> getPageTitle() {
        return this.pageTitle;
    }

    public final Flow<String> getSubTitle() {
        return this.subTitle;
    }

    public final Flow<ModifyPaymentViewState> getModifyPaymentViewState() {
        return this.modifyPaymentViewState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel$getPaymentMethodModifyScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodModifyViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel$getPaymentMethodModifyScreen$1", f = "PaymentMethodModifyViewModel.kt", i = {}, l = {DelegateType.PROHIBITED_ITEMS_CARD}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodModifyViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel$getPaymentMethodModifyScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodModifyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "modifyScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel$getPaymentMethodModifyScreen$1$1", f = "PaymentMethodModifyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00401 extends SuspendLambda implements Function2<GenericPageModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodModifyViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00401(PaymentMethodModifyViewModel paymentMethodModifyViewModel, Continuation<? super C00401> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodModifyViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00401 c00401 = new C00401(this.this$0, continuation);
                c00401.L$0 = obj;
                return c00401;
            }

            public final Object invoke(GenericPageModel genericPageModel, Continuation<? super Unit> continuation) {
                return create(genericPageModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                String subtitle;
                String title;
                String title2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GenericPageModel genericPageModel = (GenericPageModel) this.L$0;
                if (genericPageModel != null) {
                    PaymentMethodModifyViewModel paymentMethodModifyViewModel = this.this$0;
                    ContentModel content = genericPageModel.getContent();
                    if (content != null && (title = content.getTitle()) != null) {
                        MutableLiveData mutableLiveData = paymentMethodModifyViewModel._pageTitle;
                        ContentModel contentAccessibility = genericPageModel.getContentAccessibility();
                        if (contentAccessibility == null || (title2 = contentAccessibility.getTitle()) == null) {
                            title2 = title;
                        }
                        mutableLiveData.setValue(new Pair(title, title2));
                    }
                    ContentModel content2 = genericPageModel.getContent();
                    if (content2 != null && (subtitle = content2.getSubtitle()) != null) {
                        paymentMethodModifyViewModel._subTitle.setValue(subtitle);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<GenericPageModel> modifyPaymentScreenFlow = PaymentMethodModifyViewModel.this.repository.getModifyPaymentScreenFlow();
                C00401 c00401 = new C00401(PaymentMethodModifyViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(modifyPaymentScreenFlow, c00401, this) == coroutine_suspended) {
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

    private final void getPaymentMethodModifyScreen() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void fetchSessionForPayment() {
        this._modifyPaymentViewState.setValue(new ModifyPaymentSuccess("70f28559fc9349c6afcb607dbb846fc602", "VENXTW84055317f2801f4c4e0084dfc8961ea51433", "d76fb77b0f594025a904f8f62e29f17b", "4ec942c970752b1b39b4d87ef5d2a7d80bf62c8b934293668e266e9dbb1e3ad7", false, false, null, false, null, 496, null));
    }
}
