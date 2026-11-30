package co.ujet.android.service.chat;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.ChatCreateTokenRequest;
import co.ujet.android.api.response.ChatToken;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.common.chat.ChatAccessTokenFetcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/chat/ChatAccessTokenFetcherImpl;", "Lco/ujet/android/modulemanager/common/chat/ChatAccessTokenFetcher;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatAccessTokenFetcherImpl implements ChatAccessTokenFetcher {
    public final ApiManager a;
    public final int b;
    public final LocalRepository c;
    public final Function1 d;

    public ChatAccessTokenFetcherImpl(ApiManager apiManager, int i, LocalRepository localRepository, Function1 userIdentityFetched) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(userIdentityFetched, "userIdentityFetched");
        this.a = apiManager;
        this.b = i;
        this.c = localRepository;
        this.d = userIdentityFetched;
    }

    @Override // co.ujet.android.modulemanager.common.chat.ChatAccessTokenFetcher
    public final void fetch(String providerType, final Function1 onSuccess, final Function0 onFailure) {
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        ApiManager apiManager = this.a;
        int i = this.b;
        ChatCreateTokenRequest chatCreateTokenRequest = new ChatCreateTokenRequest(this.c.getDevice().a(), providerType);
        ApiCallback<ChatToken> callback = new ApiCallback<ChatToken>() { // from class: co.ujet.android.service.chat.ChatAccessTokenFetcherImpl.fetch.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable throwable) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                onFailure.invoke();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse response) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                ChatToken chatToken = (ChatToken) response.c;
                int i2 = response.a;
                if (i2 != 200 || chatToken == null) {
                    Logger.f("Failed to refresh the access token with [%d] %s", Integer.valueOf(i2), response.d);
                    onFailure.invoke();
                } else if (chatToken.getToken() != null) {
                    if (chatToken.getIdentity() != null) {
                        this.d.invoke(chatToken.getIdentity());
                    } else {
                        Logger.f("Chat access token fetched with no identity", new Object[0]);
                    }
                    onSuccess.invoke(chatToken.getToken());
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(chatCreateTokenRequest, "chatCreateTokenRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "chats/{chatId}/tokens", HttpMethod.Post).a("chatId", Integer.valueOf(i));
        builderA.g = apiManager.b.serialize(chatCreateTokenRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        apiManager.c.a(builderA.a(), ChatToken.class, callback);
    }
}
