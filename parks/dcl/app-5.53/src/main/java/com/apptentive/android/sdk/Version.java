package com.apptentive.android.sdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Version implements Serializable, Comparable<Version> {
    public static final String TYPE = "version";
    private static final long serialVersionUID = 1891878408603512644L;
    private String version;

    public Version() {
    }

    public Version(JSONObject jSONObject) throws JSONException {
        this.version = jSONObject.optString(TYPE, null);
    }

    public Version(long j) {
        this.version = Long.toString(j);
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setVersion(long j) {
        setVersion(Long.toString(j));
    }

    public String getVersion() {
        return this.version;
    }

    @Override // java.lang.Comparable
    public int compareTo(Version version) {
        String version2 = getVersion();
        String version3 = version.getVersion();
        String[] strArrSplit = version2.split("\\.");
        String[] strArrSplit2 = version3.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (i < iMax) {
            long j = strArrSplit.length > i ? Long.parseLong(strArrSplit[i]) : 0L;
            long j2 = strArrSplit2.length > i ? Long.parseLong(strArrSplit2[i]) : 0L;
            if (j < j2) {
                return -1;
            }
            if (j > j2) {
                return 1;
            }
            i++;
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Version) && compareTo((Version) obj) == 0;
    }

    public String toString() {
        return getVersion();
    }
}
