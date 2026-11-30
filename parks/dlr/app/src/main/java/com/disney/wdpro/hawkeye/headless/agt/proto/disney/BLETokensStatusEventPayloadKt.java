package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BLETokensStatusEventPayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BLETokensStatusEventPayloadKt {

    @NotNull
    public static final BLETokensStatusEventPayloadKt INSTANCE = new BLETokensStatusEventPayloadKt();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BLETokensStatusEventPayloadKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "value", StringUtils.EMPTY, "refreshNeeded", "getRefreshNeeded", "()Z", "setRefreshNeeded", "(Z)V", "clearRefreshNeeded", StringUtils.EMPTY, StringUtils.EMPTY, "msUntilStale", "getMsUntilStale", "()I", "setMsUntilStale", "(I)V", "clearMsUntilStale", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.BLETokensStatusEventPayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BLETokensStatusEventPayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BLETokensStatusEventPayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.BLETokensStatusEventPayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.BLETokensStatusEventPayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.BLETokensStatusEventPayload _build() throws v2 {
            Messages.BLETokensStatusEventPayload bLETokensStatusEventPayloadM256build = this._builder.m256build();
            Intrinsics.checkNotNullExpressionValue(bLETokensStatusEventPayloadM256build, "build(...)");
            return bLETokensStatusEventPayloadM256build;
        }

        public final void clearMsUntilStale() {
            this._builder.clearMsUntilStale();
        }

        public final void clearRefreshNeeded() {
            this._builder.clearRefreshNeeded();
        }

        @JvmName(name = "getMsUntilStale")
        public final int getMsUntilStale() {
            return this._builder.getMsUntilStale();
        }

        @JvmName(name = "getRefreshNeeded")
        public final boolean getRefreshNeeded() {
            return this._builder.getRefreshNeeded();
        }

        @JvmName(name = "setMsUntilStale")
        public final void setMsUntilStale(int i) {
            this._builder.setMsUntilStale(i);
        }

        @JvmName(name = "setRefreshNeeded")
        public final void setRefreshNeeded(boolean z) {
            this._builder.setRefreshNeeded(z);
        }

        private Dsl(Messages.BLETokensStatusEventPayload.Builder builder) {
            this._builder = builder;
        }
    }

    private BLETokensStatusEventPayloadKt() {
    }
}
