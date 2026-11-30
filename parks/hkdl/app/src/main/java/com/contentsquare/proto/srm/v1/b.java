package com.contentsquare.proto.srm.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.h;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/contentsquare/proto/srm/v1/b;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource$a;)V", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource;", "a", "()Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource;", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource$a;", C4Constants.LogDomain.DEFAULT, "value", "getHash", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "hash", "Lcom/google/protobuf/h;", "getResource", "()Lcom/google/protobuf/h;", "d", "(Lcom/google/protobuf/h;)V", "resource", "getContentType", "b", "contentType", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SrmPutV1$StaticResource.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.srm.v1.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/srm/v1/b$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource$a;", "builder", "Lcom/contentsquare/proto/srm/v1/b;", "a", "(Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource$a;)Lcom/contentsquare/proto/srm/v1/b;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ b a(SrmPutV1$StaticResource.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new b(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ b(SrmPutV1$StaticResource.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SrmPutV1$StaticResource a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SrmPutV1$StaticResource) generatedMessageLiteG;
    }

    @JvmName(name = "setContentType")
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.t(str);
    }

    @JvmName(name = "setHash")
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.u(str);
    }

    @JvmName(name = "setResource")
    public final void d(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "value");
        this._builder.v(hVar);
    }

    private b(SrmPutV1$StaticResource.a aVar) {
        this._builder = aVar;
    }
}
