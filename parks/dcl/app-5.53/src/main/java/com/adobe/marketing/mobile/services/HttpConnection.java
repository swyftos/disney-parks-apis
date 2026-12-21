package com.adobe.marketing.mobile.services;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.UnknownServiceException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class HttpConnection implements HttpConnecting {
    private static final String TAG = "HttpConnection";
    private final HttpURLConnection httpUrlConnection;

    HttpConnection(HttpURLConnection httpURLConnection) {
        this.httpUrlConnection = httpURLConnection;
    }

    @Override // com.adobe.marketing.mobile.services.HttpConnecting
    public InputStream getInputStream() {
        try {
            return this.httpUrlConnection.getInputStream();
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not get the input stream. (%s)", e), new Object[0]);
            return null;
        } catch (UnknownServiceException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not get the input stream, protocol does not support input. (%s)", e2), new Object[0]);
            return null;
        }
    }

    @Override // com.adobe.marketing.mobile.services.HttpConnecting
    public InputStream getErrorStream() {
        try {
            return this.httpUrlConnection.getErrorStream();
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not get the input stream. (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // com.adobe.marketing.mobile.services.HttpConnecting
    public int getResponseCode() {
        try {
            return this.httpUrlConnection.getResponseCode();
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not get response code. (%s)", e), new Object[0]);
            return -1;
        }
    }

    @Override // com.adobe.marketing.mobile.services.HttpConnecting
    public String getResponseMessage() {
        try {
            return this.httpUrlConnection.getResponseMessage();
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not get the response message. (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // com.adobe.marketing.mobile.services.HttpConnecting
    public String getResponsePropertyValue(String str) {
        return this.httpUrlConnection.getHeaderField(str);
    }

    @Override // com.adobe.marketing.mobile.services.HttpConnecting
    public void close() {
        InputStream inputStream = getInputStream();
        InputStream errorStream = getErrorStream();
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Error | Exception e) {
                Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not close the input stream. (%s)", e), new Object[0]);
            }
        }
        if (errorStream != null) {
            try {
                errorStream.close();
            } catch (Error | Exception e2) {
                Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not close the error stream. (%s)", e2), new Object[0]);
            }
        }
        this.httpUrlConnection.disconnect();
    }
}
