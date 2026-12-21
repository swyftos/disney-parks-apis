package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: EwcsConsentTokenFetcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EwcsConsentTokenFetcher;", "", "consentTokenProvider", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenProvider;", "analytics", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationAnalytics;", "errorClassifier", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenErrorClassifier;", "<init>", "(Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenProvider;Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationAnalytics;Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenErrorClassifier;)V", "fetchWithRetry", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", AnalyticsConstants.KEY_SWID, "", "accessToken", "trigger", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class EwcsConsentTokenFetcher {
    private static final long DELAY_BETWEEN_ATTEMPTS_MS = 2000;
    private static final int MAX_ATTEMPTS = 3;
    private final EwcsIntegrationAnalytics analytics;
    private final ConsentTokenProvider consentTokenProvider;
    private final ConsentTokenErrorClassifier errorClassifier;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher$fetchWithRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: EwcsConsentTokenFetcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher", f = "EwcsConsentTokenFetcher.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {DelegateType.HELP_PRIVACY, DelegateType.HEADER_OPTIONS}, m = "fetchWithRetry", n = {"this", AnalyticsConstants.KEY_SWID, "accessToken", "trigger", "attemptsMade", "this", AnalyticsConstants.KEY_SWID, "accessToken", "trigger", "attemptsMade"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EwcsConsentTokenFetcher.this.fetchWithRetry(null, null, null, this);
        }
    }

    @Inject
    public EwcsConsentTokenFetcher(ConsentTokenProvider consentTokenProvider, EwcsIntegrationAnalytics ewcsIntegrationAnalytics, ConsentTokenErrorClassifier consentTokenErrorClassifier) {
        Intrinsics.checkNotNullParameter(consentTokenProvider, "consentTokenProvider");
        Intrinsics.checkNotNullParameter(ewcsIntegrationAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(consentTokenErrorClassifier, "errorClassifier");
        this.consentTokenProvider = consentTokenProvider;
        this.analytics = ewcsIntegrationAnalytics;
        this.errorClassifier = consentTokenErrorClassifier;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:19:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d A[PHI: r2 r8 r9 r10 r11 r12
  0x009d: PHI (r2v4 com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher$fetchWithRetry$1) = 
  (r2v6 com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher$fetchWithRetry$1)
  (r2v7 com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher$fetchWithRetry$1)
 binds: [B:24:0x0097, B:19:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r8v2 int) = (r8v3 int), (r8v4 int) binds: [B:24:0x0097, B:19:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r9v2 com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher) = 
  (r9v4 com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher)
  (r9v5 com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher)
 binds: [B:24:0x0097, B:19:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r10v2 java.lang.String) = (r10v4 java.lang.String), (r10v5 java.lang.String) binds: [B:24:0x0097, B:19:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r11v2 java.lang.String) = (r11v4 java.lang.String), (r11v5 java.lang.String) binds: [B:24:0x0097, B:19:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r12v4 com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger) = 
  (r12v7 com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger)
  (r12v8 com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger)
 binds: [B:24:0x0097, B:19:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b2 -> B:29:0x00b5). Please report as a decompilation issue!!! */
    public final Object fetchWithRetry(String str, String str2, EwcsFetchTrigger ewcsFetchTrigger, Continuation<? super ConsentTokenResult> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        EwcsConsentTokenFetcher ewcsConsentTokenFetcher;
        int i;
        AnonymousClass1 anonymousClass2;
        ConsentTokenResult httpError;
        EwcsFetchTrigger ewcsFetchTrigger2;
        String str3;
        String str4;
        Object consentToken;
        EwcsFetchTrigger ewcsFetchTrigger3;
        String str5;
        String str6;
        EwcsFetchTrigger ewcsFetchTrigger4;
        EwcsConsentTokenFetcher ewcsConsentTokenFetcher2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            ewcsConsentTokenFetcher = this;
            i = 0;
            anonymousClass2 = anonymousClass1;
            httpError = new ConsentTokenResult.HttpError(-1, null, 2, null);
            ewcsFetchTrigger2 = ewcsFetchTrigger;
            str3 = str2;
            str4 = str;
            if (i >= 3) {
                return httpError;
            }
            if (i > 0) {
                anonymousClass2.L$0 = ewcsConsentTokenFetcher;
                anonymousClass2.L$1 = str4;
                anonymousClass2.L$2 = str3;
                anonymousClass2.L$3 = ewcsFetchTrigger2;
                anonymousClass2.I$0 = i;
                anonymousClass2.label = 1;
                if (DelayKt.delay(DELAY_BETWEEN_ATTEMPTS_MS, anonymousClass2) != coroutine_suspended) {
                    String str7 = str3;
                    str5 = str4;
                    str6 = str7;
                    anonymousClass1 = anonymousClass2;
                    ewcsConsentTokenFetcher2 = ewcsConsentTokenFetcher;
                    ewcsFetchTrigger4 = ewcsFetchTrigger2;
                    String str8 = str5;
                    str3 = str6;
                    str4 = str8;
                    ewcsFetchTrigger2 = ewcsFetchTrigger4;
                    ewcsConsentTokenFetcher = ewcsConsentTokenFetcher2;
                    anonymousClass2 = anonymousClass1;
                    ConsentTokenProvider consentTokenProvider = ewcsConsentTokenFetcher.consentTokenProvider;
                    anonymousClass2.L$0 = ewcsConsentTokenFetcher;
                    anonymousClass2.L$1 = str4;
                    anonymousClass2.L$2 = str3;
                    anonymousClass2.L$3 = ewcsFetchTrigger2;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.label = 2;
                    consentToken = consentTokenProvider.getConsentToken(str4, str3, anonymousClass2);
                    if (consentToken != coroutine_suspended) {
                        ewcsFetchTrigger3 = ewcsFetchTrigger2;
                        obj = consentToken;
                    }
                }
            } else {
                ConsentTokenProvider consentTokenProvider2 = ewcsConsentTokenFetcher.consentTokenProvider;
                anonymousClass2.L$0 = ewcsConsentTokenFetcher;
                anonymousClass2.L$1 = str4;
                anonymousClass2.L$2 = str3;
                anonymousClass2.L$3 = ewcsFetchTrigger2;
                anonymousClass2.I$0 = i;
                anonymousClass2.label = 2;
                consentToken = consentTokenProvider2.getConsentToken(str4, str3, anonymousClass2);
                if (consentToken != coroutine_suspended) {
                    ewcsFetchTrigger3 = ewcsFetchTrigger2;
                    obj = consentToken;
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            i = anonymousClass1.I$0;
            ewcsFetchTrigger4 = (EwcsFetchTrigger) anonymousClass1.L$3;
            str6 = (String) anonymousClass1.L$2;
            str5 = (String) anonymousClass1.L$1;
            ewcsConsentTokenFetcher2 = (EwcsConsentTokenFetcher) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            String str9 = str5;
            str3 = str6;
            str4 = str9;
            ewcsFetchTrigger2 = ewcsFetchTrigger4;
            ewcsConsentTokenFetcher = ewcsConsentTokenFetcher2;
            anonymousClass2 = anonymousClass1;
            ConsentTokenProvider consentTokenProvider3 = ewcsConsentTokenFetcher.consentTokenProvider;
            anonymousClass2.L$0 = ewcsConsentTokenFetcher;
            anonymousClass2.L$1 = str4;
            anonymousClass2.L$2 = str3;
            anonymousClass2.L$3 = ewcsFetchTrigger2;
            anonymousClass2.I$0 = i;
            anonymousClass2.label = 2;
            consentToken = consentTokenProvider3.getConsentToken(str4, str3, anonymousClass2);
            if (consentToken != coroutine_suspended) {
                ewcsFetchTrigger3 = ewcsFetchTrigger2;
                obj = consentToken;
            }
            return coroutine_suspended;
        }
        if (i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = anonymousClass1.I$0;
        EwcsFetchTrigger ewcsFetchTrigger5 = (EwcsFetchTrigger) anonymousClass1.L$3;
        String str10 = (String) anonymousClass1.L$2;
        String str11 = (String) anonymousClass1.L$1;
        EwcsConsentTokenFetcher ewcsConsentTokenFetcher3 = (EwcsConsentTokenFetcher) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        AnonymousClass1 anonymousClass3 = anonymousClass1;
        ewcsFetchTrigger3 = ewcsFetchTrigger5;
        ewcsConsentTokenFetcher = ewcsConsentTokenFetcher3;
        anonymousClass2 = anonymousClass3;
        str3 = str10;
        str4 = str11;
        ConsentTokenResult consentTokenResult = (ConsentTokenResult) obj;
        boolean z = consentTokenResult instanceof ConsentTokenResult.Success;
        if (!z) {
            ewcsConsentTokenFetcher.analytics.recordFetchConsentTokenFailure(consentTokenResult, ewcsFetchTrigger3);
        }
        i++;
        if (!z || !ewcsConsentTokenFetcher.errorClassifier.isRetryable(consentTokenResult)) {
            return consentTokenResult;
        }
        EwcsFetchTrigger ewcsFetchTrigger6 = ewcsFetchTrigger3;
        httpError = consentTokenResult;
        ewcsFetchTrigger2 = ewcsFetchTrigger6;
        if (i >= 3) {
            return httpError;
        }
        if (i > 0) {
            anonymousClass2.L$0 = ewcsConsentTokenFetcher;
            anonymousClass2.L$1 = str4;
            anonymousClass2.L$2 = str3;
            anonymousClass2.L$3 = ewcsFetchTrigger2;
            anonymousClass2.I$0 = i;
            anonymousClass2.label = 1;
            if (DelayKt.delay(DELAY_BETWEEN_ATTEMPTS_MS, anonymousClass2) != coroutine_suspended) {
                String str12 = str3;
                str5 = str4;
                str6 = str12;
                anonymousClass1 = anonymousClass2;
                ewcsConsentTokenFetcher2 = ewcsConsentTokenFetcher;
                ewcsFetchTrigger4 = ewcsFetchTrigger2;
                String str13 = str5;
                str3 = str6;
                str4 = str13;
                ewcsFetchTrigger2 = ewcsFetchTrigger4;
                ewcsConsentTokenFetcher = ewcsConsentTokenFetcher2;
                anonymousClass2 = anonymousClass1;
                ConsentTokenProvider consentTokenProvider4 = ewcsConsentTokenFetcher.consentTokenProvider;
                anonymousClass2.L$0 = ewcsConsentTokenFetcher;
                anonymousClass2.L$1 = str4;
                anonymousClass2.L$2 = str3;
                anonymousClass2.L$3 = ewcsFetchTrigger2;
                anonymousClass2.I$0 = i;
                anonymousClass2.label = 2;
                consentToken = consentTokenProvider4.getConsentToken(str4, str3, anonymousClass2);
                if (consentToken != coroutine_suspended) {
                    ewcsFetchTrigger3 = ewcsFetchTrigger2;
                    obj = consentToken;
                    ConsentTokenResult consentTokenResult2 = (ConsentTokenResult) obj;
                    boolean z2 = consentTokenResult2 instanceof ConsentTokenResult.Success;
                    if (!z2) {
                        ewcsConsentTokenFetcher.analytics.recordFetchConsentTokenFailure(consentTokenResult2, ewcsFetchTrigger3);
                    }
                    i++;
                    if (!z2) {
                    }
                    return consentTokenResult2;
                }
            }
        } else {
            ConsentTokenProvider consentTokenProvider5 = ewcsConsentTokenFetcher.consentTokenProvider;
            anonymousClass2.L$0 = ewcsConsentTokenFetcher;
            anonymousClass2.L$1 = str4;
            anonymousClass2.L$2 = str3;
            anonymousClass2.L$3 = ewcsFetchTrigger2;
            anonymousClass2.I$0 = i;
            anonymousClass2.label = 2;
            consentToken = consentTokenProvider5.getConsentToken(str4, str3, anonymousClass2);
            if (consentToken != coroutine_suspended) {
                ewcsFetchTrigger3 = ewcsFetchTrigger2;
                obj = consentToken;
                ConsentTokenResult consentTokenResult3 = (ConsentTokenResult) obj;
                boolean z3 = consentTokenResult3 instanceof ConsentTokenResult.Success;
                if (!z3) {
                    ewcsConsentTokenFetcher.analytics.recordFetchConsentTokenFailure(consentTokenResult3, ewcsFetchTrigger3);
                }
                i++;
                if (!z3) {
                }
                return consentTokenResult3;
            }
        }
        return coroutine_suspended;
    }
}
