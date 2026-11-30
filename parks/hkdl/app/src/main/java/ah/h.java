package ah;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h implements ug.f {
    private final i b;
    private final URL c;
    private final String d;
    private String e;
    private URL f;
    private volatile byte[] g;
    private int h;

    public h(URL url) {
        this(url, i.b);
    }

    private byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(ug.f.a);
        }
        return this.g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) ph.k.e(this.c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    private URL g() throws MalformedURLException {
        if (this.f == null) {
            this.f = new URL(f());
        }
        return this.f;
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.d;
        return str != null ? str : ((URL) ph.k.e(this.c)).toString();
    }

    public Map<String, String> e() {
        return this.b.a();
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.b.equals(hVar.b)) {
                return true;
            }
        }
        return false;
    }

    public String h() {
        return f();
    }

    @Override // ug.f
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.b.hashCode();
        }
        return this.h;
    }

    public URL i() throws MalformedURLException {
        return g();
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.b);
    }

    public h(URL url, i iVar) {
        this.c = (URL) ph.k.e(url);
        this.d = null;
        this.b = (i) ph.k.e(iVar);
    }

    public h(String str, i iVar) {
        this.c = null;
        this.d = ph.k.c(str);
        this.b = (i) ph.k.e(iVar);
    }
}
