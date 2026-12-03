package p050qb;

import Ua.s;
import java.util.LinkedHashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;
import p069wb.f;
import p079za.q;

/* JADX INFO: compiled from: Request.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001bBC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b\u001b\u0010'R*\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b\"\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0011\u00100\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b+\u0010/R\u0011\u00102\u001a\u00020*8G¢\u0006\u0006\u001a\u0004\b\u001f\u00101¨\u00063"}, d2 = {"Lqb/B;", "", "Lqb/v;", "url", "", "method", "Lqb/u;", "headers", "Lqb/C;", "body", "", "Ljava/lang/Class;", "tags", "<init>", "(Lqb/v;Ljava/lang/String;Lqb/u;Lqb/C;Ljava/util/Map;)V", "name", "d", "(Ljava/lang/String;)Ljava/lang/String;", "T", "type", "i", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lqb/B$a;", "h", "()Lqb/B$a;", "toString", "()Ljava/lang/String;", "a", "Lqb/v;", "j", "()Lqb/v;", "b", "Ljava/lang/String;", "g", "c", "Lqb/u;", "e", "()Lqb/u;", "Lqb/C;", "()Lqb/C;", "Ljava/util/Map;", "()Ljava/util/Map;", "Lqb/d;", "f", "Lqb/d;", "lazyCacheControl", "", "()Z", "isHttps", "()Lqb/d;", "cacheControl", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final v url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String method;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final u headers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C body;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map<Class<?>, Object> tags;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private C1568d lazyCacheControl;

    public B(v url, String method, u headers, C c, Map<Class<?>, ? extends Object> tags) {
        C1346t.f(url, "url");
        C1346t.f(method, "method");
        C1346t.f(headers, "headers");
        C1346t.f(tags, "tags");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = c;
        this.tags = tags;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C getBody() {
        return this.body;
    }

    public final C1568d b() {
        C1568d c1568d = this.lazyCacheControl;
        if (c1568d != null) {
            return c1568d;
        }
        C1568d c1568dB = C1568d.INSTANCE.b(this.headers);
        this.lazyCacheControl = c1568dB;
        return c1568dB;
    }

    public final Map<Class<?>, Object> c() {
        return this.tags;
    }

    public final String d(String name) {
        C1346t.f(name, "name");
        return this.headers.a(name);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final u getHeaders() {
        return this.headers;
    }

    public final boolean f() {
        return this.url.getIsHttps();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    public final a h() {
        return new a(this);
    }

    public final <T> T i(Class<? extends T> type) {
        C1346t.f(type, "type");
        return type.cast(this.tags.get(type));
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final v getUrl() {
        return this.url;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(getMethod());
        sb2.append(", url=");
        sb2.append(getUrl());
        if (getHeaders().size() != 0) {
            sb2.append(", headers=[");
            int i = 0;
            for (q<? extends String, ? extends String> qVar : getHeaders()) {
                int i2 = i + 1;
                if (i < 0) {
                    C1321q.u();
                }
                q<? extends String, ? extends String> qVar2 = qVar;
                String strA = qVar2.a();
                String strB = qVar2.b();
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(strA);
                sb2.append(':');
                sb2.append(strB);
                i = i2;
            }
            sb2.append(']');
        }
        if (!c().isEmpty()) {
            sb2.append(", tags=");
            sb2.append(c());
        }
        sb2.append('}');
        String string = sb2.toString();
        C1346t.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: compiled from: Request.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010!\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u001e2\b\u0010 \u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0018\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0015\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u00102\"\u0004\b3\u00104R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R2\u0010@\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e\u0012\u0004\u0012\u00020\u00010;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010<\u001a\u0004\b5\u0010=\"\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lqb/B$a;", "", "<init>", "()V", "Lqb/B;", "request", "(Lqb/B;)V", "Lqb/v;", "url", "p", "(Lqb/v;)Lqb/B$a;", "", "o", "(Ljava/lang/String;)Lqb/B$a;", "name", "value", "e", "(Ljava/lang/String;Ljava/lang/String;)Lqb/B$a;", "a", "h", "Lqb/u;", "headers", "f", "(Lqb/u;)Lqb/B$a;", "method", "Lqb/C;", "body", "g", "(Ljava/lang/String;Lqb/C;)Lqb/B$a;", "T", "Ljava/lang/Class;", "type", "tag", "n", "(Ljava/lang/Class;Ljava/lang/Object;)Lqb/B$a;", "b", "()Lqb/B;", "Lqb/v;", "getUrl$okhttp", "()Lqb/v;", "m", "(Lqb/v;)V", "Ljava/lang/String;", "getMethod$okhttp", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "Lqb/u$a;", "c", "Lqb/u$a;", "()Lqb/u$a;", "j", "(Lqb/u$a;)V", "d", "Lqb/C;", "getBody$okhttp", "()Lqb/C;", "i", "(Lqb/C;)V", "", "Ljava/util/Map;", "()Ljava/util/Map;", "l", "(Ljava/util/Map;)V", "tags", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private v url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String method;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private u.a headers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private C body;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Map<Class<?>, Object> tags;

        public a() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new u.a();
        }

        public a a(String name, String value) {
            C1346t.f(name, "name");
            C1346t.f(value, "value");
            getHeaders().a(name, value);
            return this;
        }

        public B b() {
            v vVar = this.url;
            if (vVar != null) {
                return new B(vVar, this.method, this.headers.e(), this.body, d.T(this.tags));
            }
            throw new IllegalStateException("url == null");
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final u.a getHeaders() {
            return this.headers;
        }

        public final Map<Class<?>, Object> d() {
            return this.tags;
        }

        public a e(String name, String value) {
            C1346t.f(name, "name");
            C1346t.f(value, "value");
            getHeaders().h(name, value);
            return this;
        }

        public a f(u headers) {
            C1346t.f(headers, "headers");
            j(headers.g());
            return this;
        }

        public a g(String method, C body) {
            C1346t.f(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (body == null) {
                if (f.d(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!f.a(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            k(method);
            i(body);
            return this;
        }

        public a h(String name) {
            C1346t.f(name, "name");
            getHeaders().g(name);
            return this;
        }

        public final void i(C c) {
            this.body = c;
        }

        public final void j(u.a aVar) {
            C1346t.f(aVar, "<set-?>");
            this.headers = aVar;
        }

        public final void k(String str) {
            C1346t.f(str, "<set-?>");
            this.method = str;
        }

        public final void l(Map<Class<?>, Object> map) {
            C1346t.f(map, "<set-?>");
            this.tags = map;
        }

        public final void m(v vVar) {
            this.url = vVar;
        }

        public <T> a n(Class<? super T> type, T tag) {
            C1346t.f(type, "type");
            if (tag == null) {
                d().remove(type);
                return this;
            }
            if (d().isEmpty()) {
                l(new LinkedHashMap());
            }
            Map<Class<?>, Object> mapD = d();
            T tCast = type.cast(tag);
            C1346t.c(tCast);
            mapD.put(type, tCast);
            return this;
        }

        public a o(String url) {
            C1346t.f(url, "url");
            if (s.L(url, "ws:", true)) {
                String strSubstring = url.substring(3);
                C1346t.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                url = C1346t.n("http:", strSubstring);
            } else if (s.L(url, "wss:", true)) {
                String strSubstring2 = url.substring(4);
                C1346t.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                url = C1346t.n("https:", strSubstring2);
            }
            return p(v.INSTANCE.d(url));
        }

        public a p(v url) {
            C1346t.f(url, "url");
            m(url);
            return this;
        }

        public a(B request) {
            Map<Class<?>, Object> mapU;
            C1346t.f(request, "request");
            this.tags = new LinkedHashMap();
            this.url = request.getUrl();
            this.method = request.getMethod();
            this.body = request.getBody();
            if (request.c().isEmpty()) {
                mapU = new LinkedHashMap<>();
            } else {
                mapU = M.u(request.c());
            }
            this.tags = mapU;
            this.headers = request.getHeaders().g();
        }
    }
}
