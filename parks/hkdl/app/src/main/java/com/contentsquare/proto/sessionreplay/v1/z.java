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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0011\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/z;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture;", "Lcom/google/protobuf/kotlin/DslList;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "values", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", C4Constants.LogDomain.DEFAULT, "c", "d", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture$a;", "e", "()Lcom/google/protobuf/kotlin/DslList;", "unixTimestampsMs", "f", "xPositions", "g", "yPositions", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class z {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$TouchGesture.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.z$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/z$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/z;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture$a;)Lcom/contentsquare/proto/sessionreplay/v1/z;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ z a(SessionRecordingV1$TouchGesture.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new z(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ z(SessionRecordingV1$TouchGesture.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$TouchGesture a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$TouchGesture) generatedMessageLiteG;
    }

    @JvmName(name = "addAllUnixTimestampsMs")
    public final /* synthetic */ void b(DslList dslList, Iterable iterable) {
        Intrinsics.checkNotNullParameter(dslList, "<this>");
        Intrinsics.checkNotNullParameter(iterable, "values");
        this._builder.t(iterable);
    }

    @JvmName(name = "addAllXPositions")
    public final /* synthetic */ void c(DslList dslList, Iterable iterable) {
        Intrinsics.checkNotNullParameter(dslList, "<this>");
        Intrinsics.checkNotNullParameter(iterable, "values");
        this._builder.u(iterable);
    }

    @JvmName(name = "addAllYPositions")
    public final /* synthetic */ void d(DslList dslList, Iterable iterable) {
        Intrinsics.checkNotNullParameter(dslList, "<this>");
        Intrinsics.checkNotNullParameter(iterable, "values");
        this._builder.v(iterable);
    }

    public final /* synthetic */ DslList e() {
        List<Long> listW = this._builder.w();
        Intrinsics.checkNotNullExpressionValue(listW, "_builder.getUnixTimestampsMsList()");
        return new DslList(listW);
    }

    public final /* synthetic */ DslList f() {
        List<Integer> listX = this._builder.x();
        Intrinsics.checkNotNullExpressionValue(listX, "_builder.getXPositionsList()");
        return new DslList(listX);
    }

    public final /* synthetic */ DslList g() {
        List<Integer> listY = this._builder.y();
        Intrinsics.checkNotNullExpressionValue(listY, "_builder.getYPositionsList()");
        return new DslList(listY);
    }

    private z(SessionRecordingV1$TouchGesture.a aVar) {
        this._builder = aVar;
    }
}
