package co.ujet.android.clean.entity.menu;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class DeflectionToQueueSetting {

    @SerializedName("deflection_type")
    private String deflectionType;

    @SerializedName("menu_id")
    private int menuId;

    public final String a() {
        return this.deflectionType;
    }

    public final int b() {
        return this.menuId;
    }
}
