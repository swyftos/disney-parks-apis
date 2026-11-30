package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectionKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionKt {

    @NotNull
    public static final ConnectionKt INSTANCE = new ConnectionKt();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R$\u0010\u001c\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R$\u0010\b\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectionKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection$Type;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection$Type;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection$Type;)V", "clearType", StringUtils.EMPTY, StringUtils.EMPTY, "macAddress", "getMacAddress", "()Ljava/lang/String;", "setMacAddress", "(Ljava/lang/String;)V", "clearMacAddress", "homeId", "getHomeId", "setHomeId", "clearHomeId", "nodeId", "getNodeId", "setNodeId", "clearNodeId", "getValue", "setValue", "clearValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaDiscovery.Connection.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectionKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectionKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Connection.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(AlexaDiscovery.Connection.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Connection _build() throws v2 {
            AlexaDiscovery.Connection connectionM6782build = this._builder.m6782build();
            Intrinsics.checkNotNullExpressionValue(connectionM6782build, "build(...)");
            return connectionM6782build;
        }

        public final void clearHomeId() {
            this._builder.clearHomeId();
        }

        public final void clearMacAddress() {
            this._builder.clearMacAddress();
        }

        public final void clearNodeId() {
            this._builder.clearNodeId();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        @JvmName(name = "getHomeId")
        @NotNull
        public final String getHomeId() {
            String homeId = this._builder.getHomeId();
            Intrinsics.checkNotNullExpressionValue(homeId, "getHomeId(...)");
            return homeId;
        }

        @JvmName(name = "getMacAddress")
        @NotNull
        public final String getMacAddress() {
            String macAddress = this._builder.getMacAddress();
            Intrinsics.checkNotNullExpressionValue(macAddress, "getMacAddress(...)");
            return macAddress;
        }

        @JvmName(name = "getNodeId")
        @NotNull
        public final String getNodeId() {
            String nodeId = this._builder.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            return nodeId;
        }

        @JvmName(name = "getType")
        @NotNull
        public final AlexaDiscovery.Connection.Type getType() {
            AlexaDiscovery.Connection.Type type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return type;
        }

        @JvmName(name = "getValue")
        @NotNull
        public final String getValue() {
            String value = this._builder.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }

        @JvmName(name = "setHomeId")
        public final void setHomeId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setHomeId(str);
        }

        @JvmName(name = "setMacAddress")
        public final void setMacAddress(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setMacAddress(str);
        }

        @JvmName(name = "setNodeId")
        public final void setNodeId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setNodeId(str);
        }

        @JvmName(name = "setType")
        public final void setType(@NotNull AlexaDiscovery.Connection.Type type) {
            Intrinsics.checkNotNullParameter(type, "value");
            this._builder.setType(type);
        }

        @JvmName(name = "setValue")
        public final void setValue(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setValue(str);
        }

        private Dsl(AlexaDiscovery.Connection.Builder builder) {
            this._builder = builder;
        }
    }

    private ConnectionKt() {
    }
}
