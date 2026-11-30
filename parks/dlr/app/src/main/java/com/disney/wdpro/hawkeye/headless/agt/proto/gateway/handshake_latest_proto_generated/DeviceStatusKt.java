package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.disney.wdpro.friendsservices.utils.Constants;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceStatusKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeviceStatusKt {

    @NotNull
    public static final DeviceStatusKt INSTANCE = new DeviceStatusKt();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceStatusKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$ConnectionStatus;", Constants.INVITATION_TYPE_LINK, "getLink", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$ConnectionStatus;", "setLink", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$ConnectionStatus;)V", "clearLink", StringUtils.EMPTY, "nfmi", "getNfmi", "setNfmi", "clearNfmi", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DevicePresence;", "presence", "getPresence", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DevicePresence;", "setPresence", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DevicePresence;)V", "clearPresence", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Device.DeviceStatus.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceStatusKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceStatusKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Device.DeviceStatus.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Device.DeviceStatus.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Device.DeviceStatus _build() throws v2 {
            Device.DeviceStatus deviceStatusM3395build = this._builder.m3395build();
            Intrinsics.checkNotNullExpressionValue(deviceStatusM3395build, "build(...)");
            return deviceStatusM3395build;
        }

        public final void clearLink() {
            this._builder.clearLink();
        }

        public final void clearNfmi() {
            this._builder.clearNfmi();
        }

        public final void clearPresence() {
            this._builder.clearPresence();
        }

        @JvmName(name = "getLink")
        @NotNull
        public final Device.ConnectionStatus getLink() {
            Device.ConnectionStatus link = this._builder.getLink();
            Intrinsics.checkNotNullExpressionValue(link, "getLink(...)");
            return link;
        }

        @JvmName(name = "getNfmi")
        @NotNull
        public final Device.ConnectionStatus getNfmi() {
            Device.ConnectionStatus nfmi = this._builder.getNfmi();
            Intrinsics.checkNotNullExpressionValue(nfmi, "getNfmi(...)");
            return nfmi;
        }

        @JvmName(name = "getPresence")
        @NotNull
        public final Device.DevicePresence getPresence() {
            Device.DevicePresence presence = this._builder.getPresence();
            Intrinsics.checkNotNullExpressionValue(presence, "getPresence(...)");
            return presence;
        }

        @JvmName(name = "setLink")
        public final void setLink(@NotNull Device.ConnectionStatus connectionStatus) {
            Intrinsics.checkNotNullParameter(connectionStatus, "value");
            this._builder.setLink(connectionStatus);
        }

        @JvmName(name = "setNfmi")
        public final void setNfmi(@NotNull Device.ConnectionStatus connectionStatus) {
            Intrinsics.checkNotNullParameter(connectionStatus, "value");
            this._builder.setNfmi(connectionStatus);
        }

        @JvmName(name = "setPresence")
        public final void setPresence(@NotNull Device.DevicePresence devicePresence) {
            Intrinsics.checkNotNullParameter(devicePresence, "value");
            this._builder.setPresence(devicePresence);
        }

        private Dsl(Device.DeviceStatus.Builder builder) {
            this._builder = builder;
        }
    }

    private DeviceStatusKt() {
    }
}
