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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/u;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$a;", C4Constants.LogDomain.DEFAULT, "value", "getUnixTimestampMs", "()J", "d", "(J)V", "unixTimestampMs", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$b;", "getStartReason", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$b;", "c", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$b;)V", "startReason", C4Constants.LogDomain.DEFAULT, "getIsNewSession", "()Z", "b", "(Z)V", "isNewSession", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class u {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$RecordingStart.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.u$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/u$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/u;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart$a;)Lcom/contentsquare/proto/sessionreplay/v1/u;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ u a(SessionRecordingV1$RecordingStart.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new u(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ u(SessionRecordingV1$RecordingStart.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$RecordingStart a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$RecordingStart) generatedMessageLiteG;
    }

    @JvmName(name = "setIsNewSession")
    public final void b(boolean z) {
        this._builder.t(z);
    }

    @JvmName(name = "setStartReason")
    public final void c(SessionRecordingV1$RecordingStart.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this._builder.u(bVar);
    }

    @JvmName(name = "setUnixTimestampMs")
    public final void d(long j) {
        this._builder.v(j);
    }

    private u(SessionRecordingV1$RecordingStart.a aVar) {
        this._builder = aVar;
    }
}
