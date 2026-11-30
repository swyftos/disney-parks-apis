package com.disney.wdpro.ticketsandpasses.service.model.tms;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class NicknameResource implements Serializable {
    private String nickname;

    public NicknameResource(String str) {
        this.nickname = str;
    }

    public String getNickname() {
        return this.nickname;
    }
}
