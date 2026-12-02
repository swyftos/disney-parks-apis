package com.disney.wdpro.payments.models;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public class TokenizeRequest implements Serializable {
    private static final long serialVersionUID = 8966048283853184126L;
    private String pan;
    private CardTypeEnum type;

    public TokenizeRequest(String str, CardTypeEnum cardTypeEnum) {
        this.pan = str;
        this.type = cardTypeEnum;
    }
}
