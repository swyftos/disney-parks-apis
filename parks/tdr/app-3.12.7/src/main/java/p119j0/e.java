package p119j0;

import android.util.Base64;
import java.util.List;
import p146l0.h;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f37541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f37542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f37543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f37544e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f37545f;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f37540a = (String) h.g(str);
        this.f37541b = (String) h.g(str2);
        this.f37542c = (String) h.g(str3);
        this.f37543d = (List) h.g(list);
        this.f37545f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List<List<byte[]>> b() {
        return this.f37543d;
    }

    public int c() {
        return this.f37544e;
    }

    String d() {
        return this.f37545f;
    }

    public String e() {
        return this.f37540a;
    }

    public String f() {
        return this.f37541b;
    }

    public String g() {
        return this.f37542c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f37540a + ", mProviderPackage: " + this.f37541b + ", mQuery: " + this.f37542c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f37543d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f37543d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f37544e);
        return sb2.toString();
    }
}
