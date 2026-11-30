package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nNetworkSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/NetworkSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NetworkRequestMetricKt.kt\ncom/contentsquare/proto/sessionreplay/v1/NetworkRequestMetricKtKt\n*L\n1#1,132:1\n11#2:133\n1#3:134\n1#3:136\n1#3:137\n11#4:135\n*S KotlinDebug\n*F\n+ 1 NetworkSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/NetworkSrEvent\n*L\n26#1:133\n26#1:134\n27#1:136\n27#1:135\n*E\n"})
public final class l4 extends da {
    public final ui.b b;
    public final aj.c c;

    public static final class a extends Lambda implements Function1<Map.Entry<? extends String, ? extends String>, CharSequence> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Intrinsics.checkNotNullParameter(entry, "it");
            return ((String) entry.getKey()) + ": " + ((String) entry.getValue());
        }
    }

    public l4(ui.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "event");
        this.b = bVar;
        this.c = new aj.c(null, 1, null);
        b(bVar.getTimestampMs());
    }

    public static void d(String str, StringBuilder sb, byte[] bArr, Map map) {
        StringBuilder sb2;
        Set setEntrySet;
        Set setEntrySet2;
        if (bArr == null && (map == null || map.isEmpty())) {
            return;
        }
        sb.append(str.concat(": ["));
        if (map == null || (setEntrySet2 = map.entrySet()) == null) {
            sb2 = sb;
        } else {
            sb2 = sb;
        }
        if (bArr != null) {
            if (map != null && (setEntrySet = map.entrySet()) != null && (!setEntrySet.isEmpty())) {
                sb2.append(", ");
            }
            sb2.append("(encrypted)");
        }
        sb2.append("]");
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.p.a aVar = com.contentsquare.proto.sessionreplay.v1.p.b;
        SessionRecordingV1.NetworkRequestMetric.a aVarZ = SessionRecordingV1.NetworkRequestMetric.Z();
        Intrinsics.checkNotNullExpressionValue(aVarZ, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.p pVarA = aVar.a(aVarZ);
        pVarA.C(this.b.getTimestampMs());
        pVarA.r(this.b.getHttpMethod());
        pVarA.D(this.b.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String());
        pVarA.B(this.b.getStatusCode());
        pVarA.z(this.b.getResponseTime());
        pVarA.w(this.b.getRequestTime());
        pVarA.A(this.b.getSource());
        byte[] queryParameters = this.b.getQueryParameters();
        if (queryParameters != null) {
            com.google.protobuf.h hVarG = com.google.protobuf.h.g(queryParameters);
            Intrinsics.checkNotNullExpressionValue(hVarG, "copyFrom(it)");
            pVarA.t(hVarG);
        }
        byte[] initializationVector = this.b.getInitializationVector();
        if (initializationVector != null) {
            com.google.protobuf.h hVarG2 = com.google.protobuf.h.g(initializationVector);
            Intrinsics.checkNotNullExpressionValue(hVarG2, "copyFrom(it)");
            pVarA.s(hVarG2);
        }
        byte[] requestBody = this.b.getRequestBody();
        if (requestBody != null) {
            com.google.protobuf.h hVarG3 = com.google.protobuf.h.g(requestBody);
            Intrinsics.checkNotNullExpressionValue(hVarG3, "copyFrom(it)");
            pVarA.u(hVarG3);
        }
        byte[] responseBody = this.b.getResponseBody();
        if (responseBody != null) {
            com.google.protobuf.h hVarG4 = com.google.protobuf.h.g(responseBody);
            Intrinsics.checkNotNullExpressionValue(hVarG4, "copyFrom(it)");
            pVarA.x(hVarG4);
        }
        byte[] encryptedSymmetricKey = this.b.getEncryptedSymmetricKey();
        if (encryptedSymmetricKey != null) {
            com.google.protobuf.h hVarG5 = com.google.protobuf.h.g(encryptedSymmetricKey);
            Intrinsics.checkNotNullExpressionValue(hVarG5, "copyFrom(it)");
            pVarA.p(hVarG5);
        }
        Long encryptionPublicKeyId = this.b.getEncryptionPublicKeyId();
        if (encryptionPublicKeyId != null) {
            pVarA.q(encryptionPublicKeyId.longValue());
        }
        ui.b bVar = this.b;
        Map<String, String> mapM = bVar.m();
        if (mapM != null) {
            pVarA.j(pVarA.d(), mapM);
        }
        Map<String, String> mapN = bVar.n();
        if (mapN != null) {
            pVarA.k(pVarA.e(), mapN);
        }
        byte[] requestBodyAttributes = bVar.getRequestBodyAttributes();
        if (requestBodyAttributes != null) {
            com.google.protobuf.h hVarG6 = com.google.protobuf.h.g(requestBodyAttributes);
            Intrinsics.checkNotNullExpressionValue(hVarG6, "copyFrom(it)");
            pVarA.v(hVarG6);
        }
        byte[] responseBodyAttributes = bVar.getResponseBodyAttributes();
        if (responseBodyAttributes != null) {
            com.google.protobuf.h hVarG7 = com.google.protobuf.h.g(responseBodyAttributes);
            Intrinsics.checkNotNullExpressionValue(hVarG7, "copyFrom(it)");
            pVarA.y(hVarG7);
        }
        ui.b bVar2 = this.b;
        Map<String, String> mapA = bVar2.A();
        if (mapA != null) {
            pVarA.l(pVarA.f(), mapA);
        }
        Map<String, String> mapB = bVar2.B();
        if (mapB != null) {
            pVarA.m(pVarA.g(), mapB);
        }
        byte[] customRequestHeaders = bVar2.getCustomRequestHeaders();
        if (customRequestHeaders != null) {
            com.google.protobuf.h hVarG8 = com.google.protobuf.h.g(customRequestHeaders);
            Intrinsics.checkNotNullExpressionValue(hVarG8, "copyFrom(it)");
            pVarA.n(hVarG8);
        }
        byte[] customResponseHeaders = bVar2.getCustomResponseHeaders();
        if (customResponseHeaders != null) {
            com.google.protobuf.h hVarG9 = com.google.protobuf.h.g(customResponseHeaders);
            Intrinsics.checkNotNullExpressionValue(hVarG9, "copyFrom(it)");
            pVarA.o(hVarG9);
        }
        Map<String, String> mapK = bVar2.k();
        if (mapK != null) {
            pVarA.h(pVarA.b(), mapK);
        }
        Map<String, String> mapL = bVar2.l();
        if (mapL != null) {
            pVarA.i(pVarA.c(), mapL);
        }
        gVarA.j(pVarA.a());
        return gVarA.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l4) && Intrinsics.areEqual(this.b, ((l4) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "NetworkSrEvent(event=" + this.b + ')';
    }
}
