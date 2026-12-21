package co.ujet.android.modulemanager.entrypoints.chat;

import android.content.Context;
import co.ujet.android.modulemanager.common.chat.ChatAccessTokenFetcher;
import co.ujet.android.modulemanager.common.chat.TaskVaMessageFetcher;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatTransportFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JX\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\n0\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u0018"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportFactory;", "", "transportType", "", "getTransportType", "()Ljava/lang/String;", "transportVersion", "getTransportVersion", "createChatTransport", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransport;", "T", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "context", "Landroid/content/Context;", "channelId", "region", "chatTransportListener", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportListener;", "chatAccessTokenFetcher", "Lco/ujet/android/modulemanager/common/chat/ChatAccessTokenFetcher;", "taskVaMessageFetcher", "Lco/ujet/android/modulemanager/common/chat/TaskVaMessageFetcher;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ChatTransportFactory {
    <T extends ChatMessage> ChatTransport<T> createChatTransport(Context context, String channelId, String region, ChatTransportListener<T> chatTransportListener, ChatAccessTokenFetcher chatAccessTokenFetcher, TaskVaMessageFetcher taskVaMessageFetcher, Logger logger);

    String getTransportType();

    String getTransportVersion();
}
