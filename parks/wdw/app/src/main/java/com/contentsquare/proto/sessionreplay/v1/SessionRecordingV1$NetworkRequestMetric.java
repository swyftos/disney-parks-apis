package com.contentsquare.proto.sessionreplay.v1;

import androidx.security.crypto.MasterKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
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
    private String url_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String httpMethod_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$NetworkRequestMetric, a> implements l1 {
        public a A(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).y().putAll(map);
            return this;
        }

        public a B(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).z().putAll(map);
            return this;
        }

        public a C(Map<String, String> map) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).A().putAll(map);
            return this;
        }

        public a D(Map<String, String> map) {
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

        public a G(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).Y(jVar);
            return this;
        }

        public a I(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).Z(jVar);
            return this;
        }

        public a J(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).a0(jVar);
            return this;
        }

        public a L(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).b0(j);
            return this;
        }

        public a M(String str) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).c0(str);
            return this;
        }

        public a N(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).d0(jVar);
            return this;
        }

        public a O(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).e0(jVar);
            return this;
        }

        public a P(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).f0(jVar);
            return this;
        }

        public a Q(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).g0(jVar);
            return this;
        }

        public a R(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).h0(j);
            return this;
        }

        public a S(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).i0(jVar);
            return this;
        }

        public a T(com.google.protobuf.j jVar) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).j0(jVar);
            return this;
        }

        public a U(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).k0(j);
            return this;
        }

        public a V(String str) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).l0(str);
            return this;
        }

        public a W(int i) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).m0(i);
            return this;
        }

        public a X(long j) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).n0(j);
            return this;
        }

        public a Y(String str) {
            i();
            ((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).o0(str);
            return this;
        }

        public Map<String, String> u() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).E());
        }

        public Map<String, String> v() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).F());
        }

        public Map<String, String> w() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).G());
        }

        public Map<String, String> x() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).H());
        }

        public Map<String, String> y() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).I());
        }

        public Map<String, String> z() {
            return Collections.unmodifiableMap(((SessionRecordingV1$NetworkRequestMetric) ((GeneratedMessageLite.a) this).b).J());
        }

        private a() {
            super(SessionRecordingV1$NetworkRequestMetric.DEFAULT_INSTANCE);
        }
    }

    public static final class b {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    public static final class c {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    public static final class d {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    public static final class e {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    public static final class f {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    public static final class g {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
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
        this.source_ = ResidentOffersDataFactory.EMPTY_STRING;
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
        return P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> D() {
        return Q();
    }

    private b1<String, String> K() {
        if (!this.plainCustomRequestHeaders_.n()) {
            this.plainCustomRequestHeaders_ = this.plainCustomRequestHeaders_.r();
        }
        return this.plainCustomRequestHeaders_;
    }

    private b1<String, String> L() {
        if (!this.plainCustomResponseHeaders_.n()) {
            this.plainCustomResponseHeaders_ = this.plainCustomResponseHeaders_.r();
        }
        return this.plainCustomResponseHeaders_;
    }

    private b1<String, String> N() {
        if (!this.plainRequestBodyAttributes_.n()) {
            this.plainRequestBodyAttributes_ = this.plainRequestBodyAttributes_.r();
        }
        return this.plainRequestBodyAttributes_;
    }

    private b1<String, String> O() {
        if (!this.plainResponseBodyAttributes_.n()) {
            this.plainResponseBodyAttributes_ = this.plainResponseBodyAttributes_.r();
        }
        return this.plainResponseBodyAttributes_;
    }

    private b1<String, String> P() {
        if (!this.standardRequestHeaders_.n()) {
            this.standardRequestHeaders_ = this.standardRequestHeaders_.r();
        }
        return this.standardRequestHeaders_;
    }

    private b1<String, String> Q() {
        if (!this.standardResponseHeaders_.n()) {
            this.standardResponseHeaders_ = this.standardResponseHeaders_.r();
        }
        return this.standardResponseHeaders_;
    }

    private b1<String, String> R() {
        return this.plainCustomRequestHeaders_;
    }

    private b1<String, String> S() {
        return this.plainCustomResponseHeaders_;
    }

    private b1<String, String> T() {
        return this.plainRequestBodyAttributes_;
    }

    private b1<String, String> U() {
        return this.plainResponseBodyAttributes_;
    }

    private b1<String, String> V() {
        return this.standardRequestHeaders_;
    }

    private b1<String, String> W() {
        return this.standardResponseHeaders_;
    }

    public static a X() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 1;
        this.customRequestHeaders_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 2;
        this.customResponseHeaders_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 16;
        this.encryptedSymmetricKey_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(long j) {
        this.bitField0_ |= 32;
        this.encyptionPublicKeyId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(String str) {
        str.getClass();
        this.httpMethod_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 8;
        this.initializationVector_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 4;
        this.queryParameters_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 64;
        this.requestBody_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 512;
        this.requestBodyAttributes_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(long j) {
        this.requestTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 128;
        this.responseBody_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(com.google.protobuf.j jVar) {
        jVar.getClass();
        this.bitField0_ |= 1024;
        this.responseBodyAttributes_ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(long j) {
        this.responseTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(String str) {
        str.getClass();
        this.bitField0_ |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        this.source_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(int i) {
        this.statusCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(String str) {
        str.getClass();
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> y() {
        return K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> z() {
        return L();
    }

    public Map<String, String> E() {
        return Collections.unmodifiableMap(R());
    }

    public Map<String, String> F() {
        return Collections.unmodifiableMap(S());
    }

    public Map<String, String> G() {
        return Collections.unmodifiableMap(T());
    }

    public Map<String, String> H() {
        return Collections.unmodifiableMap(U());
    }

    public Map<String, String> I() {
        return Collections.unmodifiableMap(V());
    }

    public Map<String, String> J() {
        return Collections.unmodifiableMap(W());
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
