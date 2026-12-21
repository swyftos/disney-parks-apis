package com.go.disney.disneycruise.onboard.eservices.ui.vo;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceTakeover implements Serializable {
    private final String body;
    private final String cta;
    private final String imgUrl;
    private final String title;

    public RoomServiceTakeover(String str, String str2, String str3, String str4) {
        this.imgUrl = str;
        this.title = str2;
        this.body = str3;
        this.cta = str4;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getBody() {
        return this.body;
    }

    public String getCta() {
        return this.cta;
    }
}
