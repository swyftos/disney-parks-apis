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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"validTemperatureRange", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializevalidTemperatureRange", "copy", "minimumValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRangeOrBuilder;", "getMinimumValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "maximumValueOrNull", "getMaximumValueOrNull", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nValidTemperatureRangeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidTemperatureRangeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
public final class ValidTemperatureRangeKtKt {
    @JvmName(name = "-initializevalidTemperatureRange")
    @NotNull
    /* JADX INFO: renamed from: -initializevalidTemperatureRange, reason: not valid java name */
    public static final Alexa.ValidTemperatureRange m8641initializevalidTemperatureRange(@NotNull Function1<? super ValidTemperatureRangeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ValidTemperatureRangeKt.Dsl.Companion companion = ValidTemperatureRangeKt.Dsl.INSTANCE;
        Alexa.ValidTemperatureRange.Builder builderNewBuilder = Alexa.ValidTemperatureRange.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ValidTemperatureRangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ValidTemperatureRange copy(Alexa.ValidTemperatureRange validTemperatureRange, Function1<? super ValidTemperatureRangeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(validTemperatureRange, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ValidTemperatureRangeKt.Dsl.Companion companion = ValidTemperatureRangeKt.Dsl.INSTANCE;
        Alexa.ValidTemperatureRange.Builder builderM6190toBuilder = validTemperatureRange.m6190toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6190toBuilder, "toBuilder(...)");
        ValidTemperatureRangeKt.Dsl dsl_create = companion._create(builderM6190toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final AlexaTemperatureSensor.Temperature getMaximumValueOrNull(@NotNull Alexa.ValidTemperatureRangeOrBuilder validTemperatureRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(validTemperatureRangeOrBuilder, "<this>");
        if (validTemperatureRangeOrBuilder.hasMaximumValue()) {
            return validTemperatureRangeOrBuilder.getMaximumValue();
        }
        return null;
    }

    @Nullable
    public static final AlexaTemperatureSensor.Temperature getMinimumValueOrNull(@NotNull Alexa.ValidTemperatureRangeOrBuilder validTemperatureRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(validTemperatureRangeOrBuilder, "<this>");
        if (validTemperatureRangeOrBuilder.hasMinimumValue()) {
            return validTemperatureRangeOrBuilder.getMinimumValue();
        }
        return null;
    }
}
