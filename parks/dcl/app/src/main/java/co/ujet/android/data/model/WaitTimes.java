package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class WaitTimes {

    @SerializedName("chat")
    private int chat;

    @SerializedName("menu_id")
    private int menuId;

    @SerializedName("voice_call")
    private int voiceCall;

    public final int a() {
        return this.chat;
    }

    public final int b() {
        return this.voiceCall;
    }
}
