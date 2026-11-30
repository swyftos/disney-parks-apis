package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/d;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash$a;", ResidentOffersDataFactory.EMPTY_STRING, "value", "getUnixTimestampMs", "()J", "e", "(J)V", "unixTimestampMs", "getCrashId", "b", "crashId", "getRelativeTime", "d", "relativeTime", ResidentOffersDataFactory.EMPTY_STRING, "getErrorSource", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "errorSource", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final SessionRecordingV1$Crash.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/d$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/d;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash$a;)Lcom/contentsquare/proto/sessionreplay/v1/d;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ d a(SessionRecordingV1$Crash.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new d(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ d(SessionRecordingV1$Crash.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$Crash a() {
        GeneratedMessageLite generatedMessageLiteF = this._builder.f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "_builder.build()");
        return (SessionRecordingV1$Crash) generatedMessageLiteF;
    }

    @JvmName(name = "setCrashId")
    public final void b(long j) {
        this._builder.u(j);
    }

    @JvmName(name = "setErrorSource")
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.v(str);
    }

    @JvmName(name = "setRelativeTime")
    public final void d(long j) {
        this._builder.w(j);
    }

    @JvmName(name = "setUnixTimestampMs")
    public final void e(long j) {
        this._builder.x(j);
    }

    private d(SessionRecordingV1$Crash.a aVar) {
        this._builder = aVar;
    }
}
