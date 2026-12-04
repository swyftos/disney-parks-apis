package D3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h implements p116x3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f710h;

    public h(URL url) {
        this(url, i.f712b);
    }

    private byte[] d() {
        if (this.f709g == null) {
            this.f709g = c().getBytes(p116x3.e.f21385a);
        }
        return this.f709g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f707e)) {
            String string = this.f706d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) R3.k.d(this.f705c)).toString();
            }
            this.f707e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f707e;
    }

    private URL g() throws MalformedURLException {
        if (this.f708f == null) {
            this.f708f = new URL(f());
        }
        return this.f708f;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f706d;
        return str != null ? str : ((URL) R3.k.d(this.f705c)).toString();
    }

    public Map<String, String> e() {
        return this.f704b.a();
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f704b.equals(hVar.f704b)) {
                return true;
            }
        }
        return false;
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    @Override // p116x3.e
    public int hashCode() {
        if (this.f710h == 0) {
            int iHashCode = c().hashCode();
            this.f710h = iHashCode;
            this.f710h = (iHashCode * 31) + this.f704b.hashCode();
        }
        return this.f710h;
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f712b);
    }

    public h(URL url, i iVar) {
        this.f705c = (URL) R3.k.d(url);
        this.f706d = null;
        this.f704b = (i) R3.k.d(iVar);
    }

    public h(String str, i iVar) {
        this.f705c = null;
        this.f706d = R3.k.b(str);
        this.f704b = (i) R3.k.d(iVar);
    }
}
