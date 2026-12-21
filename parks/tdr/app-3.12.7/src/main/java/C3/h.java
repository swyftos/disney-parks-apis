package C3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h implements p291w3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f929h;

    public h(URL url) {
        this(url, i.f931b);
    }

    private byte[] d() {
        if (this.f928g == null) {
            this.f928g = c().getBytes(p291w3.e.f57961a);
        }
        return this.f928g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f926e)) {
            String string = this.f925d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) Q3.k.d(this.f924c)).toString();
            }
            this.f926e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f926e;
    }

    private URL g() throws MalformedURLException {
        if (this.f927f == null) {
            this.f927f = new URL(f());
        }
        return this.f927f;
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f925d;
        return str != null ? str : ((URL) Q3.k.d(this.f924c)).toString();
    }

    public Map<String, String> e() {
        return this.f923b.a();
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f923b.equals(hVar.f923b)) {
                return true;
            }
        }
        return false;
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    @Override // p291w3.e
    public int hashCode() {
        if (this.f929h == 0) {
            int iHashCode = c().hashCode();
            this.f929h = iHashCode;
            this.f929h = (iHashCode * 31) + this.f923b.hashCode();
        }
        return this.f929h;
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f931b);
    }

    public h(URL url, i iVar) {
        this.f924c = (URL) Q3.k.d(url);
        this.f925d = null;
        this.f923b = (i) Q3.k.d(iVar);
    }

    public h(String str, i iVar) {
        this.f924c = null;
        this.f925d = Q3.k.b(str);
        this.f923b = (i) Q3.k.d(iVar);
    }
}
