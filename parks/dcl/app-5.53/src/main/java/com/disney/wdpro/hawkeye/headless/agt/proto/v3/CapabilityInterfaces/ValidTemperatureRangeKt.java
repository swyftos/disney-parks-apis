package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidTemperatureRangeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ValidTemperatureRangeKt {
    public static final ValidTemperatureRangeKt INSTANCE = new ValidTemperatureRangeKt();

    /* JADX INFO: compiled from: ValidTemperatureRangeKt.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "maximumValue", "getMaximumValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "setMaximumValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;)V", "minimumValue", "getMinimumValue", "setMinimumValue", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange;", "clearMaximumValue", "", "clearMinimumValue", "hasMaximumValue", "", "hasMinimumValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Alexa.ValidTemperatureRange.Builder _builder;

        public /* synthetic */ Dsl(Alexa.ValidTemperatureRange.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Alexa.ValidTemperatureRange.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: ValidTemperatureRangeKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Alexa.ValidTemperatureRange.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Alexa.ValidTemperatureRange _build() throws UninitializedMessageException {
            Alexa.ValidTemperatureRange validTemperatureRangeM6383build = this._builder.m6383build();
            Intrinsics.checkNotNullExpressionValue(validTemperatureRangeM6383build, "_builder.build()");
            return validTemperatureRangeM6383build;
        }

        @JvmName(name = "getMinimumValue")
        public final AlexaTemperatureSensor.Temperature getMinimumValue() {
            AlexaTemperatureSensor.Temperature minimumValue = this._builder.getMinimumValue();
            Intrinsics.checkNotNullExpressionValue(minimumValue, "_builder.getMinimumValue()");
            return minimumValue;
        }

        @JvmName(name = "setMinimumValue")
        public final void setMinimumValue(AlexaTemperatureSensor.Temperature value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setMinimumValue(value);
        }

        public final void clearMinimumValue() {
            this._builder.clearMinimumValue();
        }

        public final boolean hasMinimumValue() {
            return this._builder.hasMinimumValue();
        }

        @JvmName(name = "getMaximumValue")
        public final AlexaTemperatureSensor.Temperature getMaximumValue() {
            AlexaTemperatureSensor.Temperature maximumValue = this._builder.getMaximumValue();
            Intrinsics.checkNotNullExpressionValue(maximumValue, "_builder.getMaximumValue()");
            return maximumValue;
        }

        @JvmName(name = "setMaximumValue")
        public final void setMaximumValue(AlexaTemperatureSensor.Temperature value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setMaximumValue(value);
        }

        public final void clearMaximumValue() {
            this._builder.clearMaximumValue();
        }

        public final boolean hasMaximumValue() {
            return this._builder.hasMaximumValue();
        }
    }

    private ValidTemperatureRangeKt() {
    }
}
