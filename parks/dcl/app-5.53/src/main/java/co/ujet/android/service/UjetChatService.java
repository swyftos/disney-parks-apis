package co.ujet.android.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import co.ujet.android.R;
import co.ujet.android.UjetErrorCode;
import co.ujet.android.UjetEventType;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.app.chat.ChatListener;
import co.ujet.android.app.chat.UjetChatActivity;
import co.ujet.android.app.chat.data.ChatMessageChangeListener;
import co.ujet.android.app.common.MenuData;
import co.ujet.android.app.common.SessionEventData;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.enduser.usecase.GetEndUser;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.common.log.LoggerImpl;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.common.util.SessionManagerUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.agent.VirtualAgent;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.domain.chat.message.ChatMessageStatus;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.FormCompleteEventChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.MediaChatMessage;
import co.ujet.android.commons.domain.chat.message.SendableNotificationMessage;
import co.ujet.android.commons.domain.chat.message.ServerMessage;
import co.ujet.android.commons.domain.chat.message.TaskVaChatMessage;
import co.ujet.android.commons.domain.chat.message.VideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.WebFormChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import co.ujet.android.commons.libs.graffiti.cache.BitmapMemCache;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.chat.ChatMessageParser;
import co.ujet.android.data.constant.ChatStatus;
import co.ujet.android.data.constant.PostSessionTransferStatus;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.ChatHistory;
import co.ujet.android.data.model.Pagination;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.data.repository.ChatLocalIdGenerator;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransport;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportState;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.chat.ChatAccessTokenFetcherImpl;
import co.ujet.android.service.chat.ChatFactory;
import co.ujet.android.service.chat.ChatHistoryManager;
import co.ujet.android.service.chat.ChatManager;
import co.ujet.android.service.chat.ChatManager$sendChatEndRequest$1;
import co.ujet.android.service.chat.ChatMessageManager;
import co.ujet.android.service.chat.ChatNotificationManager;
import co.ujet.android.service.chat.ChatTaskVaMessageFetcherImpl;
import co.ujet.android.service.chat.push.ChatPushEventProvider;
import co.ujet.android.service.chat.push.ChatPushEventProviderImpl;
import co.ujet.android.service.common.AgentManager;
import co.ujet.android.service.common.CustomDataDelegate;
import co.ujet.android.service.common.MediaUploader;
import co.ujet.android.smartaction.SmartActionListener;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/service/UjetChatService;", "Lco/ujet/android/service/UjetCommunicationService;", "Lco/ujet/android/smartaction/SmartActionListener;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nUjetChatService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetChatService.kt\nco/ujet/android/service/UjetChatService\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1075:1\n13346#2:1076\n13347#2:1078\n1#3:1077\n*S KotlinDebug\n*F\n+ 1 UjetChatService.kt\nco/ujet/android/service/UjetChatService\n*L\n955#1:1076\n955#1:1078\n*E\n"})
public final class UjetChatService extends UjetCommunicationService implements SmartActionListener {
    public static boolean J;
    public boolean B;
    public boolean C;
    public int D;
    public boolean E;
    public ChatManager k;
    public ChatHistoryManager l;
    public ChatNotificationManager m;
    public ChatMessageParser n;
    public CustomDataDelegate o;
    public ChatTransport p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public VirtualAgentSettings v;
    public ChatListener w;
    public NetworkConnectionReceiver x;
    public VirtualAgent y;
    public final AgentManager g = new AgentManager();
    public final ChatMessageManager h = new ChatMessageManager();
    public final ChatLocalIdGenerator i = new ChatLocalIdGenerator();
    public final Lazy j = LazyKt.lazy(new Function0<ChatPushEventProvider>() { // from class: co.ujet.android.service.UjetChatService$chatPushEventProvider$2
        public final Object invoke() {
            PushEventProviderImpl pushEventProviderImpl = PushEventProviderImpl.a;
            return new ChatPushEventProviderImpl();
        }
    });
    public final Configuration z = Configuration.Companion.a();
    public String A = "";
    public final UjetChatService$chatStatusListener$1 F = new ChatManager.ChatStatusListener() { // from class: co.ujet.android.service.UjetChatService$chatStatusListener$1
        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a(List list) {
            this.a.H.a(list);
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void b(Chat chat) {
            Intrinsics.checkNotNullParameter(chat, "chat");
            ChatListener chatListener = this.a.w;
            if (chatListener != null) {
                chatListener.b();
            }
            Injection.c().a(this.a.a(UjetEventType.SessionEnded, chat, AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN));
            Logger.d("No chat, stopping the service", new Object[0]);
            this.a.stopSelf();
            SessionManagerUtil.a();
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void c(Chat chat) {
            Intrinsics.checkNotNullParameter(chat, "chat");
            this.a.b(true);
            Injection.c().b(this.a.a(UjetEventType.SessionCreated, chat, (String) null));
            UjetChatService.a(this.a, chat);
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void e() {
            ChatListener chatListener = this.a.w;
            if (chatListener != null) {
                chatListener.a();
            }
            this.a.stopSelf();
            int i = UjetActivity.p;
            UjetActivity.Companion.a((Context) this.a, (Bundle) null);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, co.ujet.android.service.UjetChatService] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void onError() {
            ?? r0 = this.a;
            ChatListener chatListener = r0.w;
            if (chatListener != null) {
                String string = r0.getString(R.string.ujet_error_chat_connect_fail_android);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…hat_connect_fail_android)");
                chatListener.a(string);
            }
            ChatListener chatListener2 = this.a.w;
            if (chatListener2 != null) {
                chatListener2.a();
            }
            this.a.stopSelf();
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a() {
            Injection.n(this.a).a(UjetErrorCode.CHAT_LIBRARY_NOT_FOUND.getErrorCode());
            this.a.stopSelf();
            SessionManagerUtil.a();
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a(Chat chat) {
            Intrinsics.checkNotNullParameter(chat, "chat");
            RateRepository rateRepository = this.a.e().getRateRepository();
            Boolean postSessionRequired = chat.getPostSessionRequired();
            rateRepository.b(postSessionRequired != null ? postSessionRequired.booleanValue() : false);
            RateRepository rateRepository2 = this.a.e().getRateRepository();
            Boolean postSessionOptInRequired = chat.getPostSessionOptInRequired();
            rateRepository2.a(postSessionOptInRequired != null ? postSessionOptInRequired.booleanValue() : false);
            UjetChatService.a(this.a, chat);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, co.ujet.android.service.UjetChatService, java.lang.Object] */
        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a(String str, int i, String str2) {
            Intrinsics.checkNotNullParameter(str, "reason");
            ?? r0 = this.a;
            ChatListener chatListener = r0.w;
            if (chatListener != null) {
                chatListener.a(i, str2);
            } else {
                int i2 = UjetChatActivity.i;
                Intrinsics.checkNotNullParameter((Object) r0, "context");
                if (ServiceUtil.a(r0, UjetChatService.class)) {
                    Intent intent = new Intent((Context) r0, (Class<?>) UjetChatActivity.class);
                    intent.putExtra("error_code", i);
                    intent.putExtra("error_message", str2);
                    intent.addFlags(268435456);
                    intent.addFlags(131072);
                    r0.startActivity(intent);
                } else {
                    Logger.f("Try to start chat activity without chat service", new Object[0]);
                }
            }
            Logger.f("Chat failed with reason: [%s]", str);
            this.a.stopSelf();
            SessionManagerUtil.a();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, co.ujet.android.service.UjetChatService] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void b(int i) {
            ?? r0 = this.a;
            ChatListener chatListener = r0.w;
            if (chatListener != null) {
                String string = r0.getString(R.string.ujet_not_supported_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…_supported_error_message)");
                chatListener.b(string);
            }
            CoBrowseUI coBrowseUIE = SmartActionManager.e();
            if (coBrowseUIE != null) {
                Intrinsics.checkNotNullParameter(coBrowseUIE, "coBrowseUI");
                ((CoBrowseHandler) coBrowseUIE.f.getValue()).a();
            }
            ChatManager chatManager = this.a.k;
            UploadRepository uploadRepository = null;
            if (chatManager != null) {
                chatManager.a.a(i, "finished", (String) null, new ChatManager$sendChatEndRequest$1(chatManager, true, i));
            }
            UploadRepository uploadRepository2 = this.a.d;
            if (uploadRepository2 != null) {
                uploadRepository = uploadRepository2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            }
            uploadRepository.b();
            SmartActionManager.b();
            this.a.stopSelf();
            SessionManagerUtil.a();
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a(Boolean bool) {
            ChatListener chatListener;
            if (bool == null) {
                ChatListener chatListener2 = this.a.w;
                if (chatListener2 != null) {
                    chatListener2.a(true, true);
                    return;
                }
                return;
            }
            ChatListener chatListener3 = this.a.w;
            if (chatListener3 != null) {
                chatListener3.a(false, false);
            }
            if (!Intrinsics.areEqual(bool, Boolean.FALSE) || (chatListener = this.a.w) == null) {
                return;
            }
            chatListener.l();
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a(VirtualAgentSettings virtualAgentSettings) {
            ChatListener chatListener;
            UjetChatService ujetChatService = this.a;
            ujetChatService.v = virtualAgentSettings;
            ChatManager chatManager = ujetChatService.k;
            Chat chat = chatManager != null ? chatManager.j : null;
            if (chat == null || (chatListener = ujetChatService.w) == null) {
                return;
            }
            chatListener.a(virtualAgentSettings, chat);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, co.ujet.android.service.UjetChatService] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void b() {
            ?? r2 = this.a;
            ChatListener chatListener = r2.w;
            if (chatListener != null) {
                String string = r2.getString(R.string.ujet_error_chat_connect_fail_android);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…hat_connect_fail_android)");
                chatListener.c(string);
            }
        }

        @Override // co.ujet.android.service.chat.ChatManager.ChatStatusListener
        public final void a(int i) {
            ChatListener chatListener = this.a.w;
            if (chatListener != null) {
                chatListener.a(i);
            }
        }
    };
    public final UjetChatService$chatHistoryListener$1 G = new ChatHistoryManager.ChatHistoryListener() { // from class: co.ujet.android.service.UjetChatService$chatHistoryListener$1
        @Override // co.ujet.android.service.chat.ChatHistoryManager.ChatHistoryListener
        public final void a(ChatMessage chatMessage) {
            Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
            this.a.a(chatMessage);
        }
    };
    public final UjetChatService$chatTransportListener$1 H = new UjetChatService$chatTransportListener$1(this);
    public final UjetChatService$mediaUploadListener$1 I = new MediaUploader.MediaUploadListener() { // from class: co.ujet.android.service.UjetChatService$mediaUploadListener$1
        @Override // co.ujet.android.service.common.MediaUploader.MediaUploadListener
        public final void a(MediaFile[] mediaFileArr, MediaFile[] mediaFileArr2) throws JSONException {
            MediaChatMessage mediaChatMessageB;
            MediaChatMessage mediaChatMessageB2;
            Intrinsics.checkNotNullParameter(mediaFileArr, "successMediaFiles");
            Intrinsics.checkNotNullParameter(mediaFileArr2, "failedMediaFiles");
            UjetChatService ujetChatService = this.a;
            for (MediaFile mediaFile : mediaFileArr) {
                Integer localId = mediaFile.getLocalId();
                int iIntValue = localId != null ? localId.intValue() : 0;
                if (iIntValue != 0 && (mediaChatMessageB2 = ujetChatService.h.b(iIntValue)) != null) {
                    mediaChatMessageB2.setMessageStatus(ChatMessageStatus.Sent);
                    ujetChatService.a(mediaChatMessageB2);
                }
            }
            ArrayList arrayList = new ArrayList();
            UjetChatService ujetChatService2 = this.a;
            for (MediaFile mediaFile2 : mediaFileArr2) {
                Integer localId2 = mediaFile2.getLocalId();
                int iIntValue2 = localId2 != null ? localId2.intValue() : 0;
                if (iIntValue2 != 0 && (mediaChatMessageB = ujetChatService2.h.b(iIntValue2)) != null) {
                    mediaChatMessageB.setMessageStatus(ChatMessageStatus.Failed);
                    arrayList.add(mediaChatMessageB);
                }
            }
            UjetChatService ujetChatService3 = this.a;
            MediaChatMessage[] mediaChatMessageArr = (MediaChatMessage[]) arrayList.toArray(new MediaChatMessage[0]);
            ujetChatService3.a((ChatMessage[]) Arrays.copyOf(mediaChatMessageArr, mediaChatMessageArr.length));
        }

        @Override // co.ujet.android.service.common.MediaUploader.MediaUploadListener
        public final void a(MediaFile[] mediaFileArr) {
            Intrinsics.checkNotNullParameter(mediaFileArr, "mediaFiles");
            ArrayList arrayList = new ArrayList();
            UjetChatService ujetChatService = this.a;
            for (MediaFile mediaFile : mediaFileArr) {
                if (mediaFile.getType() == MediaFile.Type.Video) {
                    arrayList.add(VideoChatMessage.INSTANCE.createPending(ujetChatService.i.a.incrementAndGet(), new Date(), mediaFile));
                } else if (mediaFile.getType() == MediaFile.Type.Photo || mediaFile.getType() == MediaFile.Type.Screenshot) {
                    arrayList.add(EndUserPhotoChatMessage.INSTANCE.createPending(ujetChatService.i.a.incrementAndGet(), new Date(), mediaFile));
                }
            }
            UjetChatService ujetChatService2 = this.a;
            ChatMessage[] chatMessageArr = (ChatMessage[]) arrayList.toArray(new ChatMessage[0]);
            ujetChatService2.a((ChatMessage[]) Arrays.copyOf(chatMessageArr, chatMessageArr.length));
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lco/ujet/android/service/UjetChatService$Companion;", "", "", "EXTRA_DAP_WITH_PREFERRED_CHANNEL_ENABLED", "Ljava/lang/String;", "EXTRA_MENU_ID", "", "MIN_CHAT_MESSAGES_FOR_RATING", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ChatStatus.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[2] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static final void a(UjetChatService ujetChatService, Chat chat) {
        ChatManager chatManager;
        ujetChatService.getClass();
        chat.a(chat);
        ujetChatService.e().setChat(chat);
        ujetChatService.e().getRateRepository().b(chat);
        AgentManager agentManager = ujetChatService.g;
        Agent agent = chat.getAgent();
        if (agent != null) {
            agentManager.b(agent);
        }
        ujetChatService.b(chat);
        ujetChatService.c(chat);
        Boolean postSessionRequired = chat.getPostSessionRequired();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(postSessionRequired, bool)) {
            if (Intrinsics.areEqual(chat.getPostSessionOptInRequired(), bool)) {
                ChatListener chatListener = ujetChatService.w;
                if (chatListener != null) {
                    chatListener.a(Intrinsics.areEqual(chat.getPostSessionTransferStatus(), "ready"), false);
                }
            } else if (Intrinsics.areEqual(chat.getPostSessionOptInRequired(), Boolean.FALSE) && Intrinsics.areEqual(chat.getPostSessionTransferStatus(), "ready") && (chatManager = ujetChatService.k) != null) {
                chatManager.a(PostSessionTransferStatus.InProgress, false);
            }
            if (Intrinsics.areEqual(chat.getPostSessionTransferStatus(), "in_progress")) {
                ChatListener chatListener2 = ujetChatService.w;
                if (chatListener2 != null) {
                    chatListener2.a(false, false);
                }
                ChatListener chatListener3 = ujetChatService.w;
                if (chatListener3 != null) {
                    chatListener3.v();
                }
                if (ujetChatService.C) {
                    return;
                }
                ChatListener chatListener4 = ujetChatService.w;
                if (chatListener4 != null) {
                    chatListener4.s();
                }
                ujetChatService.C = true;
            }
        }
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        ChatNotificationManager chatNotificationManager = this.m;
        if (chatNotificationManager != null) {
            Intrinsics.checkNotNullParameter(str, "message");
            chatNotificationManager.a(100001, str);
        }
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final FragmentManager c() {
        ChatListener chatListener = this.w;
        if (chatListener != null) {
            return chatListener.c();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final CoBrowseUI d() {
        ChatListener chatListener = this.w;
        if (chatListener != null) {
            return chatListener.d();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final View f() {
        ChatListener chatListener = this.w;
        if (chatListener != null) {
            return chatListener.f();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void g() {
        ChatListener chatListener = this.w;
        if (chatListener != null) {
            chatListener.g();
        }
    }

    @Override // co.ujet.android.service.UjetCommunicationService
    public final void i() {
        e().getRateRepository().c(false);
        a(false);
    }

    @Override // co.ujet.android.service.UjetCommunicationService
    public final void j() {
        a(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return (ApplicationUtil.d(this) && UjetInternal.INSTANCE.isAnyActivityRunning(UjetChatActivity.class) && !l()) ? false : true;
    }

    public final boolean l() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.service.UjetCommunicationService
    public final void onCreate() {
        super.onCreate();
        this.o = new CustomDataDelegate();
        ApiManager apiManagerA = Injection.a(this);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        UjetContext ujetContextM = Injection.m(this);
        ApiManager apiManagerA2 = Injection.a(this);
        Intrinsics.checkNotNullParameter(this, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(this));
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(this, "context");
        LocalRepository localRepository = LocalRepository.getInstance(this, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        ChatManager chatManager = new ChatManager(apiManagerA, new ChatFactory(applicationContext, ujetContextM, apiManagerA2, chooseLanguage, useCaseHandlerD, localRepository, this.o));
        this.k = chatManager;
        chatManager.f = this.F;
        chatManager.d = true;
        chatManager.d();
        ChatNotificationManager chatNotificationManager = new ChatNotificationManager(this);
        this.m = chatNotificationManager;
        chatNotificationManager.b(100001);
        ChatNotificationManager chatNotificationManager2 = this.m;
        if (chatNotificationManager2 != null) {
            chatNotificationManager2.b();
        }
        ChatHistoryManager chatHistoryManager = this.l;
        if (chatHistoryManager != null) {
            chatHistoryManager.h = this.G;
        }
        UjetChatService$mediaUploadListener$1 ujetChatService$mediaUploadListener$1 = this.I;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new UjetChatService$initializePushEvents$1(this, null), 3, (Object) null);
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(this, LifecycleOwnerKt.getLifecycleScope(this), this, ujetChatService$mediaUploadListener$1);
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        ChatMessageManager chatMessageManager = this.h;
        UploadRepository uploadRepositoryP = Injection.p(this);
        UjetContext ujetContextM2 = Injection.m(this);
        AgentManager agentManager = this.g;
        ChatManager chatManager2 = this.k;
        if (chatManager2 != null) {
            this.n = new ChatMessageParser(this, uson, chatMessageManager, uploadRepositoryP, ujetContextM2, agentManager, chatManager2, this.i);
            UseCaseHandler useCaseHandlerD2 = Injection.d();
            Intrinsics.checkNotNullParameter(this, "context");
            useCaseHandlerD2.a(new GetEndUser(Injection.g(this)), new GetEndUser.RequestValues(), new EmptyUseCaseCallback<GetEndUser.ResponseValue>() { // from class: co.ujet.android.service.UjetChatService$initChatMessageParser$1
                @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetEndUser.ResponseValue responseValue = (GetEndUser.ResponseValue) obj;
                    ChatMessageParser chatMessageParser = this.a.n;
                    if (chatMessageParser != null) {
                        EndUser endUser = responseValue != null ? responseValue.a : null;
                        if (endUser == null) {
                            return;
                        }
                        Intrinsics.checkNotNullParameter(endUser, "endUser");
                        chatMessageParser.j = endUser;
                    }
                }
            });
        }
        this.l = new ChatHistoryManager(this, Injection.a(this), this.h, this.i, this.n);
        int i = UjetChatActivity.i;
        UjetChatActivity.Companion.a(this);
        NetworkConnectionReceiver networkConnectionReceiver = new NetworkConnectionReceiver(new Function0<Unit>() { // from class: co.ujet.android.service.UjetChatService.onCreate.1
            public final Object invoke() {
                Logger.f("Network disconnected", new Object[0]);
                ChatListener chatListener = UjetChatService.this.w;
                if (chatListener != null) {
                    chatListener.i();
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.service.UjetChatService.onCreate.2
            public final Object invoke() {
                Logger.b("Network reconnected", new Object[0]);
                ChatListener chatListener = UjetChatService.this.w;
                if (chatListener != null) {
                    chatListener.h();
                }
                return Unit.INSTANCE;
            }
        });
        this.x = networkConnectionReceiver;
        networkConnectionReceiver.a((Context) this);
        Logger.e("UjetChatService created", new Object[0]);
        J = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.service.UjetCommunicationService
    public final void onDestroy() {
        Logger.b("Chat service destroy", new Object[0]);
        ChatTransport chatTransport = this.p;
        if (chatTransport != null) {
            chatTransport.disconnect();
        }
        NetworkConnectionReceiver networkConnectionReceiver = this.x;
        if (networkConnectionReceiver != null) {
            networkConnectionReceiver.b((Context) this);
        }
        this.x = null;
        ChatNotificationManager chatNotificationManager = this.m;
        if (chatNotificationManager != null) {
            chatNotificationManager.a();
        }
        this.m = null;
        ChatManager chatManager = this.k;
        if (chatManager != null) {
            chatManager.d = false;
        }
        if (chatManager != null) {
            chatManager.f = null;
        }
        if (chatManager != null) {
            chatManager.e = true;
            chatManager.d = false;
            Chat chat = chatManager.j;
            if (chat != null) {
                int id = chat.getId();
                chatManager.a.a(id, "finished", (String) null, new ChatManager$sendChatEndRequest$1(chatManager, false, id));
            }
        }
        ChatHistoryManager chatHistoryManager = this.l;
        if (chatHistoryManager != null) {
            chatHistoryManager.h = null;
        }
        this.w = null;
        e().setChat(null);
        SessionManagerUtil.a = null;
        BitmapMemCache.INSTANCE.clear();
        Lazy lazy = SmartActionManager.a;
        SmartActionResultsDelegate.d = null;
        SmartActionManager.b();
        MediaUploader mediaUploader = SmartActionResultsDelegate.c;
        if (mediaUploader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaUploader");
            mediaUploader = null;
        }
        mediaUploader.c = null;
        SmartActionManager.e = null;
        SmartActionManager.k = null;
        SmartActionManager.s = false;
        SmartActionManager.r = null;
        AccessibilityUtil.INSTANCE.clearAnnouncementMap();
        ContentCardViewHolder.INSTANCE.getAutoReplyTriggerMap().clear();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("is_dap_with_preferred_channel_enabled", false) : false;
        int intExtra = intent != null ? intent.getIntExtra("menu_id", 0) : 0;
        if (booleanExtra) {
            ChatManager chatManager = this.k;
            if (chatManager != null) {
                chatManager.a((Context) this);
            }
        } else if (intExtra > 0) {
            ChatManager chatManager2 = this.k;
            if (chatManager2 != null) {
                chatManager2.a(intExtra);
            }
        } else {
            Logger.f("Menu id doesn't exists", new Object[0]);
        }
        super.onStartCommand(intent, i, i2);
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Chat chat) {
        boolean z;
        boolean z2;
        int iOrdinal = chat.t().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            z = true;
            z2 = false;
        } else if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            z2 = true;
            z = false;
        } else if (iOrdinal != 6) {
            Logger.d("Chat status is " + chat.t(), new Object[0]);
            z = false;
            z2 = false;
        } else {
            z = true;
            z2 = false;
        }
        if (z && this.p == null) {
            a(chat);
        }
        ChatTransport chatTransport = this.p;
        if ((chatTransport != null ? chatTransport.getState() : null) == ChatTransportState.CONNECTED || chat.t() == ChatStatus.VaAssigned) {
            SmartActionManager.a(chat);
        }
        boolean z3 = this.q == chat.getId();
        this.r = z3;
        if (z3) {
            this.q = 0;
        }
        if (z2) {
            ChatTransport chatTransport2 = this.p;
            if (chatTransport2 != null) {
                chatTransport2.disconnect();
            }
            boolean zV = chat.v();
            int iIncrementAndGet = this.i.a.incrementAndGet();
            Date date = new Date();
            String string = getString(R.string.ujet_chat_notification_ended);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_notification_ended)");
            ChatEndedMessage chatEndedMessage = new ChatEndedMessage(iIncrementAndGet, date, zV, string, false);
            chatEndedMessage.setDownloadTranscriptButtonVisible(this.s && this.t);
            a(chatEndedMessage);
            e().getChatRepository().a(0);
            e().getChatRepository().b(0L);
            if (!this.z.w || e().getRateRepository().a.getBoolean("co.ujet.android.post_session.required", false) || J) {
                return;
            }
            a(false);
        }
    }

    public final void c(Chat chat) {
        ChatListener chatListener;
        ChatListener chatListener2;
        Agent agentA;
        if (this.w == null) {
            return;
        }
        switch (chat.t().ordinal()) {
            case 0:
                ChatListener chatListener3 = this.w;
                if (chatListener3 != null) {
                    chatListener3.b(chat);
                }
                break;
            case 1:
                chatListener2 = this.w;
                if (chatListener2 != null) {
                    agentA = this.g.a(chat);
                    chatListener2.b(chat, agentA);
                }
                break;
            case 2:
            case 7:
                ChatListener chatListener4 = this.w;
                if (chatListener4 != null) {
                    chatListener4.c(chat, this.g.a(chat));
                }
                break;
            case 3:
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
            case 5:
                ChatListener chatListener5 = this.w;
                if (chatListener5 != null) {
                    chatListener5.a(chat, this.g.a(chat));
                }
                break;
            case 6:
                chatListener2 = this.w;
                if (chatListener2 != null) {
                    agentA = chat.getVirtualAgent();
                    chatListener2.b(chat, agentA);
                }
                break;
        }
        ChatTransport chatTransport = this.p;
        if (chatTransport != null) {
            ChatTransportState state = chatTransport.getState();
            if (state == ChatTransportState.CONNECTED || state == ChatTransportState.CONNECTING) {
                ChatListener chatListener6 = this.w;
                if (chatListener6 != null) {
                    chatListener6.c(chat);
                }
            } else {
                ChatListener chatListener7 = this.w;
                if (chatListener7 != null) {
                    chatListener7.a(chat);
                }
            }
        }
        if (this.r) {
            Agent agentA2 = this.g.a(chat);
            if (agentA2 != null && (chatListener = this.w) != null) {
                chatListener.d(chat, agentA2);
            }
            ChatManager chatManager = this.k;
            if (chatManager != null) {
                chatManager.a(chat.g(), chat.getLanguage());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Chat chat) {
        ChatTransportFactory chatTransportFactoryA = ChatManager.Companion.a(chat);
        if (chatTransportFactoryA == null) {
            Logger.c("No chat transport factory found for provider type: " + chat.getProviderType() + ", chat id: " + chat.getId(), new Object[0]);
            return;
        }
        ChatAccessTokenFetcherImpl chatAccessTokenFetcherImpl = new ChatAccessTokenFetcherImpl(b(), chat.getId(), e(), new Function1<String, Unit>() { // from class: co.ujet.android.service.UjetChatService$createAndConnectChatClient$chatAccessTokenFetcher$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(str, "it");
                this.a.H.a = str;
                return Unit.INSTANCE;
            }
        });
        ChatTaskVaMessageFetcherImpl chatTaskVaMessageFetcherImpl = new ChatTaskVaMessageFetcherImpl(b(), chat.getId());
        String strN = chat.n();
        if (strN == null) {
            return;
        }
        ChatTransport chatTransportCreateChatTransport = chatTransportFactoryA.createChatTransport(this, strN, chat.getRegion(), this.H, chatAccessTokenFetcherImpl, chatTaskVaMessageFetcherImpl, LoggerImpl.a);
        chatTransportCreateChatTransport.connect();
        this.p = chatTransportCreateChatTransport;
        Logger.b("Created chat client", new Object[0]);
    }

    public final void a(boolean z) {
        Chat chat;
        J = true;
        CoBrowseUI coBrowseUIE = SmartActionManager.e();
        if (coBrowseUIE != null) {
            Intrinsics.checkNotNullParameter(coBrowseUIE, "coBrowseUI");
            ((CoBrowseHandler) coBrowseUIE.f.getValue()).a();
        }
        ChatListener chatListener = this.w;
        if (chatListener != null) {
            chatListener.j();
        }
        ChatManager chatManager = this.k;
        UploadRepository uploadRepository = null;
        if (chatManager != null && (chat = chatManager.j) != null) {
            int id = chat.getId();
            chatManager.a.a(id, "finished", (String) null, new ChatManager$sendChatEndRequest$1(chatManager, z, id));
        }
        UploadRepository uploadRepository2 = this.d;
        if (uploadRepository2 != null) {
            uploadRepository = uploadRepository2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
        }
        uploadRepository.b();
        SmartActionManager.b();
    }

    public final void b(final boolean z) {
        final ChatHistoryManager chatHistoryManager = this.l;
        if (chatHistoryManager != null) {
            final int i = z ? 2 : 1;
            ApiManager apiManager = chatHistoryManager.b;
            int i2 = chatHistoryManager.i;
            ApiCallback<ChatHistory> apiCallback = new ApiCallback<ChatHistory>() { // from class: co.ujet.android.service.chat.ChatHistoryManager$requestChatHistory$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    chatHistoryManager.f = true;
                    Logger.b(th, "Failed to get chat history", new Object[0]);
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Pagination pagination;
                    Integer nextPage;
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    chatHistoryManager.f = true;
                    String str = apiResponse.b;
                    Uson uson = Uson.getInstance();
                    Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
                    ChatHistory chatHistory = (ChatHistory) uson.deserialize(str, ChatHistory.class);
                    chatHistoryManager.i = (chatHistory == null || (pagination = chatHistory.getPagination()) == null || (nextPage = pagination.getNextPage()) == null) ? chatHistoryManager.i + i : nextPage.intValue();
                    if (apiResponse.a != 200 || chatHistory == null) {
                        Logger.f("Failed to get chat history", new Object[0]);
                    } else {
                        ChatHistoryManager.a(chatHistoryManager, z, chatHistory);
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "chats/histories", HttpMethod.Get).b("page", Integer.valueOf(i2)).b("per_page", Integer.valueOf(i)).a(), ChatHistory.class, apiCallback);
        }
    }

    public final SessionEventData a(UjetEventType ujetEventType, Chat chat, String str) {
        if (ujetEventType == UjetEventType.SessionEnded) {
            MenuData menuData = new MenuData(String.valueOf(chat.g()), chat.h(), chat.i(), h().c);
            String strValueOf = String.valueOf(chat.getId());
            EndUser endUser = chat.getEndUser();
            String strC = endUser != null ? endUser.c() : null;
            ChatMessageManager chatMessageManager = this.h;
            int i = chatMessageManager.f;
            int i2 = chatMessageManager.g;
            Agent agent = chat.getAgent();
            return new SessionEventData(menuData, "chat", strValueOf, strC, i, i2, agent != null ? agent.getDisplayName() : null, str, null, h().f);
        }
        MenuData menuData2 = new MenuData(String.valueOf(chat.g()), chat.h(), chat.i(), h().c);
        String strValueOf2 = String.valueOf(chat.getId());
        EndUser endUser2 = chat.getEndUser();
        return new SessionEventData(menuData2, "chat", strValueOf2, endUser2 != null ? endUser2.c() : null, 0, 0, null, null, null, h().f);
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final boolean a() {
        return k();
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void a(String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "sessionCode");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", new JSONObject().put("type", "cobrowseCode").put("data", str));
        jSONObject.put("device_id", str2);
        a(new SendableNotificationMessage(this.i.a.incrementAndGet(), new Date(), "cobrowseCodeGenerated", jSONObject));
    }

    public final void a(ChatMessage... chatMessageArr) {
        ChatManager chatManager;
        Chat chat;
        ChatStatus chatStatusT;
        Intrinsics.checkNotNullParameter(chatMessageArr, "chatMessages");
        int length = chatMessageArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ChatMessage chatMessage = chatMessageArr[i];
            boolean z = chatMessage instanceof SendableNotificationMessage;
            if (!z) {
                this.h.a(chatMessage, this.z.w && !e().getRateRepository().a.getBoolean("co.ujet.android.post_session.required", false));
            }
            if (!this.s && ((chatMessage instanceof EndUserChatMessage) || z)) {
                this.s = true;
            }
            if (!this.t && ((chatMessage instanceof HumanAgentChatMessage) || (chatMessage instanceof VirtualAgentChatMessage) || (chatMessage instanceof VirtualAgentDocumentChatMessage) || (chatMessage instanceof VirtualAgentPhotoChatMessage) || (chatMessage instanceof VirtualAgentVideoChatMessage))) {
                this.t = true;
            }
            Agent virtualAgent = chatMessage.getVirtualAgent();
            if (virtualAgent != null) {
                ChatMessageManager chatMessageManager = this.h;
                chatMessageManager.getClass();
                Intrinsics.checkNotNullParameter(virtualAgent, "agent");
                chatMessageManager.b.add(Integer.valueOf(virtualAgent.getId()));
                chatMessageManager.c = chatMessageManager.b.size() > 1;
            }
            i++;
        }
        if (this.s && this.t && (chatManager = this.k) != null && (chat = chatManager.j) != null && (((chatStatusT = chat.t()) == ChatStatus.Assigned || chatStatusT == ChatStatus.Finished || chatStatusT == ChatStatus.VaAssigned) && 3 <= this.h.a.size())) {
            e().getRateRepository().c(true);
        }
        ChatListener chatListener = this.w;
        if (chatListener != null) {
            chatListener.a((ChatMessage[]) Arrays.copyOf(chatMessageArr, chatMessageArr.length));
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [co.ujet.android.service.UjetChatService$sendMessageToTaskVa$2, java.lang.Object, kotlin.jvm.functions.Function0] */
    public final void a(final SendableChatMessage sendableChatMessage) throws JSONException {
        ChatTransport chatTransport = this.p;
        if (chatTransport == null) {
            Logger.f("Chat client hasn't been initialized", new Object[0]);
            return;
        }
        ChatManager chatManager = this.k;
        if (chatManager != null && chatManager.i && !(sendableChatMessage instanceof FormCompleteEventChatMessage)) {
            final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: co.ujet.android.service.UjetChatService$sendMessageToTaskVa$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    ServerMessage serverMessage = new ServerMessage(((Number) obj).intValue(), sendableChatMessage.getLocalId(), sendableChatMessage.getTimestamp());
                    ChatTransport chatTransport2 = this.p;
                    if (chatTransport2 != null) {
                        chatTransport2.send(serverMessage);
                    }
                    return Unit.INSTANCE;
                }
            };
            final ?? r3 = new Function0<Unit>() { // from class: co.ujet.android.service.UjetChatService$sendMessageToTaskVa$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final Object invoke() {
                    UjetChatService$chatTransportListener$1 ujetChatService$chatTransportListener$1 = this.a.H;
                    SendableChatMessage sendableChatMessage2 = sendableChatMessage;
                    ujetChatService$chatTransportListener$1.getClass();
                    Intrinsics.checkNotNullParameter(sendableChatMessage2, "message");
                    sendableChatMessage2.setMessageStatus(ChatMessageStatus.Failed);
                    ujetChatService$chatTransportListener$1.b.a(sendableChatMessage2);
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(sendableChatMessage, "sendableChatMessage");
            Intrinsics.checkNotNullParameter(function1, "onSuccess");
            Intrinsics.checkNotNullParameter((Object) r3, "onFailure");
            Chat chat = chatManager.j;
            Integer numValueOf = chat != null ? Integer.valueOf(chat.getId()) : null;
            if (numValueOf == null) {
                Logger.b("Failed to send a message to Task VA: no chat id", new Object[0]);
                r3.invoke();
                return;
            }
            ApiManager apiManager = chatManager.a;
            ApiCallback<TaskVaChatMessage> apiCallback = new ApiCallback<TaskVaChatMessage>() { // from class: co.ujet.android.service.chat.ChatManager$sendMessageToTaskVa$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    r3.invoke();
                    Logger.b(th, "Failed to send end user message to chat VA", new Object[0]);
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    TaskVaChatMessage taskVaChatMessage = (TaskVaChatMessage) apiResponse.c;
                    Integer id = taskVaChatMessage != null ? taskVaChatMessage.getId() : null;
                    if (id != null) {
                        function1.invoke(id);
                    } else {
                        Logger.b("The message id is empty", new Object[0]);
                        r3.invoke();
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(sendableChatMessage, "sendableChatMessage");
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "chats/{chatId}/task_va_messages", HttpMethod.Post).a("chatId", numValueOf);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MessagingConstants.ContentCard.UIKeys.CONTENT, sendableChatMessage.toJson());
            builderA.g = JSONObjectInstrumentation.toString(jSONObject);
            builderA.a("Content-Type", "application/json; charset=UTF-8");
            apiManager.c.a(builderA.a(), TaskVaChatMessage.class, apiCallback);
            return;
        }
        chatTransport.send(sendableChatMessage);
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void a(String str) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "message");
        a(new SendableNotificationMessage(this.i.a.incrementAndGet(), new Date(), str, null, 8, null));
    }

    public final void a(WebFormChatMessage webFormChatMessage, String str, Context context) {
        Intrinsics.checkNotNullParameter(webFormChatMessage, "webFormChatMessage");
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        ChatMessageManager chatMessageManager = this.h;
        chatMessageManager.getClass();
        Intrinsics.checkNotNullParameter(webFormChatMessage, "webFormChatMessage");
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        for (ChatMessage chatMessage : chatMessageManager.a) {
            if (Intrinsics.areEqual(chatMessage, webFormChatMessage)) {
                WebFormChatMessage webFormChatMessage2 = chatMessage instanceof WebFormChatMessage ? (WebFormChatMessage) chatMessage : null;
                if (webFormChatMessage2 != null) {
                    webFormChatMessage2.getWebForm().setCompleted(Intrinsics.areEqual(str, context != null ? context.getString(R.string.ujet_chat_form_status_completed) : null));
                    webFormChatMessage2.getWebForm().setStatus(str);
                }
            } else if (chatMessage instanceof WebFormChatMessage) {
                WebFormChatMessage webFormChatMessage3 = (WebFormChatMessage) chatMessage;
                if (!webFormChatMessage3.getWebForm().getIsCompleted()) {
                    webFormChatMessage3.getWebForm().setStatus("");
                }
            }
        }
        ChatMessageChangeListener chatMessageChangeListener = chatMessageManager.e;
        if (chatMessageChangeListener != null) {
            chatMessageChangeListener.b();
        }
    }
}
