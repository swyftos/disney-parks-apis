package co.ujet.android.clean.entity.menu;

import androidx.annotation.Keep;
import co.ujet.android.clean.entity.menu.setting.AfterHoursMenuSetting;
import co.ujet.android.clean.entity.menu.setting.SdkMenuSetting;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
