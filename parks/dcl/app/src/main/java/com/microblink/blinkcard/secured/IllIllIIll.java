package com.microblink.blinkcard.secured;

import org.json.JSONObject;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IllIllIIll {
    public final IlIlIIlIII IlIllIlIIl;
    public final IlIlIIlIII IllIIIllII;
    public final double llIIlIlIIl;

    public IllIllIIll(JSONObject jSONObject, String str) {
        this.llIIlIlIIl = 1.0d;
        String[] strArrSplit = str.split("::");
        String str2 = strArrSplit[1];
        String str3 = strArrSplit[0];
        if (jSONObject.has("zeroCopyBufferAllowed")) {
            this.IlIllIlIIl = new IlIlIIlIII(jSONObject.getString("zeroCopyBufferAllowed"));
        }
        if (jSONObject.has("eglPbufferNotSupported")) {
            this.IllIIIllII = new IlIlIIlIII(jSONObject.getString("eglPbufferNotSupported"));
        }
        if (jSONObject.has("frameQualityFactor")) {
            this.llIIlIlIIl = jSONObject.getDouble("frameQualityFactor");
        }
    }
}
