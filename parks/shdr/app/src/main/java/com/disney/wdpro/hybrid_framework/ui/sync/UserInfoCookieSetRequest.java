package com.disney.wdpro.hybrid_framework.ui.sync;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserInfoCookieSetRequest implements Serializable {
    private Data data;

    public static class Data implements Serializable {
        private Token token;

        public Data(Token token) {
            this.token = token;
        }

        public Token getToken() {
            return this.token;
        }
    }

    public UserInfoCookieSetRequest(Data data) {
        this.data = data;
    }

    public Data getData() {
        return this.data;
    }
}
