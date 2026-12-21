package co.ujet.android.service.chat;

import android.content.Context;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.ApiRequestUtil;
import co.ujet.android.common.util.ApiRequestUtil$getCompanyForceUpdated$1;
import co.ujet.android.common.util.ApiRequestUtil$saveSelectedMenu$1;
import co.ujet.android.common.util.PreferredChannelUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.constant.ChatStatus;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.constant.PostSessionTransferStatus;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory;
import co.ujet.android.service.common.CustomDataCallback;
import co.ujet.android.service.common.CustomDataDelegate;
import co.ujet.android.service.common.CustomDataDelegate$requestSignedCustomData$1;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/chat/ChatManager;", "", "ChatStatusListener", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatManager {
    public final ApiManager a;
    public final ChatFactory b;
    public boolean c;
    public boolean d;
    public boolean e;
    public ChatStatusListener f;
    public int g;
    public boolean h;
    public boolean i;
    public Chat j;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/chat/ChatManager$ChatStatusListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface ChatStatusListener {
        void a();

        void a(int i);

        void a(Chat chat);

        void a(VirtualAgentSettings virtualAgentSettings);

        void a(Boolean bool);

        void a(String str, int i, String str2);

        void a(List list);

        void b();

        void b(int i);

        void b(Chat chat);

        void c(Chat chat);

        void e();

        void onError();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/service/chat/ChatManager$Companion;", "", "", "POLLING_DELAY_AFTER_PICKED_STATUS", "J", "POLLING_DELAY_BEFORE_PICKED_STATUS", "POLLING_DELAY_WITH_OUT_PUSH", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static ChatTransportFactory a(Chat chat) {
            Object next;
            Intrinsics.checkNotNullParameter(chat, "chat");
            Iterator it = EntryPointFactory.INSTANCE.provideEntryPoints(ChatTransportFactory.class).iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ChatTransportFactory) next).getTransportType(), chat.getProviderType())) {
                    return (ChatTransportFactory) next;
                }
            }
            next = null;
            return (ChatTransportFactory) next;
        }
    }

    public ChatManager(ApiManager apiManager, ChatFactory chatFactory) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(chatFactory, "chatFactory");
        this.a = apiManager;
        this.b = chatFactory;
    }

    public static final void a(ChatManager chatManager, Chat chat) {
        Chat chat2 = chatManager.j;
        if (chat2 == null || chat2.getId() != chat.getId()) {
            return;
        }
        chatManager.j = chat;
        ChatStatusListener chatStatusListener = chatManager.f;
        if (chatStatusListener != null) {
            chatStatusListener.a(chat);
        }
    }

    public final boolean b() {
        return (this.j == null || !this.d || this.e) ? false : true;
    }

    public final void c() {
        Chat chat = this.j;
        if (chat != null) {
            final int id = chat.getId();
            ApiManager apiManager = this.a;
            ApiCallback<Chat> apiCallback = new ApiCallback<Chat>() { // from class: co.ujet.android.service.chat.ChatManager$refresh$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    Logger.b(th, "Failed to refresh chat %d", Integer.valueOf(id));
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    Chat chat2 = (Chat) apiResponse.c;
                    if (apiResponse.a != 200 || chat2 == null) {
                        Logger.f("Failed to refresh chat %d", Integer.valueOf(id));
                    } else {
                        ChatManager.a(this.a, chat2);
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "chats/{chatId}", HttpMethod.Get).a("chatId", Integer.valueOf(id)).a(), Chat.class, apiCallback);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    public final void d() {
        long j;
        if (!b() || this.c) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: co.ujet.android.service.chat.ChatManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatManager.a(this.f$0);
            }
        };
        Chat chat = this.j;
        if (chat == null || chat.t() == ChatStatus.Queued) {
            this.h = true;
            j = ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS;
        } else {
            if (!this.h) {
                Chat chat2 = this.j;
                if ((chat2 != null ? chat2.t() : null) == ChatStatus.VaAssigned) {
                    this.h = true;
                    j = ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS;
                }
            }
            if (UjetInternal.getUjetRequestListener().onRequestPushToken() != null) {
                j = 30000;
            } else {
                Chat chat3 = this.j;
                if ((chat3 != null ? chat3.n() : null) == null) {
                    j = 2000;
                } else {
                    j = 30000;
                }
            }
        }
        MainLooper.postDelayed(runnable, j);
        this.c = true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [co.ujet.android.service.chat.ChatManager$createChat$1, java.lang.Object] */
    public final void a(final int i) {
        Chat chat = this.j;
        if (chat != null) {
            Logger.f("Already chat %d is in progress", Integer.valueOf(chat.getId()));
            return;
        }
        if (i <= 0) {
            ChatStatusListener chatStatusListener = this.f;
            if (chatStatusListener != null) {
                chatStatusListener.a("No menu id to create a chat", 0, null);
                return;
            }
            return;
        }
        int i2 = this.g;
        if (i2 == i) {
            Logger.e("Already creating a chat with menu %d", Integer.valueOf(i2));
            return;
        }
        this.g = i;
        final ChatFactory chatFactory = this.b;
        final ?? r2 = new ChatFactory.Callback() { // from class: co.ujet.android.service.chat.ChatManager$createChat$1
            public final void a() {
                ChatManager chatManager = this.a;
                chatManager.g = 0;
                ChatManager.ChatStatusListener chatStatusListener2 = chatManager.f;
                if (chatStatusListener2 != null) {
                    chatStatusListener2.a();
                }
            }

            @Override // co.ujet.android.service.chat.ChatFactory.Callback
            public final void b(int i3) {
                ChatManager.ChatStatusListener chatStatusListener2 = this.a.f;
                if (chatStatusListener2 != null) {
                    chatStatusListener2.b(i3);
                }
            }

            @Override // co.ujet.android.service.chat.ChatFactory.Callback
            public final void a(int i3, String str) {
                ChatManager chatManager = this.a;
                chatManager.g = 0;
                ChatManager.ChatStatusListener chatStatusListener2 = chatManager.f;
                if (chatStatusListener2 != null) {
                    chatStatusListener2.a("Failed to create a chat", i3, str);
                }
            }

            @Override // co.ujet.android.service.chat.ChatFactory.Callback
            public final void a(Chat chat2) {
                Intrinsics.checkNotNullParameter(chat2, "chat");
                ChatManager chatManager = this.a;
                chatManager.g = 0;
                chatManager.j = chat2;
                ChatManager.ChatStatusListener chatStatusListener2 = chatManager.f;
                if (chatStatusListener2 != null) {
                    chatStatusListener2.c(chat2);
                }
                chatManager.d();
                this.a.a(i, chat2.getLanguage());
            }
        };
        chatFactory.getClass();
        Intrinsics.checkNotNullParameter((Object) r2, "callback");
        if (EntryPointFactory.INSTANCE.provideEntryPoints(ChatTransportFactory.class).isEmpty()) {
            Logger.f("No chat transports available", new Object[0]);
            r2.a();
        } else {
            CustomDataDelegate customDataDelegate = chatFactory.g;
            if (customDataDelegate != null) {
                CustomDataCallback customDataCallback = new CustomDataCallback() { // from class: co.ujet.android.service.chat.ChatFactory$create$1
                    @Override // co.ujet.android.service.common.CustomDataCallback
                    public final void a(String str) {
                        chatFactory.a(i, str, r2);
                    }
                };
                customDataDelegate.a(customDataCallback);
                UjetInternal.getUjetRequestListener().onSignPayloadRequest(new HashMap(), UjetPayloadType.CustomData, new CustomDataDelegate$requestSignedCustomData$1(customDataDelegate, customDataCallback));
            }
        }
        Logger.d("Creating chat with menu %d", Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Chat getJ() {
        return this.j;
    }

    public final void a(final int i, final String str) {
        ApiManager apiManager = this.a;
        ApiCallback<VirtualAgentSettings> apiCallback = new ApiCallback<VirtualAgentSettings>() { // from class: co.ujet.android.service.chat.ChatManager$getVirtualAgentSettings$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Failed to get virtual agent settings for menu %d and language \"%s\"", Integer.valueOf(i), str);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (apiResponse.c == null) {
                    Logger.f("Failed to get virtual agent settings for menu %d and language \"%s\": %s", Integer.valueOf(i), str, apiResponse.b);
                }
                ChatManager.ChatStatusListener chatStatusListener = this.f;
                if (chatStatusListener != null) {
                    chatStatusListener.a((VirtualAgentSettings) apiResponse.c);
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter("chat", "channelType");
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "menus/{menuId}/virtual_agent_settings", HttpMethod.Get).a("menuId", Integer.valueOf(i)).b("lang", str).b("channel", "chat").a(), VirtualAgentSettings.class, apiCallback);
    }

    public final void a(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        UseCaseHandler useCaseHandler = ApiRequestUtil.a;
        Function1<GetCompany.ResponseValue, Unit> function1 = new Function1<GetCompany.ResponseValue, Unit>() { // from class: co.ujet.android.service.chat.ChatManager$requestCompanyAndMenus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "companyResponse");
                objectRef.element = responseValue.a;
                return Unit.INSTANCE;
            }
        };
        ChatManager$requestCompanyAndMenus$2 chatManager$requestCompanyAndMenus$2 = new Function0<Unit>() { // from class: co.ujet.android.service.chat.ChatManager$requestCompanyAndMenus$2
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(chatManager$requestCompanyAndMenus$2, "onError");
        UseCaseHandler useCaseHandler2 = ApiRequestUtil.a;
        Intrinsics.checkNotNullParameter(context, "context");
        useCaseHandler2.a(new GetCompany(Injection.d(context)), new GetCompany.RequestValues(true), new ApiRequestUtil$getCompanyForceUpdated$1(function1, chatManager$requestCompanyAndMenus$2));
        ApiRequestUtil.a(context, new Function1<GetMenus.ResponseValue, Unit>() { // from class: co.ujet.android.service.chat.ChatManager$requestCompanyAndMenus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "menusResponse");
                if (responseValue.b) {
                    boolean z = false;
                    Menu menu = responseValue.a[0];
                    Channel channelA = PreferredChannelUtil.a(menu.getChannels().a((Company) objectRef.element), Injection.m(context).f);
                    UseCaseHandler useCaseHandler3 = ApiRequestUtil.a;
                    Context context2 = context;
                    Intrinsics.checkNotNullExpressionValue(menu, "dapMenu");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(menu, "selectedMenu");
                    UseCaseHandler useCaseHandler4 = ApiRequestUtil.a;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    useCaseHandler4.b(new SaveSelectedMenu(Injection.k(context2)), new SaveSelectedMenu.RequestValues(menu.getId(), Injection.m(context2).c), new ApiRequestUtil$saveSelectedMenu$1(context2));
                    if (channelA != null) {
                        PreSessionSmartActionSetting preSessionSmartActionSettingB = menu.getSdkMenuSetting().b();
                        if (preSessionSmartActionSettingB != null ? preSessionSmartActionSettingB.a(menu, channelA) : false) {
                            SmartActionManager.b(preSessionSmartActionSettingB);
                            SmartActionManager.a(preSessionSmartActionSettingB);
                            if (preSessionSmartActionSettingB != null && preSessionSmartActionSettingB.e()) {
                                z = true;
                            }
                            SmartActionManager.o = z;
                            SmartActionManager.r = CommunicationType.Chat;
                            ChatManager.ChatStatusListener chatStatusListener = this.f;
                            if (chatStatusListener != null) {
                                chatStatusListener.a(menu.getId());
                            }
                        } else {
                            this.a(menu.getId());
                        }
                    } else {
                        ChatManager.ChatStatusListener chatStatusListener2 = this.f;
                        if (chatStatusListener2 != null) {
                            chatStatusListener2.e();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.service.chat.ChatManager$requestCompanyAndMenus$4
            {
                super(0);
            }

            public final Object invoke() {
                ChatManager.ChatStatusListener chatStatusListener = this.a.f;
                if (chatStatusListener != null) {
                    chatStatusListener.onError();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void a(final ChatManager chatManager) {
        Chat chat;
        Intrinsics.checkNotNullParameter(chatManager, "this$0");
        if (chatManager.b() && (chat = chatManager.j) != null) {
            int id = chat.getId();
            ApiManager apiManager = chatManager.a;
            ApiCallback<Chat> apiCallback = new ApiCallback<Chat>() { // from class: co.ujet.android.service.chat.ChatManager$schedulePollingIfAvailable$fetchChat$1$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    ChatManager chatManager2 = this.a;
                    chatManager2.c = false;
                    if (chatManager2.b()) {
                        this.a.d();
                    }
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    ChatManager chatManager2 = this.a;
                    chatManager2.c = false;
                    if (chatManager2.b()) {
                        Chat chat2 = (Chat) apiResponse.c;
                        if (apiResponse.a == 200 && chat2 != null) {
                            ChatManager.a(this.a, chat2);
                        }
                        this.a.d();
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "chats/{chatId}", HttpMethod.Get).a("chatId", Integer.valueOf(id)).a(), Chat.class, apiCallback);
            return;
        }
        chatManager.c = false;
    }

    public final void a(boolean z) {
        this.i = z;
    }

    public final void a(final PostSessionTransferStatus postSessionTransferStatus, final boolean z) {
        ChatStatusListener chatStatusListener;
        Intrinsics.checkNotNullParameter(postSessionTransferStatus, "postSessionTransferStatus");
        Chat chat = this.j;
        if (chat != null) {
            final int id = chat.getId();
            if (postSessionTransferStatus == PostSessionTransferStatus.InProgress && (chatStatusListener = this.f) != null) {
                chatStatusListener.a((Boolean) null);
            }
            this.a.a(id, (String) null, postSessionTransferStatus.a, new TaskCallback<Chat>() { // from class: co.ujet.android.service.chat.ChatManager$updatePostSessionTransferStatus$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    Logger.f("Failed to update post session transfer status for the chat %d", Integer.valueOf(id));
                    if (postSessionTransferStatus != PostSessionTransferStatus.InProgress || z) {
                        ChatManager.ChatStatusListener chatStatusListener2 = this.f;
                        if (chatStatusListener2 != null) {
                            chatStatusListener2.a(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    ChatManager chatManager = this;
                    Chat chat2 = chatManager.j;
                    if (chat2 != null) {
                        int id2 = chat2.getId();
                        chatManager.a.a(id2, "finished", (String) null, new ChatManager$sendChatEndRequest$1(chatManager, true, id2));
                    }
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(Chat chat2) {
                    ChatManager chatManager;
                    Chat chat3;
                    Chat chat4 = chat2;
                    Intrinsics.checkNotNullParameter(chat4, "finishedChat");
                    if (Intrinsics.areEqual(chat4.getPostSessionTransferStatus(), postSessionTransferStatus.a) || (chat3 = (chatManager = this).j) == null) {
                        return;
                    }
                    int id2 = chat3.getId();
                    chatManager.a.a(id2, "finished", (String) null, new ChatManager$sendChatEndRequest$1(chatManager, true, id2));
                }
            });
        }
    }
}
