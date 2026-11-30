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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/h;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag$a;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$b;", "value", "getDirection", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$b;", "b", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$b;)V", "direction", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final SessionRecordingV1$Gesture.Drag.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/h$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/h;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag$a;)Lcom/contentsquare/proto/sessionreplay/v1/h;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ h a(SessionRecordingV1$Gesture.Drag.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new h(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ h(SessionRecordingV1$Gesture.Drag.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$Gesture.Drag a() {
        GeneratedMessageLite generatedMessageLiteF = this._builder.f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "_builder.build()");
        return (SessionRecordingV1$Gesture.Drag) generatedMessageLiteF;
    }

    @JvmName(name = "setDirection")
    public final void b(SessionRecordingV1$Gesture.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this._builder.u(bVar);
    }

    private h(SessionRecordingV1$Gesture.Drag.a aVar) {
        this._builder = aVar;
    }
}
