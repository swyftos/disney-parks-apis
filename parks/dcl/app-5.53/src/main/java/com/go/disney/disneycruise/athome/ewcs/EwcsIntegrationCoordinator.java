package com.go.disney.disneycruise.athome.ewcs;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenData;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.OneTrustHelper;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONException;

/* JADX INFO: compiled from: EwcsIntegrationCoordinator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J0\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\u0006\u0010\u001b\u001a\u00020\u000fJ\b\u0010\u001c\u001a\u00020\u0016H\u0002J(\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0016J\u0006\u0010 \u001a\u00020\u000fJ\u0006\u0010!\u001a\u00020\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0006\u0010#\u001a\u00020\u000fJ\u0018\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010)\u001a\u00020\u000fH\u0002J\b\u0010*\u001a\u00020\u000fH\u0002J\u0010\u0010+\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;", "", "consentTokenFetcher", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsConsentTokenFetcher;", "oneTrustHelper", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "consentTokenStorage", "Lcom/go/disney/disneycruise/util/ConsentTokenStorage;", "<init>", "(Lcom/go/disney/disneycruise/athome/ewcs/EwcsConsentTokenFetcher;Lcom/go/disney/disneycruise/util/OneTrustHelper;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/util/ConsentTokenStorage;)V", "fetchMutex", "Lkotlinx/coroutines/sync/Mutex;", "handleUsAuthenticatedFlow", "", AnalyticsConstants.KEY_SWID, "", "accessToken", "trigger", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;", "forceRefresh", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeAuthenticatedFlow", "fallbackToDefaultSdk", "isSdkReadyWithUsCountry", "clearAuthenticatedInitFailure", "shouldRetryAuthenticatedEwcs", "retryFetchConsentTokenIfNeeded", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasPendingConsentSync", "onPreferenceCenterConfirmChoices", "onEwcsSdkInitializedWithToken", "restoreSnapshotIfNeeded", "clearAllOnLogout", "onFetchSuccess", "data", "Lcom/go/disney/disneycruise/util/ConsentTokenData;", "onFetchFailure", "hadCachedToken", "restoreSdkWithCachedToken", "markSyncComplete", "tokenFingerprint", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nEwcsIntegrationCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EwcsIntegrationCoordinator.kt\ncom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n116#2,11:262\n1#3:273\n*S KotlinDebug\n*F\n+ 1 EwcsIntegrationCoordinator.kt\ncom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator\n*L\n40#1:262,11\n*E\n"})
public final class EwcsIntegrationCoordinator {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final EwcsConsentTokenFetcher consentTokenFetcher;
    private final ConsentTokenStorage consentTokenStorage;
    private final Mutex fetchMutex;
    private final OneTrustHelper oneTrustHelper;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator$executeAuthenticatedFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: EwcsIntegrationCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator", f = "EwcsIntegrationCoordinator.kt", i = {0, 0}, l = {68}, m = "executeAuthenticatedFlow", n = {"this", "trigger"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EwcsIntegrationCoordinator.this.executeAuthenticatedFlow(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator$handleUsAuthenticatedFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EwcsIntegrationCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator", f = "EwcsIntegrationCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {267, DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD}, m = "handleUsAuthenticatedFlow", n = {"this", AnalyticsConstants.KEY_SWID, "accessToken", "trigger", "$this$withLock_u24default$iv", "forceRefresh", "this", "trigger", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2"})
    static final class C04991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04991(Continuation<? super C04991> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EwcsIntegrationCoordinator.this.handleUsAuthenticatedFlow(null, null, null, false, this);
        }
    }

    @Inject
    public EwcsIntegrationCoordinator(EwcsConsentTokenFetcher ewcsConsentTokenFetcher, OneTrustHelper oneTrustHelper, AtHomeConfigPreference atHomeConfigPreference, ConsentTokenStorage consentTokenStorage) {
        Intrinsics.checkNotNullParameter(ewcsConsentTokenFetcher, "consentTokenFetcher");
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(consentTokenStorage, "consentTokenStorage");
        this.consentTokenFetcher = ewcsConsentTokenFetcher;
        this.oneTrustHelper = oneTrustHelper;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.consentTokenStorage = consentTokenStorage;
        this.fetchMutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    public static /* synthetic */ Object handleUsAuthenticatedFlow$default(EwcsIntegrationCoordinator ewcsIntegrationCoordinator, String str, String str2, EwcsFetchTrigger ewcsFetchTrigger, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return ewcsIntegrationCoordinator.handleUsAuthenticatedFlow(str, str2, ewcsFetchTrigger, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object handleUsAuthenticatedFlow(String str, String str2, EwcsFetchTrigger ewcsFetchTrigger, boolean z, Continuation<? super Unit> continuation) throws Throwable {
        C04991 c04991;
        Mutex mutex;
        Throwable th;
        EwcsFetchTrigger ewcsFetchTrigger2;
        EwcsIntegrationCoordinator ewcsIntegrationCoordinator;
        Mutex mutex2;
        if (continuation instanceof C04991) {
            c04991 = (C04991) continuation;
            int i = c04991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04991.label = i - Integer.MIN_VALUE;
            } else {
                c04991 = new C04991(continuation);
            }
        } else {
            c04991 = new C04991(continuation);
        }
        C04991 c04992 = c04991;
        Object obj = c04992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04992.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Mutex mutex3 = this.fetchMutex;
                c04992.L$0 = this;
                c04992.L$1 = str;
                c04992.L$2 = str2;
                c04992.L$3 = ewcsFetchTrigger;
                c04992.L$4 = mutex3;
                c04992.Z$0 = z;
                c04992.label = 1;
                if (mutex3.lock((Object) null, c04992) != coroutine_suspended) {
                    mutex = mutex3;
                    c04992.L$0 = this;
                    c04992.L$1 = ewcsFetchTrigger;
                    c04992.L$2 = mutex;
                    c04992.L$3 = null;
                    c04992.L$4 = null;
                    c04992.label = 2;
                    if (this.executeAuthenticatedFlow(str, str2, ewcsFetchTrigger, z, c04992) != coroutine_suspended) {
                        ewcsIntegrationCoordinator = this;
                        mutex2 = mutex;
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock((Object) null);
                    }
                }
                return coroutine_suspended;
            } catch (Exception unused) {
                this.fallbackToDefaultSdk(ewcsFetchTrigger);
            }
        } else if (i2 == 1) {
            z = c04992.Z$0;
            Mutex mutex4 = (Mutex) c04992.L$4;
            ewcsFetchTrigger = (EwcsFetchTrigger) c04992.L$3;
            str2 = (String) c04992.L$2;
            str = (String) c04992.L$1;
            EwcsIntegrationCoordinator ewcsIntegrationCoordinator2 = (EwcsIntegrationCoordinator) c04992.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                mutex = mutex4;
                this = ewcsIntegrationCoordinator2;
                try {
                    c04992.L$0 = this;
                    c04992.L$1 = ewcsFetchTrigger;
                    c04992.L$2 = mutex;
                    c04992.L$3 = null;
                    c04992.L$4 = null;
                    c04992.label = 2;
                    if (this.executeAuthenticatedFlow(str, str2, ewcsFetchTrigger, z, c04992) != coroutine_suspended) {
                        ewcsIntegrationCoordinator = this;
                        mutex2 = mutex;
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock((Object) null);
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    EwcsFetchTrigger ewcsFetchTrigger3 = ewcsFetchTrigger;
                    th = th2;
                    ewcsFetchTrigger2 = ewcsFetchTrigger3;
                    ewcsIntegrationCoordinator = this;
                    mutex2 = mutex;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            } catch (Exception unused2) {
                this = ewcsIntegrationCoordinator2;
                this.fallbackToDefaultSdk(ewcsFetchTrigger);
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex2 = (Mutex) c04992.L$2;
            ewcsFetchTrigger2 = (EwcsFetchTrigger) c04992.L$1;
            ewcsIntegrationCoordinator = (EwcsIntegrationCoordinator) c04992.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ewcsFetchTrigger = ewcsFetchTrigger2;
                try {
                    Unit unit3 = Unit.INSTANCE;
                    try {
                        mutex2.unlock((Object) null);
                    } catch (Exception unused3) {
                        this = ewcsIntegrationCoordinator;
                        this.fallbackToDefaultSdk(ewcsFetchTrigger);
                    }
                } catch (Throwable th3) {
                    EwcsFetchTrigger ewcsFetchTrigger4 = ewcsFetchTrigger;
                    th = th3;
                    ewcsFetchTrigger2 = ewcsFetchTrigger4;
                    try {
                        mutex2.unlock((Object) null);
                        throw th;
                    } catch (Exception unused4) {
                        ewcsFetchTrigger = ewcsFetchTrigger2;
                        this = ewcsIntegrationCoordinator;
                        this.fallbackToDefaultSdk(ewcsFetchTrigger);
                        return Unit.INSTANCE;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                mutex2.unlock((Object) null);
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeAuthenticatedFlow(String str, String str2, EwcsFetchTrigger ewcsFetchTrigger, boolean z, Continuation<? super Unit> continuation) throws JSONException, NoWhenBranchMatchedException {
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
        Object objFetchWithRetry = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchWithRetry);
            if (this.consentTokenStorage.hasToken() && !z && ewcsFetchTrigger != EwcsFetchTrigger.REAUTH) {
                restoreSdkWithCachedToken();
                return Unit.INSTANCE;
            }
            if (str2 == null || StringsKt.isBlank(str2)) {
                if (ewcsFetchTrigger != EwcsFetchTrigger.COLD_START) {
                    this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
                }
                if (!isSdkReadyWithUsCountry()) {
                    OneTrustHelper.startSdkWithCountryCode$default(this.oneTrustHelper, "US", null, false, 6, null);
                }
                return Unit.INSTANCE;
            }
            EwcsConsentTokenFetcher ewcsConsentTokenFetcher = this.consentTokenFetcher;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = ewcsFetchTrigger;
            anonymousClass1.label = 1;
            objFetchWithRetry = ewcsConsentTokenFetcher.fetchWithRetry(str, str2, ewcsFetchTrigger, anonymousClass1);
            if (objFetchWithRetry == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ewcsFetchTrigger = (EwcsFetchTrigger) anonymousClass1.L$1;
            this = (EwcsIntegrationCoordinator) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objFetchWithRetry);
        }
        ConsentTokenResult consentTokenResult = (ConsentTokenResult) objFetchWithRetry;
        if (consentTokenResult instanceof ConsentTokenResult.Success) {
            this.onFetchSuccess(((ConsentTokenResult.Success) consentTokenResult).getData(), ewcsFetchTrigger);
        } else {
            this.onFetchFailure(this.consentTokenStorage.hasToken(), ewcsFetchTrigger);
        }
        return Unit.INSTANCE;
    }

    private final void fallbackToDefaultSdk(EwcsFetchTrigger trigger) {
        try {
            if (trigger != EwcsFetchTrigger.COLD_START) {
                this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
            }
            if (isSdkReadyWithUsCountry()) {
                return;
            }
            OneTrustHelper.startSdkWithCountryCode$default(this.oneTrustHelper, "US", null, false, 6, null);
        } catch (Exception e) {
            DLog.w("Fallback SDK start failed for trigger=" + trigger + " (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")", new Object[0]);
        }
    }

    private final boolean isSdkReadyWithUsCountry() {
        return this.oneTrustHelper.isInitialized() && Intrinsics.areEqual(this.oneTrustHelper.getCountryCode(), "US");
    }

    public final void clearAuthenticatedInitFailure() {
        this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(false);
        this.atHomeConfigPreference.setPendingTokenRefresh(false);
    }

    private final boolean shouldRetryAuthenticatedEwcs() {
        return this.atHomeConfigPreference.isAuthenticatedOneTrustInitFailed() || this.atHomeConfigPreference.isPendingTokenRefresh();
    }

    public final Object retryFetchConsentTokenIfNeeded(String str, String str2, EwcsFetchTrigger ewcsFetchTrigger, Continuation<? super Unit> continuation) throws Throwable {
        boolean zIsPendingTokenRefresh = this.atHomeConfigPreference.isPendingTokenRefresh();
        if (this.consentTokenStorage.hasToken() && !zIsPendingTokenRefresh) {
            return Unit.INSTANCE;
        }
        if (!shouldRetryAuthenticatedEwcs() && ewcsFetchTrigger != EwcsFetchTrigger.CONFIRM_CHOICES && ewcsFetchTrigger != EwcsFetchTrigger.COLD_START) {
            return Unit.INSTANCE;
        }
        Object objHandleUsAuthenticatedFlow = handleUsAuthenticatedFlow(str, str2, ewcsFetchTrigger, zIsPendingTokenRefresh, continuation);
        return objHandleUsAuthenticatedFlow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleUsAuthenticatedFlow : Unit.INSTANCE;
    }

    public final boolean hasPendingConsentSync() {
        return this.atHomeConfigPreference.getEwcsPendingSync();
    }

    public final void onPreferenceCenterConfirmChoices() {
        this.atHomeConfigPreference.setEwcsPendingSync(true);
        String strCaptureConsentSnapshot = this.oneTrustHelper.captureConsentSnapshot();
        if (strCaptureConsentSnapshot != null) {
            this.atHomeConfigPreference.saveConsentSnapshot(strCaptureConsentSnapshot);
        }
    }

    public final boolean onEwcsSdkInitializedWithToken() throws NoSuchAlgorithmException {
        this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(false);
        ConsentTokenData consentTokenData = this.consentTokenStorage.get();
        String str = consentTokenData != null ? tokenFingerprint(consentTokenData) : null;
        if (str != null && Intrinsics.areEqual(this.atHomeConfigPreference.getSyncedTokenFingerprint(), str)) {
            this.atHomeConfigPreference.consumeEwcsPendingSync();
            clearAuthenticatedInitFailure();
            return true;
        }
        if (this.atHomeConfigPreference.consumeEwcsPendingSync() && restoreSnapshotIfNeeded()) {
            if (this.oneTrustHelper.pushConsentToServer() && str != null) {
                this.atHomeConfigPreference.markEwcsSynced(str);
            }
            clearAuthenticatedInitFailure();
            return true;
        }
        markSyncComplete();
        return false;
    }

    private final boolean restoreSnapshotIfNeeded() {
        String consentSnapshot = this.atHomeConfigPreference.getConsentSnapshot();
        if (consentSnapshot == null) {
            return false;
        }
        this.oneTrustHelper.restoreConsentSnapshot(consentSnapshot);
        this.atHomeConfigPreference.saveConsentSnapshot(null);
        return true;
    }

    public final void clearAllOnLogout() {
        this.consentTokenStorage.clear();
        this.atHomeConfigPreference.clearEwcsState();
    }

    private final void onFetchSuccess(ConsentTokenData data, EwcsFetchTrigger trigger) throws JSONException {
        this.consentTokenStorage.save(data.getOneTrustToken(), data.getId(), data.getIdType());
        this.atHomeConfigPreference.setPendingTokenRefresh(false);
        this.atHomeConfigPreference.saveCountryCode("US");
        this.oneTrustHelper.startSdkWithCountryCode("US", data, trigger != EwcsFetchTrigger.REAUTH);
    }

    private final void onFetchFailure(boolean hadCachedToken, EwcsFetchTrigger trigger) throws JSONException {
        if (hadCachedToken) {
            if (trigger != EwcsFetchTrigger.COLD_START) {
                this.atHomeConfigPreference.setPendingTokenRefresh(true);
            }
        } else {
            this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
            if (isSdkReadyWithUsCountry()) {
                return;
            }
            OneTrustHelper.startSdkWithCountryCode$default(this.oneTrustHelper, "US", null, false, 6, null);
        }
    }

    private final void restoreSdkWithCachedToken() throws JSONException {
        ConsentTokenData consentTokenData = this.consentTokenStorage.get();
        if (consentTokenData == null) {
            return;
        }
        this.atHomeConfigPreference.saveCountryCode("US");
        this.oneTrustHelper.startSdkWithCountryCode("US", consentTokenData, true);
    }

    private final void markSyncComplete() throws NoSuchAlgorithmException {
        ConsentTokenData consentTokenData = this.consentTokenStorage.get();
        if (consentTokenData == null) {
            return;
        }
        String str = tokenFingerprint(consentTokenData);
        if (Intrinsics.areEqual(this.atHomeConfigPreference.getSyncedTokenFingerprint(), str)) {
            return;
        }
        this.atHomeConfigPreference.setSyncedTokenFingerprint(str);
        this.atHomeConfigPreference.saveConsentSnapshot(null);
        if (this.atHomeConfigPreference.getEwcsPendingSync()) {
            this.atHomeConfigPreference.setEwcsPendingSync(false);
        }
        clearAuthenticatedInitFailure();
    }

    private final String tokenFingerprint(ConsentTokenData data) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = (data.getId() + ":" + data.getOneTrustToken()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return EwcsIntegrationCoordinator.tokenFingerprint$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence tokenFingerprint$lambda$2(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
