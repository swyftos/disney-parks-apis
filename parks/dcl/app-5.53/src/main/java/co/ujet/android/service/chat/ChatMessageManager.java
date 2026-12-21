package co.ujet.android.service.chat;

import co.ujet.android.app.chat.data.ChatMessageChangeListener;
import co.ujet.android.app.chat.data.ChatMessageDataSource;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.domain.chat.message.ChatMessageStatus;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.MediaChatMessage;
import co.ujet.android.commons.domain.chat.message.TransferFailedMessage;
import co.ujet.android.commons.domain.chat.message.TransferStartedMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.libs.logger.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/chat/ChatMessageManager;", "Lco/ujet/android/app/chat/data/ChatMessageDataSource;", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatMessageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatMessageManager.kt\nco/ujet/android/service/chat/ChatMessageManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n295#2,2:275\n1863#2,2:277\n1863#2,2:279\n388#2,7:281\n808#2,11:288\n1863#2,2:299\n1755#2,3:301\n774#2:304\n865#2,2:305\n2642#2:307\n1#3:308\n*S KotlinDebug\n*F\n+ 1 ChatMessageManager.kt\nco/ujet/android/service/chat/ChatMessageManager\n*L\n57#1:275,2\n68#1:277,2\n82#1:279,2\n90#1:281,7\n162#1:288,11\n162#1:299,2\n222#1:301,3\n265#1:304\n265#1:305,2\n267#1:307\n267#1:308\n*E\n"})
public final class ChatMessageManager implements ChatMessageDataSource {
    public final ArrayList a = new ArrayList();
    public final TreeSet b = new TreeSet();
    public boolean c;
    public boolean d;
    public ChatMessageChangeListener e;
    public int f;
    public int g;

    public final void a(ChatMessage chatMessage) {
        boolean z;
        ArrayList arrayList = this.a;
        if (arrayList != null && arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ChatMessage chatMessage2 = (ChatMessage) it.next();
            if (chatMessage2.getMessageSubIndex() != null && Intrinsics.areEqual(chatMessage2.getMessageSubIndex(), chatMessage.getMessageSubIndex())) {
                z = true;
                break;
            }
        }
        if ((chatMessage instanceof HumanAgentPhotoChatMessage) || (chatMessage instanceof HumanAgentVideoChatMessage) || (chatMessage instanceof HumanAgentDocumentChatMessage) || !z) {
            this.a.add(chatMessage);
            CollectionsKt.sort(this.a);
        }
    }

    public final MediaChatMessage b(int i) {
        Integer localId;
        int size = this.a.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                Object obj = this.a.get(size);
                MediaChatMessage mediaChatMessage = obj instanceof MediaChatMessage ? (MediaChatMessage) obj : null;
                if (mediaChatMessage != null && (localId = mediaChatMessage.getMediaFile().getLocalId()) != null && localId.intValue() == i) {
                    return mediaChatMessage;
                }
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        return null;
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageDataSource
    public final int getCount() {
        return this.a.size();
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageDataSource
    public final void s() {
        this.a.clear();
        ChatMessageChangeListener chatMessageChangeListener = this.e;
        if (chatMessageChangeListener != null) {
            chatMessageChangeListener.b();
        }
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageDataSource
    public final ChatMessage a(int i) {
        return (ChatMessage) CollectionsKt.getOrNull(this.a, i);
    }

    public final void a(final ChatMessage chatMessage, final boolean z) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        MainLooper.post(new Runnable() { // from class: co.ujet.android.service.chat.ChatMessageManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessageManager.a(this.f$0, chatMessage, z);
            }
        });
    }

    public static final void a(ChatMessageManager chatMessageManager, ChatMessage chatMessage, boolean z) {
        ChatMessage chatMessage2;
        Intrinsics.checkNotNullParameter(chatMessageManager, "this$0");
        Intrinsics.checkNotNullParameter(chatMessage, "$chatMessage");
        chatMessageManager.getClass();
        if (chatMessage instanceof TransferFailedMessage) {
            int size = chatMessageManager.a.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    if (chatMessageManager.a.get(size) instanceof TransferStartedMessage) {
                        chatMessageManager.a.remove(size);
                        break;
                    } else if (i < 0) {
                        break;
                    } else {
                        size = i;
                    }
                }
            }
        } else if (chatMessage instanceof ChatEndedMessage) {
            if (!chatMessageManager.d && !z) {
                chatMessageManager.a(chatMessage);
                chatMessageManager.d = true;
            }
        } else if (chatMessage instanceof HumanAgentChatMessage) {
            chatMessageManager.a(chatMessage);
            chatMessageManager.g++;
        } else if (chatMessage.getLocalId() != 0) {
            int size2 = chatMessageManager.a.size() - 1;
            if (size2 < 0) {
                chatMessage2 = null;
                break;
            }
            while (true) {
                int i2 = size2 - 1;
                Object obj = chatMessageManager.a.get(size2);
                Intrinsics.checkNotNullExpressionValue(obj, "chatMessages[index]");
                chatMessage2 = (ChatMessage) obj;
                if (chatMessage2.getLocalId() == chatMessage.getLocalId()) {
                    break;
                }
                if (i2 < 0) {
                    chatMessage2 = null;
                    break;
                }
                size2 = i2;
            }
            if (chatMessage2 == null || chatMessage2.getLocalId() == 0) {
                chatMessageManager.a(chatMessage);
                if (chatMessage instanceof EndUserChatMessage) {
                    chatMessageManager.f++;
                } else if (chatMessage instanceof HumanAgentChatMessage) {
                    chatMessageManager.g++;
                }
            } else if (chatMessage2.getMessageStatus() == ChatMessageStatus.Sending) {
                chatMessage2.setMessageStatus(chatMessage.getMessageStatus());
                if (chatMessage.getMessageIndex() != null) {
                    chatMessage2.setMessageIndex(chatMessage.getMessageIndex());
                }
                chatMessage2.setTimestamp(chatMessage.getTimestamp());
                Logger.e("Updated original chat message status: %d %s", Integer.valueOf(chatMessage2.getLocalId()), chatMessage2.getMessageStatus());
            } else if (chatMessage2.getMessageStatus() == ChatMessageStatus.Resent || chatMessage2.getMessageStatus() == ChatMessageStatus.Failed) {
                chatMessageManager.a.remove(chatMessage2);
                chatMessageManager.a(chatMessage);
            } else {
                Logger.b("Ignore message because already sent: %d", Integer.valueOf(chatMessage2.getLocalId()));
            }
            if (chatMessage instanceof EndUserChatMessage) {
                ArrayList arrayList = chatMessageManager.a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof VirtualAgentQuickReplyChatMessage) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((VirtualAgentQuickReplyChatMessage) it.next()).setQuickReplyButtonsVisible(false);
                }
            }
        } else {
            chatMessageManager.a(chatMessage);
            if (chatMessage instanceof EndUserChatMessage) {
                chatMessageManager.f++;
            }
        }
        ChatMessageChangeListener chatMessageChangeListener = chatMessageManager.e;
        if (chatMessageChangeListener != null) {
            chatMessageChangeListener.b();
        }
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageDataSource
    public final void a(ChatMessageChangeListener chatMessageChangeListener) {
        this.e = chatMessageChangeListener;
    }

    public final void a(final ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "chatHistoryMessages");
        MainLooper.post(new Runnable() { // from class: co.ujet.android.service.chat.ChatMessageManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessageManager.a(this.f$0, arrayList);
            }
        });
    }

    public static final void a(ChatMessageManager chatMessageManager, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(chatMessageManager, "this$0");
        Intrinsics.checkNotNullParameter(arrayList, "$chatHistoryMessages");
        chatMessageManager.a.addAll(arrayList);
        CollectionsKt.sort(chatMessageManager.a);
        ChatMessageChangeListener chatMessageChangeListener = chatMessageManager.e;
        if (chatMessageChangeListener != null) {
            chatMessageChangeListener.a(arrayList.size());
        }
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageDataSource
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getC() {
        return this.c;
    }
}
