package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdditionalAttributesKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdditionalAttributesKt {
    public static final AdditionalAttributesKt INSTANCE = new AdditionalAttributesKt();

    /* JADX INFO: compiled from: AdditionalAttributesKt.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\u001eJ\u0006\u0010#\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000b¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes$Builder;)V", "value", "", "customIdentifier", "getCustomIdentifier", "()Ljava/lang/String;", "setCustomIdentifier", "(Ljava/lang/String;)V", "firmwareVersion", "getFirmwareVersion", "setFirmwareVersion", "manufacturer", "getManufacturer", "setManufacturer", "model", "getModel", "setModel", "serialNumber", "getSerialNumber", "setSerialNumber", "softwareVersion", "getSoftwareVersion", "setSoftwareVersion", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "clearCustomIdentifier", "", "clearFirmwareVersion", "clearManufacturer", "clearModel", "clearSerialNumber", "clearSoftwareVersion", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaDiscovery.AdditionalAttributes.Builder _builder;

        public /* synthetic */ Dsl(AlexaDiscovery.AdditionalAttributes.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaDiscovery.AdditionalAttributes.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: AdditionalAttributesKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdditionalAttributesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.AdditionalAttributes.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.AdditionalAttributes _build() throws UninitializedMessageException {
            AlexaDiscovery.AdditionalAttributes additionalAttributesM6867build = this._builder.m6867build();
            Intrinsics.checkNotNullExpressionValue(additionalAttributesM6867build, "_builder.build()");
            return additionalAttributesM6867build;
        }

        @JvmName(name = "getManufacturer")
        public final String getManufacturer() {
            String manufacturer = this._builder.getManufacturer();
            Intrinsics.checkNotNullExpressionValue(manufacturer, "_builder.getManufacturer()");
            return manufacturer;
        }

        @JvmName(name = "setManufacturer")
        public final void setManufacturer(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setManufacturer(value);
        }

        public final void clearManufacturer() {
            this._builder.clearManufacturer();
        }

        @JvmName(name = "getModel")
        public final String getModel() {
            String model = this._builder.getModel();
            Intrinsics.checkNotNullExpressionValue(model, "_builder.getModel()");
            return model;
        }

        @JvmName(name = "setModel")
        public final void setModel(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setModel(value);
        }

        public final void clearModel() {
            this._builder.clearModel();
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

        @JvmName(name = "getFirmwareVersion")
        public final String getFirmwareVersion() {
            String firmwareVersion = this._builder.getFirmwareVersion();
            Intrinsics.checkNotNullExpressionValue(firmwareVersion, "_builder.getFirmwareVersion()");
            return firmwareVersion;
        }

        @JvmName(name = "setFirmwareVersion")
        public final void setFirmwareVersion(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setFirmwareVersion(value);
        }

        public final void clearFirmwareVersion() {
            this._builder.clearFirmwareVersion();
        }

        @JvmName(name = "getSoftwareVersion")
        public final String getSoftwareVersion() {
            String softwareVersion = this._builder.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(softwareVersion, "_builder.getSoftwareVersion()");
            return softwareVersion;
        }

        @JvmName(name = "setSoftwareVersion")
        public final void setSoftwareVersion(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSoftwareVersion(value);
        }

        public final void clearSoftwareVersion() {
            this._builder.clearSoftwareVersion();
        }

        @JvmName(name = "getCustomIdentifier")
        public final String getCustomIdentifier() {
            String customIdentifier = this._builder.getCustomIdentifier();
            Intrinsics.checkNotNullExpressionValue(customIdentifier, "_builder.getCustomIdentifier()");
            return customIdentifier;
        }

        @JvmName(name = "setCustomIdentifier")
        public final void setCustomIdentifier(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setCustomIdentifier(value);
        }

        public final void clearCustomIdentifier() {
            this._builder.clearCustomIdentifier();
        }
    }

    private AdditionalAttributesKt() {
    }
}
