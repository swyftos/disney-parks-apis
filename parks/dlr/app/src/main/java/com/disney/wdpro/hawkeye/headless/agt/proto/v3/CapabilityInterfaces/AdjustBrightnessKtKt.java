package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"adjustBrightness", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaBrightnessController$AdjustBrightness;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdjustBrightnessKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeadjustBrightness", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdjustBrightnessKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustBrightnessKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdjustBrightnessKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class AdjustBrightnessKtKt {
    @JvmName(name = "-initializeadjustBrightness")
    @NotNull
    /* JADX INFO: renamed from: -initializeadjustBrightness, reason: not valid java name */
    public static final AlexaBrightnessController.AdjustBrightness m5762initializeadjustBrightness(@NotNull Function1<? super AdjustBrightnessKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        AdjustBrightnessKt.Dsl.Companion companion = AdjustBrightnessKt.Dsl.INSTANCE;
        AlexaBrightnessController.AdjustBrightness.Builder builderNewBuilder = AlexaBrightnessController.AdjustBrightness.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        AdjustBrightnessKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaBrightnessController.AdjustBrightness copy(AlexaBrightnessController.AdjustBrightness adjustBrightness, Function1<? super AdjustBrightnessKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(adjustBrightness, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        AdjustBrightnessKt.Dsl.Companion companion = AdjustBrightnessKt.Dsl.INSTANCE;
        AlexaBrightnessController.AdjustBrightness.Builder builderM6232toBuilder = adjustBrightness.m6232toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6232toBuilder, "toBuilder(...)");
        AdjustBrightnessKt.Dsl dsl_create = companion._create(builderM6232toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
