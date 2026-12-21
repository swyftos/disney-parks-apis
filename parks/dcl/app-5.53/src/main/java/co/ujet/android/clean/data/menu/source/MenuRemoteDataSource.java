package co.ujet.android.clean.data.menu.source;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpHeaders;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.data.menu.MenuDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuRoot;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MenuRemoteDataSource implements MenuDataSource {
    public static WeakReference b;
    public final ApiClient a;

    public MenuRemoteDataSource(ApiManager apiManager) {
        this.a = apiManager;
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(int i, String str) {
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(String str) {
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(String str, MenuRoot menuRoot, String str2) {
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final int b(String str) {
        return 0;
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(String str, String str2, final LoadDataCallback loadDataCallback) {
        this.a.a(str2, str, new ApiCallback<Menu[]>() { // from class: co.ujet.android.clean.data.menu.source.MenuRemoteDataSource.1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                if (apiResponse.a != 200) {
                    loadDataCallback.a();
                    return;
                }
                Menu[] menuArr = (Menu[]) apiResponse.c;
                HttpHeaders httpHeaders = apiResponse.e;
                if (httpHeaders == null) {
                    httpHeaders = new HttpHeaders();
                }
                Intrinsics.checkNotNullParameter("Ujet-Direct-Access", "key");
                String strB = httpHeaders.b("Ujet-Direct-Access");
                loadDataCallback.a(new MenuRoot(menuArr, strB != null && Boolean.parseBoolean(strB)));
            }
        });
    }
}
