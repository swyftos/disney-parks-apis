package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RangeConfigurationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\nJ*\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt;", "", "()V", "presets", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializepresets", "supportedRange", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", "-initializesupportedRange", "Dsl", "PresetsKt", "SupportedRangeKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RangeConfigurationKt {
    public static final RangeConfigurationKt INSTANCE = new RangeConfigurationKt();

    /* JADX INFO: compiled from: RangeConfigurationKt.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J%\u0010\u0018\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0019J+\u0010\u001a\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0007¢\u0006\u0002\b\u001dJ\u001d\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u001fJ&\u0010 \u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b!J,\u0010 \u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0087\n¢\u0006\u0002\b\"J.\u0010#\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010$\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;)V", "presets", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl$PresetsProxy;", "getPresets", "()Lcom/google/protobuf/kotlin/DslList;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "supportedRange", "getSupportedRange", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "setSupportedRange", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration;", "clearSupportedRange", "", "hasSupportedRange", "", "add", "addPresets", "addAll", "values", "", "addAllPresets", "clear", "clearPresets", "plusAssign", "plusAssignPresets", "plusAssignAllPresets", "set", "index", "", "setPresets", "Companion", "PresetsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaRangeController.RangeConfiguration.Builder _builder;

        public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaRangeController.RangeConfiguration.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: RangeConfigurationKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaRangeController.RangeConfiguration _build() throws UninitializedMessageException {
            AlexaRangeController.RangeConfiguration rangeConfigurationM8458build = this._builder.m8458build();
            Intrinsics.checkNotNullExpressionValue(rangeConfigurationM8458build, "_builder.build()");
            return rangeConfigurationM8458build;
        }

        @JvmName(name = "getSupportedRange")
        public final AlexaRangeController.RangeConfiguration.SupportedRange getSupportedRange() {
            AlexaRangeController.RangeConfiguration.SupportedRange supportedRange = this._builder.getSupportedRange();
            Intrinsics.checkNotNullExpressionValue(supportedRange, "_builder.getSupportedRange()");
            return supportedRange;
        }

        @JvmName(name = "setSupportedRange")
        public final void setSupportedRange(AlexaRangeController.RangeConfiguration.SupportedRange value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSupportedRange(value);
        }

        public final void clearSupportedRange() {
            this._builder.clearSupportedRange();
        }

        public final boolean hasSupportedRange() {
            return this._builder.hasSupportedRange();
        }

        /* JADX INFO: compiled from: RangeConfigurationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl$PresetsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class PresetsProxy extends DslProxy {
            private PresetsProxy() {
            }
        }

        public final /* synthetic */ DslList getPresets() {
            List<AlexaRangeController.RangeConfiguration.Presets> presetsList = this._builder.getPresetsList();
            Intrinsics.checkNotNullExpressionValue(presetsList, "_builder.getPresetsList()");
            return new DslList(presetsList);
        }

        @JvmName(name = "addPresets")
        public final /* synthetic */ void addPresets(DslList dslList, AlexaRangeController.RangeConfiguration.Presets value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addPresets(value);
        }

        @JvmName(name = "plusAssignPresets")
        public final /* synthetic */ void plusAssignPresets(DslList<AlexaRangeController.RangeConfiguration.Presets, PresetsProxy> dslList, AlexaRangeController.RangeConfiguration.Presets value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addPresets(dslList, value);
        }

        @JvmName(name = "addAllPresets")
        public final /* synthetic */ void addAllPresets(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllPresets(values);
        }

        @JvmName(name = "plusAssignAllPresets")
        public final /* synthetic */ void plusAssignAllPresets(DslList<AlexaRangeController.RangeConfiguration.Presets, PresetsProxy> dslList, Iterable<AlexaRangeController.RangeConfiguration.Presets> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllPresets(dslList, values);
        }

        @JvmName(name = "setPresets")
        public final /* synthetic */ void setPresets(DslList dslList, int i, AlexaRangeController.RangeConfiguration.Presets value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setPresets(i, value);
        }

        @JvmName(name = "clearPresets")
        public final /* synthetic */ void clearPresets(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearPresets();
        }
    }

    private RangeConfigurationKt() {
    }

    /* JADX INFO: compiled from: RangeConfigurationKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SupportedRangeKt {
        public static final SupportedRangeKt INSTANCE = new SupportedRangeKt();

        /* JADX INFO: compiled from: RangeConfigurationKt.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "maximumValue", "getMaximumValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "setMaximumValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;)V", "minimumValue", "getMinimumValue", "setMinimumValue", "precision", "getPrecision", "setPrecision", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "clearMaximumValue", "", "clearMinimumValue", "clearPrecision", "hasMaximumValue", "", "hasMinimumValue", "hasPrecision", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaRangeController.RangeConfiguration.SupportedRange.Builder _builder;

            public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.SupportedRange.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaRangeController.RangeConfiguration.SupportedRange.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: RangeConfigurationKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.SupportedRange.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaRangeController.RangeConfiguration.SupportedRange _build() throws UninitializedMessageException {
                AlexaRangeController.RangeConfiguration.SupportedRange supportedRangeM8590build = this._builder.m8590build();
                Intrinsics.checkNotNullExpressionValue(supportedRangeM8590build, "_builder.build()");
                return supportedRangeM8590build;
            }

            @JvmName(name = "getMinimumValue")
            public final NumberOuterClass.Number getMinimumValue() {
                NumberOuterClass.Number minimumValue = this._builder.getMinimumValue();
                Intrinsics.checkNotNullExpressionValue(minimumValue, "_builder.getMinimumValue()");
                return minimumValue;
            }

            @JvmName(name = "setMinimumValue")
            public final void setMinimumValue(NumberOuterClass.Number value) {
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
            public final NumberOuterClass.Number getMaximumValue() {
                NumberOuterClass.Number maximumValue = this._builder.getMaximumValue();
                Intrinsics.checkNotNullExpressionValue(maximumValue, "_builder.getMaximumValue()");
                return maximumValue;
            }

            @JvmName(name = "setMaximumValue")
            public final void setMaximumValue(NumberOuterClass.Number value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setMaximumValue(value);
            }

            public final void clearMaximumValue() {
                this._builder.clearMaximumValue();
            }

            public final boolean hasMaximumValue() {
                return this._builder.hasMaximumValue();
            }

            @JvmName(name = "getPrecision")
            public final NumberOuterClass.Number getPrecision() {
                NumberOuterClass.Number precision = this._builder.getPrecision();
                Intrinsics.checkNotNullExpressionValue(precision, "_builder.getPrecision()");
                return precision;
            }

            @JvmName(name = "setPrecision")
            public final void setPrecision(NumberOuterClass.Number value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setPrecision(value);
            }

            public final void clearPrecision() {
                this._builder.clearPrecision();
            }

            public final boolean hasPrecision() {
                return this._builder.hasPrecision();
            }
        }

        private SupportedRangeKt() {
        }
    }

    @JvmName(name = "-initializesupportedRange")
    /* JADX INFO: renamed from: -initializesupportedRange, reason: not valid java name */
    public final AlexaRangeController.RangeConfiguration.SupportedRange m8919initializesupportedRange(Function1<? super SupportedRangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SupportedRangeKt.Dsl.Companion companion = SupportedRangeKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.SupportedRange.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.SupportedRange.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SupportedRangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: compiled from: RangeConfigurationKt.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt;", "", "()V", "presetResources", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializepresetResources", "Dsl", "PresetResourcesKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PresetsKt {
        public static final PresetsKt INSTANCE = new PresetsKt();

        /* JADX INFO: compiled from: RangeConfigurationKt.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "presetResources", "getPresetResources", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "setPresetResources", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "rangeValue", "getRangeValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "setRangeValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "clearPresetResources", "", "clearRangeValue", "hasPresetResources", "", "hasRangeValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaRangeController.RangeConfiguration.Presets.Builder _builder;

            public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.Presets.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaRangeController.RangeConfiguration.Presets.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: RangeConfigurationKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.Presets.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets _build() throws UninitializedMessageException {
                AlexaRangeController.RangeConfiguration.Presets presetsM8502build = this._builder.m8502build();
                Intrinsics.checkNotNullExpressionValue(presetsM8502build, "_builder.build()");
                return presetsM8502build;
            }

            @JvmName(name = "getRangeValue")
            public final NumberOuterClass.Number getRangeValue() {
                NumberOuterClass.Number rangeValue = this._builder.getRangeValue();
                Intrinsics.checkNotNullExpressionValue(rangeValue, "_builder.getRangeValue()");
                return rangeValue;
            }

            @JvmName(name = "setRangeValue")
            public final void setRangeValue(NumberOuterClass.Number value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setRangeValue(value);
            }

            public final void clearRangeValue() {
                this._builder.clearRangeValue();
            }

            public final boolean hasRangeValue() {
                return this._builder.hasRangeValue();
            }

            @JvmName(name = "getPresetResources")
            public final AlexaRangeController.RangeConfiguration.Presets.PresetResources getPresetResources() {
                AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResources = this._builder.getPresetResources();
                Intrinsics.checkNotNullExpressionValue(presetResources, "_builder.getPresetResources()");
                return presetResources;
            }

            @JvmName(name = "setPresetResources")
            public final void setPresetResources(AlexaRangeController.RangeConfiguration.Presets.PresetResources value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setPresetResources(value);
            }

            public final void clearPresetResources() {
                this._builder.clearPresetResources();
            }

            public final boolean hasPresetResources() {
                return this._builder.hasPresetResources();
            }
        }

        private PresetsKt() {
        }

        /* JADX INFO: compiled from: RangeConfigurationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class PresetResourcesKt {
            public static final PresetResourcesKt INSTANCE = new PresetResourcesKt();

            /* JADX INFO: compiled from: RangeConfigurationKt.kt */
            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0001J%\u0010\r\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0010J+\u0010\u0011\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0007¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u0016J&\u0010\u0017\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b\u0018J,\u0010\u0017\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0087\n¢\u0006\u0002\b\u0019J.\u0010\u001a\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;)V", "friendlyNames", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl$FriendlyNamesProxy;", "getFriendlyNames", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "add", "", "value", "addFriendlyNames", "addAll", "values", "", "addAllFriendlyNames", "clear", "clearFriendlyNames", "plusAssign", "plusAssignFriendlyNames", "plusAssignAllFriendlyNames", "set", "index", "", "setFriendlyNames", "Companion", "FriendlyNamesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder _builder;

                public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                private Dsl(AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builder) {
                    this._builder = builder;
                }

                /* JADX INFO: compiled from: RangeConfigurationKt.kt */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                @PublishedApi
                public final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets.PresetResources _build() throws UninitializedMessageException {
                    AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResourcesM8546build = this._builder.m8546build();
                    Intrinsics.checkNotNullExpressionValue(presetResourcesM8546build, "_builder.build()");
                    return presetResourcesM8546build;
                }

                /* JADX INFO: compiled from: RangeConfigurationKt.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl$FriendlyNamesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class FriendlyNamesProxy extends DslProxy {
                    private FriendlyNamesProxy() {
                    }
                }

                public final /* synthetic */ DslList getFriendlyNames() {
                    List<Resources.Label> friendlyNamesList = this._builder.getFriendlyNamesList();
                    Intrinsics.checkNotNullExpressionValue(friendlyNamesList, "_builder.getFriendlyNamesList()");
                    return new DslList(friendlyNamesList);
                }

                @JvmName(name = "addFriendlyNames")
                public final /* synthetic */ void addFriendlyNames(DslList dslList, Resources.Label value) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.addFriendlyNames(value);
                }

                @JvmName(name = "plusAssignFriendlyNames")
                public final /* synthetic */ void plusAssignFriendlyNames(DslList<Resources.Label, FriendlyNamesProxy> dslList, Resources.Label value) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(value, "value");
                    addFriendlyNames(dslList, value);
                }

                @JvmName(name = "addAllFriendlyNames")
                public final /* synthetic */ void addAllFriendlyNames(DslList dslList, Iterable values) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(values, "values");
                    this._builder.addAllFriendlyNames(values);
                }

                @JvmName(name = "plusAssignAllFriendlyNames")
                public final /* synthetic */ void plusAssignAllFriendlyNames(DslList<Resources.Label, FriendlyNamesProxy> dslList, Iterable<Resources.Label> values) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(values, "values");
                    addAllFriendlyNames(dslList, values);
                }

                @JvmName(name = "setFriendlyNames")
                public final /* synthetic */ void setFriendlyNames(DslList dslList, int i, Resources.Label value) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setFriendlyNames(i, value);
                }

                @JvmName(name = "clearFriendlyNames")
                public final /* synthetic */ void clearFriendlyNames(DslList dslList) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    this._builder.clearFriendlyNames();
                }
            }

            private PresetResourcesKt() {
            }
        }

        @JvmName(name = "-initializepresetResources")
        /* JADX INFO: renamed from: -initializepresetResources, reason: not valid java name */
        public final AlexaRangeController.RangeConfiguration.Presets.PresetResources m8920initializepresetResources(Function1<? super PresetResourcesKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            PresetResourcesKt.Dsl.Companion companion = PresetResourcesKt.Dsl.INSTANCE;
            AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.Presets.PresetResources.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            PresetResourcesKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @JvmName(name = "-initializepresets")
    /* JADX INFO: renamed from: -initializepresets, reason: not valid java name */
    public final AlexaRangeController.RangeConfiguration.Presets m8918initializepresets(Function1<? super PresetsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        PresetsKt.Dsl.Companion companion = PresetsKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Presets.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.Presets.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        PresetsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
