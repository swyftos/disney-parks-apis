package com.contentsquare.proto.sessionreplay.v1;

import androidx.security.crypto.MasterKey;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$NetworkRequestMetric extends GeneratedMessageLite<SessionRecordingV1$NetworkRequestMetric, a> implements l1 {
    public static final int CUSTOM_REQUEST_HEADERS_FIELD_NUMBER = 9;
    public static final int CUSTOM_RESPONSE_HEADERS_FIELD_NUMBER = 10;
    private static final SessionRecordingV1$NetworkRequestMetric DEFAULT_INSTANCE;
    public static final int ENCRYPTED_SYMMETRIC_KEY_FIELD_NUMBER = 13;
    public static final int ENCYPTION_PUBLIC_KEY_ID_FIELD_NUMBER = 14;
    public static final int HTTP_METHOD_FIELD_NUMBER = 3;
    public static final int INITIALIZATION_VECTOR_FIELD_NUMBER = 12;
    private static volatile y1<SessionRecordingV1$NetworkRequestMetric> PARSER = null;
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
    private com.google.protobuf.j customRequestHeaders_;
    private com.google.protobuf.j customResponseHeaders_;
    private com.google.protobuf.j encryptedSymmetricKey_;
    private long encyptionPublicKeyId_;
    private com.google.protobuf.j initializationVector_;
    private com.google.protobuf.j queryParameters_;
    private com.google.protobuf.j requestBodyAttributes_;
    private com.google.protobuf.j requestBody_;
    private long requestTime_;
    private com.google.protobuf.j responseBodyAttributes_;
    private com.google.protobuf.j responseBody_;
    private long responseTime_;
    private String source_;
    private int statusCode_;
    private long unixTimestampMs_;
    private b1<String, String> standardRequestHeaders_ = b1.i();
    private b1<String, String> standardResponseHeaders_ = b1.i();
    private b1<String, String> plainCustomRequestHeaders_ = b1.i();
    private b1<String, String> plainCustomResponseHeaders_ = b1.i();
    private b1<String, String> plainRequestBodyAttributes_ = b1.i();
    private b1<String, String> plainResponseBodyAttributes_ = b1.i();
    private String url_ = "";
    private String httpMethod_ = "";

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$NetworkRequestMetric, a> implements l1 {
        public a A(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).z().putAll(map);
            return this;
        }

        public a B(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).A().putAll(map);
            return this;
        }

        public a C(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).B().putAll(map);
            return this;
        }

        public a E(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).C().putAll(map);
            return this;
        }

        public a F(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).D().putAll(map);
            return this;
        }

        public a G(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).E().putAll(map);
            return this;
        }

        public a I(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).c0(jVar);
            return this;
        }

        public a J(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).e0(jVar);
            return this;
        }

        public a K(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).f0(jVar);
            return this;
        }

        public a L(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).g0(j);
            return this;
        }

        public a M(String str) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).h0(str);
            return this;
        }

        public a N(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).i0(jVar);
            return this;
        }

        public a O(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).j0(jVar);
            return this;
        }

        public a P(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).k0(jVar);
            return this;
        }

        public a Q(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).l0(jVar);
            return this;
        }

        public a R(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).m0(j);
            return this;
        }

        public a S(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).n0(jVar);
            return this;
        }

        public a T(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).o0(jVar);
            return this;
        }

        public a U(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).p0(j);
            return this;
        }

        public a V(String str) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).q0(str);
            return this;
        }

        public a W(int i) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).r0(i);
            return this;
        }

        public a X(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).s0(j);
            return this;
        }

        public a Y(String str) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).t0(str);
            return this;
        }

        public Map<String, String> u() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).F());
        }

        public Map<String, String> v() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).G());
        }

        public Map<String, String> w() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).H());
        }

        public Map<String, String> x() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).I());
        }

        public Map<String, String> y() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).J());
        }

        public Map<String, String> z() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).L());
        }

        private a() {
            super(SessionRecordingV1$NetworkRequestMetric.DEFAULT_INSTANCE);
        }
    }

    public static final class b {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, "", bVar, "");
        }
    }

    public static final class c {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, "", bVar, "");
        }
    }

    public static final class d {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, "", bVar, "");
        }
    }

    public static final class e {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, "", bVar, "");
        }
    }

    public static final class f {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, "", bVar, "");
        }
    }

    public static final class g {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, "", bVar, "");
        }
    }

    static {
        SessionRecordingV1$NetworkRequestMetric sessionRecordingV1$NetworkRequestMetric = new SessionRecordingV1$NetworkRequestMetric();
        DEFAULT_INSTANCE = sessionRecordingV1$NetworkRequestMetric;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$NetworkRequestMetric.class, sessionRecordingV1$NetworkRequestMetric);
    }

    private SessionRecordingV1$NetworkRequestMetric() {
        com.google.protobuf.j jVar = com.google.protobuf.j.b;
        this.customRequestHeaders_ = jVar;
        this.customResponseHeaders_ = jVar;
        this.queryParameters_ = jVar;
        this.initializationVector_ = jVar;
        this.encryptedSymmetricKey_ = jVar;
        this.requestBody_ = jVar;
        this.responseBody_ = jVar;
        this.source_ = "";
        this.requestBodyAttributes_ = jVar;
        this.responseBodyAttributes_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A() {
        return N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> B() {
        return O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> C() {
        return R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> D() {
        return S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> E() {
        return T();
    }

    private b1<String, String> M() {
        if (!this.plainCustomRequestHeaders_.n()) {
            this.plainCustomRequestHeaders_ = this.plainCustomRequestHeaders_.r();
        }
        return this.plainCustomRequestHeaders_;
    }

    private b1<String, String> N() {
        if (!this.plainCustomResponseHeaders_.n()) {
            this.plainCustomResponseHeaders_ = this.plainCustomResponseHeaders_.r();
        }
        return this.plainCustomResponseHeaders_;
    }

    private b1<String, String> O() {
        if (!this.plainRequestBodyAttributes_.n()) {
            this.plainRequestBodyAttributes_ = this.plainRequestBodyAttributes_.r();
        }
        return this.plainRequestBodyAttributes_;
    }

    private b1<String, String> R() {
        if (!this.plainResponseBodyAttributes_.n()) {
            this.plainResponseBodyAttributes_ = this.plainResponseBodyAttributes_.r();
        }
        return this.plainResponseBodyAttributes_;
    }

    private b1<String, String> S() {
        if (!this.standardRequestHeaders_.n()) {
            this.standardRequestHeaders_ = this.standardRequestHeaders_.r();
        }
        return this.standardRequestHeaders_;
    }

    private b1<String, String> T() {
        if (!this.standardResponseHeaders_.n()) {
            this.standardResponseHeaders_ = this.standardResponseHeaders_.r();
        }
        return this.standardResponseHeaders_;
    }

    private b1<String, String> U() {
        return this.plainCustomRequestHeaders_;
    }

    private b1<String, String> V() {
        return this.plainCustomResponseHeaders_;
    }

    private b1<String, String> W() {
        return this.plainRequestBodyAttributes_;
    }

    private b1<String, String> X() {
        return this.plainResponseBodyAttributes_;
    }

    private b1<String, String> Z() {
        return this.standardRequestHeaders_;
    }

    private b1<String, String> a0() {
        return this.standardResponseHeaders_;
    }

    public static a b0() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 1;
        this.customRequestHeaders_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 2;
        this.customResponseHeaders_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 16;
        this.encryptedSymmetricKey_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(long j) {
        this.bitField0_ |= 32;
        this.encyptionPublicKeyId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(String str) {
        str.getClass();
        this.httpMethod_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 8;
        this.initializationVector_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 4;
        this.queryParameters_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 64;
        this.requestBody_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 512;
        this.requestBodyAttributes_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(long j) {
        this.requestTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 128;
        this.responseBody_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 1024;
        this.responseBodyAttributes_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(long j) {
        this.responseTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(String str) {
        str.getClass();
        this.bitField0_ |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        this.source_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(int i) {
        this.statusCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(String str) {
        str.getClass();
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> z() {
        return M();
    }

    public Map<String, String> F() {
        return Collections.unmodifiableMap(U());
    }

    public Map<String, String> G() {
        return Collections.unmodifiableMap(V());
    }

    public Map<String, String> H() {
        return Collections.unmodifiableMap(W());
    }

    public Map<String, String> I() {
        return Collections.unmodifiableMap(X());
    }

    public Map<String, String> J() {
        return Collections.unmodifiableMap(Z());
    }

    public Map<String, String> L() {
        return Collections.unmodifiableMap(a0());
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
                y1<SessionRecordingV1$NetworkRequestMetric> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$NetworkRequestMetric.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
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
