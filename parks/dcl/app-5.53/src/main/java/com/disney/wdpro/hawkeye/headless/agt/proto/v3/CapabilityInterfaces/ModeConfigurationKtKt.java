package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModeConfigurationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u000e*\u00020\u000e2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"modeResourcesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedModeOrBuilder;", "getModeResourcesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedModeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "modeConfiguration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializemodeConfiguration", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ModeConfigurationKtKt {
    @JvmName(name = "-initializemodeConfiguration")
    /* JADX INFO: renamed from: -initializemodeConfiguration, reason: not valid java name */
    public static final AlexaModeController.ModeConfiguration m8914initializemodeConfiguration(Function1<? super ModeConfigurationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ModeConfigurationKt.Dsl.Companion companion = ModeConfigurationKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.Builder builderNewBuilder = AlexaModeController.ModeConfiguration.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ModeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaModeController.ModeConfiguration copy(AlexaModeController.ModeConfiguration modeConfiguration, Function1<? super ModeConfigurationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(modeConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ModeConfigurationKt.Dsl.Companion companion = ModeConfigurationKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.Builder builderM8055toBuilder = modeConfiguration.m8055toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8055toBuilder, "this.toBuilder()");
        ModeConfigurationKt.Dsl dsl_create = companion._create(builderM8055toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode copy(AlexaModeController.ModeConfiguration.SupportedMode supportedMode, Function1<? super ModeConfigurationKt.SupportedModeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(supportedMode, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ModeConfigurationKt.SupportedModeKt.Dsl.Companion companion = ModeConfigurationKt.SupportedModeKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.SupportedMode.Builder builderM8099toBuilder = supportedMode.m8099toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8099toBuilder, "this.toBuilder()");
        ModeConfigurationKt.SupportedModeKt.Dsl dsl_create = companion._create(builderM8099toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode.ModeResources copy(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResources, Function1<? super ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(modeResources, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl.Companion companion = ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builderM8143toBuilder = modeResources.m8143toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8143toBuilder, "this.toBuilder()");
        ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl dsl_create = companion._create(builderM8143toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources getModeResourcesOrNull(AlexaModeController.ModeConfiguration.SupportedModeOrBuilder supportedModeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedModeOrBuilder, "<this>");
        if (supportedModeOrBuilder.hasModeResources()) {
            return supportedModeOrBuilder.getModeResources();
        }
        return null;
    }
}
