package co.ujet.android.modulemanager.entrypoints.chat;

import co.ujet.android.modulemanager.entrypoints.chat.ChatMessage;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultChatTransportFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0012*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0012B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/chat/DefaultChatTransport;", "T", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransport;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "(Lco/ujet/android/modulemanager/entrypoints/log/Logger;)V", "connect", "", "disconnect", "getState", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportState;", "onTypingStarted", "onTypingStopped", "send", "chatMessage", "(Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;)V", "sendMessagePreview", "Companion", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultChatTransport<T extends ChatMessage> implements ChatTransport<T> {
    private static final String LOG_MESSAGE = "This is a placeholder in case of a missing chat transport dependency";
    private final Logger logger;

    public DefaultChatTransport(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void connect() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public ChatTransportState getState() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
        return ChatTransportState.DISCONNECTED;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void send(T chatMessage) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void onTypingStarted() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void onTypingStopped() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void sendMessagePreview(ChatMessage chatMessage) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void disconnect() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }
}
