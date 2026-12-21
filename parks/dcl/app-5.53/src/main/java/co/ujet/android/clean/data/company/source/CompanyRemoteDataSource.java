package co.ujet.android.clean.data.company.source;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.data.company.CompanyDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.libs.logger.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CompanyRemoteDataSource implements CompanyDataSource {
    public static WeakReference b;
    public final ApiClient a;

    public CompanyRemoteDataSource(ApiManager apiManager) {
        this.a = apiManager;
    }

    @Override // co.ujet.android.clean.data.company.CompanyDataSource
    public final void a(final LoadDataCallback loadDataCallback) {
        this.a.a(new ApiCallback<Company>() { // from class: co.ujet.android.clean.data.company.source.CompanyRemoteDataSource.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                loadDataCallback.a();
                Logger.a(th, "Failed to get the company from the server", new Object[0]);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                int i = apiResponse.a;
                if (i != 200) {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i), apiResponse.d);
                    loadDataCallback.a();
                    return;
                }
                Company company = (Company) apiResponse.c;
                LoadDataCallback loadDataCallback2 = loadDataCallback;
                if (company != null) {
                    loadDataCallback2.a(company);
                } else {
                    loadDataCallback2.a();
                }
            }
        });
    }

    @Override // co.ujet.android.clean.data.company.CompanyDataSource
    public final void a(Company company) {
    }
}
