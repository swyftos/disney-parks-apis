package co.ujet.android.app.chat;

import android.content.SharedPreferences;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.UjetWebFormCallback;
import co.ujet.android.UjetWebFormListener;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.response.MessageResponse;
import co.ujet.android.app.chat.data.ChatMessageDataSource;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenu;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.entity.company.ChatSettings;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.domain.chat.message.EndUserPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.ChatStatus;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.ChatTranscriptResponse;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/chat/ChatPresenter;", "Lco/ujet/android/app/chat/ChatContract$Presenter;", "Lco/ujet/android/app/chat/ChatListener;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatPresenter implements ChatContract.Presenter, ChatListener {
    public final ChatContract.View a;
    public final UjetContext b;
    public final BiometricsVerification c;
    public final LocalRepository d;
    public final ChatServiceInteractor e;
    public final UseCaseHandler f;
    public final GetCompany g;
    public final GetMenu h;
    public final GetSelectedMenuId i;
    public final ApiManager j;
    public final Configuration k;
    public Timer l;
    public VirtualAgentSettings m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final Timer q;
    public ChatPresenter$scheduleTypingStoppedEvent$1 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public CoroutineScope v;
    public ChatStatus w;
    public final List x;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lco/ujet/android/app/chat/ChatPresenter$Companion;", "", "", "CHAT_TRANSCRIPT_DELAY_INTERVAL", "J", "", "CHAT_TRANSCRIPT_MAX_REQUEST_ERROR_CODE", "Ljava/lang/String;", "", "CHAT_TRANSCRIPT_MAX_RETRY_COUNT", "I", "CHAT_TRANSCRIPT_PDF_DOWNLOAD_STATUS_FINISHED", "CHAT_TRANSCRIPT_PDF_GENERATION_STATUS_INITIATED", "GET_EVENT_AND_VERIFY_API_TIMEOUT", "USER_STOPPED_TYPING_TIMEOUT", "VIDEO_FORMAT_AVI", "VIDEO_FORMAT_WMV", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[TransferState.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ChatPresenter(ChatContract.View view, UjetContext ujetContext, BiometricsVerification biometricsVerification, LocalRepository localRepository, ChatServiceInteractor chatServiceInteractor, UseCaseHandler useCaseHandler, GetCompany getCompany, GetMenu getMenu, GetSelectedMenuId getSelectedMenuId, ApiManager apiManager, Configuration configuration) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(chatServiceInteractor, "chatServiceInteractor");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getMenu, "getMenu");
        Intrinsics.checkNotNullParameter(getSelectedMenuId, "getSelectedMenuId");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.a = view;
        this.b = ujetContext;
        this.c = biometricsVerification;
        this.d = localRepository;
        this.e = chatServiceInteractor;
        this.f = useCaseHandler;
        this.g = getCompany;
        this.h = getMenu;
        this.i = getSelectedMenuId;
        this.j = apiManager;
        this.k = configuration;
        this.q = new Timer();
        this.x = CollectionsKt.listOf(new String[]{"wmv", "avi"});
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final CoBrowseUI d() {
        return this.a.d();
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void e() {
        if (this.a.isActive()) {
            SharedPreferences sharedPreferences = SmartActionManager.d;
            String string = sharedPreferences != null ? sharedPreferences.getString("input_text", null) : null;
            if (string == null || string.length() == 0) {
                return;
            }
            Intrinsics.checkNotNullParameter(string, "message");
            this.e.H(string);
            SmartActionManager.a();
        }
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final View f() {
        return this.a.f();
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void g() {
        this.a.a(this.c);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void h() {
        if (this.a.isActive()) {
            this.a.l();
        }
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void i() {
        if (this.a.isActive()) {
            this.a.g();
        }
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void j() {
        this.a.v(false);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void k() {
        this.a.v(true);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void l() {
        this.a.u1();
    }

    public final void m() {
        if (this.s) {
            try {
                this.s = false;
                if (this.u) {
                    Timer timer = this.l;
                    if (timer != null) {
                        timer.cancel();
                    }
                    this.l = null;
                }
            } catch (Throwable th) {
                Logger.c(String.valueOf(th.getMessage()), new Object[0]);
            }
        }
    }

    public final boolean n() {
        return this.k.w && !this.d.getRateRepository().a.getBoolean("co.ujet.android.post_session.required", false);
    }

    public final void o() {
        UjetEventListener ujetEventListener;
        this.f.b(this.g, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.chat.ChatPresenter$getCachedCompany$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(GetCompany.ResponseValue responseValue) {
                Boolean messagePreview;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                ChatPresenter chatPresenter = this.a;
                ChatSettings chatSettingsB = responseValue.a().b();
                chatPresenter.p = (chatSettingsB == null || (messagePreview = chatSettingsB.getMessagePreview()) == null) ? false : messagePreview.booleanValue();
                Logger.b("Chat preview enabled " + this.a.p, new Object[0]);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                Logger.f("Couldn't get cached company data", new Object[0]);
            }
        });
        UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
        Intrinsics.checkNotNullParameter("chat", "type");
        ujetEventNotificationManagerC.b = true;
        ujetEventNotificationManagerC.d = "chat";
        if (!ujetEventNotificationManagerC.a || (ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener()) == null) {
            return;
        }
        UjetEventType ujetEventType = UjetEventType.SessionResumed;
        ujetEventListener.onEvent(ujetEventType, EventNotificationDataHelper.b(ujetEventType, "chat"));
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void s() {
        this.a.s();
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void v() {
        this.a.v();
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void b(Chat chat, Agent agent) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        boolean z = false;
        this.o = false;
        this.w = chat.t();
        this.a.f(false);
        this.a.l(true);
        ChatContract.View view = this.a;
        ChatStatus chatStatus = ChatStatus.Assigned;
        view.B(CollectionsKt.listOf(new ChatStatus[]{ChatStatus.Queued, chatStatus, ChatStatus.VaAssigned}).contains(chat.t()));
        a(agent, chat.getStatusText());
        String statusText = chat.getStatusText();
        if (statusText == null) {
            statusText = "";
        }
        this.a.I(statusText);
        d(chat);
        ChatContract.View view2 = this.a;
        if (chat.j() && chat.t() == chatStatus) {
            z = true;
        }
        view2.d(z);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final FragmentManager c() {
        return this.a.c();
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "endedBy");
        this.n = true;
        this.e.C(str);
        this.e.t();
        this.a.L1();
        this.a.f(R.string.ujet_chat_exit);
        b(false);
    }

    public static final void a(ChatPresenter chatPresenter, boolean z, boolean z2) {
        chatPresenter.a.a(false, z, z2);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void c(Chat chat, Agent agent) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        if (!this.o) {
            a(true);
            this.a.H(false);
            a(agent, chat.getStatusText());
            this.a.l(true);
        }
        this.w = chat.t();
        if (n()) {
            d("agent");
        }
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.a.g(str);
        a(true);
        this.a.H(false);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void d(Chat chat, Agent agent) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        Intrinsics.checkNotNullParameter(agent, "agent");
        a(agent, chat.getStatusText());
        String statusText = chat.getStatusText();
        if (statusText == null) {
            statusText = "";
        }
        this.a.I(statusText);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a() {
        this.a.finish();
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void c(Chat chat) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        ChatContract.View view = this.a;
        ChatStatus chatStatusT = chat.t();
        view.H(chatStatusT == ChatStatus.Queued || chatStatusT == ChatStatus.Assigned || chatStatusT == ChatStatus.VaAssigned || this.o);
        this.a.a(this.c);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final void d(Chat chat) {
        boolean z;
        ChatContract.View view = this.a;
        VirtualAgentSettings virtualAgentSettings = this.m;
        if (virtualAgentSettings != null) {
            z = virtualAgentSettings.getAllowSkipVirtualAgent() && chat.t() == ChatStatus.VaAssigned;
        }
        view.x(z);
    }

    public final void a(File file, int i, boolean z) {
        Intrinsics.checkNotNullParameter(file, "cacheDirectory");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(JobKt.Job$default((Job) null, 1, (Object) null)));
        this.v = CoroutineScope;
        this.t = true;
        if (CoroutineScope != null) {
            BuildersKt.launch$default(CoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ChatPresenter$downloadChatTranscriptPdf$1(this, file, i, z, null), 3, (Object) null);
        }
    }

    public final void a(final File file, final boolean z) {
        Intrinsics.checkNotNullParameter(file, "cacheDirectory");
        if (this.t) {
            this.a.a(false, false, z);
            return;
        }
        this.t = true;
        Communication ongoingCommunication = this.d.getOngoingCommunication();
        ApiManager apiManager = this.j;
        int id = ongoingCommunication.getId();
        ApiCallback<ChatTranscriptResponse> apiCallback = new ApiCallback<ChatTranscriptResponse>() { // from class: co.ujet.android.app.chat.ChatPresenter$initiateChatTranscriptPdfGeneration$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                ChatPresenter chatPresenter = this.a;
                chatPresenter.t = false;
                chatPresenter.a.a(false, true, z);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Integer chatTranscriptId;
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (apiResponse.getA() == 200) {
                    ChatTranscriptResponse chatTranscriptResponse = (ChatTranscriptResponse) apiResponse.getC();
                    if (Intrinsics.areEqual(chatTranscriptResponse != null ? chatTranscriptResponse.getStatus() : null, "initiated")) {
                        ChatTranscriptResponse chatTranscriptResponse2 = (ChatTranscriptResponse) apiResponse.getC();
                        if (chatTranscriptResponse2 == null || (chatTranscriptId = chatTranscriptResponse2.getChatTranscriptId()) == null) {
                            return;
                        }
                        ChatPresenter chatPresenter = this.a;
                        File file2 = file;
                        boolean z2 = z;
                        int iIntValue = chatTranscriptId.intValue();
                        chatPresenter.a.h(iIntValue);
                        chatPresenter.a(file2, iIntValue, z2);
                        return;
                    }
                }
                Logger.c("Chat Transcript PDF Generation error " + apiResponse.getA() + ": " + apiResponse.getD(), new Object[0]);
                this.a.t = false;
                MessageResponse messageResponse = (MessageResponse) new Uson().deserialize(apiResponse.getB(), MessageResponse.class);
                if (!Intrinsics.areEqual(messageResponse != null ? messageResponse.getErrorCode() : null, "max_request")) {
                    ChatPresenter.a(this.a, true, z);
                } else {
                    this.a.a.g0();
                    ChatPresenter.a(this.a, false, z);
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "chats/{chatId}/generate_transcript_pdf", HttpMethod.Post).a("chatId", Integer.valueOf(id)).a(), ChatTranscriptResponse.class, apiCallback);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void b() {
        this.a.l(true);
        this.a.B(false);
        this.a.H(false);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.a.g(str);
        this.n = true;
        this.a.L1();
        b(false);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void c(boolean z) {
        if (this.a.isActive()) {
            this.a.c(z);
        }
    }

    public final void a(WebForm webForm) {
        String externalFormId;
        String signature;
        if (webForm.getSmartActionId() == null || (externalFormId = webForm.getExternalFormId()) == null || externalFormId.length() == 0 || (signature = webForm.getSignature()) == null || signature.length() == 0) {
            this.a.m(R.string.ujet_chat_form_loading_failed_message);
            Logger.c("web form error: one of the required value in FormMessage is empty: smartActionId: " + webForm.getSmartActionId() + ", externalFormId: " + webForm.getExternalFormId() + ", signature: " + webForm.getSignature(), new Object[0]);
            return;
        }
        Pair pair = new Pair("type", "form_message_received");
        Integer smartActionId = webForm.getSmartActionId();
        Pair pair2 = new Pair("smart_action_id", Integer.valueOf(smartActionId != null ? smartActionId.intValue() : -1));
        String signature2 = webForm.getSignature();
        if (signature2 == null) {
            signature2 = "";
        }
        Pair pair3 = new Pair("signature", signature2);
        String externalFormId2 = webForm.getExternalFormId();
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, new Pair("external_form_id", externalFormId2 != null ? externalFormId2 : "")});
        System.currentTimeMillis();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Timer timer = new Timer();
        this.l = timer;
        this.s = true;
        this.u = true;
        timer.schedule(new ChatPresenter$listenWebFormEvent$1(booleanRef, this), 60000L);
        UjetWebFormListener ujetWebFormListener = UjetInternal.getUjetWebFormListener();
        if (ujetWebFormListener != null) {
            ujetWebFormListener.ujetWebFormDidReceive(mapMapOf, new UjetWebFormCallback() { // from class: co.ujet.android.app.chat.ChatPresenter$listenWebFormEvent$2
            });
        }
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void b(Chat chat) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        boolean z = false;
        this.o = false;
        this.w = chat.t();
        this.a.f(false);
        a(false);
        a((Agent) null, chat.getStatusText());
        this.a.l(true);
        ChatContract.View view = this.a;
        ChatStatus chatStatus = ChatStatus.Assigned;
        view.B(CollectionsKt.listOf(new ChatStatus[]{ChatStatus.Queued, chatStatus, ChatStatus.VaAssigned}).contains(chat.t()));
        ChatContract.View view2 = this.a;
        String statusText = chat.getStatusText();
        if (statusText == null) {
            statusText = "";
        }
        view2.q(statusText);
        d(chat);
        ChatContract.View view3 = this.a;
        if (chat.j() && chat.t() == chatStatus) {
            z = true;
        }
        view3.d(z);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(int i, String str) {
        if (i != 409 || str == null || str.length() == 0) {
            this.a.i();
            return;
        }
        this.n = true;
        this.a.a(true, str);
        this.a.f(R.string.ujet_chat_exit);
    }

    public final void a(ChatMessage chatMessage, int i) {
        String cacheFilePath;
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        if (chatMessage instanceof EndUserPhotoChatMessage) {
            MediaFile mediaFile = ((EndUserPhotoChatMessage) chatMessage).getMediaFile();
            ChatContract.View view = this.a;
            String filename = mediaFile.getFilename();
            if (filename == null) {
                return;
            }
            view.j(filename);
            return;
        }
        if (chatMessage instanceof VideoChatMessage) {
            MediaFile mediaFile2 = ((VideoChatMessage) chatMessage).getMediaFile();
            ChatContract.View view2 = this.a;
            String filename2 = mediaFile2.getFilename();
            if (filename2 == null) {
                return;
            }
            view2.o(filename2);
            return;
        }
        if (chatMessage instanceof HumanAgentPhotoChatMessage) {
            ArrayList<MediaFile> mediaFiles = ((HumanAgentPhotoChatMessage) chatMessage).getMediaFiles();
            cacheFilePath = i < mediaFiles.size() ? mediaFiles.get(i).getCacheFilePath() : null;
            if (cacheFilePath != null) {
                this.a.j(cacheFilePath);
                return;
            }
            return;
        }
        if (!(chatMessage instanceof HumanAgentVideoChatMessage)) {
            if (chatMessage instanceof VirtualAgentPhotoChatMessage) {
                ChatContract.View view3 = this.a;
                String photoUrl = ((VirtualAgentPhotoChatMessage) chatMessage).getPhotoUrl();
                if (photoUrl == null) {
                    return;
                }
                view3.j(photoUrl);
                return;
            }
            return;
        }
        ArrayList<MediaFile> mediaFiles2 = ((HumanAgentVideoChatMessage) chatMessage).getMediaFiles();
        cacheFilePath = i < mediaFiles2.size() ? mediaFiles2.get(i).getCacheFilePath() : null;
        if (cacheFilePath != null) {
            String strSubstringAfterLast = StringsKt.substringAfterLast(cacheFilePath, '.', "");
            List list = this.x;
            String lowerCase = strSubstringAfterLast.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (list.contains(lowerCase)) {
                this.a.g("Can't open file");
            } else {
                this.a.o(cacheFilePath);
            }
        }
    }

    public final void b(boolean z) {
        if (this.d.getRateRepository().a.getBoolean("co.ujet.android.rate.possible", false) && !this.d.getRateRepository().a.getBoolean("co.ujet.android.post_session.required", false)) {
            Communication communicationC = this.d.getRateRepository().c();
            if (communicationC != null ? Intrinsics.areEqual(communicationC.getSurveyEnabled(), Boolean.TRUE) : false) {
                this.d.getRateRepository().c(false);
                this.d.getRateRepository().d();
                this.a.k(z);
                return;
            } else {
                if (this.d.getRateRepository().b()) {
                    this.a.t(z);
                    return;
                }
                this.d.getRateRepository().a();
                this.a.finish();
                if (!z || n()) {
                    return;
                }
            }
        } else {
            this.d.getRateRepository().a();
            this.a.finish();
            if (!z || n()) {
                return;
            }
        }
        this.a.n();
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(Chat chat) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        this.a.H(false);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.a.g(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(Chat chat, Agent agent) {
        ChatServiceInteractor chatServiceInteractor;
        String str;
        Intrinsics.checkNotNullParameter(chat, "chat");
        this.o = false;
        this.n = true;
        this.w = chat.t();
        this.a.f(R.string.ujet_chat_exit);
        if (!chat.v()) {
            if (chat.t() == ChatStatus.Finished) {
                chatServiceInteractor = this.e;
                str = "agent";
            }
            if (n()) {
                this.e.t();
                this.a.L1();
                b(false);
                return;
            }
            boolean zV = chat.v();
            this.a.n1();
            a(false);
            this.a.H(false);
            this.n = zV;
            this.a.f(R.string.ujet_chat_exit);
            this.a.b(false, false);
            this.a.l(true);
            this.a.B(CollectionsKt.listOf(new ChatStatus[]{ChatStatus.Queued, ChatStatus.Assigned, ChatStatus.VaAssigned}).contains(chat.t()));
            this.a.H(false);
            a(false);
            this.a.a(false, (String) null);
            a(agent, chat.getStatusText());
        }
        chatServiceInteractor = this.e;
        str = SignalConstants.EventDataKeys.RuleEngine.TIMEOUT;
        chatServiceInteractor.C(str);
        if (n()) {
            this.e.t();
            this.a.L1();
            b(false);
            return;
        }
        boolean zV2 = chat.v();
        this.a.n1();
        a(false);
        this.a.H(false);
        this.n = zV2;
        this.a.f(R.string.ujet_chat_exit);
        this.a.b(false, false);
        this.a.l(true);
        this.a.B(CollectionsKt.listOf(new ChatStatus[]{ChatStatus.Queued, ChatStatus.Assigned, ChatStatus.VaAssigned}).contains(chat.t()));
        this.a.H(false);
        a(false);
        this.a.a(false, (String) null);
        a(agent, chat.getStatusText());
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(ChatMessage... chatMessageArr) {
        Intrinsics.checkNotNullParameter(chatMessageArr, "chatMessages");
        for (ChatMessage chatMessage : chatMessageArr) {
            if (chatMessage instanceof ChatEndedMessage) {
                boolean zN = n();
                boolean isTimeout = ((ChatEndedMessage) chatMessage).getIsTimeout();
                if (zN) {
                    d(isTimeout ? SignalConstants.EventDataKeys.RuleEngine.TIMEOUT : "agent");
                } else {
                    this.a.n1();
                    a(false);
                    this.a.H(false);
                    this.n = isTimeout;
                    this.a.f(R.string.ujet_chat_exit);
                    this.a.b(false, false);
                    this.a.v(false);
                    this.a.H(false);
                }
            }
        }
    }

    public final void a(ChatMessageDataSource chatMessageDataSource, TransferState transferState) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(chatMessageDataSource, "dataSource");
        Intrinsics.checkNotNullParameter(transferState, "state");
        this.a.a(chatMessageDataSource);
        this.a.n1();
        int iOrdinal = transferState.ordinal();
        if (iOrdinal != 2) {
            bool = iOrdinal != 3 ? null : Boolean.FALSE;
        } else {
            bool = Boolean.TRUE;
        }
        ChatContract.View view = this.a;
        if (bool != null) {
            view.G(bool.booleanValue());
        }
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(VirtualAgentSettings virtualAgentSettings, Chat chat) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        this.m = virtualAgentSettings;
        d(chat);
    }

    public final void a(boolean z) {
        if (this.n && z) {
            return;
        }
        this.a.h(z && !n());
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(boolean z, boolean z2) {
        this.a.b(z, z2);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(int i) {
        this.a.a(i);
    }

    public final void a(Agent agent, String str) {
        if (agent != null) {
            ChatContract.View view = this.a;
            String avatarUrl = agent.getAvatarUrl();
            Intrinsics.checkNotNullExpressionValue(avatarUrl, "agent.avatarUrl");
            view.a(avatarUrl);
            ChatContract.View view2 = this.a;
            String displayName = agent.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "agent.displayName");
            view2.k(displayName);
        }
        if (str != null && str.length() != 0) {
            this.a.q(str);
            return;
        }
        String strX0 = this.a.X0();
        if (strX0 == null || strX0.length() <= 0) {
            return;
        }
        this.a.q(strX0);
    }

    @Override // co.ujet.android.app.chat.ChatListener
    public final void a(TransferState transferState) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(transferState, "state");
        int iOrdinal = transferState.ordinal();
        if (iOrdinal != 2) {
            bool = iOrdinal != 3 ? null : Boolean.FALSE;
        } else {
            bool = Boolean.TRUE;
        }
        ChatContract.View view = this.a;
        if (bool != null) {
            view.G(bool.booleanValue());
        }
    }
}
