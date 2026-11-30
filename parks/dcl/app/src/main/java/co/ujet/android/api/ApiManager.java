package co.ujet.android.api;

import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.ApiRunner;
import co.ujet.android.api.lib.HttpCallback;
import co.ujet.android.api.lib.HttpProcessor;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.HttpResponse;
import co.ujet.android.api.lib.MultipartContent;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.api.request.ChatUpdateRequest;
import co.ujet.android.api.request.EventRequest;
import co.ujet.android.api.request.InAppIvrRequest;
import co.ujet.android.api.request.RatingRequest;
import co.ujet.android.api.request.SendTextRequest;
import co.ujet.android.api.request.SurveyRequest;
import co.ujet.android.api.request.VerifyRequest;
import co.ujet.android.api.response.PresignedPost;
import co.ujet.android.api.response.RatingResponse;
import co.ujet.android.api.response.VerificationResponse;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.data.survey.SurveyRepositoryImpl$getSurveyDataCallback$1;
import co.ujet.android.clean.data.survey.SurveyRepositoryImpl$sendSurveyResponseCallback$1;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.clean.entity.audiblemessages.QueueLevelAudibleMessages;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.clean.entity.email.EmailResponse;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.survey.Survey;
import co.ujet.android.clean.util.AppExecutors;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.Functor;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.ChatTranscriptResponse;
import co.ujet.android.data.model.WaitTimes;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.UjetLogger;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/ApiManager;", "Lco/ujet/android/clean/data/ApiClient;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiManager.kt\nco/ujet/android/api/ApiManager\n+ 2 ApiRunner.kt\nco/ujet/android/api/lib/ApiRunner\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,747:1\n63#2,2:748\n63#2,2:750\n63#2,2:752\n63#2,2:754\n63#2,2:756\n63#2,2:758\n63#2,2:760\n63#2,2:762\n63#2,2:764\n63#2,2:766\n63#2,2:768\n71#2,10:770\n63#2,2:780\n63#2,2:782\n63#2,2:784\n63#2,2:786\n63#2,2:788\n63#2,2:790\n63#2,2:792\n63#2,2:794\n63#2,2:796\n63#2,2:798\n63#2,2:800\n63#2,2:802\n63#2,2:804\n63#2,2:815\n63#2,2:819\n63#2,2:821\n63#2,2:823\n63#2,2:825\n63#2,2:827\n63#2,2:829\n63#2,2:831\n63#2,2:833\n63#2,2:835\n63#2,2:837\n63#2,2:839\n63#2,2:841\n63#2,2:843\n63#2,2:845\n63#2,2:847\n63#2,2:849\n63#2,2:851\n63#2,2:853\n63#2,2:855\n63#2,2:857\n63#2,2:859\n63#2,2:870\n318#3,9:806\n327#3,2:817\n318#3,9:861\n327#3,2:872\n*S KotlinDebug\n*F\n+ 1 ApiManager.kt\nco/ujet/android/api/ApiManager\n*L\n57#1:748,2\n65#1:750,2\n72#1:752,2\n80#1:754,2\n88#1:756,2\n97#1:758,2\n104#1:760,2\n111#1:762,2\n120#1:764,2\n127#1:766,2\n134#1:768,2\n141#1:770,10\n178#1:780,2\n243#1:782,2\n254#1:784,2\n262#1:786,2\n278#1:788,2\n295#1:790,2\n302#1:792,2\n314#1:794,2\n321#1:796,2\n329#1:798,2\n336#1:800,2\n343#1:802,2\n350#1:804,2\n359#1:815,2\n389#1:819,2\n399#1:821,2\n408#1:823,2\n417#1:825,2\n425#1:827,2\n433#1:829,2\n447#1:831,2\n456#1:833,2\n502#1:835,2\n550#1:837,2\n582#1:839,2\n599#1:841,2\n620#1:843,2\n627#1:845,2\n636#1:847,2\n646#1:849,2\n658#1:851,2\n669#1:853,2\n679#1:855,2\n693#1:857,2\n702#1:859,2\n711#1:870,2\n354#1:806,9\n354#1:817,2\n706#1:861,9\n706#1:872,2\n*E\n"})
public final class ApiManager implements ApiClient {
    public static ApiManager e;
    public final AppExecutors a;
    public final Serializer b;
    public final ApiRunner c;
    public final String d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/ApiManager$Companion;", "", "Lco/ujet/android/api/ApiManager;", "instance", "Lco/ujet/android/api/ApiManager;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public ApiManager(Configuration configuration, AppExecutors appExecutors, Uson serializer, ApiRunner apiRunner) {
        boolean z;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(appExecutors, "appExecutors");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(apiRunner, "apiRunner");
        this.a = appExecutors;
        this.b = serializer;
        this.c = apiRunner;
        String domain = configuration.c;
        this.d = domain;
        int i = Logger.a;
        Intrinsics.checkNotNullParameter(domain, "domain");
        UjetLogger ujetLogger = Logger.c;
        if (ujetLogger != null) {
            List list = Logger.d;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = true;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    z = false;
                    if (StringsKt.contains$default((CharSequence) domain, (CharSequence) it.next(), false, 2, (Object) null)) {
                    }
                }
                z = true;
            }
            ujetLogger.i = z;
        }
    }

    public static final MultipartContent b(Map.Entry entry) {
        return new MultipartContent(null, null, (String) entry.getKey(), (String) entry.getValue(), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(File cacheDirectory, int i, Continuation continuation) {
        ApiManager$downloadChatPdfTranscript$1 apiManager$downloadChatPdfTranscript$1;
        if (continuation instanceof ApiManager$downloadChatPdfTranscript$1) {
            apiManager$downloadChatPdfTranscript$1 = (ApiManager$downloadChatPdfTranscript$1) continuation;
            int i2 = apiManager$downloadChatPdfTranscript$1.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                apiManager$downloadChatPdfTranscript$1.c = i2 - Integer.MIN_VALUE;
            } else {
                apiManager$downloadChatPdfTranscript$1 = new ApiManager$downloadChatPdfTranscript$1(this, continuation);
            }
        } else {
            apiManager$downloadChatPdfTranscript$1 = new ApiManager$downloadChatPdfTranscript$1(this, continuation);
        }
        Object result = apiManager$downloadChatPdfTranscript$1.a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = apiManager$downloadChatPdfTranscript$1.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(result);
            apiManager$downloadChatPdfTranscript$1.c = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(apiManager$downloadChatPdfTranscript$1), 1);
            cancellableContinuationImpl.initCancellability();
            HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "chat_transcript_pdfs/{chatTranscriptId}/download_transcript", HttpMethod.Get).a("chatTranscriptId", Boxing.boxInt(i));
            Intrinsics.checkNotNullParameter(cacheDirectory, "cacheDirectory");
            builderA.j = cacheDirectory;
            this.c.a(builderA.a(), ChatTranscriptResponse.class, new ApiCallback<ChatTranscriptResponse>() { // from class: co.ujet.android.api.ApiManager$downloadChatPdfTranscript$2$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m7411constructorimpl(Result.m7410boximpl(Result.m7411constructorimpl(ResultKt.createFailure(throwable)))));
                        Logger.c("Chat Transcript PDF Download error: " + throwable.getMessage(), new Object[0]);
                    }
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse response) {
                    CancellableContinuation cancellableContinuation;
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (cancellableContinuationImpl.isActive()) {
                        if (response.getA() == 200) {
                            cancellableContinuation = cancellableContinuationImpl;
                            Result.Companion companion = Result.INSTANCE;
                            objCreateFailure = response.getC();
                        } else {
                            Logger.c("Chat Transcript PDF Download error " + response.getA() + ": " + response.getD(), new Object[0]);
                            cancellableContinuation = cancellableContinuationImpl;
                            Result.Companion companion2 = Result.INSTANCE;
                            objCreateFailure = ResultKt.createFailure(new Exception("Download transcript error: " + response.getA()));
                        }
                        cancellableContinuation.resumeWith(Result.m7411constructorimpl(Result.m7410boximpl(Result.m7411constructorimpl(objCreateFailure))));
                    }
                }
            });
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(apiManager$downloadChatPdfTranscript$1);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((Result) result).getValue();
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(String language, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c.a(new HttpRequest.Builder(this.d, "audible_messages/{lang}", HttpMethod.Get).a("lang", (Object) language).a(), AudibleMessages.class, callback);
    }

    public final void a(int i, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c.a(new HttpRequest.Builder(this.d, "calls/{callId}", HttpMethod.Get).a("callId", Integer.valueOf(i)).a(), Call.class, callback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(ApiCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c.a(new HttpRequest.Builder(this.d, "company", HttpMethod.Get).a(), Company.class, callback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(String str, String language, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c.a(new HttpRequest.Builder(this.d, OnBoardMetricsAnalyticsConstants.MENUS, HttpMethod.Get).b("lang", language).b("direct_access_key", str).a(), Menu[].class, callback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(String language, int i, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c.a(new HttpRequest.Builder(this.d, "audible_messages/queue/{lang}/{menuId}", HttpMethod.Get).a("lang", (Object) language).a("menuId", Integer.valueOf(i)).a(), QueueLevelAudibleMessages.class, callback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(String communicationType, int i, SurveyRepositoryImpl$getSurveyDataCallback$1 callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c.a(new HttpRequest.Builder(this.d, "{commType}/{commId}/survey", HttpMethod.Get).a("commType", (Object) communicationType).a("commId", Integer.valueOf(i)).a(), Survey.class, callback);
    }

    public final void a(int i, String language, ApiCallback apiCallback) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.c.a(new HttpRequest.Builder(this.d, "menus/{menuId}/wait_times", HttpMethod.Get).a("menuId", Integer.valueOf(i)).b("lang", language).a(), WaitTimes.class, apiCallback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(String phoneNumber, int i, String str, String str2, Map map, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InAppIvrRequest inAppIvrRequest = new InAppIvrRequest(phoneNumber, i, str, str2, map);
        HttpRequest.Builder builder = new HttpRequest.Builder(this.d, "calls/in_app_ivr", HttpMethod.Post);
        builder.g = this.b.serialize(inAppIvrRequest);
        builder.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builder.a(), String.class, callback);
    }

    public final void a(String communicationType, int i, RatingRequest ratingRequest, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(ratingRequest, "ratingRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "{commType}/{commId}/rating", HttpMethod.Put).a("commType", (Object) communicationType).a("commId", Integer.valueOf(i));
        builderA.g = this.b.serialize(ratingRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), RatingResponse.class, callback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(DeflectedEventRequest deflectedEventRequest, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(deflectedEventRequest, "deflectedEventRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builder = new HttpRequest.Builder(this.d, "client_events", HttpMethod.Post);
        builder.g = this.b.serialize(deflectedEventRequest);
        builder.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builder.a(), String.class, callback);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(HashMap emailContentFields, MediaFile[] mediaFiles, String str, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(emailContentFields, "emailContentFields");
        Intrinsics.checkNotNullParameter(mediaFiles, "mediaFiles");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Functor functor = new Functor() { // from class: co.ujet.android.api.ApiManager$$ExternalSyntheticLambda1
            @Override // co.ujet.android.common.util.Functor
            public final Object a(Object obj) {
                return ApiManager.a((Map.Entry) obj);
            }
        };
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) MultipartContent.class, emailContentFields.size());
        Iterator it = emailContentFields.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = functor.a((Map.Entry) it.next());
            i++;
        }
        MultipartContent[] params = (MultipartContent[]) objArr;
        Intrinsics.checkNotNullParameter(mediaFiles, "mediaFiles");
        ArrayList arrayList = new ArrayList(mediaFiles.length);
        for (MediaFile mediaFile : mediaFiles) {
            arrayList.add(new MultipartContent(mediaFile, str, null, null, 12));
        }
        MultipartContent[] multipartContentArr = (MultipartContent[]) arrayList.toArray(new MultipartContent[0]);
        HttpRequest.Builder builder = new HttpRequest.Builder(this.d, "emails", HttpMethod.Post);
        Intrinsics.checkNotNullExpressionValue(params, "params");
        HttpRequest.Builder builderA = builder.a((MultipartContent[]) Arrays.copyOf(params, params.length)).a((MultipartContent[]) Arrays.copyOf(multipartContentArr, multipartContentArr.length));
        builderA.i = AnalyticsConstants.Default.DEFAULT_LIFECYCLE_SESSION_TIMEOUT;
        this.c.a(builderA.a(), EmailResponse.class, callback);
    }

    public static final MultipartContent a(Map.Entry entry) {
        return new MultipartContent(null, null, (String) entry.getKey(), (String) entry.getValue(), 3);
    }

    public final void a(String communicationType, int i, EventRequest eventRequest) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(eventRequest, "eventRequest");
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "{commType}/{commId}/end_user_event", HttpMethod.Post).a("commType", (Object) communicationType).a("commId", Integer.valueOf(i));
        builderA.g = this.b.serialize(eventRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), String.class, (ApiCallback) null);
    }

    @Override // co.ujet.android.clean.data.ApiClient
    public final void a(String communicationType, int i, SurveyRequest request, SurveyRepositoryImpl$sendSurveyResponseCallback$1 callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "{commType}/{commId}/survey", HttpMethod.Put).a("commType", (Object) communicationType).a("commId", Integer.valueOf(i));
        builderA.g = this.b.serialize(request);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), String.class, callback);
    }

    public final void a(String communicationType, int i, SendTextRequest sendTextRequest, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(sendTextRequest, "sendTextRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "{commType}/{commId}/text", HttpMethod.Post).a("commType", (Object) communicationType).a("commId", Integer.valueOf(i));
        builderA.g = this.b.serialize(sendTextRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), Map.class, callback);
    }

    public final void a(int i, CallUpdateRequest callUpdateRequest, ApiCallback apiCallback) {
        Intrinsics.checkNotNullParameter(callUpdateRequest, "callUpdateRequest");
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "calls/{callId}", HttpMethod.Patch).a("callId", Integer.valueOf(i));
        builderA.g = this.b.serialize(callUpdateRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), Call.class, apiCallback);
    }

    public final void a(int i, String str, String str2, TaskCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ChatUpdateRequest chatUpdateRequest = new ChatUpdateRequest(str, str2);
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "chats/{chatId}", HttpMethod.Patch).a("chatId", Integer.valueOf(i));
        builderA.g = this.b.serialize(chatUpdateRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), Chat.class, new TaskCallbackWrapper(callback));
    }

    public final void a(final PresignedPost presignedPost, MultipartContent multipartContent, final TaskCallback taskCallback) {
        HashMap fields = presignedPost.getFields();
        Functor functor = new Functor() { // from class: co.ujet.android.api.ApiManager$$ExternalSyntheticLambda0
            @Override // co.ujet.android.common.util.Functor
            public final Object a(Object obj) {
                return ApiManager.b((Map.Entry) obj);
            }
        };
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) MultipartContent.class, fields.size());
        Iterator it = fields.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = functor.a((Map.Entry) it.next());
            i++;
        }
        MultipartContent[] params = (MultipartContent[]) objArr;
        HttpRequest.Builder builder = new HttpRequest.Builder(presignedPost.getUrl());
        Intrinsics.checkNotNullExpressionValue(params, "params");
        HttpRequest.Builder builderA = builder.a((MultipartContent[]) Arrays.copyOf(params, params.length)).a(multipartContent);
        builderA.i = AnalyticsConstants.Default.DEFAULT_LIFECYCLE_SESSION_TIMEOUT;
        HttpRequest httpRequest = builderA.a();
        ExecutorService executorService = this.a.a;
        HttpCallback httpCallback = new HttpCallback() { // from class: co.ujet.android.api.ApiManager$uploadToS3$1
            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest2, IOException exception) {
                Intrinsics.checkNotNullParameter(httpRequest2, "httpRequest");
                Intrinsics.checkNotNullParameter(exception, "exception");
                taskCallback.onTaskFailure();
            }

            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest2, HttpResponse response) {
                Intrinsics.checkNotNullParameter(httpRequest2, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                int i2 = response.a;
                String string = IOUtil.readString(response.c);
                if (response.a != 201) {
                    Logger.f("%s %s\n => [%d] %s", httpRequest2.b, httpRequest2.a, Integer.valueOf(i2), string);
                    taskCallback.onTaskFailure();
                } else {
                    Logger.b("%s %s\n => [%d] %s", httpRequest2.b, httpRequest2.a, Integer.valueOf(i2), string);
                    TaskCallback taskCallback2 = taskCallback;
                    HashMap fields2 = presignedPost.getFields();
                    taskCallback2.onTaskSuccess(fields2 != null ? (String) fields2.get("key") : null);
                }
            }
        };
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        executorService.execute(new HttpProcessor(httpRequest, true, httpCallback));
    }

    public final void a(String communicationType, int i, VerifyRequest verifyRequest, ApiCallback callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(verifyRequest, "verifyRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(this.d, "{commType}/{commId}/verification", HttpMethod.Post).a("commType", (Object) communicationType).a("commId", Integer.valueOf(i));
        builderA.g = this.b.serialize(verifyRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        this.c.a(builderA.a(), VerificationResponse.class, callback);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Continuation continuation) {
        ApiManager$verifyWebFormUri$1 apiManager$verifyWebFormUri$1;
        if (continuation instanceof ApiManager$verifyWebFormUri$1) {
            apiManager$verifyWebFormUri$1 = (ApiManager$verifyWebFormUri$1) continuation;
            int i = apiManager$verifyWebFormUri$1.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                apiManager$verifyWebFormUri$1.c = i - Integer.MIN_VALUE;
            } else {
                apiManager$verifyWebFormUri$1 = new ApiManager$verifyWebFormUri$1(this, continuation);
            }
        } else {
            apiManager$verifyWebFormUri$1 = new ApiManager$verifyWebFormUri$1(this, continuation);
        }
        Object result = apiManager$verifyWebFormUri$1.a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = apiManager$verifyWebFormUri$1.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(result);
            apiManager$verifyWebFormUri$1.c = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(apiManager$verifyWebFormUri$1), 1);
            cancellableContinuationImpl.initCancellability();
            HttpRequest.Builder builder = new HttpRequest.Builder(this.d, "forms/verify", HttpMethod.Post);
            builder.g = str;
            builder.a("Content-Type", "application/json; charset=UTF-8");
            this.c.a(builder.a(), String.class, new ApiCallback<String>() { // from class: co.ujet.android.api.ApiManager$verifyWebFormUri$2$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m7411constructorimpl(Result.m7410boximpl(Result.m7411constructorimpl(ResultKt.createFailure(throwable)))));
                    }
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse response) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (cancellableContinuationImpl.isActive()) {
                        int a = response.getA();
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                        if (a == 200) {
                            Result.Companion companion = Result.INSTANCE;
                            objCreateFailure = (String) response.getC();
                            if (objCreateFailure == null) {
                                objCreateFailure = "";
                            }
                        } else {
                            Result.Companion companion2 = Result.INSTANCE;
                            objCreateFailure = ResultKt.createFailure(new Exception("API error: " + response.getA()));
                        }
                        cancellableContinuation.resumeWith(Result.m7411constructorimpl(Result.m7410boximpl(Result.m7411constructorimpl(objCreateFailure))));
                    }
                }
            });
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(apiManager$verifyWebFormUri$1);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((Result) result).getValue();
    }
}
