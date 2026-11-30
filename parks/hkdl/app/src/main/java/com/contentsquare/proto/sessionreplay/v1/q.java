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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/q;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets;", "Lcom/google/protobuf/kotlin/DslList;", C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/String;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets$a;", "c", "()Lcom/google/protobuf/kotlin/DslList;", "urls", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class q {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$OnlineAssets.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/q$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/q;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets$a;)Lcom/contentsquare/proto/sessionreplay/v1/q;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ q a(SessionRecordingV1$OnlineAssets.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new q(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ q(SessionRecordingV1$OnlineAssets.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$OnlineAssets a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$OnlineAssets) generatedMessageLiteG;
    }

    @JvmName(name = "addUrls")
    public final /* synthetic */ void b(DslList dslList, String str) {
        Intrinsics.checkNotNullParameter(dslList, "<this>");
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.t(str);
    }

    public final DslList<String, Object> c() {
        List<String> listU = this._builder.u();
        Intrinsics.checkNotNullExpressionValue(listU, "_builder.getUrlsList()");
        return new DslList<>(listU);
    }

    private q(SessionRecordingV1$OnlineAssets.a aVar) {
        this._builder = aVar;
    }
}
