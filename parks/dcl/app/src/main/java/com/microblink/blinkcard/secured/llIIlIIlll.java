package com.microblink.blinkcard.secured;

import java.util.Arrays;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
