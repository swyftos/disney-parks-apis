package com.threatmetrix.TrustDefenderMobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class HttpParameterMap extends HashMap<String, String> {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.HttpParameterMap";
    private int m_postValueLengthLimit = 0;

    HttpParameterMap() {
    }

    private int getPostValueLengthLimit() {
        return this.m_postValueLengthLimit;
    }

    public final HttpParameterMap add(String str, String str2) {
        put(str, str2);
        return this;
    }

    public final UrlEncodedFormEntity getEntity() {
        ArrayList arrayList = new ArrayList();
        for (String str : keySet()) {
            String strSubstring = (String) get(str);
            if (!strSubstring.isEmpty()) {
                if (this.m_postValueLengthLimit != 0) {
                    int length = strSubstring.length();
                    int i = this.m_postValueLengthLimit;
                    if (length > i) {
                        strSubstring = strSubstring.substring(0, i);
                    }
                }
                arrayList.add(new BasicNameValuePair(str, strSubstring));
            }
        }
        try {
            return new UrlEncodedFormEntity(arrayList, Constants.UTF_8);
        } catch (UnsupportedEncodingException e) {
            LogInstrumentation.e(TAG, "Failed url encoding", e);
            return null;
        }
    }

    public final String getUrlEncodedParamString() {
        StringBuilder sb = new StringBuilder();
        for (String str : keySet()) {
            String strSubstring = (String) get(str);
            if (strSubstring != null && !strSubstring.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(str);
                if (this.m_postValueLengthLimit != 0) {
                    int length = strSubstring.length();
                    int i = this.m_postValueLengthLimit;
                    if (length > i) {
                        strSubstring = strSubstring.substring(0, i);
                    }
                }
                sb.append("=");
                sb.append(StringUtils.urlEncode(strSubstring));
            }
        }
        return sb.toString();
    }

    public final void setPostValueLengthLimit(int i) {
        this.m_postValueLengthLimit = 255;
    }

    public final HttpParameterMap add(String str, String str2, boolean z) {
        if (str2 == null || str2.isEmpty()) {
            put(str, str2);
            return this;
        }
        put(str, str2.toLowerCase(Locale.US));
        return this;
    }
}
