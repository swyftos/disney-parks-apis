package co.ujet.android.clean.data.menu;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.menu.MenuRoot;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface MenuDataSource {
    void a(int i, String str);

    void a(String str);

    void a(String str, MenuRoot menuRoot, String str2);

    void a(String str, String str2, LoadDataCallback loadDataCallback);

    int b(String str);
}
