package com.disney.wdpro.httpclient;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ServerAuthError {

    public interface Error {
        String getMessage();

        String getSystemErrorCode();

        String getTypeId();
    }

    String getErrorMessage();

    List<? extends Error> getErrors();
}
