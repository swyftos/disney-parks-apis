package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/i;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "a", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGestureKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GestureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n1#2:371\n*E\n"})
public final class i {
    public static final i a = new i();

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010+\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020&8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/i$a;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$a;", C4Constants.LogDomain.DEFAULT, "value", "getViewId", "()J", "g", "(J)V", "viewId", "getUnixTimestampMs", "f", "unixTimestampMs", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Tap;", "getTap", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Tap;", "e", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Tap;)V", "tap", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress;", "getLongPress", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress;", "d", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$LongPress;)V", "longPress", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag;", "getDrag", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag;", "b", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Drag;)V", "drag", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Flick;", "getFlick", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Flick;", "c", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$Flick;)V", "flick", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @ProtoDslMarker
    public static final class a {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SessionRecordingV1$Gesture.a _builder;

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.i$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/i$a$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/i$a;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture$a;)Lcom/contentsquare/proto/sessionreplay/v1/i$a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ a a(SessionRecordingV1$Gesture.a builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new a(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ a(SessionRecordingV1$Gesture.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar);
        }

        @PublishedApi
        public final /* synthetic */ SessionRecordingV1$Gesture a() {
            GeneratedMessageLite generatedMessageLiteG = this._builder.g();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
            return (SessionRecordingV1$Gesture) generatedMessageLiteG;
        }

        @JvmName(name = "setDrag")
        public final void b(SessionRecordingV1$Gesture.Drag drag) {
            Intrinsics.checkNotNullParameter(drag, "value");
            this._builder.t(drag);
        }

        @JvmName(name = "setFlick")
        public final void c(SessionRecordingV1$Gesture.Flick flick) {
            Intrinsics.checkNotNullParameter(flick, "value");
            this._builder.u(flick);
        }

        @JvmName(name = "setLongPress")
        public final void d(SessionRecordingV1$Gesture.LongPress longPress) {
            Intrinsics.checkNotNullParameter(longPress, "value");
            this._builder.v(longPress);
        }

        @JvmName(name = "setTap")
        public final void e(SessionRecordingV1$Gesture.Tap tap) {
            Intrinsics.checkNotNullParameter(tap, "value");
            this._builder.w(tap);
        }

        @JvmName(name = "setUnixTimestampMs")
        public final void f(long j) {
            this._builder.x(j);
        }

        @JvmName(name = "setViewId")
        public final void g(long j) {
            this._builder.y(j);
        }

        private a(SessionRecordingV1$Gesture.a aVar) {
            this._builder = aVar;
        }
    }

    private i() {
    }
}
