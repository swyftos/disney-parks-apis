package com.urbanairship.deferred;

import android.net.Uri;
import androidx.annotation.RestrictTo;
import com.urbanairship.UALog;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.audience.AudienceOverrides;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonValue;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@OpenForTesting
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0012J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0012JN\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u0002H\u00190!2\u0006\u0010#\u001a\u00020$H\u0092@¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\fH\u0012J6\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u0002H\u00190!H\u0096@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/urbanairship/deferred/DeferredResolver;", "", "config", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "audienceOverridesProvider", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/audience/AudienceOverridesProvider;)V", "apiClient", "Lcom/urbanairship/deferred/DeferredApiClient;", "(Lcom/urbanairship/audience/AudienceOverridesProvider;Lcom/urbanairship/deferred/DeferredApiClient;)V", "locationMap", "", "Landroid/net/Uri;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "outdatedUrls", "", "addOutdatedUrl", "", "url", "addUrlMapping", "from", "to", "doResolve", "Lcom/urbanairship/deferred/DeferredResult;", "T", "request", "Lcom/urbanairship/deferred/DeferredRequest;", "stateOverrides", "Lcom/urbanairship/deferred/StateOverrides;", "audienceOverrides", "Lcom/urbanairship/audience/AudienceOverrides$Channel;", "resultParser", "Lkotlin/Function1;", "Lcom/urbanairship/json/JsonValue;", "allowRetry", "", "(Lcom/urbanairship/deferred/DeferredRequest;Lcom/urbanairship/deferred/StateOverrides;Lcom/urbanairship/audience/AudienceOverrides$Channel;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isUrlOutDated", "resolve", "parser", "(Lcom/urbanairship/deferred/DeferredRequest;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveUrlMapping", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class DeferredResolver {
    private final DeferredApiClient apiClient;
    private final AudienceOverridesProvider audienceOverridesProvider;
    private final Map locationMap;
    private final ReentrantLock lock;
    private final Set outdatedUrls;

    /* JADX INFO: renamed from: com.urbanairship.deferred.DeferredResolver$doResolve$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DeferredResolver.this.doResolve(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.deferred.DeferredResolver$resolve$1, reason: invalid class name and case insensitive filesystem */
    static final class C06491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C06491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DeferredResolver.resolve$suspendImpl(DeferredResolver.this, null, null, this);
        }
    }

    @Nullable
    public <T> Object resolve(@NotNull DeferredRequest deferredRequest, @NotNull Function1<? super JsonValue, ? extends T> function1, @NotNull Continuation<? super DeferredResult<T>> continuation) {
        return resolve$suspendImpl(this, deferredRequest, function1, continuation);
    }

    public DeferredResolver(@NotNull AudienceOverridesProvider audienceOverridesProvider, @NotNull DeferredApiClient apiClient) {
        Intrinsics.checkNotNullParameter(audienceOverridesProvider, "audienceOverridesProvider");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        this.audienceOverridesProvider = audienceOverridesProvider;
        this.apiClient = apiClient;
        this.lock = new ReentrantLock();
        this.locationMap = new LinkedHashMap();
        this.outdatedUrls = new LinkedHashSet();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeferredResolver(@NotNull AirshipRuntimeConfig config, @NotNull AudienceOverridesProvider audienceOverridesProvider) {
        this(audienceOverridesProvider, new DeferredApiClient(config, SuspendingRequestSessionKt.toSuspendingRequestSession(config.getRequestSession())));
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(audienceOverridesProvider, "audienceOverridesProvider");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    static /* synthetic */ Object resolve$suspendImpl(DeferredResolver deferredResolver, DeferredRequest deferredRequest, Function1 function1, Continuation continuation) {
        C06491 c06491;
        Function1 function2;
        StateOverrides stateOverrides;
        DeferredResolver deferredResolver2;
        if (continuation instanceof C06491) {
            c06491 = (C06491) continuation;
            int i = c06491.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06491.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06491 = deferredResolver.new C06491(continuation);
            }
        } else {
            c06491 = deferredResolver.new C06491(continuation);
        }
        C06491 c06492 = c06491;
        Object objDoResolve = c06492.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06492.label;
        if (i2 != 0) {
            if (i2 == 1) {
                StateOverrides stateOverrides2 = (StateOverrides) c06492.L$3;
                deferredRequest = (DeferredRequest) c06492.L$2;
                DeferredResolver deferredResolver3 = (DeferredResolver) c06492.L$1;
                Function1 function3 = (Function1) c06492.L$0;
                ResultKt.throwOnFailure(objDoResolve);
                stateOverrides = stateOverrides2;
                function2 = function3;
                deferredResolver2 = deferredResolver3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objDoResolve);
            }
        }
        ResultKt.throwOnFailure(objDoResolve);
        StateOverrides stateOverrides3 = new StateOverrides(deferredRequest);
        AudienceOverridesProvider audienceOverridesProvider = deferredResolver.audienceOverridesProvider;
        String channelId = deferredRequest.getChannelId();
        String contactId = deferredRequest.getContactId();
        c06492.L$0 = function1;
        c06492.L$1 = deferredResolver;
        c06492.L$2 = deferredRequest;
        c06492.L$3 = stateOverrides3;
        c06492.label = 1;
        Object objChannelOverrides$urbanairship_core_release = audienceOverridesProvider.channelOverrides$urbanairship_core_release(channelId, contactId, c06492);
        if (objChannelOverrides$urbanairship_core_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        function2 = function1;
        stateOverrides = stateOverrides3;
        objDoResolve = objChannelOverrides$urbanairship_core_release;
        deferredResolver2 = deferredResolver;
        c06492.L$0 = null;
        c06492.L$1 = null;
        c06492.L$2 = null;
        c06492.L$3 = null;
        c06492.label = 2;
        objDoResolve = deferredResolver2.doResolve(deferredRequest, stateOverrides, (AudienceOverrides.Channel) objDoResolve, function2, true, c06492);
        return objDoResolve == coroutine_suspended ? coroutine_suspended : objDoResolve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x01fc  */
    public Object doResolve(DeferredRequest deferredRequest, StateOverrides stateOverrides, AudienceOverrides.Channel channel, Function1 function1, boolean z, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        final Uri uri;
        DeferredRequest deferredRequest2;
        StateOverrides stateOverrides2;
        Object objResolve;
        AudienceOverrides.Channel channel2;
        Function1 function2;
        Uri uri2;
        boolean z2;
        RequestResult requestResult;
        Integer status;
        Uri locationHeader;
        long retryAfterHeader;
        Uri locationHeader2;
        JsonValue jsonValue;
        DeferredResolver deferredResolver = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = deferredResolver.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = deferredResolver.new AnonymousClass1(continuation);
        }
        Object objDoResolve = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDoResolve);
            final Uri uriResolveUrlMapping = deferredResolver.resolveUrlMapping(deferredRequest.getUri());
            if (deferredResolver.isUrlOutDated(uriResolveUrlMapping)) {
                UALog.e$default((Throwable) null, new Function0() { // from class: com.urbanairship.deferred.DeferredResolver.doResolve.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Failed to resolve deferred: " + uriResolveUrlMapping + ". Out of date.";
                    }
                }, 1, (Object) null);
                return new DeferredResult.OutOfDate();
            }
            try {
                DeferredApiClient deferredApiClient = deferredResolver.apiClient;
                String channelId = deferredRequest.getChannelId();
                String contactId = deferredRequest.getContactId();
                DeferredTriggerContext triggerContext = deferredRequest.getTriggerContext();
                anonymousClass1.L$0 = deferredResolver;
                deferredRequest2 = deferredRequest;
                anonymousClass1.L$1 = deferredRequest2;
                stateOverrides2 = stateOverrides;
                anonymousClass1.L$2 = stateOverrides2;
                anonymousClass1.L$3 = channel;
                anonymousClass1.L$4 = function1;
                anonymousClass1.L$5 = uriResolveUrlMapping;
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                objResolve = deferredApiClient.resolve(uriResolveUrlMapping, channelId, contactId, stateOverrides, channel, triggerContext, anonymousClass1);
                if (objResolve == coroutine_suspended) {
                    return coroutine_suspended;
                }
                channel2 = channel;
                function2 = function1;
                uri2 = uriResolveUrlMapping;
                z2 = z;
                requestResult = (RequestResult) objResolve;
                status = requestResult.getStatus();
                if (status != null) {
                    jsonValue = (JsonValue) requestResult.getValue();
                    if (jsonValue != null) {
                    }
                    return new DeferredResult.RetriableError(null, status, null, 5, null);
                }
                if (status != null) {
                    return new DeferredResult.NotFound();
                }
                if (status != null) {
                    deferredResolver.addOutdatedUrl(uri2);
                    return new DeferredResult.OutOfDate();
                }
                if (status != null) {
                    locationHeader2 = requestResult.getLocationHeader();
                    if (locationHeader2 != null) {
                        deferredResolver.addUrlMapping(deferredRequest2.getUri(), locationHeader2);
                    }
                    return new DeferredResult.RetriableError(Boxing.boxLong(requestResult.getRetryAfterHeader(TimeUnit.MILLISECONDS, 0L)), status, null, 4, null);
                }
                if (status != null) {
                    locationHeader = requestResult.getLocationHeader();
                    if (locationHeader == null) {
                        return new DeferredResult.RetriableError(Boxing.boxLong(requestResult.getRetryAfterHeader(TimeUnit.MILLISECONDS, 0L)), status, null, 4, null);
                    }
                    deferredResolver.addUrlMapping(deferredRequest2.getUri(), locationHeader);
                    retryAfterHeader = requestResult.getRetryAfterHeader(TimeUnit.MILLISECONDS, -1L);
                    if (retryAfterHeader > 0) {
                        return new DeferredResult.RetriableError(Boxing.boxLong(retryAfterHeader), status, null, 4, null);
                    }
                    if (z2) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 2;
                        objDoResolve = deferredResolver.doResolve(deferredRequest2, stateOverrides2, channel2, function2, false, anonymousClass1);
                        if (objDoResolve == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objDoResolve;
                    }
                    return new DeferredResult.RetriableError(null, status, null, 5, null);
                }
                return new DeferredResult.RetriableError(null, status, null, 5, null);
            } catch (Exception e) {
                e = e;
                uri = uriResolveUrlMapping;
                UALog.e(e, new Function0() { // from class: com.urbanairship.deferred.DeferredResolver.doResolve.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Failed to resolve deferred: " + uri;
                    }
                });
                return new DeferredResult.TimedOut();
            }
        }
        if (i2 == 1) {
            boolean z3 = anonymousClass1.Z$0;
            uri = (Uri) anonymousClass1.L$5;
            function2 = (Function1) anonymousClass1.L$4;
            channel2 = (AudienceOverrides.Channel) anonymousClass1.L$3;
            StateOverrides stateOverrides3 = (StateOverrides) anonymousClass1.L$2;
            DeferredRequest deferredRequest3 = (DeferredRequest) anonymousClass1.L$1;
            DeferredResolver deferredResolver2 = (DeferredResolver) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objDoResolve);
                stateOverrides2 = stateOverrides3;
                deferredRequest2 = deferredRequest3;
                uri2 = uri;
                objResolve = objDoResolve;
                z2 = z3;
                deferredResolver = deferredResolver2;
                try {
                    requestResult = (RequestResult) objResolve;
                    status = requestResult.getStatus();
                    if (status != null && status.intValue() == 200) {
                        jsonValue = (JsonValue) requestResult.getValue();
                        if (jsonValue != null || jsonValue.isNull()) {
                            return new DeferredResult.RetriableError(null, status, null, 5, null);
                        }
                        try {
                            return new DeferredResult.Success(function2.invoke(jsonValue));
                        } catch (Exception e2) {
                            UALog.e(e2, new Function0() { // from class: com.urbanairship.deferred.DeferredResolver.doResolve.4
                                @Override // kotlin.jvm.functions.Function0
                                public final String invoke() {
                                    return "Failed to parse deferred!";
                                }
                            });
                            return new DeferredResult.RetriableError(null, status, null, 5, null);
                        }
                    }
                    if (status != null && status.intValue() == 404) {
                        return new DeferredResult.NotFound();
                    }
                    if (status != null && status.intValue() == 409) {
                        deferredResolver.addOutdatedUrl(uri2);
                        return new DeferredResult.OutOfDate();
                    }
                    if (status != null && status.intValue() == 429) {
                        locationHeader2 = requestResult.getLocationHeader();
                        if (locationHeader2 != null) {
                            deferredResolver.addUrlMapping(deferredRequest2.getUri(), locationHeader2);
                        }
                        return new DeferredResult.RetriableError(Boxing.boxLong(requestResult.getRetryAfterHeader(TimeUnit.MILLISECONDS, 0L)), status, null, 4, null);
                    }
                    if (status != null && status.intValue() == 307) {
                        locationHeader = requestResult.getLocationHeader();
                        if (locationHeader == null) {
                            return new DeferredResult.RetriableError(Boxing.boxLong(requestResult.getRetryAfterHeader(TimeUnit.MILLISECONDS, 0L)), status, null, 4, null);
                        }
                        deferredResolver.addUrlMapping(deferredRequest2.getUri(), locationHeader);
                        retryAfterHeader = requestResult.getRetryAfterHeader(TimeUnit.MILLISECONDS, -1L);
                        if (retryAfterHeader > 0) {
                            return new DeferredResult.RetriableError(Boxing.boxLong(retryAfterHeader), status, null, 4, null);
                        }
                        if (z2) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 2;
                            objDoResolve = deferredResolver.doResolve(deferredRequest2, stateOverrides2, channel2, function2, false, anonymousClass1);
                            if (objDoResolve == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            return new DeferredResult.RetriableError(null, status, null, 5, null);
                        }
                    } else {
                        return new DeferredResult.RetriableError(null, status, null, 5, null);
                    }
                } catch (Exception e3) {
                    e = e3;
                    uri = uri2;
                    UALog.e(e, new Function0() { // from class: com.urbanairship.deferred.DeferredResolver.doResolve.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Failed to resolve deferred: " + uri;
                        }
                    });
                    return new DeferredResult.TimedOut();
                }
            } catch (Exception e4) {
                e = e4;
                UALog.e(e, new Function0() { // from class: com.urbanairship.deferred.DeferredResolver.doResolve.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Failed to resolve deferred: " + uri;
                    }
                });
                return new DeferredResult.TimedOut();
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDoResolve);
        }
        return objDoResolve;
    }

    private boolean isUrlOutDated(Uri url) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.outdatedUrls.contains(url);
        } finally {
            reentrantLock.unlock();
        }
    }

    private void addOutdatedUrl(Uri url) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.outdatedUrls.add(url);
        } finally {
            reentrantLock.unlock();
        }
    }

    private void addUrlMapping(Uri from, Uri to) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.locationMap.put(from, to);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    private Uri resolveUrlMapping(Uri url) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Uri uri = (Uri) this.locationMap.get(url);
            if (uri != null) {
                url = uri;
            }
            return url;
        } finally {
            reentrantLock.unlock();
        }
    }
}
