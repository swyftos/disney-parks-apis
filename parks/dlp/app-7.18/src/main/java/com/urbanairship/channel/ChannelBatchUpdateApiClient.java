package com.urbanairship.channel;

import android.net.Uri;
import com.urbanairship.UALog;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.deferred.DeferredApiClient;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0002Jd\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/urbanairship/channel/ChannelBatchUpdateApiClient;", "", "config", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "session", "Lcom/urbanairship/http/SuspendingRequestSession;", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "bulkUpdateUrl", "Landroid/net/Uri;", "channelId", "", "update", "Lcom/urbanairship/http/RequestResult;", "", "tags", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "attributes", "Lcom/urbanairship/channel/AttributeMutation;", "subscriptions", "Lcom/urbanairship/channel/SubscriptionListMutation;", "liveUpdates", "Lcom/urbanairship/channel/LiveUpdateMutation;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChannelBatchUpdateApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelBatchUpdateApiClient.kt\ncom/urbanairship/channel/ChannelBatchUpdateApiClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class ChannelBatchUpdateApiClient {
    private static final Companion Companion = new Companion(null);
    private final AirshipRuntimeConfig config;
    private final SuspendingRequestSession session;

    /* JADX INFO: renamed from: com.urbanairship.channel.ChannelBatchUpdateApiClient$update$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ChannelBatchUpdateApiClient.this.update(null, null, null, null, null, this);
        }
    }

    public ChannelBatchUpdateApiClient(@NotNull AirshipRuntimeConfig config, @NotNull SuspendingRequestSession session) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(session, "session");
        this.config = config;
        this.session = session;
    }

    public /* synthetic */ ChannelBatchUpdateApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object update(@NotNull final String str, @Nullable List<? extends TagGroupsMutation> list, @Nullable List<? extends AttributeMutation> list2, @Nullable List<? extends SubscriptionListMutation> list3, @Nullable List<? extends LiveUpdateMutation> list4, @NotNull Continuation<? super RequestResult<Unit>> continuation) {
        AnonymousClass1 anonymousClass1;
        JsonMap jsonMapTagsPayload;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            if (list == null) {
                jsonMapTagsPayload = null;
            } else {
                List<? extends TagGroupsMutation> list5 = list.isEmpty() ? null : list;
                if (list5 != null) {
                    jsonMapTagsPayload = ChannelBatchUpdateApiClientKt.tagsPayload(list5);
                } else {
                    jsonMapTagsPayload = null;
                }
            }
            final JsonMap jsonMapJsonMapOf = JsonExtensionsKt.jsonMapOf(TuplesKt.to("tags", jsonMapTagsPayload), TuplesKt.to("attributes", (list2 == null || list2.isEmpty()) ? null : list2), TuplesKt.to("subscription_lists", (list3 == null || list3.isEmpty()) ? null : list3), TuplesKt.to("live_updates", (list4 == null || list4.isEmpty()) ? null : list4));
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.channel.ChannelBatchUpdateApiClient.update.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Bulk updating channel (" + str + ") with payload: " + jsonMapJsonMapOf;
                }
            }, 1, (Object) null);
            Request request = new Request(bulkUpdateUrl(str), "PUT", new RequestAuth.ChannelTokenAuth(str), new RequestBody.Json(jsonMapJsonMapOf), MapsKt.mapOf(TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;")), false, 32, null);
            SuspendingRequestSession suspendingRequestSession = this.session;
            anonymousClass1.label = 1;
            objExecute = suspendingRequestSession.execute(request, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.channel.ChannelBatchUpdateApiClient.update.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Updating channel finished with result: " + requestResult;
            }
        }, 1, (Object) null);
        return requestResult;
    }

    private final Uri bulkUpdateUrl(String channelId) {
        String str;
        UrlBuilder urlBuilderAppendPath = this.config.getDeviceUrl().appendEncodedPath("api/channels/sdk/batch").appendPath(channelId);
        Intrinsics.checkNotNullExpressionValue(urlBuilderAppendPath, "appendPath(...)");
        int platform = this.config.getPlatform();
        if (platform != 1) {
            str = platform != 2 ? null : "android";
        } else {
            str = "amazon";
        }
        if (str != null) {
            urlBuilderAppendPath.appendQueryParameter(DeferredApiClient.KEY_PLATFORM, str);
        }
        return urlBuilderAppendPath.build();
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
