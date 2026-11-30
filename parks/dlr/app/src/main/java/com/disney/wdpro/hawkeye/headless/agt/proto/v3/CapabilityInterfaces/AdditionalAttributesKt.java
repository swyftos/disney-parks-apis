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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdditionalAttributesKt {

    @NotNull
    public static final AdditionalAttributesKt INSTANCE = new AdditionalAttributesKt();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR$\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR$\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR$\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "value", StringUtils.EMPTY, "manufacturer", "getManufacturer", "()Ljava/lang/String;", "setManufacturer", "(Ljava/lang/String;)V", "clearManufacturer", StringUtils.EMPTY, "model", "getModel", "setModel", "clearModel", "serialNumber", "getSerialNumber", "setSerialNumber", "clearSerialNumber", "firmwareVersion", "getFirmwareVersion", "setFirmwareVersion", "clearFirmwareVersion", "softwareVersion", "getSoftwareVersion", "setSoftwareVersion", "clearSoftwareVersion", "customIdentifier", "getCustomIdentifier", "setCustomIdentifier", "clearCustomIdentifier", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaDiscovery.AdditionalAttributes.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.AdditionalAttributes.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(AlexaDiscovery.AdditionalAttributes.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.AdditionalAttributes _build() throws v2 {
            AlexaDiscovery.AdditionalAttributes additionalAttributesM6656build = this._builder.m6656build();
            Intrinsics.checkNotNullExpressionValue(additionalAttributesM6656build, "build(...)");
            return additionalAttributesM6656build;
        }

        public final void clearCustomIdentifier() {
            this._builder.clearCustomIdentifier();
        }

        public final void clearFirmwareVersion() {
            this._builder.clearFirmwareVersion();
        }

        public final void clearManufacturer() {
            this._builder.clearManufacturer();
        }

        public final void clearModel() {
            this._builder.clearModel();
        }

        public final void clearSerialNumber() {
            this._builder.clearSerialNumber();
        }

        public final void clearSoftwareVersion() {
            this._builder.clearSoftwareVersion();
        }

        @JvmName(name = "getCustomIdentifier")
        @NotNull
        public final String getCustomIdentifier() {
            String customIdentifier = this._builder.getCustomIdentifier();
            Intrinsics.checkNotNullExpressionValue(customIdentifier, "getCustomIdentifier(...)");
            return customIdentifier;
        }

        @JvmName(name = "getFirmwareVersion")
        @NotNull
        public final String getFirmwareVersion() {
            String firmwareVersion = this._builder.getFirmwareVersion();
            Intrinsics.checkNotNullExpressionValue(firmwareVersion, "getFirmwareVersion(...)");
            return firmwareVersion;
        }

        @JvmName(name = "getManufacturer")
        @NotNull
        public final String getManufacturer() {
            String manufacturer = this._builder.getManufacturer();
            Intrinsics.checkNotNullExpressionValue(manufacturer, "getManufacturer(...)");
            return manufacturer;
        }

        @JvmName(name = "getModel")
        @NotNull
        public final String getModel() {
            String model = this._builder.getModel();
            Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
            return model;
        }

        @JvmName(name = "getSerialNumber")
        @NotNull
        public final String getSerialNumber() {
            String serialNumber = this._builder.getSerialNumber();
            Intrinsics.checkNotNullExpressionValue(serialNumber, "getSerialNumber(...)");
            return serialNumber;
        }

        @JvmName(name = "getSoftwareVersion")
        @NotNull
        public final String getSoftwareVersion() {
            String softwareVersion = this._builder.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(softwareVersion, "getSoftwareVersion(...)");
            return softwareVersion;
        }

        @JvmName(name = "setCustomIdentifier")
        public final void setCustomIdentifier(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setCustomIdentifier(str);
        }

        @JvmName(name = "setFirmwareVersion")
        public final void setFirmwareVersion(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setFirmwareVersion(str);
        }

        @JvmName(name = "setManufacturer")
        public final void setManufacturer(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setManufacturer(str);
        }

        @JvmName(name = "setModel")
        public final void setModel(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setModel(str);
        }

        @JvmName(name = "setSerialNumber")
        public final void setSerialNumber(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setSerialNumber(str);
        }

        @JvmName(name = "setSoftwareVersion")
        public final void setSoftwareVersion(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setSoftwareVersion(str);
        }

        private Dsl(AlexaDiscovery.AdditionalAttributes.Builder builder) {
            this._builder = builder;
        }
    }

    private AdditionalAttributesKt() {
    }
}
