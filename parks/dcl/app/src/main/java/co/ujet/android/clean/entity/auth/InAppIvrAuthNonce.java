package co.ujet.android.clean.entity.auth;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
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
