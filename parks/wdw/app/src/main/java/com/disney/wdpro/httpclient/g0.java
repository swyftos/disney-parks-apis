package com.disney.wdpro.httpclient;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface g0 {

    public interface a {
        String getMessage();

        String getSystemErrorCode();

        String getTypeId();
    }

    List<? extends a> getErrors();
}
