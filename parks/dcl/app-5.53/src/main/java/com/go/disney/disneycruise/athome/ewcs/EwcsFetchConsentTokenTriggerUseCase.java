package com.go.disney.disneycruise.athome.ewcs;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EwcsFetchConsentTokenTriggerUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;", "", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "coordinator", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;", "consentTokenStorage", "Lcom/go/disney/disneycruise/util/ConsentTokenStorage;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;Lcom/go/disney/disneycruise/util/ConsentTokenStorage;)V", "execute", "", "trigger", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;", "(Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldForceOAuthRefresh", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nEwcsFetchConsentTokenTriggerUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EwcsFetchConsentTokenTriggerUseCase.kt\ncom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class EwcsFetchConsentTokenTriggerUseCase {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AuthenticationManager authenticationManager;
    private final ConsentTokenStorage consentTokenStorage;
    private final EwcsIntegrationCoordinator coordinator;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: EwcsFetchConsentTokenTriggerUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase", f = "EwcsFetchConsentTokenTriggerUseCase.kt", i = {0}, l = {DelegateType.BOOK_ACTIVITIES}, m = "execute", n = {"trigger"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EwcsFetchConsentTokenTriggerUseCase.this.execute(null, this);
        }
    }

    @Inject
    public EwcsFetchConsentTokenTriggerUseCase(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, EwcsIntegrationCoordinator ewcsIntegrationCoordinator, ConsentTokenStorage consentTokenStorage) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(ewcsIntegrationCoordinator, "coordinator");
        Intrinsics.checkNotNullParameter(consentTokenStorage, "consentTokenStorage");
        this.authenticationManager = authenticationManager;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.coordinator = ewcsIntegrationCoordinator;
        this.consentTokenStorage = consentTokenStorage;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute(EwcsFetchTrigger ewcsFetchTrigger, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                String countryCode = this.atHomeConfigPreference.getCountryCode();
                if (countryCode != null && countryCode.length() != 0 && !Intrinsics.areEqual(countryCode, "US")) {
                    return Unit.INSTANCE;
                }
                String userSwid = this.authenticationManager.getUserSwid();
                if (userSwid != null) {
                    if (StringsKt.isBlank(userSwid)) {
                        userSwid = null;
                    }
                    if (userSwid != null) {
                        String authToken = this.authenticationManager.getAuthToken("com.disney.android.guest", userSwid, shouldForceOAuthRefresh(ewcsFetchTrigger));
                        EwcsIntegrationCoordinator ewcsIntegrationCoordinator = this.coordinator;
                        anonymousClass1.L$0 = ewcsFetchTrigger;
                        anonymousClass1.label = 1;
                        if (ewcsIntegrationCoordinator.retryFetchConsentTokenIfNeeded(userSwid, authToken, ewcsFetchTrigger, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } catch (Exception e) {
            DLog.w("Fetch failed for trigger=" + ewcsFetchTrigger + " (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")", new Object[0]);
        }
        return Unit.INSTANCE;
    }

    private final boolean shouldForceOAuthRefresh(EwcsFetchTrigger trigger) {
        if (trigger == EwcsFetchTrigger.COLD_START) {
            return false;
        }
        return trigger == EwcsFetchTrigger.CONFIRM_CHOICES || this.consentTokenStorage.hasToken() || this.atHomeConfigPreference.isPendingTokenRefresh();
    }
}
