package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$NetworkRequestMetric extends GeneratedMessageLite<SessionRecordingV1$NetworkRequestMetric, a> implements r0 {
    public static final int CUSTOM_REQUEST_HEADERS_FIELD_NUMBER = 9;
    public static final int CUSTOM_RESPONSE_HEADERS_FIELD_NUMBER = 10;
    private static final SessionRecordingV1$NetworkRequestMetric DEFAULT_INSTANCE;
    public static final int ENCRYPTED_SYMMETRIC_KEY_FIELD_NUMBER = 13;
    public static final int ENCYPTION_PUBLIC_KEY_ID_FIELD_NUMBER = 14;
    public static final int HTTP_METHOD_FIELD_NUMBER = 3;
    public static final int INITIALIZATION_VECTOR_FIELD_NUMBER = 12;
    private static volatile y0<SessionRecordingV1$NetworkRequestMetric> PARSER = null;
    public static final int PLAIN_CUSTOM_REQUEST_HEADERS_FIELD_NUMBER = 18;
    public static final int PLAIN_CUSTOM_RESPONSE_HEADERS_FIELD_NUMBER = 19;
    public static final int PLAIN_REQUEST_BODY_ATTRIBUTES_FIELD_NUMBER = 20;
    public static final int PLAIN_RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER = 22;
    public static final int QUERY_PARAMETERS_FIELD_NUMBER = 11;
    public static final int REQUEST_BODY_ATTRIBUTES_FIELD_NUMBER = 21;
    public static final int REQUEST_BODY_FIELD_NUMBER = 15;
    public static final int REQUEST_TIME_FIELD_NUMBER = 4;
    public static final int RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER = 23;
    public static final int RESPONSE_BODY_FIELD_NUMBER = 16;
    public static final int RESPONSE_TIME_FIELD_NUMBER = 5;
    public static final int SOURCE_FIELD_NUMBER = 17;
    public static final int STANDARD_REQUEST_HEADERS_FIELD_NUMBER = 7;
    public static final int STANDARD_RESPONSE_HEADERS_FIELD_NUMBER = 8;
    public static final int STATUS_CODE_FIELD_NUMBER = 6;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int URL_FIELD_NUMBER = 2;
    private int bitField0_;
    private com.google.protobuf.h customRequestHeaders_;
    private com.google.protobuf.h customResponseHeaders_;
    private com.google.protobuf.h encryptedSymmetricKey_;
    private long encyptionPublicKeyId_;
    private com.google.protobuf.h initializationVector_;
    private com.google.protobuf.h queryParameters_;
    private com.google.protobuf.h requestBodyAttributes_;
    private com.google.protobuf.h requestBody_;
    private long requestTime_;
    private com.google.protobuf.h responseBodyAttributes_;
    private com.google.protobuf.h responseBody_;
    private long responseTime_;
    private String source_;
    private int statusCode_;
    private long unixTimestampMs_;
    private k0<String, String> standardRequestHeaders_ = k0.h();
    private k0<String, String> standardResponseHeaders_ = k0.h();
    private k0<String, String> plainCustomRequestHeaders_ = k0.h();
    private k0<String, String> plainCustomResponseHeaders_ = k0.h();
    private k0<String, String> plainRequestBodyAttributes_ = k0.h();
    private k0<String, String> plainResponseBodyAttributes_ = k0.h();
    private String url_ = C4Constants.LogDomain.DEFAULT;
    private String httpMethod_ = C4Constants.LogDomain.DEFAULT;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$NetworkRequestMetric, a> implements r0 {
        public a C(Map<String, String> map) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).B().putAll(map);
            return this;
        }

        public a D(Map<String, String> map) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).C().putAll(map);
            return this;
        }

        public a E(Map<String, String> map) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).D().putAll(map);
            return this;
        }

        public a G(Map<String, String> map) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).E().putAll(map);
            return this;
        }

        public a H(Map<String, String> map) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).F().putAll(map);
            return this;
        }

        public a I(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).a0(hVar);
            return this;
        }

        public a J(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).b0(hVar);
            return this;
        }

        public a K(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).c0(hVar);
            return this;
        }

        public a L(long j) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).d0(j);
            return this;
        }

        public a M(String str) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).e0(str);
            return this;
        }

        public a N(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).f0(hVar);
            return this;
        }

        public a O(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).g0(hVar);
            return this;
        }

        public a P(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).h0(hVar);
            return this;
        }

        public a Q(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).i0(hVar);
            return this;
        }

        public a R(long j) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).j0(j);
            return this;
        }

        public a S(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).k0(hVar);
            return this;
        }

        public a T(com.google.protobuf.h hVar) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).l0(hVar);
            return this;
        }

        public a U(long j) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).m0(j);
            return this;
        }

        public a V(String str) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).n0(str);
            return this;
        }

        public a Y(int i) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).o0(i);
            return this;
        }

        public a Z(long j) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).p0(j);
            return this;
        }

        public a b0(String str) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).q0(str);
            return this;
        }

        public Map<String, String> t() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).G());
        }

        public Map<String, String> u() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).H());
        }

        public Map<String, String> v() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).I());
        }

        public Map<String, String> w() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).J());
        }

        public Map<String, String> x() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).K());
        }

        public Map<String, String> y() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).L());
        }

        public a z(Map<String, String> map) {
            k();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).z().putAll(map);
            return this;
        }

        private a() {
            super(SessionRecordingV1$NetworkRequestMetric.DEFAULT_INSTANCE);
        }
    }

    public static final class b {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
        }
    }

    public static final class c {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
        }
    }

    public static final class d {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
        }
    }

    public static final class e {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
        }
    }

    public static final class f {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
        }
    }

    public static final class g {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
        }
    }

    static {
        SessionRecordingV1$NetworkRequestMetric sessionRecordingV1$NetworkRequestMetric = new SessionRecordingV1$NetworkRequestMetric();
        DEFAULT_INSTANCE = sessionRecordingV1$NetworkRequestMetric;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$NetworkRequestMetric.class, sessionRecordingV1$NetworkRequestMetric);
    }

    private SessionRecordingV1$NetworkRequestMetric() {
        com.google.protobuf.h hVar = com.google.protobuf.h.b;
        this.customRequestHeaders_ = hVar;
        this.customResponseHeaders_ = hVar;
        this.queryParameters_ = hVar;
        this.initializationVector_ = hVar;
        this.encryptedSymmetricKey_ = hVar;
        this.requestBody_ = hVar;
        this.responseBody_ = hVar;
        this.source_ = C4Constants.LogDomain.DEFAULT;
        this.requestBodyAttributes_ = hVar;
        this.responseBodyAttributes_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> B() {
        return N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> C() {
        return O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> D() {
        return P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> E() {
        return Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> F() {
        return R();
    }

    private k0<String, String> M() {
        if (!this.plainCustomRequestHeaders_.m()) {
            this.plainCustomRequestHeaders_ = this.plainCustomRequestHeaders_.p();
        }
        return this.plainCustomRequestHeaders_;
    }

    private k0<String, String> N() {
        if (!this.plainCustomResponseHeaders_.m()) {
            this.plainCustomResponseHeaders_ = this.plainCustomResponseHeaders_.p();
        }
        return this.plainCustomResponseHeaders_;
    }

    private k0<String, String> O() {
        if (!this.plainRequestBodyAttributes_.m()) {
            this.plainRequestBodyAttributes_ = this.plainRequestBodyAttributes_.p();
        }
        return this.plainRequestBodyAttributes_;
    }

    private k0<String, String> P() {
        if (!this.plainResponseBodyAttributes_.m()) {
            this.plainResponseBodyAttributes_ = this.plainResponseBodyAttributes_.p();
        }
        return this.plainResponseBodyAttributes_;
    }

    private k0<String, String> Q() {
        if (!this.standardRequestHeaders_.m()) {
            this.standardRequestHeaders_ = this.standardRequestHeaders_.p();
        }
        return this.standardRequestHeaders_;
    }

    private k0<String, String> R() {
        if (!this.standardResponseHeaders_.m()) {
            this.standardResponseHeaders_ = this.standardResponseHeaders_.p();
        }
        return this.standardResponseHeaders_;
    }

    private k0<String, String> S() {
        return this.plainCustomRequestHeaders_;
    }

    private k0<String, String> T() {
        return this.plainCustomResponseHeaders_;
    }

    private k0<String, String> U() {
        return this.plainRequestBodyAttributes_;
    }

    private k0<String, String> V() {
        return this.plainResponseBodyAttributes_;
    }

    private k0<String, String> W() {
        return this.standardRequestHeaders_;
    }

    private k0<String, String> Y() {
        return this.standardResponseHeaders_;
    }

    public static a Z() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 1;
        this.customRequestHeaders_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 2;
        this.customResponseHeaders_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 16;
        this.encryptedSymmetricKey_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(long j) {
        this.bitField0_ |= 32;
        this.encyptionPublicKeyId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(String str) {
        str.getClass();
        this.httpMethod_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 8;
        this.initializationVector_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 4;
        this.queryParameters_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 64;
        this.requestBody_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 512;
        this.requestBodyAttributes_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(long j) {
        this.requestTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 128;
        this.responseBody_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(com.google.protobuf.h hVar) {
        hVar.getClass();
        this.bitField0_ |= 1024;
        this.responseBodyAttributes_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(long j) {
        this.responseTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(String str) {
        str.getClass();
        this.bitField0_ |= 256;
        this.source_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(int i) {
        this.statusCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(String str) {
        str.getClass();
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> z() {
        return M();
    }

    public Map<String, String> G() {
        return Collections.unmodifiableMap(S());
    }

    public Map<String, String> H() {
        return Collections.unmodifiableMap(T());
    }

    public Map<String, String> I() {
        return Collections.unmodifiableMap(U());
    }

    public Map<String, String> J() {
        return Collections.unmodifiableMap(V());
    }

    public Map<String, String> K() {
        return Collections.unmodifiableMap(W());
    }

    public Map<String, String> L() {
        return Collections.unmodifiableMap(Y());
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        switch (x.a[eVar.ordinal()]) {
            case 1:
                return new SessionRecordingV1$NetworkRequestMetric();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0006\u0000\u0000\u0001\u0003\u0002Ȉ\u0003Ȉ\u0004\u0003\u0005\u0003\u0006\u000b\u00072\b2\tည\u0000\nည\u0001\u000bည\u0002\fည\u0003\rည\u0004\u000eတ\u0005\u000fည\u0006\u0010ည\u0007\u0011ለ\b\u00122\u00132\u00142\u0015ည\t\u00162\u0017ည\n", new Object[]{"bitField0_", "unixTimestampMs_", "url_", "httpMethod_", "requestTime_", "responseTime_", "statusCode_", "standardRequestHeaders_", f.a, "standardResponseHeaders_", g.a, "customRequestHeaders_", "customResponseHeaders_", "queryParameters_", "initializationVector_", "encryptedSymmetricKey_", "encyptionPublicKeyId_", "requestBody_", "responseBody_", "source_", "plainCustomRequestHeaders_", b.a, "plainCustomResponseHeaders_", c.a, "plainRequestBodyAttributes_", d.a, "requestBodyAttributes_", "plainResponseBodyAttributes_", e.a, "responseBodyAttributes_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$NetworkRequestMetric> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$NetworkRequestMetric.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
