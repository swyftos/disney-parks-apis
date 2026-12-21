package co.ujet.android.service;

import co.ujet.android.app.chat.ChatListener;
import co.ujet.android.app.chat.TransferState;
import co.ujet.android.app.chat.data.ChatMessageChangeListener;
import co.ujet.android.commons.domain.chat.message.ChatDismissedChatMessage;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.domain.chat.message.ChatMessageContent;
import co.ujet.android.commons.domain.chat.message.ChatMessageStatus;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.FormCompleteEventChatMessage;
import co.ujet.android.commons.domain.chat.message.GreetingChatMessage;
import co.ujet.android.commons.domain.chat.message.NotificationMessage;
import co.ujet.android.commons.domain.chat.message.VideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.chat.ChatMessageParser;
import co.ujet.android.data.model.Chat;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportState;
import co.ujet.android.service.chat.ChatHistoryManager;
import co.ujet.android.service.chat.ChatManager;
import co.ujet.android.service.chat.ChatMessageManager;
import co.ujet.android.service.common.AgentManager;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/UjetChatService$chatTransportListener$1", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportListener;", "Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nUjetChatService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetChatService.kt\nco/ujet/android/service/UjetChatService$chatTransportListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1075:1\n1872#2,2:1076\n1874#2:1079\n1#3:1078\n*S KotlinDebug\n*F\n+ 1 UjetChatService.kt\nco/ujet/android/service/UjetChatService$chatTransportListener$1\n*L\n610#1:1076,2\n610#1:1079\n*E\n"})
public final class UjetChatService$chatTransportListener$1 implements ChatTransportListener<SendableChatMessage> {
    public String a;
    public final /* synthetic */ UjetChatService b;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ChatTransportState.values().length];
            try {
                iArr[ChatTransportState.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatTransportState.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatTransportState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public UjetChatService$chatTransportListener$1(UjetChatService ujetChatService) {
        this.b = ujetChatService;
    }

    public final void a(List list) {
        TransferState transferState;
        ChatListener chatListener;
        Chat chat;
        if (list == null) {
            Logger.d("Can't parse chat message", new Object[0]);
            return;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(list);
        final UjetChatService ujetChatService = this.b;
        int i = 0;
        for (Object obj : listFilterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ChatMessage chatMessage = (ChatMessage) obj;
            if (chatMessage.getGroupMessageId() == null) {
                chatMessage.assignSubIndex(i);
            }
            boolean z = UjetChatService.J;
            ujetChatService.getClass();
            boolean z2 = chatMessage instanceof ChatDismissedChatMessage;
            if (z2) {
                ChatManager chatManager = ujetChatService.k;
                Chat chat2 = chatManager != null ? chatManager.j : null;
                ChatListener chatListener2 = ujetChatService.w;
                if (chat2 != null && chatListener2 != null) {
                    chat2.a(((ChatDismissedChatMessage) chatMessage).getStatus());
                    chatListener2.c(chat2, ujetChatService.g.a(chat2));
                }
                Logger.b("ChatDismissed message received. Refreshing full chat status", new Object[0]);
                ChatManager chatManager2 = ujetChatService.k;
                if (chatManager2 != null) {
                    chatManager2.c();
                }
            }
            String str = this.a;
            if (str != null) {
                if (((chatMessage instanceof NotificationMessage) && Intrinsics.areEqual(str, ((NotificationMessage) chatMessage).getMemberIdentity())) || z2 || (chatMessage instanceof FormCompleteEventChatMessage)) {
                    Logger.a("Ignoring chat message", new Object[0]);
                } else {
                    if (chatMessage instanceof ChatEndedMessage) {
                        ((ChatEndedMessage) chatMessage).setDownloadTranscriptButtonVisible(ujetChatService.s && ujetChatService.t);
                    }
                    boolean z3 = chatMessage instanceof VirtualAgentChatMessage;
                    if (z3) {
                        VirtualAgentChatMessage virtualAgentChatMessage = (VirtualAgentChatMessage) chatMessage;
                        if (!Intrinsics.areEqual(ujetChatService.y, virtualAgentChatMessage.getVirtualAgent())) {
                            ChatManager chatManager3 = ujetChatService.k;
                            if (chatManager3 != null && (chat = chatManager3.j) != null) {
                                int iG = chat.g();
                                ChatManager chatManager4 = ujetChatService.k;
                                if (chatManager4 != null) {
                                    Chat chat3 = chatManager4.j;
                                    chatManager4.a(iG, chat3 != null ? chat3.getLanguage() : null);
                                }
                            }
                            ujetChatService.y = virtualAgentChatMessage.getVirtualAgent();
                        }
                    }
                    if (SmartActionManager.s && ((chatMessage instanceof GreetingChatMessage) || z3)) {
                        ChatMessageManager chatMessageManager = ujetChatService.h;
                        Date timestamp = chatMessage.getTimestamp();
                        chatMessageManager.getClass();
                        Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(timestamp);
                        calendar.add(14, 1);
                        ArrayList arrayList = chatMessageManager.a;
                        ArrayList<ChatMessage> arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            ChatMessage chatMessage2 = (ChatMessage) obj2;
                            if ((chatMessage2 instanceof EndUserPhotoChatMessage) || (chatMessage2 instanceof VideoChatMessage) || (chatMessage2 instanceof EndUserChatMessage)) {
                                arrayList2.add(obj2);
                            }
                        }
                        for (ChatMessage chatMessage3 : arrayList2) {
                            Date time = calendar.getTime();
                            Intrinsics.checkNotNullExpressionValue(time, "calendar.time");
                            chatMessage3.setTimestamp(time);
                            chatMessage3.setLocalTimestamp(null);
                        }
                        ChatMessageChangeListener chatMessageChangeListener = chatMessageManager.e;
                        if (chatMessageChangeListener != null) {
                            chatMessageChangeListener.b();
                        }
                        SmartActionManager.s = false;
                    }
                    ChatMessageParser chatMessageParser = ujetChatService.n;
                    if (chatMessageParser != null && (transferState = chatMessageParser.i) != null && transferState != TransferState.NONE && (chatListener = ujetChatService.w) != null) {
                        chatListener.a(transferState);
                    }
                    ChatHistoryManager chatHistoryManager = ujetChatService.l;
                    if (chatHistoryManager != null && chatHistoryManager.f) {
                        if (chatMessage instanceof GreetingChatMessage) {
                            chatMessage.setLocalId(ujetChatService.i.a.incrementAndGet());
                        }
                        if (!z3) {
                            ujetChatService.a(chatMessage);
                        } else if (ujetChatService.u) {
                            ChatListener chatListener3 = ujetChatService.w;
                            if (chatListener3 != null) {
                                chatListener3.k();
                            }
                            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.service.UjetChatService$chatTransportListener$1$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    UjetChatService$chatTransportListener$1.a(ujetChatService, chatMessage);
                                }
                            }, 1000L);
                        } else {
                            ujetChatService.u = true;
                            ujetChatService.a(chatMessage);
                        }
                    } else if (chatHistoryManager != null) {
                        chatHistoryManager.g = chatMessage;
                    }
                }
            }
            i = i2;
        }
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onMemberJoined(String str) {
        Intrinsics.checkNotNullParameter(str, "identity");
        ChatManager chatManager = this.b.k;
        if (chatManager != null) {
            chatManager.c();
        }
        AgentManager agentManager = this.b.g;
        agentManager.getClass();
        Intrinsics.checkNotNullParameter(str, "identity");
        agentManager.b.put(str, 1);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onMemberLeft(String str) {
        Intrinsics.checkNotNullParameter(str, "identity");
        ChatManager chatManager = this.b.k;
        if (chatManager != null) {
            chatManager.c();
        }
        this.b.g.a(str);
    }

    /* JADX WARN: Code duplicated, block: B:120:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    /* JADX WARN: Code duplicated, block: B:95:0x0171  */
    /* JADX WARN: Code duplicated, block: B:9:0x0055  */
    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onMessageReceived(String str, String str2, String str3, Date date, long j) {
        List listA;
        String type;
        long j2;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "body");
        Intrinsics.checkNotNullParameter(str3, "authorIdentity");
        Intrinsics.checkNotNullParameter(date, "date");
        ChatMessageParser chatMessageParser = this.b.n;
        String str4 = "photo";
        if (chatMessageParser == null) {
            str4 = "photo";
            listA = null;
        } else {
            String str5 = this.a;
            if (str5 == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(str, "sid");
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "senderIdentity");
            Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(str5, "endUserIdentity");
            ChatMessageContent chatMessageContent = (ChatMessageContent) chatMessageParser.b.deserialize(str2, ChatMessageContent.class);
            if (chatMessageContent == null) {
                str4 = "photo";
                listA = null;
            } else {
                Integer groupMessageId = chatMessageContent.getGroupMessageId();
                if (ChatMessageParser.a(str3, str5)) {
                    String type2 = chatMessageContent.getType();
                    if (Intrinsics.areEqual(type2, "photo") || Intrinsics.areEqual(type2, "video")) {
                        int i = chatMessageParser.p;
                        if (groupMessageId == null || i != groupMessageId.intValue()) {
                            chatMessageParser.l = 0;
                            chatMessageParser.n = 0;
                            chatMessageParser.m = 0;
                            chatMessageParser.o = 0;
                        }
                        if (Intrinsics.areEqual(type2, "photo")) {
                            chatMessageParser.m++;
                        } else if (Intrinsics.areEqual(type2, "video")) {
                            chatMessageParser.o++;
                        }
                    } else {
                        int i2 = chatMessageParser.p;
                        if (groupMessageId == null || i2 != groupMessageId.intValue()) {
                            chatMessageParser.l = 0;
                            chatMessageParser.n = 0;
                            chatMessageParser.m = 0;
                            chatMessageParser.o = 0;
                        }
                    }
                } else {
                    chatMessageParser.l = 0;
                    chatMessageParser.n = 0;
                    chatMessageParser.m = 0;
                    chatMessageParser.o = 0;
                }
                if (ChatMessageParser.a(str3, str5)) {
                    String type3 = chatMessageContent.getType();
                    if (type3 != null) {
                        switch (type3) {
                            case "text":
                            case "audio":
                            case "image":
                            case "photo":
                            case "video":
                            case "markdown":
                            case "document":
                                j2 = (groupMessageId != null || chatMessageParser.p != groupMessageId.intValue()) ? j : chatMessageParser.q;
                                break;
                            default:
                                j2 = j;
                                break;
                        }
                    } else {
                        j2 = j;
                    }
                    int i3 = chatMessageParser.p;
                    if (groupMessageId == null || i3 != groupMessageId.intValue()) {
                        chatMessageParser.q = j;
                    }
                    chatMessageParser.p = groupMessageId != null ? groupMessageId.intValue() : -1;
                } else {
                    str4 = "photo";
                    chatMessageParser.p = -1;
                    chatMessageParser.q = -1L;
                    j2 = j;
                }
                chatMessageParser.k = false;
                listA = chatMessageParser.a(str, chatMessageContent, str3, date, j2, str5, null);
            }
        }
        ChatMessageParser chatMessageParser2 = this.b.n;
        if (chatMessageParser2 != null) {
            Intrinsics.checkNotNullParameter(str2, "message");
            ChatMessageContent chatMessageContent2 = (ChatMessageContent) chatMessageParser2.b.deserialize(str2, ChatMessageContent.class);
            if (chatMessageContent2 != null) {
                type = chatMessageContent2.getType();
            } else {
                type = null;
            }
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(this.b.n != null ? Boolean.valueOf(ChatMessageParser.a(str3, this.a)) : null, Boolean.TRUE) && (Intrinsics.areEqual(type, str4) || Intrinsics.areEqual(type, "video") || Intrinsics.areEqual(type, "document"))) {
            return;
        }
        a(listA);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onMessageSendFailed(co.ujet.android.modulemanager.entrypoints.chat.ChatMessage chatMessage) {
        SendableChatMessage sendableChatMessage = (SendableChatMessage) chatMessage;
        Intrinsics.checkNotNullParameter(sendableChatMessage, "message");
        sendableChatMessage.setMessageStatus(ChatMessageStatus.Failed);
        this.b.a(sendableChatMessage);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onMessageSent(co.ujet.android.modulemanager.entrypoints.chat.ChatMessage chatMessage) {
        SendableChatMessage sendableChatMessage = (SendableChatMessage) chatMessage;
        Intrinsics.checkNotNullParameter(sendableChatMessage, "chatMessage");
        if (sendableChatMessage instanceof FormCompleteEventChatMessage) {
            return;
        }
        if (sendableChatMessage.getMessageStatus() != ChatMessageStatus.Failed) {
            sendableChatMessage.setMessageStatus(ChatMessageStatus.Sent);
        }
        this.b.a(sendableChatMessage);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onTransportStateChanged(ChatTransportState chatTransportState) {
        Chat chat;
        Chat chat2;
        Intrinsics.checkNotNullParameter(chatTransportState, "state");
        int i = WhenMappings.a[chatTransportState.ordinal()];
        if (i == 1) {
            UjetChatService ujetChatService = this.b;
            ChatManager chatManager = ujetChatService.k;
            if (chatManager == null || (chat = chatManager.j) == null) {
                return;
            }
            ChatListener chatListener = ujetChatService.w;
            if (chatListener != null) {
                chatListener.e();
            }
            this.b.c(chat);
            ChatListener chatListener2 = this.b.w;
            if (chatListener2 != null) {
                chatListener2.c(true);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            this.b.a(true);
            return;
        }
        UjetChatService ujetChatService2 = this.b;
        ChatManager chatManager2 = ujetChatService2.k;
        if (chatManager2 == null || (chat2 = chatManager2.j) == null) {
            return;
        }
        ChatListener chatListener3 = ujetChatService2.w;
        if (chatListener3 != null) {
            chatListener3.c(false);
        }
        ChatListener chatListener4 = this.b.w;
        if (chatListener4 != null) {
            chatListener4.a(chat2);
        }
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onTypingEnded(String str) {
        ChatListener chatListener;
        Intrinsics.checkNotNullParameter(str, "identity");
        String str2 = this.a;
        if (str2 == null || Intrinsics.areEqual(str2, str) || (chatListener = this.b.w) == null) {
            return;
        }
        chatListener.j();
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener
    public final void onTypingStarted(String str) {
        ChatListener chatListener;
        Intrinsics.checkNotNullParameter(str, "identity");
        String str2 = this.a;
        if (str2 == null || Intrinsics.areEqual(str2, str) || (chatListener = this.b.w) == null) {
            return;
        }
        chatListener.k();
    }

    public static final void a(UjetChatService ujetChatService, ChatMessage chatMessage) {
        Intrinsics.checkNotNullParameter(ujetChatService, "this$0");
        Intrinsics.checkNotNullParameter(chatMessage, "$chatMessage");
        ChatListener chatListener = ujetChatService.w;
        if (chatListener != null) {
            chatListener.j();
        }
        ujetChatService.a(chatMessage);
    }
}
