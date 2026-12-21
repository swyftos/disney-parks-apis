package co.ujet.android.clean.data.email;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.email.EmailRepository;
import co.ujet.android.clean.entity.email.EmailResponse;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.libs.logger.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EmailRepositoryImpl implements EmailRepository {
    public static EmailRepositoryImpl b;
    public final ApiClient a;

    public EmailRepositoryImpl(ApiManager apiManager) {
        this.a = apiManager;
    }

    @Override // co.ujet.android.clean.domain.email.EmailRepository
    public final void a(HashMap map, MediaFile[] mediaFileArr, String str, final LoadDataCallback loadDataCallback) {
        this.a.a(map, mediaFileArr, str, new ApiCallback<EmailResponse>() { // from class: co.ujet.android.clean.data.email.EmailRepositoryImpl.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Logger.a(th, "Failed to get Send Email Response", new Object[0]);
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                int i = apiResponse.a;
                if (i != 200) {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i), apiResponse.d);
                    loadDataCallback.a();
                    return;
                }
                EmailResponse emailResponse = (EmailResponse) apiResponse.c;
                LoadDataCallback loadDataCallback2 = loadDataCallback;
                if (emailResponse != null) {
                    loadDataCallback2.a(emailResponse);
                } else {
                    loadDataCallback2.a();
                }
            }
        });
    }
}
