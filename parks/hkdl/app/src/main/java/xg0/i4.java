package xg0;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class i4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String[] e;
    public final String f;

    public i4(n0 n0Var, String str, String str2, String[] strArr, String str3) {
        this.b = l4.a(n0Var.a);
        this.a = n0Var.b;
        this.c = str;
        this.d = str2;
        this.e = strArr;
        this.f = str3;
    }

    public final String toString() {
        return "Request{sdkVersion='" + this.a + "', sdkName='" + this.b + "', licenceId='" + this.c + "', licensee='" + this.d + "', applicationIds='" + Arrays.toString(this.e) + "', packageName='" + this.f + "', platform='ANDROID'}";
    }
}
