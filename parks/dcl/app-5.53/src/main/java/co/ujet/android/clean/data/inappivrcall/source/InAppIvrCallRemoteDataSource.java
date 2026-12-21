package co.ujet.android.clean.data.inappivrcall.source;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.libs.logger.Logger;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InAppIvrCallRemoteDataSource implements InAppIvrCallDataSource {
    public static WeakReference b;
    public final ApiClient a;

    public InAppIvrCallRemoteDataSource(ApiManager apiManager) {
        this.a = apiManager;
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final void a() {
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final void a(InAppIvrCallArgs inAppIvrCallArgs) {
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final InAppIvrCallArgs b() {
        return null;
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final void a(String str, String str2, int i, String str3, Map map, final LoadDataCallback loadDataCallback) {
        this.a.a(str, i, str2, str3, map, new ApiCallback<String>() { // from class: co.ujet.android.clean.data.inappivrcall.source.InAppIvrCallRemoteDataSource.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Logger.a(th, "Failed to inform InAppIvrCall", new Object[0]);
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                if (apiResponse.a == 200) {
                    loadDataCallback.a(apiResponse.d);
                } else {
                    loadDataCallback.a();
                }
            }
        });
    }
}
