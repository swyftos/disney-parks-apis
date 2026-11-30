package com.braintreepayments.browserswitch;

import android.net.Uri;
import com.disney.wdpro.analytics.f;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
class BrowserSwitchRequest {
    static final String PENDING = "PENDING";
    static final String SUCCESS = "SUCCESS";
    private JSONObject metadata;
    private final int requestCode;
    private String state;
    private Uri uri;

    BrowserSwitchRequest(int i, Uri uri, String str, JSONObject jSONObject) {
        this.uri = uri;
        this.state = str;
        this.requestCode = i;
        this.metadata = jSONObject;
    }

    static BrowserSwitchRequest fromJson(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        int i = jSONObject.getInt("requestCode");
        String string = jSONObject.getString("url");
        return new BrowserSwitchRequest(i, Uri.parse(string), jSONObject.getString(f.KEY_TRACK_STATE), jSONObject.optJSONObject("metadata"));
    }

    public JSONObject getMetadata() {
        return this.metadata;
    }

    int getRequestCode() {
        return this.requestCode;
    }

    String getState() {
        return this.state;
    }

    Uri getUri() {
        return this.uri;
    }

    void setState(String str) {
        this.state = str;
    }

    void setUri(Uri uri) {
        this.uri = uri;
    }

    String toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestCode", this.requestCode);
        jSONObject.put("url", this.uri.toString());
        jSONObject.put(f.KEY_TRACK_STATE, this.state);
        JSONObject jSONObject2 = this.metadata;
        if (jSONObject2 != null) {
            jSONObject.put("metadata", jSONObject2);
        }
        return JSONObjectInstrumentation.toString(jSONObject);
    }
}
