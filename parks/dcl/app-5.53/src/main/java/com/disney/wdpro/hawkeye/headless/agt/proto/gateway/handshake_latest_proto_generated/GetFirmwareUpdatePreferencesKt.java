package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetFirmwareUpdatePreferencesKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/GetFirmwareUpdatePreferencesKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GetFirmwareUpdatePreferencesKt {
    public static final GetFirmwareUpdatePreferencesKt INSTANCE = new GetFirmwareUpdatePreferencesKt();

    /* JADX INFO: compiled from: GetFirmwareUpdatePreferencesKt.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/GetFirmwareUpdatePreferencesKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "firmwareInformation", "getFirmwareInformation", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "setFirmwareInformation", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;)V", "Lcom/google/protobuf/ByteString;", "metadata", "getMetadata", "()Lcom/google/protobuf/ByteString;", "setMetadata", "(Lcom/google/protobuf/ByteString;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences;", "clearFirmwareInformation", "", "clearMetadata", "hasFirmwareInformation", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Firmware.GetFirmwareUpdatePreferences.Builder _builder;

        public /* synthetic */ Dsl(Firmware.GetFirmwareUpdatePreferences.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Firmware.GetFirmwareUpdatePreferences.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: GetFirmwareUpdatePreferencesKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/GetFirmwareUpdatePreferencesKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/GetFirmwareUpdatePreferencesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Firmware.GetFirmwareUpdatePreferences.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Firmware.GetFirmwareUpdatePreferences _build() throws UninitializedMessageException {
            Firmware.GetFirmwareUpdatePreferences getFirmwareUpdatePreferencesM4158build = this._builder.m4158build();
            Intrinsics.checkNotNullExpressionValue(getFirmwareUpdatePreferencesM4158build, "_builder.build()");
            return getFirmwareUpdatePreferencesM4158build;
        }

        @JvmName(name = "getFirmwareInformation")
        public final Firmware.FirmwareInformation getFirmwareInformation() {
            Firmware.FirmwareInformation firmwareInformation = this._builder.getFirmwareInformation();
            Intrinsics.checkNotNullExpressionValue(firmwareInformation, "_builder.getFirmwareInformation()");
            return firmwareInformation;
        }

        @JvmName(name = "setFirmwareInformation")
        public final void setFirmwareInformation(Firmware.FirmwareInformation value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setFirmwareInformation(value);
        }

        public final void clearFirmwareInformation() {
            this._builder.clearFirmwareInformation();
        }

        public final boolean hasFirmwareInformation() {
            return this._builder.hasFirmwareInformation();
        }

        @JvmName(name = "getMetadata")
        public final ByteString getMetadata() {
            ByteString metadata = this._builder.getMetadata();
            Intrinsics.checkNotNullExpressionValue(metadata, "_builder.getMetadata()");
            return metadata;
        }

        @JvmName(name = "setMetadata")
        public final void setMetadata(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setMetadata(value);
        }

        public final void clearMetadata() {
            this._builder.clearMetadata();
        }
    }

    private GetFirmwareUpdatePreferencesKt() {
    }
}
