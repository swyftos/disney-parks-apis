package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.OlciPassportTokenParams;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: OlciViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/OlciViewModel;", "Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;", "apiRepo", "Lcom/go/disney/disneycruise/athome/manager/APIRepo;", "repository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/athome/manager/APIRepo;Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lkotlinx/coroutines/CoroutineDispatcher;)V", "passportToken", "Landroidx/lifecycle/MutableLiveData;", "", "getPassportToken", "()Landroidx/lifecycle/MutableLiveData;", "selectedReservation", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "getSelectedReservation", "()Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "setSelectedReservation", "(Lcom/go/disney/disneycruise/athome/model/reservation/Item;)V", "makePassportTokenCall", "", "swidId", "authTokenStore", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;", "userEmail", "PassportTokenListener", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OlciViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final APIRepo apiRepo;
    private CoroutineDispatcher dispatcher;
    private final MutableLiveData<String> passportToken;
    private final ReservationsRepository repository;
    private Item selectedReservation;

    public OlciViewModel(APIRepo aPIRepo, ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(aPIRepo, "apiRepo");
        Intrinsics.checkNotNullParameter(reservationsRepository, "repository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.apiRepo = aPIRepo;
        this.repository = reservationsRepository;
        this.dispatcher = coroutineDispatcher;
        this.passportToken = new MutableLiveData<>();
    }

    public final MutableLiveData<String> getPassportToken() {
        return this.passportToken;
    }

    public final Item getSelectedReservation() {
        return this.selectedReservation;
    }

    public final void setSelectedReservation(Item item) {
        this.selectedReservation = item;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.OlciViewModel$makePassportTokenCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: OlciViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.OlciViewModel$makePassportTokenCall$1", f = "OlciViewModel.kt", i = {0, 1}, l = {DelegateType.HELP_PRIVACY, DelegateType.KEEP_UP_TO_DATE}, m = "invokeSuspend", n = {"$this$launch", "callbackUrl"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthTokenStore $authTokenStore;
        final /* synthetic */ String $swidId;
        final /* synthetic */ String $userEmail;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, AuthTokenStore authTokenStore, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$swidId = str;
            this.$userEmail = str2;
            this.$authTokenStore = authTokenStore;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OlciViewModel.this.new AnonymousClass1(this.$swidId, this.$userEmail, this.$authTokenStore, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0090, code lost:
        
            if (r12 == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            OlciViewModel olciViewModel;
            CoroutineScope coroutineScope;
            String confirmationNumber;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    olciViewModel = (OlciViewModel) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str3 = (String) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = str3;
                }
                String str4 = (String) obj;
                OlciViewModel.this.apiRepo.getClientPassToken(OlciViewModel.this.new PassportTokenListener(), new OlciPassportTokenParams(str2, str4 == null ? "" : str4, false, this.$userEmail, str));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            olciViewModel = OlciViewModel.this;
            ReservationsRepository reservationsRepository = olciViewModel.repository;
            this.L$0 = coroutineScope2;
            this.L$1 = olciViewModel;
            this.label = 1;
            Object selectedReservation = reservationsRepository.getSelectedReservation(this);
            if (selectedReservation != coroutine_suspended) {
                coroutineScope = coroutineScope2;
                obj = selectedReservation;
            }
            return coroutine_suspended;
            olciViewModel.setSelectedReservation((Item) obj);
            Item selectedReservation2 = OlciViewModel.this.getSelectedReservation();
            if (selectedReservation2 == null || (confirmationNumber = selectedReservation2.getConfirmationNumber()) == null) {
                confirmationNumber = "";
            }
            str = "dcl://reservations/" + confirmationNumber;
            Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new OlciViewModel$makePassportTokenCall$1$accessToken$1(this.$authTokenStore, null), 3, (Object) null);
            str2 = this.$swidId;
            this.L$0 = str;
            this.L$1 = str2;
            this.label = 2;
            obj = deferredAsync$default.await(this);
        }
    }

    public final void makePassportTokenCall(String swidId, AuthTokenStore authTokenStore, String userEmail) {
        Intrinsics.checkNotNullParameter(swidId, "swidId");
        Intrinsics.checkNotNullParameter(authTokenStore, "authTokenStore");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        getProgressDialog().postValue(Boolean.TRUE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new AnonymousClass1(swidId, userEmail, authTokenStore, null), 2, (Object) null);
    }

    /* JADX INFO: compiled from: OlciViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/OlciViewModel$PassportTokenListener;", "Lcom/go/disney/disneycruise/athome/manager/ResponseListener;", "", "<init>", "(Lcom/go/disney/disneycruise/athome/viewmodel/OlciViewModel;)V", "onSuccess", "", Constants.TOKEN_KEY, "onError", "msg", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class PassportTokenListener implements ResponseListener<String> {
        public PassportTokenListener() {
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onSuccess(String token) {
            Intrinsics.checkNotNullParameter(token, Constants.TOKEN_KEY);
            OlciViewModel.this.getProgressDialog().postValue(Boolean.FALSE);
            OlciViewModel.this.getPassportToken().postValue(token);
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onError(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            OlciViewModel.this.getProgressDialog().postValue(Boolean.FALSE);
            OlciViewModel.this.getErrorMsg().postValue(msg);
        }
    }
}
