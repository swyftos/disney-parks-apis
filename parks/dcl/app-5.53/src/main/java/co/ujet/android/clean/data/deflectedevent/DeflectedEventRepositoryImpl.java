package co.ujet.android.clean.data.deflectedevent;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.deflectedevent.DeflectedEventRepository;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.libs.logger.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class DeflectedEventRepositoryImpl implements DeflectedEventRepository {
    public static DeflectedEventRepositoryImpl b;
    public final ApiClient a;

    public DeflectedEventRepositoryImpl(ApiManager apiManager) {
        this.a = apiManager;
    }

    @Override // co.ujet.android.clean.domain.deflectedevent.DeflectedEventRepository
    public final void a(DeflectedEventRequest deflectedEventRequest, final LoadDataCallback loadDataCallback) {
        this.a.a(deflectedEventRequest, new ApiCallback<String>() { // from class: co.ujet.android.clean.data.deflectedevent.DeflectedEventRepositoryImpl.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Logger.a(th, "Failed to get Send Email Response", new Object[0]);
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                int i = apiResponse.a;
                if (i == 200) {
                    loadDataCallback.a(apiResponse.d);
                } else {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i), apiResponse.d);
                    loadDataCallback.a();
                }
            }
        });
    }
}
