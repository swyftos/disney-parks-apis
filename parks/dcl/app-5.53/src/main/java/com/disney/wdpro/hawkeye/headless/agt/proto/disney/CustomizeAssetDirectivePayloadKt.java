package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomizeAssetDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CustomizeAssetDirectivePayloadKt {
    public static final CustomizeAssetDirectivePayloadKt INSTANCE = new CustomizeAssetDirectivePayloadKt();

    /* JADX INFO: compiled from: CustomizeAssetDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;)V", "value", "Lcom/google/protobuf/ByteString;", "data", "getData", "()Lcom/google/protobuf/ByteString;", "setData", "(Lcom/google/protobuf/ByteString;)V", "", "id", "getId", "()I", "setId", "(I)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$AssetType;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$AssetType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$AssetType;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload;", "clearData", "", "clearId", "clearType", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Messages.CustomizeAssetDirectivePayload.Builder _builder;

        public /* synthetic */ Dsl(Messages.CustomizeAssetDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Messages.CustomizeAssetDirectivePayload.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: CustomizeAssetDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.CustomizeAssetDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Messages.CustomizeAssetDirectivePayload _build() throws UninitializedMessageException {
            Messages.CustomizeAssetDirectivePayload customizeAssetDirectivePayloadM449build = this._builder.m449build();
            Intrinsics.checkNotNullExpressionValue(customizeAssetDirectivePayloadM449build, "_builder.build()");
            return customizeAssetDirectivePayloadM449build;
        }

        @JvmName(name = "getType")
        public final Messages.CustomizeAssetDirectivePayload.AssetType getType() {
            Messages.CustomizeAssetDirectivePayload.AssetType type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
            return type;
        }

        @JvmName(name = "setType")
        public final void setType(Messages.CustomizeAssetDirectivePayload.AssetType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setType(value);
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getId")
        public final int getId() {
            return this._builder.getId();
        }

        @JvmName(name = "setId")
        public final void setId(int i) {
            this._builder.setId(i);
        }

        public final void clearId() {
            this._builder.clearId();
        }

        @JvmName(name = "getData")
        public final ByteString getData() {
            ByteString data = this._builder.getData();
            Intrinsics.checkNotNullExpressionValue(data, "_builder.getData()");
            return data;
        }

        @JvmName(name = "setData")
        public final void setData(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setData(value);
        }

        public final void clearData() {
            this._builder.clearData();
        }
    }

    private CustomizeAssetDirectivePayloadKt() {
    }
}
