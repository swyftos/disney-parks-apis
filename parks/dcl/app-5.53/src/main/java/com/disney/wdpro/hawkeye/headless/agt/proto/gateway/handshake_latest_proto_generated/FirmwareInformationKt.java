package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirmwareInformationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FirmwareInformationKt {
    public static final FirmwareInformationKt INSTANCE = new FirmwareInformationKt();

    /* JADX INFO: compiled from: FirmwareInformationKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u001c\n\u0002\b\f\b\u0007\u0018\u0000 72\u00020\u0001:\u000278B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\"H\u0001J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J%\u0010)\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0002\b*J+\u0010+\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070-H\u0007¢\u0006\u0002\b.J\u001d\u0010/\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b0J&\u00101\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b2J,\u00101\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070-H\u0087\n¢\u0006\u0002\b3J.\u00104\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u00105\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b6R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R$\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017¨\u00069"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation$Builder;)V", "components", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareComponent;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKt$Dsl$ComponentsProxy;", "getComponents", "()Lcom/google/protobuf/kotlin/DslList;", "value", "", "deviceId", "getDeviceId", "()I", "setDeviceId", "(I)V", "", "locale", "getLocale", "()Ljava/lang/String;", "setLocale", "(Ljava/lang/String;)V", "name", "getName", "setName", "version", "getVersion", "setVersion", "versionName", "getVersionName", "setVersionName", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "clearDeviceId", "", "clearLocale", "clearName", "clearVersion", "clearVersionName", "add", "addComponents", "addAll", "values", "", "addAllComponents", "clear", "clearComponents", "plusAssign", "plusAssignComponents", "plusAssignAllComponents", "set", "index", "setComponents", "Companion", "ComponentsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Firmware.FirmwareInformation.Builder _builder;

        public /* synthetic */ Dsl(Firmware.FirmwareInformation.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Firmware.FirmwareInformation.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: FirmwareInformationKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Firmware.FirmwareInformation.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Firmware.FirmwareInformation _build() throws UninitializedMessageException {
            Firmware.FirmwareInformation firmwareInformationM3981build = this._builder.m3981build();
            Intrinsics.checkNotNullExpressionValue(firmwareInformationM3981build, "_builder.build()");
            return firmwareInformationM3981build;
        }

        @JvmName(name = "getVersion")
        public final int getVersion() {
            return this._builder.getVersion();
        }

        @JvmName(name = "setVersion")
        public final void setVersion(int i) {
            this._builder.setVersion(i);
        }

        public final void clearVersion() {
            this._builder.clearVersion();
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

        /* JADX INFO: compiled from: FirmwareInformationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKt$Dsl$ComponentsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class ComponentsProxy extends DslProxy {
            private ComponentsProxy() {
            }
        }

        public final /* synthetic */ DslList getComponents() {
            List<Firmware.FirmwareComponent> componentsList = this._builder.getComponentsList();
            Intrinsics.checkNotNullExpressionValue(componentsList, "_builder.getComponentsList()");
            return new DslList(componentsList);
        }

        @JvmName(name = "addComponents")
        public final /* synthetic */ void addComponents(DslList dslList, Firmware.FirmwareComponent value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addComponents(value);
        }

        @JvmName(name = "plusAssignComponents")
        public final /* synthetic */ void plusAssignComponents(DslList<Firmware.FirmwareComponent, ComponentsProxy> dslList, Firmware.FirmwareComponent value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addComponents(dslList, value);
        }

        @JvmName(name = "addAllComponents")
        public final /* synthetic */ void addAllComponents(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllComponents(values);
        }

        @JvmName(name = "plusAssignAllComponents")
        public final /* synthetic */ void plusAssignAllComponents(DslList<Firmware.FirmwareComponent, ComponentsProxy> dslList, Iterable<Firmware.FirmwareComponent> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllComponents(dslList, values);
        }

        @JvmName(name = "setComponents")
        public final /* synthetic */ void setComponents(DslList dslList, int i, Firmware.FirmwareComponent value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setComponents(i, value);
        }

        @JvmName(name = "clearComponents")
        public final /* synthetic */ void clearComponents(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearComponents();
        }

        @JvmName(name = "getLocale")
        public final String getLocale() {
            String locale = this._builder.getLocale();
            Intrinsics.checkNotNullExpressionValue(locale, "_builder.getLocale()");
            return locale;
        }

        @JvmName(name = "setLocale")
        public final void setLocale(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setLocale(value);
        }

        public final void clearLocale() {
            this._builder.clearLocale();
        }

        @JvmName(name = "getVersionName")
        public final String getVersionName() {
            String versionName = this._builder.getVersionName();
            Intrinsics.checkNotNullExpressionValue(versionName, "_builder.getVersionName()");
            return versionName;
        }

        @JvmName(name = "setVersionName")
        public final void setVersionName(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setVersionName(value);
        }

        public final void clearVersionName() {
            this._builder.clearVersionName();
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
    }

    private FirmwareInformationKt() {
    }
}
