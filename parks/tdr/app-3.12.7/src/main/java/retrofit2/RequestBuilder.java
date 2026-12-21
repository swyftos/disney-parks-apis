package retrofit2;

import Eb.C0797d;
import Eb.e;
import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import p221qb.B;
import p221qb.C;
import p221qb.s;
import p221qb.u;
import p221qb.v;
import p221qb.x;
import p221qb.y;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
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

        ContentTypeOverridingRequestBody(C c10, x xVar) {
            this.delegate = c10;
            this.contentType = xVar;
        }

        @Override // p221qb.C
        public long contentLength() throws IOException {
            return this.delegate.contentLength();
        }

        @Override // p221qb.C
        /* JADX INFO: renamed from: contentType */
        public x getContentType() {
            return this.contentType;
        }

        @Override // p221qb.C
        public void writeTo(e eVar) throws IOException {
            this.delegate.writeTo(eVar);
        }
    }

    RequestBuilder(String str, v vVar, String str2, u uVar, x xVar, boolean z10, boolean z11, boolean z12) {
        this.method = str;
        this.baseUrl = vVar;
        this.relativeUrl = str2;
        this.contentType = xVar;
        this.hasBody = z10;
        if (uVar != null) {
            this.headersBuilder = uVar.g();
        } else {
            this.headersBuilder = new u.a();
        }
        if (z11) {
            this.formBuilder = new s.a();
        } else if (z12) {
            y.a aVar = new y.a();
            this.multipartBuilder = aVar;
            aVar.d(y.f50828k);
        }
    }

    private static String canonicalizeForPath(String str, boolean z10) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C0797d c0797d = new C0797d();
                c0797d.P(str, 0, iCharCount);
                canonicalizeForPath(c0797d, str, iCharCount, length, z10);
                return c0797d.X0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    void addFormField(String str, String str2, boolean z10) {
        if (z10) {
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
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e10);
        }
    }

    void addHeaders(u uVar) {
        this.headersBuilder.b(uVar);
    }

    void addPart(u uVar, C c10) {
        this.multipartBuilder.a(uVar, c10);
    }

    void addPathParam(String str, String str2, boolean z10) throws EOFException {
        if (this.relativeUrl == null) {
            throw new AssertionError();
        }
        String strCanonicalizeForPath = canonicalizeForPath(str2, z10);
        String strReplace = this.relativeUrl.replace("{" + str + "}", strCanonicalizeForPath);
        if (!PATH_TRAVERSAL.matcher(strReplace).matches()) {
            this.relativeUrl = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    void addQueryParam(String str, String str2, boolean z10) {
        String str3 = this.relativeUrl;
        if (str3 != null) {
            v.a aVarL = this.baseUrl.l(str3);
            this.urlBuilder = aVarL;
            if (aVarL == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
            this.relativeUrl = null;
        }
        if (z10) {
            this.urlBuilder.a(str, str2);
        } else {
            this.urlBuilder.b(str, str2);
        }
    }

    <T> void addTag(Class<T> cls, T t10) {
        this.requestBuilder.g(cls, t10);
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
        return this.requestBuilder.i(vVarQ).d(this.headersBuilder.e()).e(this.method, contentTypeOverridingRequestBody);
    }

    void setBody(C c10) {
        this.body = c10;
    }

    void setRelativeUrl(Object obj) {
        this.relativeUrl = obj.toString();
    }

    void addPart(y.c cVar) {
        this.multipartBuilder.b(cVar);
    }

    private static void canonicalizeForPath(C0797d c0797d, String str, int i10, int i11, boolean z10) throws EOFException {
        C0797d c0797d2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt >= 32 && iCodePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(iCodePointAt) == -1 && (z10 || (iCodePointAt != 47 && iCodePointAt != 37))) {
                    c0797d.s1(iCodePointAt);
                } else {
                    if (c0797d2 == null) {
                        c0797d2 = new C0797d();
                    }
                    c0797d2.s1(iCodePointAt);
                    while (!c0797d2.u0()) {
                        byte b10 = c0797d2.readByte();
                        c0797d.v0(37);
                        char[] cArr = HEX_DIGITS;
                        c0797d.v0(cArr[((b10 & 255) >> 4) & 15]);
                        c0797d.v0(cArr[b10 & 15]);
                    }
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }
}
