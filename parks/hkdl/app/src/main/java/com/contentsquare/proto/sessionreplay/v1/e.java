package com.contentsquare.proto.sessionreplay.v1;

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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u000e\u001a\u00020\r*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR#\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R$\u0010%\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001b¨\u0006&"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/e;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError;", "Lcom/google/protobuf/kotlin/DslMap;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "map", C4Constants.LogDomain.DEFAULT, "c", "(Lcom/google/protobuf/kotlin/DslMap;Ljava/util/Map;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError$a;", "value", "getMessage", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "message", C4Constants.LogDomain.DEFAULT, "getRelativeTime", "()J", "f", "(J)V", "relativeTime", "b", "()Lcom/google/protobuf/kotlin/DslMap;", "customAttributes", "getErrorSource", "d", "errorSource", "getUnixTimestampMs", "g", "unixTimestampMs", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class e {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$CustomError.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/e$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/e;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError$a;)Lcom/contentsquare/proto/sessionreplay/v1/e;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ e a(SessionRecordingV1$CustomError.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new e(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ e(SessionRecordingV1$CustomError.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$CustomError a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$CustomError) generatedMessageLiteG;
    }

    @JvmName(name = "getCustomAttributesMap")
    public final /* synthetic */ DslMap b() {
        Map<String, String> mapT = this._builder.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "_builder.getCustomAttributesMap()");
        return new DslMap(mapT);
    }

    @JvmName(name = "putAllCustomAttributes")
    public final /* synthetic */ void c(DslMap dslMap, Map map) {
        Intrinsics.checkNotNullParameter(dslMap, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this._builder.u(map);
    }

    @JvmName(name = "setErrorSource")
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.v(str);
    }

    @JvmName(name = "setMessage")
    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.w(str);
    }

    @JvmName(name = "setRelativeTime")
    public final void f(long j) {
        this._builder.x(j);
    }

    @JvmName(name = "setUnixTimestampMs")
    public final void g(long j) {
        this._builder.y(j);
    }

    private e(SessionRecordingV1$CustomError.a aVar) {
        this._builder = aVar;
    }
}
