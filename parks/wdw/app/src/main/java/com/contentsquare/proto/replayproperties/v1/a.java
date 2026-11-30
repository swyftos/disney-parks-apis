package com.contentsquare.proto.replayproperties.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\u001d8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/contentsquare/proto/replayproperties/v1/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties$a;)V", "Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties;", "a", "()Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties;", "Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties$a;", ResidentOffersDataFactory.EMPTY_STRING, "value", "getProjectId", "()I", "c", "(I)V", "projectId", ResidentOffersDataFactory.EMPTY_STRING, "getVisitorId", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "visitorId", "getSessionNumber", "e", "sessionNumber", "getPageviewNumber", "b", "pageviewNumber", ResidentOffersDataFactory.EMPTY_STRING, "getRelativeTimeMs", "()J", "d", "(J)V", "relativeTimeMs", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ReplayPropertiesV1$ReplayProperties.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.replayproperties.v1.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/replayproperties/v1/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties$a;", "builder", "Lcom/contentsquare/proto/replayproperties/v1/a;", "a", "(Lcom/contentsquare/proto/replayproperties/v1/ReplayPropertiesV1$ReplayProperties$a;)Lcom/contentsquare/proto/replayproperties/v1/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ a a(ReplayPropertiesV1$ReplayProperties.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new a(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ a(ReplayPropertiesV1$ReplayProperties.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ ReplayPropertiesV1$ReplayProperties a() {
        GeneratedMessageLite generatedMessageLiteF = this._builder.f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "_builder.build()");
        return (ReplayPropertiesV1$ReplayProperties) generatedMessageLiteF;
    }

    @JvmName(name = "setPageviewNumber")
    public final void b(int i) {
        this._builder.u(i);
    }

    @JvmName(name = "setProjectId")
    public final void c(int i) {
        this._builder.v(i);
    }

    @JvmName(name = "setRelativeTimeMs")
    public final void d(long j) {
        this._builder.w(j);
    }

    @JvmName(name = "setSessionNumber")
    public final void e(int i) {
        this._builder.x(i);
    }

    @JvmName(name = "setVisitorId")
    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.y(str);
    }

    private a(ReplayPropertiesV1$ReplayProperties.a aVar) {
        this._builder = aVar;
    }
}
