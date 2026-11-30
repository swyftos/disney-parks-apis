package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"modeConfiguration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializemodeConfiguration", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", "modeResourcesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedModeOrBuilder;", "getModeResourcesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedModeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModeConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModeConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
public final class ModeConfigurationKtKt {
    @JvmName(name = "-initializemodeConfiguration")
    @NotNull
    /* JADX INFO: renamed from: -initializemodeConfiguration, reason: not valid java name */
    public static final AlexaModeController.ModeConfiguration m8605initializemodeConfiguration(@NotNull Function1<? super ModeConfigurationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ModeConfigurationKt.Dsl.Companion companion = ModeConfigurationKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.Builder builderNewBuilder = AlexaModeController.ModeConfiguration.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ModeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaModeController.ModeConfiguration copy(AlexaModeController.ModeConfiguration modeConfiguration, Function1<? super ModeConfigurationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(modeConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ModeConfigurationKt.Dsl.Companion companion = ModeConfigurationKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.Builder builderM7787toBuilder = modeConfiguration.m7787toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7787toBuilder, "toBuilder(...)");
        ModeConfigurationKt.Dsl dsl_create = companion._create(builderM7787toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources getModeResourcesOrNull(@NotNull AlexaModeController.ModeConfiguration.SupportedModeOrBuilder supportedModeOrBuilder) {
        Intrinsics.checkNotNullParameter(supportedModeOrBuilder, "<this>");
        if (supportedModeOrBuilder.hasModeResources()) {
            return supportedModeOrBuilder.getModeResources();
        }
        return null;
    }

    public static final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode copy(AlexaModeController.ModeConfiguration.SupportedMode supportedMode, Function1<? super ModeConfigurationKt.SupportedModeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(supportedMode, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ModeConfigurationKt.SupportedModeKt.Dsl.Companion companion = ModeConfigurationKt.SupportedModeKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.SupportedMode.Builder builderM7829toBuilder = supportedMode.m7829toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7829toBuilder, "toBuilder(...)");
        ModeConfigurationKt.SupportedModeKt.Dsl dsl_create = companion._create(builderM7829toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode.ModeResources copy(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResources, Function1<? super ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(modeResources, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl.Companion companion = ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builderM7871toBuilder = modeResources.m7871toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7871toBuilder, "toBuilder(...)");
        ModeConfigurationKt.SupportedModeKt.ModeResourcesKt.Dsl dsl_create = companion._create(builderM7871toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
