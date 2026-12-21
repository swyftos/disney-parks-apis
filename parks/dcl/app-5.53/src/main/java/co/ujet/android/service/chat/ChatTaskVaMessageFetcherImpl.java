package co.ujet.android.service.chat;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.common.chat.TaskVaMessageFetcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/chat/ChatTaskVaMessageFetcherImpl;", "Lco/ujet/android/modulemanager/common/chat/TaskVaMessageFetcher;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatTaskVaMessageFetcherImpl implements TaskVaMessageFetcher {
    public final ApiManager a;
    public final int b;

    public ChatTaskVaMessageFetcherImpl(ApiManager apiManager, int i) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.a = apiManager;
        this.b = i;
    }

    @Override // co.ujet.android.modulemanager.common.chat.TaskVaMessageFetcher
    public final void fetch(final int i, final Function1 function1, final Function0 function0) {
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(function0, "onFailure");
        ApiManager apiManager = this.a;
        int i2 = this.b;
        ApiCallback<String> apiCallback = new ApiCallback<String>() { // from class: co.ujet.android.service.chat.ChatTaskVaMessageFetcherImpl.fetch.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                function0.invoke();
                Logger.c("Failed to fetch chat message : " + th.getStackTrace(), new Object[0]);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                String str = (String) apiResponse.getC();
                if (str != null && !StringsKt.isBlank(str)) {
                    function1.invoke(str);
                    return;
                }
                function0.invoke();
                Logger.d("Got empty VA message for message id " + i, new Object[0]);
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "chats/{chatId}/task_va_messages/{messageId}", HttpMethod.Get).a("chatId", Integer.valueOf(i2)).a("messageId", Integer.valueOf(i)).a(), String.class, apiCallback);
    }
}
