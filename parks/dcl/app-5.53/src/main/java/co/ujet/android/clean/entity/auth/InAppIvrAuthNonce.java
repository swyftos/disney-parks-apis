package co.ujet.android.clean.entity.auth;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InAppIvrAuthNonce {

    @SerializedName("call_id")
    private Integer callId;

    @SerializedName("nonce")
    private String nonce;

    @Keep
    public InAppIvrAuthNonce() {
    }

    public InAppIvrAuthNonce(String str, Integer num) {
        this.nonce = str;
        this.callId = num;
    }
}
