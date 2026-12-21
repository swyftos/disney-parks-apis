package co.ujet.android.clean.data.menu.source;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import co.ujet.android.clean.data.menu.MenuDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.menu.MenuRoot;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MenuLocalDataSource implements MenuDataSource {
    public static WeakReference d;
    public final Serializer a;
    public final SharedPreferences b;
    public final SharedPreferences c;

    public MenuLocalDataSource(Context context, Uson uson) {
        this.b = context.getSharedPreferences("co.ujet.android.data.menu", 0);
        this.c = context.getSharedPreferences("co.ujet.android.data.dap_menu", 0);
        this.a = uson;
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(String str) {
        String string = this.c.getString("key", "");
        if (TextUtils.isEmpty(str) || !str.equals(string)) {
            return;
        }
        this.c.edit().clear().apply();
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final int b(String str) {
        return (TextUtils.isEmpty(str) ? this.b : this.c).getInt("selected_menu_id", 0);
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(String str, String str2, LoadDataCallback loadDataCallback) {
        if (TextUtils.isEmpty(str2)) {
            SharedPreferences sharedPreferences = this.b;
            if (!sharedPreferences.getString("lang", "").equals(str)) {
                loadDataCallback.a();
                return;
            }
            MenuRoot menuRoot = (MenuRoot) this.a.deserialize(sharedPreferences.getString("menu_root", null), MenuRoot.class);
            if (menuRoot != null) {
                loadDataCallback.a(menuRoot);
                return;
            } else {
                loadDataCallback.a();
                return;
            }
        }
        SharedPreferences sharedPreferences2 = this.c;
        String string = sharedPreferences2.getString("lang", "");
        String string2 = sharedPreferences2.getString("key", "");
        if (!string.equals(str) || !string2.equals(str2)) {
            loadDataCallback.a();
            return;
        }
        MenuRoot menuRoot2 = (MenuRoot) this.a.deserialize(sharedPreferences2.getString("menu_root", null), MenuRoot.class);
        if (menuRoot2 != null) {
            loadDataCallback.a(menuRoot2);
        } else {
            loadDataCallback.a();
        }
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(String str, MenuRoot menuRoot, String str2) {
        String strSerialize = this.a.serialize(menuRoot, MenuRoot.class);
        (TextUtils.isEmpty(str2) ? this.b.edit().putString("menu_root", strSerialize).putString("lang", str) : this.c.edit().putString("menu_root", strSerialize).putString("lang", str).putString("key", str2)).apply();
    }

    @Override // co.ujet.android.clean.data.menu.MenuDataSource
    public final void a(int i, String str) {
        (TextUtils.isEmpty(str) ? this.b : this.c).edit().putInt("selected_menu_id", i).apply();
    }
}
