package co.ujet.android.clean.entity.menu;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class MenuRoot {

    @SerializedName("dap")
    private boolean isDirectAccess;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MENUS)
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
