package co.ujet.android.modulemanager.entrypoints.chat;

import android.content.Context;
import co.ujet.android.modulemanager.common.chat.ChatAccessTokenFetcher;
import co.ujet.android.modulemanager.common.chat.TaskVaMessageFetcher;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultChatTransportFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JX\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\u0019"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/chat/DefaultChatTransportFactory;", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportFactory;", "()V", "transportType", "", "getTransportType", "()Ljava/lang/String;", "transportVersion", "getTransportVersion", "createChatTransport", "Lco/ujet/android/modulemanager/entrypoints/chat/DefaultChatTransport;", "T", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "context", "Landroid/content/Context;", "channelId", "region", "chatTransportListener", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportListener;", "chatAccessTokenFetcher", "Lco/ujet/android/modulemanager/common/chat/ChatAccessTokenFetcher;", "taskVaMessageFetcher", "Lco/ujet/android/modulemanager/common/chat/TaskVaMessageFetcher;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultChatTransportFactory implements ChatTransportFactory {
    public static final DefaultChatTransportFactory INSTANCE = new DefaultChatTransportFactory();
    private static final String transportType = "default_chat";
    private static final String transportVersion = "N/A";

    private DefaultChatTransportFactory() {
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory
    public String getTransportType() {
        return transportType;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory
    public String getTransportVersion() {
        return transportVersion;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory
    public <T extends ChatMessage> DefaultChatTransport<T> createChatTransport(Context context, String channelId, String region, ChatTransportListener<T> chatTransportListener, ChatAccessTokenFetcher chatAccessTokenFetcher, TaskVaMessageFetcher taskVaMessageFetcher, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(chatTransportListener, "chatTransportListener");
        Intrinsics.checkNotNullParameter(chatAccessTokenFetcher, "chatAccessTokenFetcher");
        Intrinsics.checkNotNullParameter(taskVaMessageFetcher, "taskVaMessageFetcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new DefaultChatTransport<>(logger);
    }
}
