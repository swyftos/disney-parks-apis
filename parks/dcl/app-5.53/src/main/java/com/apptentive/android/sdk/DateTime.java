package com.apptentive.android.sdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class DateTime implements Serializable, Comparable<DateTime> {
    public static final String SEC = "sec";
    private static final long serialVersionUID = -7893194735115350118L;
    private String sec;

    public DateTime(JSONObject jSONObject) throws JSONException {
        this.sec = jSONObject.optString(SEC);
    }

    public DateTime(double d) {
        setDateTime(d);
    }

    public void setDateTime(double d) {
        this.sec = String.valueOf(d);
    }

    public double getDateTime() {
        return Double.valueOf(this.sec).doubleValue();
    }

    public String toString() {
        return Double.toString(getDateTime());
    }

    @Override // java.lang.Comparable
    public int compareTo(DateTime dateTime) {
        return Double.compare(getDateTime(), dateTime.getDateTime());
    }
}
