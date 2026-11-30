package com.disney.wdpro.message_center.service.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MessageList {
    private List<BaseMessageModel> messages;
    private int pageIndex;
    private String swid;

    @SerializedName("timestamp")
    private String timeStamp;
    private int totalPages;

    public List<BaseMessageModel> getMessages() {
        return this.messages;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public String getSwid() {
        return this.swid;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public int getTotalPages() {
        return this.totalPages;
    }
}
