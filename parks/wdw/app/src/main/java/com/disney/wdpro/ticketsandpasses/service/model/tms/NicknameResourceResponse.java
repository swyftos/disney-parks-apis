package com.disney.wdpro.ticketsandpasses.service.model.tms;

import java.io.Serializable;

/* JADX INFO: loaded from: classes29.dex */
public class NicknameResourceResponse implements Serializable {
    private boolean success;

    public NicknameResourceResponse(boolean z) {
        this.success = z;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
