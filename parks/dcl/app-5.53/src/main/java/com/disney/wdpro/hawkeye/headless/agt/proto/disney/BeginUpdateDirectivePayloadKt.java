package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeginUpdateDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BeginUpdateDirectivePayloadKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BeginUpdateDirectivePayloadKt {
    public static final BeginUpdateDirectivePayloadKt INSTANCE = new BeginUpdateDirectivePayloadKt();

    /* JADX INFO: compiled from: BeginUpdateDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BeginUpdateDirectivePayloadKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload$Builder;)V", "value", "", "newVersion", "getNewVersion", "()Ljava/lang/String;", "setNewVersion", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload$AssetType;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload$AssetType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload$AssetType;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload;", "clearNewVersion", "", "clearType", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Messages.BeginUpdateDirectivePayload.Builder _builder;

        public /* synthetic */ Dsl(Messages.BeginUpdateDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Messages.BeginUpdateDirectivePayload.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: BeginUpdateDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BeginUpdateDirectivePayloadKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/BeginUpdateDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BeginUpdateDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.BeginUpdateDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Messages.BeginUpdateDirectivePayload _build() throws UninitializedMessageException {
            Messages.BeginUpdateDirectivePayload beginUpdateDirectivePayloadM316build = this._builder.m316build();
            Intrinsics.checkNotNullExpressionValue(beginUpdateDirectivePayloadM316build, "_builder.build()");
            return beginUpdateDirectivePayloadM316build;
        }

        @JvmName(name = "getType")
        public final Messages.BeginUpdateDirectivePayload.AssetType getType() {
            Messages.BeginUpdateDirectivePayload.AssetType type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
            return type;
        }

        @JvmName(name = "setType")
        public final void setType(Messages.BeginUpdateDirectivePayload.AssetType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setType(value);
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getNewVersion")
        public final String getNewVersion() {
            String newVersion = this._builder.getNewVersion();
            Intrinsics.checkNotNullExpressionValue(newVersion, "_builder.getNewVersion()");
            return newVersion;
        }

        @JvmName(name = "setNewVersion")
        public final void setNewVersion(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setNewVersion(value);
        }

        public final void clearNewVersion() {
            this._builder.clearNewVersion();
        }
    }

    private BeginUpdateDirectivePayloadKt() {
    }
}
