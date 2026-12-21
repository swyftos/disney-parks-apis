package com.squareup.okhttp.internal.http;

import com.twilio.voice.VoiceURLConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class HttpMethod {
    public static boolean invalidatesCache(String str) {
        return str.equals(VoiceURLConnection.METHOD_TYPE_POST) || str.equals("PATCH") || str.equals("PUT") || str.equals(VoiceURLConnection.METHOD_TYPE_DELETE) || str.equals("MOVE");
    }

    public static boolean requiresRequestBody(String str) {
        return str.equals(VoiceURLConnection.METHOD_TYPE_POST) || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean permitsRequestBody(String str) {
        return requiresRequestBody(str) || str.equals("OPTIONS") || str.equals(VoiceURLConnection.METHOD_TYPE_DELETE) || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    public static boolean redirectsToGet(String str) {
        return !str.equals("PROPFIND");
    }

    private HttpMethod() {
    }
}
