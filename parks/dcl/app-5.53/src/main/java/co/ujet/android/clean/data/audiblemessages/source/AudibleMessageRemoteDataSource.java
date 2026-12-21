package co.ujet.android.clean.data.audiblemessages.source;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.clean.entity.audiblemessages.QueueLevelAudibleMessages;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AudibleMessageRemoteDataSource implements AudibleMessageDataSource {
    public static WeakReference b;
    public final ApiClient a;

    public AudibleMessageRemoteDataSource(ApiManager apiManager) {
        this.a = apiManager;
    }

    @Override // co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource
    public final void a(String str, final LoadDataCallback loadDataCallback) {
        this.a.a(str, new ApiCallback<AudibleMessages>() { // from class: co.ujet.android.clean.data.audiblemessages.source.AudibleMessageRemoteDataSource.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                AudibleMessages audibleMessages = (AudibleMessages) apiResponse.c;
                LoadDataCallback loadDataCallback2 = loadDataCallback;
                if (audibleMessages != null) {
                    loadDataCallback2.a(audibleMessages);
                } else {
                    loadDataCallback2.a();
                }
            }
        });
    }

    @Override // co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource
    public final void a(String str, AudibleMessages audibleMessages) {
    }

    @Override // co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource
    public final void a(String str, int i, final LoadDataCallback loadDataCallback) {
        this.a.a(str, i, new ApiCallback<QueueLevelAudibleMessages>() { // from class: co.ujet.android.clean.data.audiblemessages.source.AudibleMessageRemoteDataSource.2
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                QueueLevelAudibleMessages queueLevelAudibleMessages = (QueueLevelAudibleMessages) apiResponse.c;
                LoadDataCallback loadDataCallback2 = loadDataCallback;
                if (queueLevelAudibleMessages != null) {
                    loadDataCallback2.a(queueLevelAudibleMessages);
                } else {
                    loadDataCallback2.a();
                }
            }
        });
    }
}
