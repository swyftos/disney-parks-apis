package p052k0;

import android.util.Base64;
import java.util.List;
import p062m0.h;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f17950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17951e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f17952f;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f17947a = (String) h.g(str);
        this.f17948b = (String) h.g(str2);
        this.f17949c = (String) h.g(str3);
        this.f17950d = (List) h.g(list);
        this.f17952f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List<List<byte[]>> b() {
        return this.f17950d;
    }

    public int c() {
        return this.f17951e;
    }

    String d() {
        return this.f17952f;
    }

    public String e() {
        return this.f17947a;
    }

    public String f() {
        return this.f17948b;
    }

    public String g() {
        return this.f17949c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f17947a + ", mProviderPackage: " + this.f17948b + ", mQuery: " + this.f17949c + ", mCertificates:");
        for (int i5 = 0; i5 < this.f17950d.size(); i5++) {
            sb.append(" [");
            List<byte[]> list = this.f17950d.get(i5);
            for (int i6 = 0; i6 < list.size(); i6++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i6), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f17951e);
        return sb.toString();
    }
}
