package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR$\u0010%\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R$\u0010(\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR$\u0010+\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010\u0015¨\u0006,"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/o;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError$a;", C4Constants.LogDomain.DEFAULT, "value", "getRelativeTime", "()J", "h", "(J)V", "relativeTime", C4Constants.LogDomain.DEFAULT, "getMessage", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "message", "getFilename", "d", "filename", C4Constants.LogDomain.DEFAULT, "getLineNumber", "()I", "e", "(I)V", "lineNumber", "getColNumber", "b", "colNumber", "getErrorSource", "c", "errorSource", "getUnixTimestampMs", "i", "unixTimestampMs", "getPageUrl", "g", "pageUrl", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class o {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$JsError.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.o$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/o$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/o;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError$a;)Lcom/contentsquare/proto/sessionreplay/v1/o;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ o a(SessionRecordingV1$JsError.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new o(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ o(SessionRecordingV1$JsError.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$JsError a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$JsError) generatedMessageLiteG;
    }

    @JvmName(name = "setColNumber")
    public final void b(int i) {
        this._builder.t(i);
    }

    @JvmName(name = "setErrorSource")
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.u(str);
    }

    @JvmName(name = "setFilename")
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.v(str);
    }

    @JvmName(name = "setLineNumber")
    public final void e(int i) {
        this._builder.w(i);
    }

    @JvmName(name = "setMessage")
    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.x(str);
    }

    @JvmName(name = "setPageUrl")
    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.y(str);
    }

    @JvmName(name = "setRelativeTime")
    public final void h(long j) {
        this._builder.z(j);
    }

    @JvmName(name = "setUnixTimestampMs")
    public final void i(long j) {
        this._builder.C(j);
    }

    private o(SessionRecordingV1$JsError.a aVar) {
        this._builder = aVar;
    }
}
