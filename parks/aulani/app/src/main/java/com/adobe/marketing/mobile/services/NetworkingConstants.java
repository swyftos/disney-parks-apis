package com.adobe.marketing.mobile.services;

import com.disney.wdpro.httpclient.HttpStatus;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class NetworkingConstants {
    public static ArrayList<Integer> RECOVERABLE_ERROR_CODES = new ArrayList<>(Arrays.asList(Integer.valueOf(HttpStatus.SC_REQUEST_TIMEOUT), Integer.valueOf(HttpStatus.SC_GATEWAY_TIMEOUT), Integer.valueOf(HttpStatus.SC_SERVICE_UNAVAILABLE)));

    private NetworkingConstants() {
    }

    public class Headers {
        public static final String ACCEPT = "Accept";
        public static final String ACCEPT_LANGUAGE = "Accept-Language";
        public static final String CONTENT_TYPE = "Content-Type";
        public static final String ETAG = "Etag";
        public static final String IF_MODIFIED_SINCE = "If-Modified-Since";
        public static final String IF_NONE_MATCH = "If-None-Match";
        public static final String LAST_MODIFIED = "Last-Modified";

        private Headers() {
        }
    }

    public class HeaderValues {
        public static final String ACCEPT_TEXT_HTML = "text/html";
        public static final String CONTENT_TYPE_JSON_APPLICATION = "application/json";
        public static final String CONTENT_TYPE_URL_ENCODED = "application/x-www-form-urlencoded";

        private HeaderValues() {
        }
    }
}
