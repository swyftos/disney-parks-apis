package co.ujet.android.clean.entity.company;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class AfterHoursSetting {

    @SerializedName("enable_in_app")
    private boolean isEnabled;

    @Keep
    public AfterHoursSetting() {
    }

    public final boolean a() {
        return this.isEnabled;
    }
}
