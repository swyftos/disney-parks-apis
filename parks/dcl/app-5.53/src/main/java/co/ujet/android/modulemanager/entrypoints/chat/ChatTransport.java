package co.ujet.android.modulemanager.entrypoints.chat;

import co.ujet.android.modulemanager.entrypoints.chat.ChatMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0005H&J\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0002H&¨\u0006\u000f"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransport;", "T", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "", "connect", "", "disconnect", "getState", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportState;", "onTypingStarted", "onTypingStopped", "send", "chatMessage", "(Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;)V", "sendMessagePreview", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ChatTransport<T extends ChatMessage> {
    void connect();

    void disconnect();

    ChatTransportState getState();

    void onTypingStarted();

    void onTypingStopped();

    void send(T chatMessage);

    void sendMessagePreview(ChatMessage chatMessage);
}
