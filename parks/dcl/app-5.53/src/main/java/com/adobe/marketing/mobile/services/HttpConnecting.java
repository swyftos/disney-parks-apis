package com.adobe.marketing.mobile.services;

import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface HttpConnecting {
    void close();

    InputStream getErrorStream();

    InputStream getInputStream();

    int getResponseCode();

    String getResponseMessage();

    String getResponsePropertyValue(String str);
}
