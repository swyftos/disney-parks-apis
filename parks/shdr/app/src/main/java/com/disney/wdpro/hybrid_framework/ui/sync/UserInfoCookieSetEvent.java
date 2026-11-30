package com.disney.wdpro.hybrid_framework.ui.sync;

import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserInfoCookieSetEvent extends ResponseEvent<UserInfoCookieSetEvent> {
    String cookie;

    public String getCookie() {
        return this.cookie;
    }

    public void setCookie(String str) {
        this.cookie = str;
    }
}
