package com.microsoft.appcenter.ingestion.models;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public interface Model {
    void read(JSONObject jSONObject) throws JSONException;

    void write(JSONStringer jSONStringer) throws JSONException;
}
