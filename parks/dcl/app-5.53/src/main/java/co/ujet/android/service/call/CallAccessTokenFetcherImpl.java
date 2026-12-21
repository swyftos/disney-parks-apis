package co.ujet.android.service.call;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.response.VoipProviderToken;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.modulemanager.common.call.CallAccessTokenFetcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/CallAccessTokenFetcherImpl;", "Lco/ujet/android/modulemanager/common/call/CallAccessTokenFetcher;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallAccessTokenFetcherImpl implements CallAccessTokenFetcher {
    public final ApiManager a;
    public final int b;

    public CallAccessTokenFetcherImpl(ApiManager apiManager, int i) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.a = apiManager;
        this.b = i;
    }

    @Override // co.ujet.android.modulemanager.common.call.CallAccessTokenFetcher
    public final void fetch(String str, final Function1 function1, final Function0 function0) {
        Intrinsics.checkNotNullParameter(str, "providerType");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(function0, "onFailure");
        ApiManager apiManager = this.a;
        int i = this.b;
        TaskCallback<VoipProviderToken> taskCallback = new TaskCallback<VoipProviderToken>() { // from class: co.ujet.android.service.call.CallAccessTokenFetcherImpl.fetch.1
            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskFailure() {
                function0.invoke();
            }

            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskSuccess(VoipProviderToken voipProviderToken) {
                VoipProviderToken voipProviderToken2 = voipProviderToken;
                Intrinsics.checkNotNullParameter(voipProviderToken2, "voipProviderToken");
                function1.invoke(voipProviderToken2.getToken());
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(taskCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "calls/{callId}/tokens", HttpMethod.Post).a("callId", Integer.valueOf(i)).a(), VoipProviderToken.class, new TaskCallbackWrapper(taskCallback));
    }
}
