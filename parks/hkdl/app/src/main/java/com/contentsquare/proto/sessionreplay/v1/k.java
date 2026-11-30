package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/k;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress$a;", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class k {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$Gesture.LongPress.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/k$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/k;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress$a;)Lcom/contentsquare/proto/sessionreplay/v1/k;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ k a(SessionRecordingV1$Gesture.LongPress.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new k(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ k(SessionRecordingV1$Gesture.LongPress.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$Gesture.LongPress a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$Gesture.LongPress) generatedMessageLiteG;
    }

    private k(SessionRecordingV1$Gesture.LongPress.a aVar) {
        this._builder = aVar;
    }
}
