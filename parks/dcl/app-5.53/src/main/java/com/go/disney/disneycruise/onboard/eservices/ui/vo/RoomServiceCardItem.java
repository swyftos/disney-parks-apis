package com.go.disney.disneycruise.onboard.eservices.ui.vo;

import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceCardItem implements RecyclerViewType {
    private final String callToAction;
    private final String imgUrl;
    private final String text;
    private final String title;
    private int viewType;

    public RoomServiceCardItem(String str, String str2, String str3, String str4) {
        this.title = str;
        this.imgUrl = str2;
        this.text = str3;
        this.callToAction = str4;
    }

    public String getTitle() {
        return this.title;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getText() {
        return this.text;
    }

    public String getCallToAction() {
        return this.callToAction;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }
}
