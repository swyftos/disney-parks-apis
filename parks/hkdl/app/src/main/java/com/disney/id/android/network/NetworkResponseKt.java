package com.disney.id.android.network;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a&\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000bH\u0000\u001a\u0095\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u000f\"\b\b\u0000\u0010\u0010*\u00020\u0012\"\b\b\u0001\u0010\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162/\b\u0002\u0010\u0018\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u000b0\u00192\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u000f0\u001eH\u0080H¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"parseNetworkFailure", "Lcom/disney/id/android/error/InternalSDKError;", "Lcom/disney/id/android/network/NetworkResponse$Failure;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "parseGraphErrors", "", "Lcom/disney/id/android/network/Error;", "isRetryableError", "", "error", "hasConnectivity", "withNetworkRetry", "Lcom/disney/id/android/network/NetworkResponse;", "T", "U", "", "connectivityMonitor", "Lcom/disney/id/android/network/ConnectivityMonitor;", "times", "", "delay", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "response", "block", "Lkotlin/Function0;", "(Lcom/disney/id/android/network/ConnectivityMonitor;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n*L\n1#1,249:1\n2423#2,14:250\n2423#2,14:265\n1#3:264\n15#4,9:279\n*S KotlinDebug\n*F\n+ 1 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n*L\n96#1:250,14\n137#1:265,14\n228#1:279,9\n*E\n"})
public final class NetworkResponseKt {

    /* JADX INFO: renamed from: com.disney.id.android.network.NetworkResponseKt$withNetworkRetry$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "com.disney.id.android.network.NetworkResponseKt", f = "NetworkResponse.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {253}, m = "withNetworkRetry", n = {"connectivityMonitor", "predicate", "block", "result$iv", "times", "delay", "$i$f$withNetworkRetry", "times$iv", "delay$iv", "$i$f$withRetry", "attempt$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9"})
    @SourceDebugExtension({"SMAP\nNetworkResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$1\n*L\n1#1,249:1\n*E\n"})
    static final class AnonymousClass1<T, U> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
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
            return NetworkResponseKt.withNetworkRetry(null, 0, 0, null, null, this);
        }
    }

    public static final boolean isRetryableError(InternalSDKError internalSDKError, boolean z) {
        Intrinsics.checkNotNullParameter(internalSDKError, "error");
        return RetryPolicy.INSTANCE.isRetryableError(internalSDKError, z);
    }

    public static final InternalSDKError parseGraphErrors(List<Error> list, TelemetryEventKey telemetryEventKey, Telemetry telemetry) {
        Object next;
        InternalSDKError unknown;
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        if (list != null) {
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    TelemetryErrorCategory.Companion companion = TelemetryErrorCategory.INSTANCE;
                    ErrorExtensions extensions = ((Error) next).getExtensions();
                    int iSeverityOfError = companion.severityOfError(extensions != null ? extensions.getCategory() : null);
                    do {
                        Object next2 = it.next();
                        TelemetryErrorCategory.Companion companion2 = TelemetryErrorCategory.INSTANCE;
                        ErrorExtensions extensions2 = ((Error) next2).getExtensions();
                        int iSeverityOfError2 = companion2.severityOfError(extensions2 != null ? extensions2.getCategory() : null);
                        if (iSeverityOfError > iSeverityOfError2) {
                            next = next2;
                            iSeverityOfError = iSeverityOfError2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Error error = (Error) next;
            if (error != null) {
                Stumper.Companion.w$default(Stumper.INSTANCE, NetworkResponse.TAG, "Graph Error: " + error, null, null, 12, null);
                ErrorExtensions extensions3 = error.getExtensions();
                String code = extensions3 != null ? extensions3.getCode() : null;
                TelemetryErrorCategory.Companion companion3 = TelemetryErrorCategory.INSTANCE;
                ErrorExtensions extensions4 = error.getExtensions();
                TelemetryErrorCategory byDescription$IdentitySDK_release = companion3.getByDescription$IdentitySDK_release(extensions4 != null ? extensions4.getCategory() : null);
                TelemetryErrorCode byDescription$IdentitySDK_release2 = TelemetryErrorCode.INSTANCE.getByDescription$IdentitySDK_release(code);
                if (byDescription$IdentitySDK_release != TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN) {
                    Telemetry.appendCodes$default(telemetry, telemetryEventKey, byDescription$IdentitySDK_release, byDescription$IdentitySDK_release2, "httpstatus(200),code(" + code + "),error(" + error.getMessage() + ")", null, null, 48, null);
                    unknown = new InternalSDKError.Invalid(String.valueOf(error.getMessage()));
                } else {
                    ErrorExtensions extensions5 = error.getExtensions();
                    String category = extensions5 != null ? extensions5.getCategory() : null;
                    Telemetry.appendCodes$default(telemetry, telemetryEventKey, byDescription$IdentitySDK_release, byDescription$IdentitySDK_release2, "httpstatus(200),code(" + code + "),category(" + category + "),error(" + error.getMessage() + ")", null, null, 48, null);
                    unknown = new InternalSDKError.Unknown(String.valueOf(error.getMessage()));
                }
                if (code == null) {
                    return unknown;
                }
                if (Intrinsics.areEqual(code, InternalSDKError.ErrorCodeNames.IDENTITY_BLOCKED)) {
                    return InternalSDKError.IdentityBlocked.INSTANCE;
                }
                return Intrinsics.areEqual(code, InternalSDKError.ErrorCodeNames.IDENTITY_NOT_FOUND) ? InternalSDKError.IdentityNotFound.INSTANCE : new InternalSDKError.ResponseError(code);
            }
        }
        return null;
    }

    public static final InternalSDKError parseNetworkFailure(NetworkResponse.Failure failure, TelemetryEventKey telemetryEventKey, Telemetry telemetry) {
        Error error;
        ErrorExtensions extensions;
        String message;
        Object next;
        Intrinsics.checkNotNullParameter(failure, "<this>");
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Stumper.Companion.e$default(Stumper.INSTANCE, NetworkResponse.TAG, "Graph Error: " + failure.getError(), null, null, 12, null);
        InternalSDKError error2 = failure.getError();
        if (error2 instanceof InternalSDKError.NoConnectivity) {
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_CONNECTION, "httpstatus(" + failure.getCode() + ")", null, null, 48, null);
        } else if (error2 instanceof InternalSDKError.Error) {
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + ((InternalSDKError.Error) failure.getError()).getSourceError().getMessage() + ")", null, null, 48, null);
        } else if (error2 instanceof InternalSDKError.Server) {
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "httpstatus(" + failure.getCode() + "),error(" + ((InternalSDKError.Server) failure.getError()).getMessage() + ")", null, null, 48, null);
        } else if (error2 instanceof InternalSDKError.Request) {
            String str = "httpstatus(" + failure.getCode() + ")";
            TelemetryErrorCategory byDescription$IdentitySDK_release = TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
            TelemetryErrorCode byDescription$IdentitySDK_release2 = TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE;
            Object data = ((InternalSDKError.Request) failure.getError()).getData();
            if (data instanceof GraphNetworkError) {
                List<Error> errors = ((GraphNetworkError) ((InternalSDKError.Request) failure.getError()).getData()).getErrors();
                String code = null;
                if (errors != null) {
                    Iterator<T> it = errors.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            TelemetryErrorCategory.Companion companion = TelemetryErrorCategory.INSTANCE;
                            ErrorExtensions extensions2 = ((Error) next).getExtensions();
                            int iSeverityOfError = companion.severityOfError(extensions2 != null ? extensions2.getCategory() : null);
                            do {
                                Object next2 = it.next();
                                TelemetryErrorCategory.Companion companion2 = TelemetryErrorCategory.INSTANCE;
                                ErrorExtensions extensions3 = ((Error) next2).getExtensions();
                                int iSeverityOfError2 = companion2.severityOfError(extensions3 != null ? extensions3.getCategory() : null);
                                if (iSeverityOfError > iSeverityOfError2) {
                                    next = next2;
                                    iSeverityOfError = iSeverityOfError2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    error = (Error) next;
                } else {
                    error = null;
                }
                if (error != null && (message = error.getMessage()) != null) {
                    str = ((Object) str) + ",error(" + message + ")";
                }
                TelemetryErrorCode.Companion companion3 = TelemetryErrorCode.INSTANCE;
                if (error != null && (extensions = error.getExtensions()) != null) {
                    code = extensions.getCode();
                }
                byDescription$IdentitySDK_release2 = companion3.getByDescription$IdentitySDK_release(code);
            } else if (data instanceof NetworkErrorResponse) {
                NetworkErrorResponse networkErrorResponse = (NetworkErrorResponse) ((InternalSDKError.Request) failure.getError()).getData();
                str = ((Object) str) + ",error(" + networkErrorResponse.getError() + "),description(" + networkErrorResponse.getErrorDescription() + ")";
                byDescription$IdentitySDK_release2 = TelemetryErrorCode.INSTANCE.getByDescription$IdentitySDK_release(networkErrorResponse.getErrorDescription());
            } else if (data instanceof NetworkError) {
                NetworkError networkError = (NetworkError) ((InternalSDKError.Request) failure.getError()).getData();
                str = ((Object) str) + ",category(" + networkError.getErrorCategory() + ")";
                byDescription$IdentitySDK_release = TelemetryErrorCategory.INSTANCE.getByDescription$IdentitySDK_release(networkError.getErrorCategory());
            }
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, byDescription$IdentitySDK_release, byDescription$IdentitySDK_release2, str, null, null, 48, null);
        } else {
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "httpstatus(" + failure.getCode() + ")", null, null, 48, null);
        }
        return failure.getError();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:20:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00cc -> B:22:0x00d3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final <T, U> java.lang.Object withNetworkRetry(com.disney.id.android.network.ConnectivityMonitor r17, int r18, int r19, kotlin.jvm.functions.Function1<? super com.disney.id.android.network.NetworkResponse<? extends T, ? extends U>, java.lang.Boolean> r20, kotlin.jvm.functions.Function0<? extends com.disney.id.android.network.NetworkResponse<? extends T, ? extends U>> r21, kotlin.coroutines.Continuation<? super com.disney.id.android.network.NetworkResponse<? extends T, ? extends U>> r22) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.network.NetworkResponseKt.withNetworkRetry(com.disney.id.android.network.ConnectivityMonitor, int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final <T, U> Object withNetworkRetry$$forInline(ConnectivityMonitor connectivityMonitor, int i, int i2, Function1<? super NetworkResponse<? extends T, ? extends U>, Boolean> function1, Function0<? extends NetworkResponse<? extends T, ? extends U>> function0, Continuation<? super NetworkResponse<? extends T, ? extends U>> continuation) {
        int i3 = i - 1;
        for (int i4 = 0; i4 < i3; i4++) {
            int iIntValue = Integer.valueOf(i4).intValue();
            Object objInvoke = function0.invoke();
            if (!((Boolean) function1.invoke(objInvoke)).booleanValue()) {
                return objInvoke;
            }
            Duration.Companion companion = Duration.Companion;
            long duration = DurationKt.toDuration(Math.pow(i2, iIntValue + 1), DurationUnit.SECONDS);
            InlineMarker.mark(3);
            InlineMarker.mark(0);
            z0.c(duration, (Continuation) null);
            InlineMarker.mark(1);
            Unit unit = Unit.INSTANCE;
        }
        return function0.invoke();
    }

    public static /* synthetic */ Object withNetworkRetry$default(final ConnectivityMonitor connectivityMonitor, int i, int i2, Function1 function1, Function0 function0, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 3;
        }
        if ((i3 & 4) != 0) {
            i2 = 2;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1() { // from class: com.disney.id.android.network.NetworkResponseKt.withNetworkRetry.2
                public final Boolean invoke(NetworkResponse networkResponse) {
                    Intrinsics.checkNotNullParameter(networkResponse, UXProxyConstants.Telemetry.RESULT_KEY);
                    return Boolean.valueOf((networkResponse instanceof NetworkResponse.Failure) && NetworkResponseKt.isRetryableError(((NetworkResponse.Failure) networkResponse).getError(), connectivityMonitor.hasConnectivity()));
                }
            };
        }
        int i4 = i - 1;
        int i5 = 0;
        while (i5 < i4) {
            Object objInvoke = function0.invoke();
            if (!((Boolean) function1.invoke(objInvoke)).booleanValue()) {
                return objInvoke;
            }
            Duration.Companion companion = Duration.Companion;
            i5++;
            long duration = DurationKt.toDuration(Math.pow(i2, i5), DurationUnit.SECONDS);
            InlineMarker.mark(3);
            InlineMarker.mark(0);
            z0.c(duration, (Continuation) null);
            InlineMarker.mark(1);
        }
        return function0.invoke();
    }
}
