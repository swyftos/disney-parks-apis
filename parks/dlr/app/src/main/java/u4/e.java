package u4;

import android.util.Base64;
import java.util.List;
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f22244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f22246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f22247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f22248h;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this(str, str2, str3, list, null, null);
    }

    private String a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public List<List<byte[]>> b() {
        return this.f22244d;
    }

    public int c() {
        return this.f22245e;
    }

    String d() {
        return this.f22248h;
    }

    public String e() {
        return this.f22241a;
    }

    public String f() {
        return this.f22242b;
    }

    public String g() {
        return this.f22243c;
    }

    public String h() {
        return this.f22246f;
    }

    public String i() {
        return this.f22247g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f22241a + ", mProviderPackage: " + this.f22242b + ", mQuery: " + this.f22243c + ", mSystemFont: " + this.f22246f + ", mVariationSettings: " + this.f22247g + ", mCertificates:");
        for (int i6 = 0; i6 < this.f22244d.size(); i6++) {
            sb.append(" [");
            List<byte[]> list = this.f22244d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f22245e);
        return sb.toString();
    }

    public e(String str, String str2, String str3, List<List<byte[]>> list, String str4, String str5) {
        this.f22241a = (String) j.j(str);
        this.f22242b = (String) j.j(str2);
        this.f22243c = (String) j.j(str3);
        this.f22244d = (List) j.j(list);
        this.f22245e = 0;
        this.f22246f = str4;
        this.f22247g = str5;
        this.f22248h = a(str, str2, str3, str4, str5);
    }
}
