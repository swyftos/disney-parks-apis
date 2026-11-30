package com.disney.wdpro.httpclient;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface h0 {

    public interface a {
        String getMessage();

        String getSystemErrorCode();

        String getTypeId();
    }

    List<? extends a> getErrors();
}
