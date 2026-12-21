package com.microblink.blinkcard.secured;

import java.util.Arrays;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIIlll {
    public final String IlIllIlIIl;
    public final String[] IllIIIIllI;
    public final String IllIIIllII;
    public final String lIlIIIIlIl;
    public final String llIIIlllll;
    public final String llIIlIlIIl;

    public llIIlIIlll(IIllIIlllI iIllIIlllI, String str, String str2, String[] strArr, String str3) {
        this.IlIllIlIIl = llIIlIlIlI.llIIlIlIIl(iIllIIlllI.llIIlIlIIl);
        this.llIIlIlIIl = iIllIIlllI.IlIllIlIIl;
        this.IllIIIllII = str;
        this.llIIIlllll = str2;
        this.IllIIIIllI = strArr;
        this.lIlIIIIlIl = str3;
    }

    public final String toString() {
        return "Request{sdkVersion='" + this.llIIlIlIIl + "', sdkName='" + this.IlIllIlIIl + "', licenceId='" + this.IllIIIllII + "', licensee='" + this.llIIIlllll + "', applicationIds='" + Arrays.toString(this.IllIIIIllI) + "', packageName='" + this.lIlIIIIlIl + "', platform='ANDROID'}";
    }
}
