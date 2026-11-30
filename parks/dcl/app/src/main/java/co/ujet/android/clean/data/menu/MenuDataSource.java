package co.ujet.android.clean.data.menu;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.menu.MenuRoot;

/* JADX INFO: loaded from: classes2.dex */
public interface MenuDataSource {
    void a(int i, String str);

    void a(String str);

    void a(String str, MenuRoot menuRoot, String str2);

    void a(String str, String str2, LoadDataCallback loadDataCallback);

    int b(String str);
}
