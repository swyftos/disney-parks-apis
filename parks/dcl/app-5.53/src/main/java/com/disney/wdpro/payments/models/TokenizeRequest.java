package com.disney.wdpro.payments.models;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class TokenizeRequest implements Serializable {
    private static final long serialVersionUID = 8966048283853184126L;
    private String pan;
    private CardTypeEnum type;

    public TokenizeRequest(String str, CardTypeEnum cardTypeEnum) {
        this.pan = str;
        this.type = cardTypeEnum;
    }
}
