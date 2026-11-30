package u4;

import android.util.Base64;
import java.util.List;
import x4.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f21549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f21551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f21552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f21553h;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this(str, str2, str3, list, null, null);
    }

    private String a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public List<List<byte[]>> b() {
        return this.f21549d;
    }

    public int c() {
        return this.f21550e;
    }

    String d() {
        return this.f21553h;
    }

    public String e() {
        return this.f21546a;
    }

    public String f() {
        return this.f21547b;
    }

    public String g() {
        return this.f21548c;
    }

    public String h() {
        return this.f21551f;
    }

    public String i() {
        return this.f21552g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f21546a + ", mProviderPackage: " + this.f21547b + ", mQuery: " + this.f21548c + ", mSystemFont: " + this.f21551f + ", mVariationSettings: " + this.f21552g + ", mCertificates:");
        for (int i6 = 0; i6 < this.f21549d.size(); i6++) {
            sb.append(" [");
            List<byte[]> list = this.f21549d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f21550e);
        return sb.toString();
    }

    public e(String str, String str2, String str3, List<List<byte[]>> list, String str4, String str5) {
        this.f21546a = (String) j.j(str);
        this.f21547b = (String) j.j(str2);
        this.f21548c = (String) j.j(str3);
        this.f21549d = (List) j.j(list);
        this.f21550e = 0;
        this.f21551f = str4;
        this.f21552g = str5;
        this.f21553h = a(str, str2, str3, str4, str5);
    }
}
