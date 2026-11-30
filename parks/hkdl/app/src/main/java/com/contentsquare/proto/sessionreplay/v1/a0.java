package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR$\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010 \u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R$\u0010)\u001a\u00020$2\u0006\u0010\n\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/a0;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View;", "Lcom/google/protobuf/kotlin/DslList;", "value", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/google/protobuf/kotlin/DslList;Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$a;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$b;", "getFormat", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$b;", "d", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$b;)V", "format", C4Constants.LogDomain.DEFAULT, "getRecordingId", "()J", "f", "(J)V", "recordingId", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$ViewStyle;", "getStyle", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$ViewStyle;", "g", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$ViewStyle;)V", "style", "c", "()Lcom/google/protobuf/kotlin/DslList;", "children", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$GraphMetadata;", "getMetadata", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$GraphMetadata;", "e", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$GraphMetadata;)V", "metadata", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$View.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.a0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/a0$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/a0;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$View$a;)Lcom/contentsquare/proto/sessionreplay/v1/a0;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ a0 a(SessionRecordingV1$View.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new a0(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ a0(SessionRecordingV1$View.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$View a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$View) generatedMessageLiteG;
    }

    @JvmName(name = "addChildren")
    public final /* synthetic */ void b(DslList dslList, SessionRecordingV1$View sessionRecordingV1$View) {
        Intrinsics.checkNotNullParameter(dslList, "<this>");
        Intrinsics.checkNotNullParameter(sessionRecordingV1$View, "value");
        this._builder.t(sessionRecordingV1$View);
    }

    public final /* synthetic */ DslList c() {
        List<SessionRecordingV1$View> listU = this._builder.u();
        Intrinsics.checkNotNullExpressionValue(listU, "_builder.getChildrenList()");
        return new DslList(listU);
    }

    @JvmName(name = "setFormat")
    public final void d(SessionRecordingV1$View.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this._builder.v(bVar);
    }

    @JvmName(name = "setMetadata")
    public final void e(SessionRecordingV1$GraphMetadata sessionRecordingV1$GraphMetadata) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$GraphMetadata, "value");
        this._builder.w(sessionRecordingV1$GraphMetadata);
    }

    @JvmName(name = "setRecordingId")
    public final void f(long j) {
        this._builder.x(j);
    }

    @JvmName(name = "setStyle")
    public final void g(SessionRecordingV1$ViewStyle sessionRecordingV1$ViewStyle) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$ViewStyle, "value");
        this._builder.y(sessionRecordingV1$ViewStyle);
    }

    private a0(SessionRecordingV1$View.a aVar) {
        this._builder = aVar;
    }
}
