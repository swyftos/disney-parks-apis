package apptentive.com.android.feedback.backend;

import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.MessageList;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.model.SDKStatus;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.payload.PayloadSendException;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ua.HttpResponse;
import ua.f;
import ua.g;
import ua.i;
import ua.j;
import ua.l;
import ua.n;
import ua.q;
import ua.u;
import ua.v;
import va.a;
import ya.ResponseMetadata;
import ya.d;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0015\u001a\u00020\u0013\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0006\b\u0000\u0010\u000e\u0018\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0082\b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"JI\u0010,\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b,\u0010-JQ\u0010/\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010.\u001a\u00020\u00042\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b/\u00100J9\u00104\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b4\u00105J9\u00108\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b8\u00105J9\u0010:\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b:\u00105JA\u0010=\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00042\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b=\u0010>J1\u0010A\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u00042\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\bA\u0010BJ1\u0010F\u001a\u00020\u00132\u0006\u0010D\u001a\u00020C2\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lapptentive/com/android/feedback/backend/DefaultConversationService;", "Lapptentive/com/android/feedback/backend/ConversationService;", "Lua/g;", "httpClient", "", "apptentiveKey", "apptentiveSignature", "", "apiVersion", "sdkVersion", "baseURL", "<init>", "(Lua/g;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "", "T", "Lua/q;", "request", "Lkotlin/Function1;", "Lya/l;", "", "callback", "sendRequest", "(Lua/q;Lkotlin/jvm/functions/Function1;)V", "Lua/n;", "method", "path", NotificationUtils.BODY_DEFAULT, "Lua/j;", "headers", "Lua/u;", "responseReader", "createJsonRequest", "(Lua/n;Ljava/lang/String;Ljava/lang/Object;Lua/j;Lua/u;)Lua/q;", "createURL", "(Ljava/lang/String;)Ljava/lang/String;", "Lapptentive/com/android/feedback/model/Device;", "device", "Lapptentive/com/android/feedback/model/SDK;", "sdk", "Lapptentive/com/android/feedback/model/AppRelease;", "appRelease", "Lapptentive/com/android/feedback/model/Person;", "person", "Lapptentive/com/android/feedback/backend/ConversationFetchResponse;", "fetchConversationToken", "(Lapptentive/com/android/feedback/model/Device;Lapptentive/com/android/feedback/model/SDK;Lapptentive/com/android/feedback/model/AppRelease;Lapptentive/com/android/feedback/model/Person;Lkotlin/jvm/functions/Function1;)V", NotificationUtils.KEY_TOKEN, "fetchLoginConversation", "(Lapptentive/com/android/feedback/model/Device;Lapptentive/com/android/feedback/model/SDK;Lapptentive/com/android/feedback/model/AppRelease;Lapptentive/com/android/feedback/model/Person;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "conversationToken", "conversationId", "Lapptentive/com/android/feedback/model/EngagementManifest;", "fetchEngagementManifest", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "applicationId", "Lapptentive/com/android/feedback/model/SDKStatus;", "fetchStatus", "jwtToken", "loginSession", "lastMessageID", "Lapptentive/com/android/feedback/model/MessageList;", "getMessages", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "remoteUrl", "", "getAttachment", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapptentive/com/android/feedback/payload/PayloadData;", "payload", "Lapptentive/com/android/feedback/backend/PayloadResponse;", "sendPayloadRequest", "(Lapptentive/com/android/feedback/payload/PayloadData;Lkotlin/jvm/functions/Function1;)V", "Lua/g;", "Ljava/lang/String;", "Lua/v;", "defaultHeaders", "Lua/v;", "", "isAuthorized", "Z", "isAuthorized$apptentive_feedback_release", "()Z", "setAuthorized$apptentive_feedback_release", "(Z)V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultConversationService implements ConversationService {
    private final String baseURL;
    private final v defaultHeaders;
    private final g httpClient;
    private boolean isAuthorized;

    public DefaultConversationService(g gVar, String str, String str2, int i, String str3, String str4) {
        Intrinsics.checkNotNullParameter(gVar, "httpClient");
        Intrinsics.checkNotNullParameter(str, "apptentiveKey");
        Intrinsics.checkNotNullParameter(str2, "apptentiveSignature");
        Intrinsics.checkNotNullParameter(str3, "sdkVersion");
        Intrinsics.checkNotNullParameter(str4, "baseURL");
        this.httpClient = gVar;
        this.baseURL = str4;
        v vVar = new v();
        vVar.g("User-Agent", "Apptentive/" + str3 + " (Android)");
        vVar.g("Connection", "Keep-Alive");
        vVar.g("Accept-Encoding", "gzip");
        vVar.g("Accept", "application/json");
        vVar.g("APPTENTIVE-KEY", str);
        vVar.g("APPTENTIVE-SIGNATURE", str2);
        vVar.g("X-API-Version", String.valueOf(i));
        this.defaultHeaders = vVar;
    }

    private final /* synthetic */ <T> q<T> createJsonRequest(n method, String path, Object body, j headers, u<T> responseReader) {
        v vVar = new v();
        vVar.f(this.defaultHeaders);
        if (headers != null) {
            vVar.f(headers);
        }
        return new q.Builder(createURL(path)).d(method, body).c(vVar).g(responseReader).a();
    }

    static /* synthetic */ q createJsonRequest$default(DefaultConversationService defaultConversationService, n nVar, String str, Object obj, j jVar, u uVar, int i, Object obj2) {
        if ((i & 4) != 0) {
            obj = null;
        }
        if ((i & 8) != 0) {
            jVar = null;
        }
        if ((i & 16) != 0) {
            Intrinsics.reifiedOperationMarker(4, "T");
            uVar = new l(Object.class);
        }
        v vVar = new v();
        vVar.f(defaultConversationService.defaultHeaders);
        if (jVar != null) {
            vVar.f(jVar);
        }
        return new q.Builder(defaultConversationService.createURL(str)).d(nVar, obj).c(vVar).g(uVar).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String createURL(String path) {
        StringBuilder sb2;
        if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
            sb2 = new StringBuilder();
            sb2.append(this.baseURL);
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.baseURL);
            sb2.append('/');
        }
        sb2.append(path);
        return sb2.toString();
    }

    private final <T> void sendRequest(final q<T> request, final Function1<? super ya.l<? extends T>, Unit> callback) {
        this.httpClient.a(request, new Function1<ya.l<? extends HttpResponse<T>>, Unit>() { // from class: apptentive.com.android.feedback.backend.DefaultConversationService.sendRequest.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((ya.l) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(ya.l<HttpResponse<T>> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (!(lVar instanceof ya.l.Success)) {
                    if (lVar instanceof ya.l.Error) {
                        callback.invoke(lVar);
                        return;
                    }
                    return;
                }
                String string = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                if (StringsKt.contains$default(string, "interactions", false, 2, (Object) null)) {
                    ya.g gVar = ya.g.a;
                    d.l(gVar.r(), "Collecting ETag");
                    s sVar = (s) apptentive.com.android.core.l.a.b().get(a.class);
                    if (sVar == null) {
                        throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                    }
                    Object obj = sVar.get();
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                    }
                    a aVar = (a) obj;
                    i iVarC = ((HttpResponse) ((ya.l.Success) lVar).a()).getHeaders().c("Etag");
                    String value = iVarC != null ? iVarC.getValue() : null;
                    d.l(gVar.r(), "Etag: " + value);
                    aVar.i("com.apptentive.sdk.coreinfo", "etag_interactions", value);
                }
                ya.l.Success success = (ya.l.Success) lVar;
                if (((HttpResponse) success.a()).getStatusCode() != 304) {
                    callback.invoke(new ya.l.Success(((HttpResponse) success.a()).b(), null, 2, null));
                } else {
                    d.h(ya.g.a.r(), "Interactions request completed with 304 Not Modified");
                    callback.invoke(new ya.l.Success(((HttpResponse) success.a()).b(), new ResponseMetadata(true)));
                }
            }
        });
    }

    @Override // apptentive.com.android.feedback.backend.ConversationFetchService
    public void fetchConversationToken(Device device, SDK sdk, AppRelease appRelease, Person person, Function1<? super ya.l<ConversationFetchResponse>, Unit> callback) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(person, "person");
        Intrinsics.checkNotNullParameter(callback, "callback");
        n nVar = n.POST;
        ConversationTokenRequestData conversationTokenRequestDataFrom = ConversationTokenRequestData.INSTANCE.from(device, sdk, appRelease, person);
        l lVar = new l(ConversationFetchResponse.class);
        v vVar = new v();
        vVar.f(this.defaultHeaders);
        sendRequest(new q.Builder(createURL("conversation")).d(nVar, conversationTokenRequestDataFrom).c(vVar).g(lVar).a(), callback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @Override // apptentive.com.android.feedback.backend.EngagementManifestService
    public void fetchEngagementManifest(String conversationToken, String conversationId, Function1<? super ya.l<EngagementManifest>, Unit> callback) throws p {
        v vVar;
        Intrinsics.checkNotNullParameter(conversationToken, "conversationToken");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        s sVar = (s) apptentive.com.android.core.l.a.b().get(a.class);
        if (sVar == null) {
            throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = sVar.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        a aVar = (a) obj;
        n nVar = n.GET;
        String str = "conversations/" + conversationId + "/interactions";
        if (a.C0100a.c(aVar, "com.apptentive.sdk.coreinfo", "etag_interactions", null, 4, null).length() > 0) {
            d.l(ya.g.a.c(), "Using ETag for engagement manifest request");
            vVar = new v();
            vVar.g("If-None-Match", a.C0100a.c(aVar, "com.apptentive.sdk.coreinfo", "etag_interactions", null, 4, null));
            vVar.g("Authorization", "Bearer " + conversationToken);
        } else {
            vVar = new v();
            vVar.g("Authorization", "Bearer " + conversationToken);
        }
        EngagementManifestReader engagementManifestReader = EngagementManifestReader.INSTANCE;
        v vVar2 = new v();
        vVar2.f(this.defaultHeaders);
        vVar2.f(vVar);
        sendRequest(new q.Builder(createURL(str)).d(nVar, null).c(vVar2).g(engagementManifestReader).a(), callback);
    }

    @Override // apptentive.com.android.feedback.backend.ConversationFetchService
    public void fetchLoginConversation(Device device, SDK sdk, AppRelease appRelease, Person person, String token, Function1<? super ya.l<ConversationFetchResponse>, Unit> callback) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(person, "person");
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        Intrinsics.checkNotNullParameter(callback, "callback");
        n nVar = n.POST;
        LoginConversationRequestData loginConversationRequestDataFrom = LoginConversationRequestData.INSTANCE.from(device, sdk, appRelease, person, token);
        l lVar = new l(ConversationFetchResponse.class);
        v vVar = new v();
        vVar.f(this.defaultHeaders);
        sendRequest(new q.Builder(createURL(FileStorageUtil.CONVERSATION_DIR)).d(nVar, loginConversationRequestDataFrom).c(vVar).g(lVar).a(), callback);
    }

    @Override // apptentive.com.android.feedback.backend.StatusService
    public void fetchStatus(String conversationToken, String applicationId, Function1<? super ya.l<SDKStatus>, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationToken, "conversationToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        v vVar = new v();
        vVar.g("Authorization", "Bearer " + conversationToken);
        StatusReader statusReader = StatusReader.INSTANCE;
        v vVar2 = new v();
        vVar2.f(this.defaultHeaders);
        vVar2.f(vVar);
        sendRequest(new q.Builder(createURL("apps/" + applicationId + "/status")).d(n.GET, null).c(vVar2).g(statusReader).a(), callback);
    }

    @Override // apptentive.com.android.feedback.backend.MessageCenterService
    public void getAttachment(String remoteUrl, Function1<? super ya.l<byte[]>, Unit> callback) {
        Intrinsics.checkNotNullParameter(remoteUrl, "remoteUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sendRequest(new q.Builder(remoteUrl).e(n.GET, null).g(new f()).a(), callback);
    }

    @Override // apptentive.com.android.feedback.backend.MessageCenterService
    public void getMessages(String conversationToken, String conversationId, String lastMessageID, Function1<? super ya.l<MessageList>, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationToken, "conversationToken");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(lastMessageID, "lastMessageID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = "conversations/" + conversationId + "/messages?starts_after=" + lastMessageID;
        n nVar = n.GET;
        v vVar = new v();
        vVar.g("Authorization", "Bearer " + conversationToken);
        l lVar = new l(MessageList.class);
        v vVar2 = new v();
        vVar2.f(this.defaultHeaders);
        vVar2.f(vVar);
        sendRequest(new q.Builder(createURL(str)).d(nVar, null).c(vVar2).g(lVar).a(), callback);
    }

    /* JADX INFO: renamed from: isAuthorized$apptentive_feedback_release, reason: from getter */
    public final boolean getIsAuthorized() {
        return this.isAuthorized;
    }

    @Override // apptentive.com.android.feedback.backend.LoginSessionService
    public void loginSession(String conversationId, String jwtToken, Function1<? super ya.l<ConversationFetchResponse>, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LoginSessionRequest loginSessionRequest = new LoginSessionRequest(jwtToken);
        l lVar = new l(ConversationFetchResponse.class);
        v vVar = new v();
        vVar.f(this.defaultHeaders);
        sendRequest(new q.Builder(createURL("conversations/" + conversationId + "/session")).d(n.POST, loginSessionRequest).c(vVar).g(lVar).a(), callback);
    }

    @Override // apptentive.com.android.feedback.backend.PayloadRequestSender
    public void sendPayloadRequest(PayloadData payload, Function1<? super ya.l<PayloadResponse>, Unit> callback) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String conversationId = payload.getConversationId();
        String token = payload.getToken();
        if (conversationId == null || token == null) {
            callback.invoke(new ya.l.Error(payload, new PayloadSendException(payload, null, null, 2, null)));
            return;
        }
        q.Builder builderG = new q.Builder(createURL(payload.resolvePath(conversationId))).f(payload.getMethod(), payload.getData(), String.valueOf(payload.getMediaType())).c(this.defaultHeaders).g(new l(PayloadResponse.class));
        if (payload.isEncrypted()) {
            builderG.b("APPTENTIVE-ENCRYPTED", "true");
        } else {
            builderG.b("Authorization", "Bearer " + token);
        }
        sendRequest(builderG.a(), callback);
    }

    public final void setAuthorized$apptentive_feedback_release(boolean z) {
        this.isAuthorized = z;
    }
}
