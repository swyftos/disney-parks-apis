package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u000e\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0010\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ9\u0010\u0011\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ9\u0010\u0012\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u000fJ9\u0010\u0013\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u000fJ9\u0010\u0014\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010$\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010'\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u001bR$\u0010*\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR$\u00100\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020+8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R#\u00103\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\b1\u00102R#\u00105\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\b4\u00102R$\u0010;\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010>\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R$\u0010A\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R$\u0010D\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u00108\"\u0004\bC\u0010:R$\u0010G\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R$\u0010J\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0019\"\u0004\bI\u0010\u001bR$\u0010M\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u00108\"\u0004\bL\u0010:R$\u0010P\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u00108\"\u0004\bO\u0010:R$\u0010S\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u001e\"\u0004\bR\u0010 R#\u0010U\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\bT\u00102R#\u0010W\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\bV\u00102R#\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\bX\u00102R$\u0010\\\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u00108\"\u0004\b[\u0010:R#\u0010^\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\b]\u00102R$\u0010a\u001a\u0002062\u0006\u0010\u0017\u001a\u0002068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u00108\"\u0004\b`\u0010:¨\u0006b"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/p;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric;", "Lcom/google/protobuf/kotlin/DslMap;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "map", C4Constants.LogDomain.DEFAULT, "l", "(Lcom/google/protobuf/kotlin/DslMap;Ljava/util/Map;)V", "m", "h", "i", "j", "k", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric$a;", C4Constants.LogDomain.DEFAULT, "value", "getUnixTimestampMs", "()J", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "(J)V", "unixTimestampMs", "getUrl", "()Ljava/lang/String;", "D", "(Ljava/lang/String;)V", "url", "getHttpMethod", "r", "httpMethod", "getRequestTime", "w", "requestTime", "getResponseTime", "z", "responseTime", C4Constants.LogDomain.DEFAULT, "getStatusCode", "()I", "B", "(I)V", "statusCode", "f", "()Lcom/google/protobuf/kotlin/DslMap;", "standardRequestHeaders", "g", "standardResponseHeaders", "Lcom/google/protobuf/h;", "getCustomRequestHeaders", "()Lcom/google/protobuf/h;", "n", "(Lcom/google/protobuf/h;)V", "customRequestHeaders", "getCustomResponseHeaders", "o", "customResponseHeaders", "getQueryParameters", "t", "queryParameters", "getInitializationVector", "s", "initializationVector", "getEncryptedSymmetricKey", "p", "encryptedSymmetricKey", "getEncyptionPublicKeyId", "q", "encyptionPublicKeyId", "getRequestBody", "u", "requestBody", "getResponseBody", "x", "responseBody", "getSource", "A", "source", "b", "plainCustomRequestHeaders", "c", "plainCustomResponseHeaders", "d", "plainRequestBodyAttributes", "getRequestBodyAttributes", "v", "requestBodyAttributes", "e", "plainResponseBodyAttributes", "getResponseBodyAttributes", "y", "responseBodyAttributes", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class p {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$NetworkRequestMetric.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.p$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/p$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/p;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric$a;)Lcom/contentsquare/proto/sessionreplay/v1/p;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ p a(SessionRecordingV1$NetworkRequestMetric.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new p(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ p(SessionRecordingV1$NetworkRequestMetric.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @JvmName(name = "setSource")
    public final void A(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.V(str);
    }

    @JvmName(name = "setStatusCode")
    public final void B(int i) {
        this._builder.Y(i);
    }

    @JvmName(name = "setUnixTimestampMs")
    public final void C(long j) {
        this._builder.Z(j);
    }

    @JvmName(name = "setUrl")
    public final void D(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.b0(str);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$NetworkRequestMetric a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$NetworkRequestMetric) generatedMessageLiteG;
    }

    @JvmName(name = "getPlainCustomRequestHeadersMap")
    public final /* synthetic */ DslMap b() {
        Map<String, String> mapT = this._builder.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "_builder.getPlainCustomRequestHeadersMap()");
        return new DslMap(mapT);
    }

    @JvmName(name = "getPlainCustomResponseHeadersMap")
    public final /* synthetic */ DslMap c() {
        Map<String, String> mapU = this._builder.u();
        Intrinsics.checkNotNullExpressionValue(mapU, "_builder.getPlainCustomResponseHeadersMap()");
        return new DslMap(mapU);
    }

    @JvmName(name = "getPlainRequestBodyAttributesMap")
    public final /* synthetic */ DslMap d() {
        Map<String, String> mapV = this._builder.v();
        Intrinsics.checkNotNullExpressionValue(mapV, "_builder.getPlainRequestBodyAttributesMap()");
        return new DslMap(mapV);
    }

    @JvmName(name = "getPlainResponseBodyAttributesMap")
    public final /* synthetic */ DslMap e() {
        Map<String, String> mapW = this._builder.w();
        Intrinsics.checkNotNullExpressionValue(mapW, "_builder.getPlainResponseBodyAttributesMap()");
        return new DslMap(mapW);
    }

    @JvmName(name = "getStandardRequestHeadersMap")
    public final /* synthetic */ DslMap f() {
        Map<String, String> mapX = this._builder.x();
        Intrinsics.checkNotNullExpressionValue(mapX, "_builder.getStandardRequestHeadersMap()");
        return new DslMap(mapX);
    }

    @JvmName(name = "getStandardResponseHeadersMap")
    public final /* synthetic */ DslMap g() {
        Map<String, String> mapY = this._builder.y();
        Intrinsics.checkNotNullExpressionValue(mapY, "_builder.getStandardResponseHeadersMap()");
        return new DslMap(mapY);
    }

    @JvmName(name = "putAllPlainCustomRequestHeaders")
    public final /* synthetic */ void h(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.z(map);
    }

    @JvmName(name = "putAllPlainCustomResponseHeaders")
    public final /* synthetic */ void i(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.C(map);
    }

    @JvmName(name = "putAllPlainRequestBodyAttributes")
    public final /* synthetic */ void j(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.D(map);
    }

    @JvmName(name = "putAllPlainResponseBodyAttributes")
    public final /* synthetic */ void k(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.E(map);
    }

    @JvmName(name = "putAllStandardRequestHeaders")
    public final /* synthetic */ void l(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.G(map);
    }

    @JvmName(name = "putAllStandardResponseHeaders")
    public final /* synthetic */ void m(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.H(map);
    }

    @JvmName(name = "setCustomRequestHeaders")
    public final void n(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.I(hVar);
    }

    @JvmName(name = "setCustomResponseHeaders")
    public final void o(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.J(hVar);
    }

    @JvmName(name = "setEncryptedSymmetricKey")
    public final void p(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.K(hVar);
    }

    @JvmName(name = "setEncyptionPublicKeyId")
    public final void q(long j) {
        this._builder.L(j);
    }

    @JvmName(name = "setHttpMethod")
    public final void r(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.M(str);
    }

    @JvmName(name = "setInitializationVector")
    public final void s(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.N(hVar);
    }

    @JvmName(name = "setQueryParameters")
    public final void t(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.O(hVar);
    }

    @JvmName(name = "setRequestBody")
    public final void u(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.P(hVar);
    }

    @JvmName(name = "setRequestBodyAttributes")
    public final void v(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.Q(hVar);
    }

    @JvmName(name = "setRequestTime")
    public final void w(long j) {
        this._builder.R(j);
    }

    @JvmName(name = "setResponseBody")
    public final void x(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.S(hVar);
    }

    @JvmName(name = "setResponseBodyAttributes")
    public final void y(com.google.protobuf.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.T(hVar);
    }

    @JvmName(name = "setResponseTime")
    public final void z(long j) {
        this._builder.U(j);
    }

    private p(SessionRecordingV1$NetworkRequestMetric.a aVar) {
        this._builder = aVar;
    }
}
