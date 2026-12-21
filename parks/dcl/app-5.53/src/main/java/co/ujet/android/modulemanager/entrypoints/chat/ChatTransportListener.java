package co.ujet.android.modulemanager.entrypoints.chat;

import co.ujet.android.modulemanager.entrypoints.chat.ChatMessage;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatTransportListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J0\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u001b"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportListener;", "T", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "", "onMemberJoined", "", "identity", "", "onMemberLeft", "onMessageReceived", "id", "body", "authorIdentity", "date", "Ljava/util/Date;", "messageIndex", "", "onMessageSendFailed", "message", "(Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;)V", "onMessageSent", "chatMessage", "onTransportStateChanged", "state", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportState;", "onTypingEnded", "onTypingStarted", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ChatTransportListener<T extends ChatMessage> {
    void onMemberJoined(String identity);

    void onMemberLeft(String identity);

    void onMessageReceived(String id, String body, String authorIdentity, Date date, long messageIndex);

    void onMessageSendFailed(T message);

    void onMessageSent(T chatMessage);

    void onTransportStateChanged(ChatTransportState state);

    void onTypingEnded(String identity);

    void onTypingStarted(String identity);
}
