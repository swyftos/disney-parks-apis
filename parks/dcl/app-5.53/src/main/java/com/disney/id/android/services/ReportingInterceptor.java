package com.disney.id.android.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/services/ReportingInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nHTTPInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HTTPInterceptors.kt\ncom/disney/id/android/services/ReportingInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n1#2:296\n*E\n"})
public final class ReportingInterceptor implements Interceptor {
    private static final String TAG = ReportingInterceptor.class.getSimpleName();

    @Inject
    public Logger logger;

    @Inject
    public Tracker tracker;

    public ReportingInterceptor() {
        OneIDDagger.getComponent().inject(this);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    public Response intercept(Interceptor.Chain chain) {
        String reportBase64;
        String transactionId$OneID_release;
        Request.Builder builderNewBuilder;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        String str = request.headers().get("replaceWithConversationId");
        String str2 = null;
        if (str != null) {
            String str3 = request.headers().get("deleteMe");
            if (str3 != null) {
                Tracker tracker$OneID_release = getTracker$OneID_release();
                Intrinsics.checkNotNull(str3);
                OneIDTrackerEvent event = tracker$OneID_release.getEvent(new TrackerEventKey(str, str3));
                String conversationId$OneID_release = event != null ? event.getConversationId$OneID_release() : null;
                transactionId$OneID_release = event != null ? event.getTransactionId$OneID_release() : null;
                reportBase64 = event != null ? event.getReportBase64() : null;
                str2 = conversationId$OneID_release;
            } else {
                reportBase64 = null;
            }
            if (str == null) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str4 = TAG;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                Logger.DefaultImpls.wtf$default(logger$OneID_release, str4, "A service call was made without adding the CONVERSATION-ID", null, 4, null);
            }
            builderNewBuilder = request.newBuilder();
            builderNewBuilder.removeHeader("replaceWithConversationId");
            builderNewBuilder.removeHeader("deleteMe");
            if (str2 != null) {
                builderNewBuilder.addHeader("CONVERSATION-ID", str2);
            }
            if (transactionId$OneID_release != null) {
                builderNewBuilder.addHeader("CORRELATION-ID", transactionId$OneID_release);
            }
            if (reportBase64 != null) {
                builderNewBuilder.addHeader("OneID-Reporting", reportBase64);
            }
            Request requestBuild = OkHttp3Instrumentation.build(builderNewBuilder);
            Intrinsics.checkNotNullExpressionValue(requestBuild, "with(...)");
            Response responseProceed = chain.proceed(requestBuild);
            Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
            return responseProceed;
        }
        str = null;
        reportBase64 = null;
        transactionId$OneID_release = reportBase64;
        if (str == null) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str5 = TAG;
            Intrinsics.checkNotNullExpressionValue(str5, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release2, str5, "A service call was made without adding the CONVERSATION-ID", null, 4, null);
        }
        builderNewBuilder = request.newBuilder();
        builderNewBuilder.removeHeader("replaceWithConversationId");
        builderNewBuilder.removeHeader("deleteMe");
        if (str2 != null) {
            builderNewBuilder.addHeader("CONVERSATION-ID", str2);
        }
        if (transactionId$OneID_release != null) {
            builderNewBuilder.addHeader("CORRELATION-ID", transactionId$OneID_release);
        }
        if (reportBase64 != null) {
            builderNewBuilder.addHeader("OneID-Reporting", reportBase64);
        }
        Request requestBuild2 = OkHttp3Instrumentation.build(builderNewBuilder);
        Intrinsics.checkNotNullExpressionValue(requestBuild2, "with(...)");
        Response responseProceed2 = chain.proceed(requestBuild2);
        Intrinsics.checkNotNullExpressionValue(responseProceed2, "proceed(...)");
        return responseProceed2;
    }
}
