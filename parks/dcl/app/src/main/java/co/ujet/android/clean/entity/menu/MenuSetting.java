package co.ujet.android.clean.entity.menu;

import androidx.annotation.Keep;
import co.ujet.android.clean.entity.menu.setting.AfterHoursMenuSetting;
import co.ujet.android.clean.entity.menu.setting.SdkMenuSetting;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class MenuSetting {

    @SerializedName("after_hours")
    private AfterHoursMenuSetting afterHoursMenuSetting;

    @SerializedName("sdk")
    private SdkMenuSetting sdkMenuSetting;

    @Keep
    public MenuSetting() {
    }

    public final AfterHoursMenuSetting a() {
        return this.afterHoursMenuSetting;
    }

    public final SdkMenuSetting b() {
        return this.sdkMenuSetting;
    }
}
