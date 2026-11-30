package q4;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f21131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f21133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f21134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f21135h;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this(str, str2, str3, list, null, null);
    }

    private String a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public List<List<byte[]>> b() {
        return this.f21131d;
    }

    public int c() {
        return this.f21132e;
    }

    String d() {
        return this.f21135h;
    }

    public String e() {
        return this.f21128a;
    }

    public String f() {
        return this.f21129b;
    }

    public String g() {
        return this.f21130c;
    }

    public String h() {
        return this.f21133f;
    }

    public String i() {
        return this.f21134g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f21128a + ", mProviderPackage: " + this.f21129b + ", mQuery: " + this.f21130c + ", mSystemFont: " + this.f21133f + ", mVariationSettings: " + this.f21134g + ", mCertificates:");
        for (int i6 = 0; i6 < this.f21131d.size(); i6++) {
            sb.append(" [");
            List<byte[]> list = this.f21131d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f21132e);
        return sb.toString();
    }

    public e(String str, String str2, String str3, List<List<byte[]>> list, String str4, String str5) {
        this.f21128a = (String) t4.j.j(str);
        this.f21129b = (String) t4.j.j(str2);
        this.f21130c = (String) t4.j.j(str3);
        this.f21131d = (List) t4.j.j(list);
        this.f21132e = 0;
        this.f21133f = str4;
        this.f21134g = str5;
        this.f21135h = a(str, str2, str3, str4, str5);
    }
}
