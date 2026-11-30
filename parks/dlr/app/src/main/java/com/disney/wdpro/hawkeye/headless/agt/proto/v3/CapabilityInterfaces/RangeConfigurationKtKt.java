package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u0014*\u00020\u00142\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u0016*\u00020\u00162\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f\"\u0017\u0010\u0018\u001a\u0004\u0018\u00010\f*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0016*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0017\u0010\u001f\u001a\u0004\u0018\u00010\t*\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"rangeConfiguration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializerangeConfiguration", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", "minimumValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRangeOrBuilder;", "getMinimumValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "maximumValueOrNull", "getMaximumValueOrNull", "precisionOrNull", "getPrecisionOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", "rangeValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$PresetsOrBuilder;", "getRangeValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$PresetsOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "presetResourcesOrNull", "getPresetResourcesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$PresetsOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "supportedRangeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfigurationOrBuilder;", "getSupportedRangeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfigurationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRangeConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RangeConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
public final class RangeConfigurationKtKt {
    @JvmName(name = "-initializerangeConfiguration")
    @NotNull
    /* JADX INFO: renamed from: -initializerangeConfiguration, reason: not valid java name */
    public static final AlexaRangeController.RangeConfiguration m8612initializerangeConfiguration(@NotNull Function1<? super RangeConfigurationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        RangeConfigurationKt.Dsl.Companion companion = RangeConfigurationKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        RangeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration copy(AlexaRangeController.RangeConfiguration rangeConfiguration, Function1<? super RangeConfigurationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(rangeConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        RangeConfigurationKt.Dsl.Companion companion = RangeConfigurationKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Builder builderM8165toBuilder = rangeConfiguration.m8165toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8165toBuilder, "toBuilder(...)");
        RangeConfigurationKt.Dsl dsl_create = companion._create(builderM8165toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final NumberOuterClass.Number getMaximumValueOrNull(@NotNull AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder supportedRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedRangeOrBuilder, "<this>");
        if (supportedRangeOrBuilder.hasMaximumValue()) {
            return supportedRangeOrBuilder.getMaximumValue();
        }
        return null;
    }

    @Nullable
    public static final NumberOuterClass.Number getMinimumValueOrNull(@NotNull AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder supportedRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedRangeOrBuilder, "<this>");
        if (supportedRangeOrBuilder.hasMinimumValue()) {
            return supportedRangeOrBuilder.getMinimumValue();
        }
        return null;
    }

    @Nullable
    public static final NumberOuterClass.Number getPrecisionOrNull(@NotNull AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder supportedRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedRangeOrBuilder, "<this>");
        if (supportedRangeOrBuilder.hasPrecision()) {
            return supportedRangeOrBuilder.getPrecision();
        }
        return null;
    }

    @Nullable
    public static final AlexaRangeController.RangeConfiguration.Presets.PresetResources getPresetResourcesOrNull(@NotNull AlexaRangeController.RangeConfiguration.PresetsOrBuilder presetsOrBuilder) {
        Intrinsics.checkNotNullParameter(presetsOrBuilder, "<this>");
        if (presetsOrBuilder.hasPresetResources()) {
            return presetsOrBuilder.getPresetResources();
        }
        return null;
    }

    @Nullable
    public static final NumberOuterClass.Number getRangeValueOrNull(@NotNull AlexaRangeController.RangeConfiguration.PresetsOrBuilder presetsOrBuilder) {
        Intrinsics.checkNotNullParameter(presetsOrBuilder, "<this>");
        if (presetsOrBuilder.hasRangeValue()) {
            return presetsOrBuilder.getRangeValue();
        }
        return null;
    }

    @Nullable
    public static final AlexaRangeController.RangeConfiguration.SupportedRange getSupportedRangeOrNull(@NotNull AlexaRangeController.RangeConfigurationOrBuilder rangeConfigurationOrBuilder) {
        Intrinsics.checkNotNullParameter(rangeConfigurationOrBuilder, "<this>");
        if (rangeConfigurationOrBuilder.hasSupportedRange()) {
            return rangeConfigurationOrBuilder.getSupportedRange();
        }
        return null;
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration.SupportedRange copy(AlexaRangeController.RangeConfiguration.SupportedRange supportedRange, Function1<? super RangeConfigurationKt.SupportedRangeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(supportedRange, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        RangeConfigurationKt.SupportedRangeKt.Dsl.Companion companion = RangeConfigurationKt.SupportedRangeKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.SupportedRange.Builder builderM8291toBuilder = supportedRange.m8291toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8291toBuilder, "toBuilder(...)");
        RangeConfigurationKt.SupportedRangeKt.Dsl dsl_create = companion._create(builderM8291toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets copy(AlexaRangeController.RangeConfiguration.Presets presets, Function1<? super RangeConfigurationKt.PresetsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(presets, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        RangeConfigurationKt.PresetsKt.Dsl.Companion companion = RangeConfigurationKt.PresetsKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Presets.Builder builderM8207toBuilder = presets.m8207toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8207toBuilder, "toBuilder(...)");
        RangeConfigurationKt.PresetsKt.Dsl dsl_create = companion._create(builderM8207toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets.PresetResources copy(AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResources, Function1<? super RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(presetResources, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl.Companion companion = RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builderM8249toBuilder = presetResources.m8249toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8249toBuilder, "toBuilder(...)");
        RangeConfigurationKt.PresetsKt.PresetResourcesKt.Dsl dsl_create = companion._create(builderM8249toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
