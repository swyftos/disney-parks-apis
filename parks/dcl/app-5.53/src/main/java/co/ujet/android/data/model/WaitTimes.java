package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
