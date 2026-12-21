package co.ujet.android.clean.entity.menu;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MenuRoot {

    @SerializedName("dap")
    private boolean isDirectAccess;

    @SerializedName("menus")
    private Menu[] menus;

    @Keep
    public MenuRoot() {
    }

    public final Menu[] a() {
        Menu[] menuArr = this.menus;
        return menuArr == null ? new Menu[0] : menuArr;
    }

    public final boolean b() {
        return this.isDirectAccess;
    }

    public MenuRoot(Menu[] menuArr, boolean z) {
        this.menus = menuArr;
        this.isDirectAccess = z;
    }
}
