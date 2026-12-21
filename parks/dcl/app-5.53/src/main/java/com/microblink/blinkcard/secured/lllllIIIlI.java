package com.microblink.blinkcard.secured;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lllllIIIlI {
    public final IlIlIIlIII IIlIIIllIl;
    public final String IlIllIlIIl;
    public final IlIlIIlIII IlIllIlllI;
    public final int IllIIIIllI;
    public final lIllIlIlIl IllIIIllII;
    public final IlIlIIlIII IllIIlIIII;
    public final IlIlIIlIII lIIIIIlIlI;
    public final IlIlIIlIII lIIIIIllll;
    public final double lIlIIIIlIl;
    public final lIllIlIlIl llIIIlllll;
    public final double llIIlIIlll;
    public final String llIIlIlIIl;
    public final IlIlIIlIII lllIIIlIlI;
    public final IlIlIIlIII lllIlIlIIl;

    public lllllIIIlI(String str, String str2) {
        this.IllIIIIllI = -1;
        this.lIlIIIIlIl = 0.0d;
        this.llIIlIIlll = 1.0d;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Device and Model cannot be null");
        }
        this.llIIlIlIIl = str;
        this.IlIllIlIIl = str2;
    }

    public final String toString() {
        return "DeviceInfo{mDevice='" + this.llIIlIlIIl + "', mModel='" + this.IlIllIlIIl + "'}";
    }

    public lllllIIIlI(JSONObject jSONObject, String str) throws JSONException {
        this.IllIIIIllI = -1;
        this.lIlIIIIlIl = 0.0d;
        this.llIIlIIlll = 1.0d;
        String[] strArrSplit = str.split("::");
        this.IlIllIlIIl = strArrSplit[1];
        this.llIIlIlIIl = strArrSplit[0];
        if (jSONObject.has("backFacingPreviewSize")) {
            JSONArray jSONArray = jSONObject.getJSONArray("backFacingPreviewSize");
            this.IllIIIllII = new lIllIlIlIl(jSONArray.getInt(0), jSONArray.getInt(1));
        }
        if (jSONObject.has("frontFacingPreviewSize")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("frontFacingPreviewSize");
            this.llIIIlllll = new lIllIlIlIl(jSONArray2.getInt(0), jSONArray2.getInt(1));
        }
        if (jSONObject.has("cameraInitDelayMs")) {
            this.IllIIIIllI = jSONObject.getInt("cameraInitDelayMs");
        }
        if (jSONObject.has("minZoomLevel")) {
            this.lIlIIIIlIl = jSONObject.getDouble("minZoomLevel");
        }
        if (jSONObject.has("maxZoomLevel")) {
            this.llIIlIIlll = jSONObject.getDouble("maxZoomLevel");
        }
        if (jSONObject.has("displayOrientationNotWorking")) {
            this.IIlIIIllIl = new IlIlIIlIII(jSONObject.getString("displayOrientationNotWorking"));
        }
        if (jSONObject.has("naturalOrientationIsLandscapeLeft")) {
            this.lIIIIIllll = new IlIlIIlIII(jSONObject.getString("naturalOrientationIsLandscapeLeft"));
        }
        if (jSONObject.has("focusUntrusty")) {
            this.lllIIIlIlI = new IlIlIIlIII(jSONObject.getString("focusUntrusty"));
        }
        if (jSONObject.has("meteringNotWorking")) {
            this.IlIllIlllI = new IlIlIIlIII(jSONObject.getString("meteringNotWorking"));
        }
        if (jSONObject.has("phaseAutoFocusSupported")) {
            this.lllIlIlIIl = new IlIlIIlIII(jSONObject.getString("phaseAutoFocusSupported"));
        }
        if (jSONObject.has("forceUseLegacyCamera")) {
            this.IllIIlIIII = new IlIlIIlIII(jSONObject.getString("forceUseLegacyCamera"));
        }
        if (jSONObject.has("preferTextureView")) {
            this.lIIIIIlIlI = new IlIlIIlIII(jSONObject.getString("preferTextureView"));
        }
    }
}
