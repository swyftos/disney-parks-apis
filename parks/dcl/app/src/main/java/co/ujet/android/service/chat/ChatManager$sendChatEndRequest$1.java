package co.ujet.android.service.chat;

import co.ujet.android.common.TaskCallback;
import co.ujet.android.data.constant.ChatStatus;
import co.ujet.android.data.model.Chat;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/chat/ChatManager$sendChatEndRequest$1", "Lco/ujet/android/common/TaskCallback;", "Lco/ujet/android/data/model/Chat;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatManager$sendChatEndRequest$1 implements TaskCallback<Chat> {
    public final /* synthetic */ ChatManager a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;

    public ChatManager$sendChatEndRequest$1(ChatManager chatManager, boolean z, int i) {
        this.a = chatManager;
        this.b = z;
        this.c = i;
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskFailure() {
        Logger.f("Failed to finish the chat %d", Integer.valueOf(this.c));
        ChatManager chatManager = this.a;
        chatManager.d = false;
        ChatManager.ChatStatusListener chatStatusListener = chatManager.f;
        if (chatStatusListener != null) {
            Chat chat = chatManager.j;
            if (chat == null) {
                return;
            } else {
                chatStatusListener.b(chat);
            }
        }
        chatManager.j = null;
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskSuccess(Chat chat) {
        Chat finishedChat = chat;
        Intrinsics.checkNotNullParameter(finishedChat, "finishedChat");
        ChatManager.a(this.a, finishedChat);
        if (this.b) {
            this.a.d = false;
            return;
        }
        if (finishedChat.t() == ChatStatus.Canceled || finishedChat.t() == ChatStatus.Failed || finishedChat.t() == ChatStatus.Finished) {
            ChatManager chatManager = this.a;
            chatManager.d = false;
            ChatManager.ChatStatusListener chatStatusListener = chatManager.f;
            if (chatStatusListener != null) {
                Chat chat2 = chatManager.j;
                if (chat2 == null) {
                    return;
                } else {
                    chatStatusListener.b(chat2);
                }
            }
            chatManager.j = null;
        }
    }
}
