package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceInformationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceInformationKt {
    public static final DeviceInformationKt INSTANCE = new DeviceInformationKt();

    /* JADX INFO: compiled from: DeviceInformationKt.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u001c\n\u0002\b\u001e\b\u0007\u0018\u0000 e2\u00020\u0001:\u0005defghB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00107\u001a\u000208H\u0001J\u0006\u00109\u001a\u00020:J\u0006\u0010;\u001a\u00020:J\u0006\u0010<\u001a\u00020:J\u0006\u0010=\u001a\u00020:J\u0006\u0010>\u001a\u00020:J\u0006\u0010?\u001a\u00020:J\u0006\u0010@\u001a\u00020:J\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020BJ%\u0010D\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00062\u0006\u0010\u000b\u001a\u00020-H\u0007¢\u0006\u0002\bEJ%\u0010D\u001a\u00020:*\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u00062\u0006\u0010\u000b\u001a\u000201H\u0007¢\u0006\u0002\bFJ%\u0010D\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0002\bGJ%\u0010D\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u00062\u0006\u0010\u000b\u001a\u00020\u0017H\u0007¢\u0006\u0002\bHJ+\u0010I\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020-0KH\u0007¢\u0006\u0002\bLJ+\u0010I\u001a\u00020:*\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u0002010KH\u0007¢\u0006\u0002\bMJ+\u0010I\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070KH\u0007¢\u0006\u0002\bNJ+\u0010I\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00170KH\u0007¢\u0006\u0002\bOJ\u001d\u0010P\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u0006H\u0007¢\u0006\u0002\bQJ\u001d\u0010P\u001a\u00020:*\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u0006H\u0007¢\u0006\u0002\bRJ\u001d\u0010P\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\bSJ\u001d\u0010P\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u0006H\u0007¢\u0006\u0002\bTJ&\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00062\u0006\u0010\u000b\u001a\u00020-H\u0087\n¢\u0006\u0002\bVJ,\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020-0KH\u0087\n¢\u0006\u0002\bWJ&\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u00062\u0006\u0010\u000b\u001a\u000201H\u0087\n¢\u0006\u0002\bXJ,\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u0002010KH\u0087\n¢\u0006\u0002\bYJ&\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\bZJ,\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070KH\u0087\n¢\u0006\u0002\b[J&\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u00062\u0006\u0010\u000b\u001a\u00020\u0017H\u0087\n¢\u0006\u0002\b\\J,\u0010U\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00170KH\u0087\n¢\u0006\u0002\b]J.\u0010^\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00062\u0006\u0010_\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020-H\u0087\u0002¢\u0006\u0002\b`J.\u0010^\u001a\u00020:*\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u00062\u0006\u0010_\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u000201H\u0087\u0002¢\u0006\u0002\baJ.\u0010^\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010_\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\bbJ.\u0010^\u001a\u00020:*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u00062\u0006\u0010_\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0017H\u0087\u0002¢\u0006\u0002\bcR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR$\u0010 \u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R$\u0010#\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR$\u0010'\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020&8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00068F¢\u0006\u0006\u001a\u0004\b/\u0010\nR\u001d\u00100\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u00068F¢\u0006\u0006\u001a\u0004\b3\u0010\nR\u001d\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002050\u00068F¢\u0006\u0006\u001a\u0004\b6\u0010\n¨\u0006i"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation$Builder;)V", "associatedDevices", "Lcom/google/protobuf/kotlin/DslList;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$AssociatedDevicesProxy;", "getAssociatedDevices", "()Lcom/google/protobuf/kotlin/DslList;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;", "battery", "getBattery", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;", "setBattery", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;)V", "deviceId", "getDeviceId", "()I", "setDeviceId", "(I)V", "", "deviceType", "getDeviceType", "()Ljava/lang/String;", "setDeviceType", "(Ljava/lang/String;)V", "name", "getName", "setName", "productColor", "getProductColor", "setProductColor", "serialNumber", "getSerialNumber", "setSerialNumber", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "status", "getStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "setStatus", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;)V", "supportedSpeechInitiations", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Common$SpeechInitiationType;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$SupportedSpeechInitiationsProxy;", "getSupportedSpeechInitiations", "supportedTransports", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Common$Transport;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$SupportedTransportsProxy;", "getSupportedTransports", "supportedWakewords", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$SupportedWakewordsProxy;", "getSupportedWakewords", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "clearBattery", "", "clearDeviceId", "clearDeviceType", "clearName", "clearProductColor", "clearSerialNumber", "clearStatus", "hasBattery", "", "hasStatus", "add", "addSupportedSpeechInitiations", "addSupportedTransports", "addAssociatedDevices", "addSupportedWakewords", "addAll", "values", "", "addAllSupportedSpeechInitiations", "addAllSupportedTransports", "addAllAssociatedDevices", "addAllSupportedWakewords", "clear", "clearSupportedSpeechInitiations", "clearSupportedTransports", "clearAssociatedDevices", "clearSupportedWakewords", "plusAssign", "plusAssignSupportedSpeechInitiations", "plusAssignAllSupportedSpeechInitiations", "plusAssignSupportedTransports", "plusAssignAllSupportedTransports", "plusAssignAssociatedDevices", "plusAssignAllAssociatedDevices", "plusAssignSupportedWakewords", "plusAssignAllSupportedWakewords", "set", "index", "setSupportedSpeechInitiations", "setSupportedTransports", "setAssociatedDevices", "setSupportedWakewords", "AssociatedDevicesProxy", "Companion", "SupportedSpeechInitiationsProxy", "SupportedTransportsProxy", "SupportedWakewordsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Device.DeviceInformation.Builder _builder;

        public /* synthetic */ Dsl(Device.DeviceInformation.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Device.DeviceInformation.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: DeviceInformationKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Device.DeviceInformation.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Device.DeviceInformation _build() throws UninitializedMessageException {
            Device.DeviceInformation deviceInformationM3400build = this._builder.m3400build();
            Intrinsics.checkNotNullExpressionValue(deviceInformationM3400build, "_builder.build()");
            return deviceInformationM3400build;
        }

        @JvmName(name = "getSerialNumber")
        public final String getSerialNumber() {
            String serialNumber = this._builder.getSerialNumber();
            Intrinsics.checkNotNullExpressionValue(serialNumber, "_builder.getSerialNumber()");
            return serialNumber;
        }

        @JvmName(name = "setSerialNumber")
        public final void setSerialNumber(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSerialNumber(value);
        }

        public final void clearSerialNumber() {
            this._builder.clearSerialNumber();
        }

        @JvmName(name = "getName")
        public final String getName() {
            String name = this._builder.getName();
            Intrinsics.checkNotNullExpressionValue(name, "_builder.getName()");
            return name;
        }

        @JvmName(name = "setName")
        public final void setName(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setName(value);
        }

        public final void clearName() {
            this._builder.clearName();
        }

        /* JADX INFO: compiled from: DeviceInformationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$SupportedTransportsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class SupportedTransportsProxy extends DslProxy {
            private SupportedTransportsProxy() {
            }
        }

        public final /* synthetic */ DslList getSupportedTransports() {
            List<Common.Transport> supportedTransportsList = this._builder.getSupportedTransportsList();
            Intrinsics.checkNotNullExpressionValue(supportedTransportsList, "_builder.getSupportedTransportsList()");
            return new DslList(supportedTransportsList);
        }

        @JvmName(name = "addSupportedTransports")
        public final /* synthetic */ void addSupportedTransports(DslList dslList, Common.Transport value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addSupportedTransports(value);
        }

        @JvmName(name = "plusAssignSupportedTransports")
        public final /* synthetic */ void plusAssignSupportedTransports(DslList<Common.Transport, SupportedTransportsProxy> dslList, Common.Transport value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addSupportedTransports(dslList, value);
        }

        @JvmName(name = "addAllSupportedTransports")
        public final /* synthetic */ void addAllSupportedTransports(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllSupportedTransports(values);
        }

        @JvmName(name = "plusAssignAllSupportedTransports")
        public final /* synthetic */ void plusAssignAllSupportedTransports(DslList<Common.Transport, SupportedTransportsProxy> dslList, Iterable<? extends Common.Transport> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllSupportedTransports(dslList, values);
        }

        @JvmName(name = "setSupportedTransports")
        public final /* synthetic */ void setSupportedTransports(DslList dslList, int i, Common.Transport value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSupportedTransports(i, value);
        }

        @JvmName(name = "clearSupportedTransports")
        public final /* synthetic */ void clearSupportedTransports(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearSupportedTransports();
        }

        @JvmName(name = "getDeviceType")
        public final String getDeviceType() {
            String deviceType = this._builder.getDeviceType();
            Intrinsics.checkNotNullExpressionValue(deviceType, "_builder.getDeviceType()");
            return deviceType;
        }

        @JvmName(name = "setDeviceType")
        public final void setDeviceType(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setDeviceType(value);
        }

        public final void clearDeviceType() {
            this._builder.clearDeviceType();
        }

        @JvmName(name = "getDeviceId")
        public final int getDeviceId() {
            return this._builder.getDeviceId();
        }

        @JvmName(name = "setDeviceId")
        public final void setDeviceId(int i) {
            this._builder.setDeviceId(i);
        }

        public final void clearDeviceId() {
            this._builder.clearDeviceId();
        }

        @JvmName(name = "getBattery")
        public final Device.DeviceBattery getBattery() {
            Device.DeviceBattery battery = this._builder.getBattery();
            Intrinsics.checkNotNullExpressionValue(battery, "_builder.getBattery()");
            return battery;
        }

        @JvmName(name = "setBattery")
        public final void setBattery(Device.DeviceBattery value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setBattery(value);
        }

        public final void clearBattery() {
            this._builder.clearBattery();
        }

        public final boolean hasBattery() {
            return this._builder.hasBattery();
        }

        @JvmName(name = "getStatus")
        public final Device.DeviceStatus getStatus() {
            Device.DeviceStatus status = this._builder.getStatus();
            Intrinsics.checkNotNullExpressionValue(status, "_builder.getStatus()");
            return status;
        }

        @JvmName(name = "setStatus")
        public final void setStatus(Device.DeviceStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setStatus(value);
        }

        public final void clearStatus() {
            this._builder.clearStatus();
        }

        public final boolean hasStatus() {
            return this._builder.hasStatus();
        }

        @JvmName(name = "getProductColor")
        public final int getProductColor() {
            return this._builder.getProductColor();
        }

        @JvmName(name = "setProductColor")
        public final void setProductColor(int i) {
            this._builder.setProductColor(i);
        }

        public final void clearProductColor() {
            this._builder.clearProductColor();
        }

        /* JADX INFO: compiled from: DeviceInformationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$AssociatedDevicesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AssociatedDevicesProxy extends DslProxy {
            private AssociatedDevicesProxy() {
            }
        }

        public final /* synthetic */ DslList getAssociatedDevices() {
            List<Integer> associatedDevicesList = this._builder.getAssociatedDevicesList();
            Intrinsics.checkNotNullExpressionValue(associatedDevicesList, "_builder.getAssociatedDevicesList()");
            return new DslList(associatedDevicesList);
        }

        @JvmName(name = "addAssociatedDevices")
        public final /* synthetic */ void addAssociatedDevices(DslList dslList, int i) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.addAssociatedDevices(i);
        }

        @JvmName(name = "plusAssignAssociatedDevices")
        public final /* synthetic */ void plusAssignAssociatedDevices(DslList<Integer, AssociatedDevicesProxy> dslList, int i) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            addAssociatedDevices(dslList, i);
        }

        @JvmName(name = "addAllAssociatedDevices")
        public final /* synthetic */ void addAllAssociatedDevices(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllAssociatedDevices(values);
        }

        @JvmName(name = "plusAssignAllAssociatedDevices")
        public final /* synthetic */ void plusAssignAllAssociatedDevices(DslList<Integer, AssociatedDevicesProxy> dslList, Iterable<Integer> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllAssociatedDevices(dslList, values);
        }

        @JvmName(name = "setAssociatedDevices")
        public final /* synthetic */ void setAssociatedDevices(DslList dslList, int i, int i2) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.setAssociatedDevices(i, i2);
        }

        @JvmName(name = "clearAssociatedDevices")
        public final /* synthetic */ void clearAssociatedDevices(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearAssociatedDevices();
        }

        /* JADX INFO: compiled from: DeviceInformationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$SupportedSpeechInitiationsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class SupportedSpeechInitiationsProxy extends DslProxy {
            private SupportedSpeechInitiationsProxy() {
            }
        }

        public final /* synthetic */ DslList getSupportedSpeechInitiations() {
            List<Common.SpeechInitiationType> supportedSpeechInitiationsList = this._builder.getSupportedSpeechInitiationsList();
            Intrinsics.checkNotNullExpressionValue(supportedSpeechInitiationsList, "_builder.getSupportedSpeechInitiationsList()");
            return new DslList(supportedSpeechInitiationsList);
        }

        @JvmName(name = "addSupportedSpeechInitiations")
        public final /* synthetic */ void addSupportedSpeechInitiations(DslList dslList, Common.SpeechInitiationType value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addSupportedSpeechInitiations(value);
        }

        @JvmName(name = "plusAssignSupportedSpeechInitiations")
        public final /* synthetic */ void plusAssignSupportedSpeechInitiations(DslList<Common.SpeechInitiationType, SupportedSpeechInitiationsProxy> dslList, Common.SpeechInitiationType value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addSupportedSpeechInitiations(dslList, value);
        }

        @JvmName(name = "addAllSupportedSpeechInitiations")
        public final /* synthetic */ void addAllSupportedSpeechInitiations(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllSupportedSpeechInitiations(values);
        }

        @JvmName(name = "plusAssignAllSupportedSpeechInitiations")
        public final /* synthetic */ void plusAssignAllSupportedSpeechInitiations(DslList<Common.SpeechInitiationType, SupportedSpeechInitiationsProxy> dslList, Iterable<? extends Common.SpeechInitiationType> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllSupportedSpeechInitiations(dslList, values);
        }

        @JvmName(name = "setSupportedSpeechInitiations")
        public final /* synthetic */ void setSupportedSpeechInitiations(DslList dslList, int i, Common.SpeechInitiationType value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSupportedSpeechInitiations(i, value);
        }

        @JvmName(name = "clearSupportedSpeechInitiations")
        public final /* synthetic */ void clearSupportedSpeechInitiations(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearSupportedSpeechInitiations();
        }

        /* JADX INFO: compiled from: DeviceInformationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl$SupportedWakewordsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class SupportedWakewordsProxy extends DslProxy {
            private SupportedWakewordsProxy() {
            }
        }

        public final /* synthetic */ DslList getSupportedWakewords() {
            ProtocolStringList protocolStringListMo3390getSupportedWakewordsList = this._builder.mo3390getSupportedWakewordsList();
            Intrinsics.checkNotNullExpressionValue(protocolStringListMo3390getSupportedWakewordsList, "_builder.getSupportedWakewordsList()");
            return new DslList(protocolStringListMo3390getSupportedWakewordsList);
        }

        @JvmName(name = "addSupportedWakewords")
        public final /* synthetic */ void addSupportedWakewords(DslList dslList, String value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addSupportedWakewords(value);
        }

        @JvmName(name = "plusAssignSupportedWakewords")
        public final /* synthetic */ void plusAssignSupportedWakewords(DslList<String, SupportedWakewordsProxy> dslList, String value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addSupportedWakewords(dslList, value);
        }

        @JvmName(name = "addAllSupportedWakewords")
        public final /* synthetic */ void addAllSupportedWakewords(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllSupportedWakewords(values);
        }

        @JvmName(name = "plusAssignAllSupportedWakewords")
        public final /* synthetic */ void plusAssignAllSupportedWakewords(DslList<String, SupportedWakewordsProxy> dslList, Iterable<String> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllSupportedWakewords(dslList, values);
        }

        @JvmName(name = "setSupportedWakewords")
        public final /* synthetic */ void setSupportedWakewords(DslList dslList, int i, String value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSupportedWakewords(i, value);
        }

        @JvmName(name = "clearSupportedWakewords")
        public final /* synthetic */ void clearSupportedWakewords(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearSupportedWakewords();
        }
    }

    private DeviceInformationKt() {
    }
}
