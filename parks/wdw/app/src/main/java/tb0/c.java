package tb0;

import com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField;
import com.google.common.base.e;
import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.collect.f1;
import com.google.common.collect.t1;
import com.google.common.collect.w1;
import com.google.common.collect.z0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class c {
    private final String a;
    private final String b;
    private final z0<String, String> c;
    private String d;
    private int e;
    private p<Charset> f;
    private static final z0<String, String> g = z0.J("charset", com.google.common.base.c.f(StandardCharsets.UTF_8.name()));
    private static final e h = e.f().b(e.m().q()).b(e.l(' ')).b(e.s("()<>@,;:\\\"/[]?="));
    private static final e i = e.f().b(e.s("\"\\\r"));
    private static final e j = e.d(" \t\r\n");
    private static final Map<c, c> k = t1.t();
    public static final c l = d(HyperionAbstractFloatLabelTextField.ASTERISK, HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c m = d("text", HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c n = d("image", HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c o = d("audio", HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c p = d("video", HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c q = d("application", HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c r = d("font", HyperionAbstractFloatLabelTextField.ASTERISK);
    public static final c s = e("text", "cache-manifest");
    public static final c t = e("text", "css");
    public static final c u = e("text", "csv");
    public static final c v = e("text", "html");
    public static final c w = e("text", "calendar");
    public static final c x = e("text", "markdown");
    public static final c y = e("text", "plain");
    public static final c z = e("text", "javascript");
    public static final c A = e("text", "tab-separated-values");
    public static final c B = e("text", "vcard");
    public static final c C = e("text", "vnd.wap.wml");
    public static final c D = e("text", "xml");
    public static final c E = e("text", "vtt");
    public static final c F = d("image", "bmp");
    public static final c G = d("image", "x-canon-crw");
    public static final c H = d("image", "gif");
    public static final c I = d("image", "vnd.microsoft.icon");
    public static final c J = d("image", "jpeg");
    public static final c K = d("image", "png");
    public static final c L = d("image", "vnd.adobe.photoshop");
    public static final c M = e("image", "svg+xml");
    public static final c N = d("image", "tiff");
    public static final c O = d("image", "webp");
    public static final c P = d("image", "heif");
    public static final c Q = d("image", "jp2");
    public static final c R = d("audio", "mp4");
    public static final c S = d("audio", "mpeg");
    public static final c T = d("audio", "ogg");
    public static final c U = d("audio", "webm");
    public static final c V = d("audio", "l16");
    public static final c W = d("audio", "l24");
    public static final c X = d("audio", "basic");
    public static final c Y = d("audio", "aac");
    public static final c Z = d("audio", "vorbis");
    public static final c a0 = d("audio", "x-ms-wma");
    public static final c b0 = d("audio", "x-ms-wax");
    public static final c c0 = d("audio", "vnd.rn-realaudio");
    public static final c d0 = d("audio", "vnd.wave");
    public static final c e0 = d("video", "mp4");
    public static final c f0 = d("video", "mpeg");
    public static final c g0 = d("video", "ogg");
    public static final c h0 = d("video", "quicktime");
    public static final c i0 = d("video", "webm");
    public static final c j0 = d("video", "x-ms-wmv");
    public static final c k0 = d("video", "x-flv");
    public static final c l0 = d("video", "3gpp");
    public static final c m0 = d("video", "3gpp2");
    public static final c n0 = e("application", "xml");
    public static final c o0 = e("application", "atom+xml");
    public static final c p0 = d("application", "x-bzip2");
    public static final c q0 = e("application", "dart");
    public static final c r0 = d("application", "vnd.apple.pkpass");
    public static final c s0 = d("application", "vnd.ms-fontobject");
    public static final c t0 = d("application", "epub+zip");
    public static final c u0 = d("application", "x-www-form-urlencoded");
    public static final c v0 = d("application", "pkcs12");
    public static final c w0 = d("application", "binary");
    public static final c x0 = d("application", "geo+json");
    public static final c y0 = d("application", "x-gzip");
    public static final c z0 = d("application", "hal+json");
    public static final c A0 = e("application", "javascript");
    public static final c B0 = d("application", "jose");
    public static final c C0 = d("application", "jose+json");
    public static final c D0 = e("application", "json");
    public static final c E0 = d("application", "jwt");
    public static final c F0 = e("application", "manifest+json");
    public static final c G0 = d("application", "vnd.google-earth.kml+xml");
    public static final c H0 = d("application", "vnd.google-earth.kmz");
    public static final c I0 = d("application", "mbox");
    public static final c J0 = d("application", "x-apple-aspen-config");
    public static final c K0 = d("application", "vnd.ms-excel");
    public static final c L0 = d("application", "vnd.ms-outlook");
    public static final c M0 = d("application", "vnd.ms-powerpoint");
    public static final c N0 = d("application", "msword");
    public static final c O0 = d("application", "dash+xml");
    public static final c P0 = d("application", "wasm");
    public static final c Q0 = d("application", "x-nacl");
    public static final c R0 = d("application", "x-pnacl");
    public static final c S0 = d("application", "octet-stream");
    public static final c T0 = d("application", "ogg");
    public static final c U0 = d("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final c V0 = d("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final c W0 = d("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final c X0 = d("application", "vnd.oasis.opendocument.graphics");
    public static final c Y0 = d("application", "vnd.oasis.opendocument.presentation");
    public static final c Z0 = d("application", "vnd.oasis.opendocument.spreadsheet");
    public static final c a1 = d("application", "vnd.oasis.opendocument.text");
    public static final c b1 = e("application", "opensearchdescription+xml");
    public static final c c1 = d("application", "pdf");
    public static final c d1 = d("application", "postscript");
    public static final c e1 = d("application", "protobuf");
    public static final c f1 = e("application", "rdf+xml");
    public static final c g1 = e("application", "rtf");
    public static final c h1 = d("application", "font-sfnt");
    public static final c i1 = d("application", "x-shockwave-flash");
    public static final c j1 = d("application", "vnd.sketchup.skp");
    public static final c k1 = e("application", "soap+xml");
    public static final c l1 = d("application", "x-tar");
    public static final c m1 = d("application", "font-woff");
    public static final c n1 = d("application", "font-woff2");
    public static final c o1 = e("application", "xhtml+xml");
    public static final c p1 = e("application", "xrd+xml");
    public static final c q1 = d("application", "zip");
    public static final c r1 = d("font", "collection");
    public static final c s1 = d("font", "otf");
    public static final c t1 = d("font", "sfnt");
    public static final c u1 = d("font", "ttf");
    public static final c v1 = d("font", "woff");
    public static final c w1 = d("font", "woff2");
    private static final l.d x1 = l.k("; ").o("=");

    private c(String str, String str2, z0<String, String> z0Var) {
        this.a = str;
        this.b = str2;
        this.c = z0Var;
    }

    public static /* synthetic */ String a(String str) {
        return (!h.o(str) || str.isEmpty()) ? f(str) : str;
    }

    private static c b(c cVar) {
        k.put(cVar, cVar);
        return cVar;
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        if (!this.c.isEmpty()) {
            sb.append("; ");
            x1.b(sb, w1.f(this.c, new k() { // from class: tb0.a
                @Override // com.google.common.base.k
                public final Object apply(Object obj) {
                    return c.a((String) obj);
                }
            }).a());
        }
        return sb.toString();
    }

    private static c d(String str, String str2) {
        c cVarB = b(new c(str, str2, z0.I()));
        cVarB.f = p.a();
        return cVarB;
    }

    private static c e(String str, String str2) {
        c cVarB = b(new c(str, str2, g));
        cVarB.f = p.e(StandardCharsets.UTF_8);
        return cVarB;
    }

    private static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    private Map<String, f1<String>> g() {
        return t1.J(this.c.e(), new k() { // from class: tb0.b
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return f1.k((Collection) obj);
            }
        });
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.a.equals(cVar.a) && this.b.equals(cVar.b) && g().equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iB = o.b(this.a, this.b, g());
        this.e = iB;
        return iB;
    }

    public String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String strC = c();
        this.d = strC;
        return strC;
    }
}
