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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ValidTemperatureRangeKt {

    @NotNull
    public static final ValidTemperatureRangeKt INSTANCE = new ValidTemperatureRangeKt();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "minimumValue", "getMinimumValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "setMinimumValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;)V", "clearMinimumValue", StringUtils.EMPTY, "hasMinimumValue", StringUtils.EMPTY, "maximumValue", "getMaximumValue", "setMaximumValue", "clearMaximumValue", "hasMaximumValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Alexa.ValidTemperatureRange.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Alexa.ValidTemperatureRange.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Alexa.ValidTemperatureRange.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Alexa.ValidTemperatureRange _build() throws v2 {
            Alexa.ValidTemperatureRange validTemperatureRangeM6194build = this._builder.m6194build();
            Intrinsics.checkNotNullExpressionValue(validTemperatureRangeM6194build, "build(...)");
            return validTemperatureRangeM6194build;
        }

        public final void clearMaximumValue() {
            this._builder.clearMaximumValue();
        }

        public final void clearMinimumValue() {
            this._builder.clearMinimumValue();
        }

        @JvmName(name = "getMaximumValue")
        @NotNull
        public final AlexaTemperatureSensor.Temperature getMaximumValue() {
            AlexaTemperatureSensor.Temperature maximumValue = this._builder.getMaximumValue();
            Intrinsics.checkNotNullExpressionValue(maximumValue, "getMaximumValue(...)");
            return maximumValue;
        }

        @JvmName(name = "getMinimumValue")
        @NotNull
        public final AlexaTemperatureSensor.Temperature getMinimumValue() {
            AlexaTemperatureSensor.Temperature minimumValue = this._builder.getMinimumValue();
            Intrinsics.checkNotNullExpressionValue(minimumValue, "getMinimumValue(...)");
            return minimumValue;
        }

        public final boolean hasMaximumValue() {
            return this._builder.hasMaximumValue();
        }

        public final boolean hasMinimumValue() {
            return this._builder.hasMinimumValue();
        }

        @JvmName(name = "setMaximumValue")
        public final void setMaximumValue(@NotNull AlexaTemperatureSensor.Temperature temperature) {
            Intrinsics.checkNotNullParameter(temperature, "value");
            this._builder.setMaximumValue(temperature);
        }

        @JvmName(name = "setMinimumValue")
        public final void setMinimumValue(@NotNull AlexaTemperatureSensor.Temperature temperature) {
            Intrinsics.checkNotNullParameter(temperature, "value");
            this._builder.setMinimumValue(temperature);
        }

        private Dsl(Alexa.ValidTemperatureRange.Builder builder) {
            this._builder = builder;
        }
    }

    private ValidTemperatureRangeKt() {
    }
}
