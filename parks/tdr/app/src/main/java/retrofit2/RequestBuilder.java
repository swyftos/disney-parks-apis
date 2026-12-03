package retrofit2;

import Eb.C0325d;
import Eb.e;
import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import p050qb.B;
import p050qb.C;
import p050qb.s;
import p050qb.u;
import p050qb.v;
import p050qb.x;
import p050qb.y;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
final class RequestBuilder {
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private final v baseUrl;
    private C body;
    private x contentType;
    private s.a formBuilder;
    private final boolean hasBody;
    private final u.a headersBuilder;
    private final String method;
    private y.a multipartBuilder;
    private String relativeUrl;
    private final B.a requestBuilder = new B.a();
    private v.a urlBuilder;
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Pattern PATH_TRAVERSAL = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    private static class ContentTypeOverridingRequestBody extends C {
        private final x contentType;
        private final C delegate;

        ContentTypeOverridingRequestBody(C c, x xVar) {
            this.delegate = c;
            this.contentType = xVar;
        }

        @Override // p050qb.C
        public long contentLength() throws IOException {
            return this.delegate.contentLength();
        }

        @Override // p050qb.C
        /* JADX INFO: renamed from: contentType */
        public x getContentType() {
            return this.contentType;
        }

        @Override // p050qb.C
        public void writeTo(e eVar) throws IOException {
            this.delegate.writeTo(eVar);
        }
    }

    RequestBuilder(String str, v vVar, String str2, u uVar, x xVar, boolean z, boolean z2, boolean z3) {
        this.method = str;
        this.baseUrl = vVar;
        this.relativeUrl = str2;
        this.contentType = xVar;
        this.hasBody = z;
        if (uVar != null) {
            this.headersBuilder = uVar.g();
        } else {
            this.headersBuilder = new u.a();
        }
        if (z2) {
            this.formBuilder = new s.a();
        } else if (z3) {
            y.a aVar = new y.a();
            this.multipartBuilder = aVar;
            aVar.d(y.k);
        }
    }

    private static String canonicalizeForPath(String str, boolean z) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C0325d c0325d = new C0325d();
                c0325d.M(str, 0, iCharCount);
                canonicalizeForPath(c0325d, str, iCharCount, length, z);
                return c0325d.X0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    void addFormField(String str, String str2, boolean z) {
        if (z) {
            this.formBuilder.b(str, str2);
        } else {
            this.formBuilder.a(str, str2);
        }
    }

    void addHeader(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.headersBuilder.a(str, str2);
            return;
        }
        try {
            this.contentType = x.e(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e);
        }
    }

    void addHeaders(u uVar) {
        this.headersBuilder.b(uVar);
    }

    void addPart(u uVar, C c) {
        this.multipartBuilder.a(uVar, c);
    }

    void addPathParam(String str, String str2, boolean z) throws EOFException {
        if (this.relativeUrl == null) {
            throw new AssertionError();
        }
        String strCanonicalizeForPath = canonicalizeForPath(str2, z);
        String strReplace = this.relativeUrl.replace("{" + str + "}", strCanonicalizeForPath);
        if (!PATH_TRAVERSAL.matcher(strReplace).matches()) {
            this.relativeUrl = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    void addQueryParam(String str, String str2, boolean z) {
        String str3 = this.relativeUrl;
        if (str3 != null) {
            v.a aVarL = this.baseUrl.l(str3);
            this.urlBuilder = aVarL;
            if (aVarL == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
            this.relativeUrl = null;
        }
        if (z) {
            this.urlBuilder.a(str, str2);
        } else {
            this.urlBuilder.b(str, str2);
        }
    }

    <T> void addTag(Class<T> cls, T t) {
        this.requestBuilder.n(cls, t);
    }

    B.a get() {
        v vVarQ;
        v.a aVar = this.urlBuilder;
        if (aVar != null) {
            vVarQ = aVar.c();
        } else {
            vVarQ = this.baseUrl.q(this.relativeUrl);
            if (vVarQ == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        C contentTypeOverridingRequestBody = this.body;
        if (contentTypeOverridingRequestBody == null) {
            s.a aVar2 = this.formBuilder;
            if (aVar2 != null) {
                contentTypeOverridingRequestBody = aVar2.c();
            } else {
                y.a aVar3 = this.multipartBuilder;
                if (aVar3 != null) {
                    contentTypeOverridingRequestBody = aVar3.c();
                } else if (this.hasBody) {
                    contentTypeOverridingRequestBody = C.create((x) null, new byte[0]);
                }
            }
        }
        x xVar = this.contentType;
        if (xVar != null) {
            if (contentTypeOverridingRequestBody != null) {
                contentTypeOverridingRequestBody = new ContentTypeOverridingRequestBody(contentTypeOverridingRequestBody, xVar);
            } else {
                this.headersBuilder.a("Content-Type", xVar.getMediaType());
            }
        }
        return this.requestBuilder.p(vVarQ).f(this.headersBuilder.e()).g(this.method, contentTypeOverridingRequestBody);
    }

    void setBody(C c) {
        this.body = c;
    }

    void setRelativeUrl(Object obj) {
        this.relativeUrl = obj.toString();
    }

    void addPart(y.c cVar) {
        this.multipartBuilder.b(cVar);
    }

    private static void canonicalizeForPath(C0325d c0325d, String str, int i, int i2, boolean z) throws EOFException {
        C0325d c0325d2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt >= 32 && iCodePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(iCodePointAt) == -1 && (z || (iCodePointAt != 47 && iCodePointAt != 37))) {
                    c0325d.s1(iCodePointAt);
                } else {
                    if (c0325d2 == null) {
                        c0325d2 = new C0325d();
                    }
                    c0325d2.s1(iCodePointAt);
                    while (!c0325d2.r0()) {
                        byte b = c0325d2.readByte();
                        c0325d.s0(37);
                        char[] cArr = HEX_DIGITS;
                        c0325d.s0(cArr[((b & 255) >> 4) & 15]);
                        c0325d.s0(cArr[b & 15]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }
}
