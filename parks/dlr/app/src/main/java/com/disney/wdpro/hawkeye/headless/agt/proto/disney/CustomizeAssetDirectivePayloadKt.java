package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.j;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomizeAssetDirectivePayloadKt {

    @NotNull
    public static final CustomizeAssetDirectivePayloadKt INSTANCE = new CustomizeAssetDirectivePayloadKt();

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload;", StringUtils.EMPTY, "clearType", "()V", "clearId", "clearData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$AssetType;", "value", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$AssetType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$AssetType;)V", "type", StringUtils.EMPTY, "getId", "()I", "setId", "(I)V", "id", "Lcom/google/protobuf/j;", "getData", "()Lcom/google/protobuf/j;", "setData", "(Lcom/google/protobuf/j;)V", "data", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.CustomizeAssetDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/CustomizeAssetDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$CustomizeAssetDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.CustomizeAssetDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.CustomizeAssetDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.CustomizeAssetDirectivePayload _build() throws v2 {
            Messages.CustomizeAssetDirectivePayload customizeAssetDirectivePayloadM466build = this._builder.m466build();
            Intrinsics.checkNotNullExpressionValue(customizeAssetDirectivePayloadM466build, "build(...)");
            return customizeAssetDirectivePayloadM466build;
        }

        public final void clearData() {
            this._builder.clearData();
        }

        public final void clearId() {
            this._builder.clearId();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getData")
        @NotNull
        public final j getData() {
            j data = this._builder.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            return data;
        }

        @JvmName(name = "getId")
        public final int getId() {
            return this._builder.getId();
        }

        @JvmName(name = "getType")
        @NotNull
        public final Messages.CustomizeAssetDirectivePayload.AssetType getType() {
            Messages.CustomizeAssetDirectivePayload.AssetType type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return type;
        }

        @JvmName(name = "setData")
        public final void setData(@NotNull j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "value");
            this._builder.setData(jVar);
        }

        @JvmName(name = "setId")
        public final void setId(int i) {
            this._builder.setId(i);
        }

        @JvmName(name = "setType")
        public final void setType(@NotNull Messages.CustomizeAssetDirectivePayload.AssetType assetType) {
            Intrinsics.checkNotNullParameter(assetType, "value");
            this._builder.setType(assetType);
        }

        private Dsl(Messages.CustomizeAssetDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private CustomizeAssetDirectivePayloadKt() {
    }
}
