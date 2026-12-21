package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RangeConfigurationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0016\u001a\u00020\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u001d\u001a)\u0010\u001e\u001a\u00020\u0017*\u00020\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0086\bø\u0001\u0000\u001a)\u0010\u001e\u001a\u00020\u001f*\u00020\u001f2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0086\bø\u0001\u0000\u001a)\u0010\u001e\u001a\u00020\n*\u00020\n2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0086\bø\u0001\u0000\u001a)\u0010\u001e\u001a\u00020\u0012*\u00020\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"maximumValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRangeOrBuilder;", "getMaximumValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "minimumValueOrNull", "getMinimumValueOrNull", "precisionOrNull", "getPrecisionOrNull", "presetResourcesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$PresetsOrBuilder;", "getPresetResourcesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$PresetsOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "rangeValueOrNull", "getRangeValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$PresetsOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "supportedRangeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfigurationOrBuilder;", "getSupportedRangeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfigurationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "rangeConfiguration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializerangeConfiguration", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class RangeConfigurationKtKt {
    @JvmName(name = "-initializerangeConfiguration")
    /* JADX INFO: renamed from: -initializerangeConfiguration, reason: not valid java name */
    public static final AlexaRangeController.RangeConfiguration m8921initializerangeConfiguration(Function1<? super RangeConfigurationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        RangeConfigurationKt.Dsl.Companion companion = RangeConfigurationKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        RangeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration copy(AlexaRangeController.RangeConfiguration rangeConfiguration, Function1<? super RangeConfigurationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(rangeConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        RangeConfigurationKt.Dsl.Companion companion = RangeConfigurationKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Builder builderM8453toBuilder = rangeConfiguration.m8453toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8453toBuilder, "this.toBuilder()");
        RangeConfigurationKt.Dsl dsl_create = companion._create(builderM8453toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration.SupportedRange copy(AlexaRangeController.RangeConfiguration.SupportedRange supportedRange, Function1<? super RangeConfigurationKt.SupportedRangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(supportedRange, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        RangeConfigurationKt.SupportedRangeKt.Dsl.Companion companion = RangeConfigurationKt.SupportedRangeKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.SupportedRange.Builder builderM8585toBuilder = supportedRange.m8585toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8585toBuilder, "this.toBuilder()");
        RangeConfigurationKt.SupportedRangeKt.Dsl dsl_create = companion._create(builderM8585toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NumberOuterClass.Number getMinimumValueOrNull(AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder supportedRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedRangeOrBuilder, "<this>");
        if (supportedRangeOrBuilder.hasMinimumValue()) {
            return supportedRangeOrBuilder.getMinimumValue();
        }
        return null;
    }

    public static final NumberOuterClass.Number getMaximumValueOrNull(AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder supportedRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedRangeOrBuilder, "<this>");
        if (supportedRangeOrBuilder.hasMaximumValue()) {
            return supportedRangeOrBuilder.getMaximumValue();
        }
        return null;
    }

    public static final NumberOuterClass.Number getPrecisionOrNull(AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder supportedRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedRangeOrBuilder, "<this>");
        if (supportedRangeOrBuilder.hasPrecision()) {
            return supportedRangeOrBuilder.getPrecision();
        }
        return null;
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets copy(AlexaRangeController.RangeConfiguration.Presets presets, Function1<? super RangeConfigurationKt.PresetsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(presets, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        RangeConfigurationKt.PresetsKt.Dsl.Companion companion = RangeConfigurationKt.PresetsKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Presets.Builder builderM8497toBuilder = presets.m8497toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8497toBuilder, "this.toBuilder()");
        RangeConfigurationKt.PresetsKt.Dsl dsl_create = companion._create(builderM8497toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets.PresetResources copy(AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResources, Function1<? super RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(presetResources, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl.Companion companion = RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builderM8541toBuilder = presetResources.m8541toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8541toBuilder, "this.toBuilder()");
        RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl dsl_create = companion._create(builderM8541toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NumberOuterClass.Number getRangeValueOrNull(AlexaRangeController.RangeConfiguration.PresetsOrBuilder presetsOrBuilder) {
        Intrinsics.checkNotNullParameter(presetsOrBuilder, "<this>");
        if (presetsOrBuilder.hasRangeValue()) {
            return presetsOrBuilder.getRangeValue();
        }
        return null;
    }

    public static final AlexaRangeController.RangeConfiguration.Presets.PresetResources getPresetResourcesOrNull(AlexaRangeController.RangeConfiguration.PresetsOrBuilder presetsOrBuilder) {
        Intrinsics.checkNotNullParameter(presetsOrBuilder, "<this>");
        if (presetsOrBuilder.hasPresetResources()) {
            return presetsOrBuilder.getPresetResources();
        }
        return null;
    }

    public static final AlexaRangeController.RangeConfiguration.SupportedRange getSupportedRangeOrNull(AlexaRangeController.RangeConfigurationOrBuilder rangeConfigurationOrBuilder) {
        Intrinsics.checkNotNullParameter(rangeConfigurationOrBuilder, "<this>");
        if (rangeConfigurationOrBuilder.hasSupportedRange()) {
            return rangeConfigurationOrBuilder.getSupportedRange();
        }
        return null;
    }
}
