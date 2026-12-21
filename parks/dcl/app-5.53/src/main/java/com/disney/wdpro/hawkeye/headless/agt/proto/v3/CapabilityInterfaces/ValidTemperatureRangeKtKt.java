package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidTemperatureRangeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000e\u001a)\u0010\u000f\u001a\u00020\b*\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"maximumValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRangeOrBuilder;", "getMaximumValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaTemperatureSensor$Temperature;", "minimumValueOrNull", "getMinimumValueOrNull", "validTemperatureRange", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ValidTemperatureRange;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ValidTemperatureRangeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializevalidTemperatureRange", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ValidTemperatureRangeKtKt {
    @JvmName(name = "-initializevalidTemperatureRange")
    /* JADX INFO: renamed from: -initializevalidTemperatureRange, reason: not valid java name */
    public static final Alexa.ValidTemperatureRange m8950initializevalidTemperatureRange(Function1<? super ValidTemperatureRangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ValidTemperatureRangeKt.Dsl.Companion companion = ValidTemperatureRangeKt.Dsl.INSTANCE;
        Alexa.ValidTemperatureRange.Builder builderNewBuilder = Alexa.ValidTemperatureRange.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ValidTemperatureRangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ValidTemperatureRange copy(Alexa.ValidTemperatureRange validTemperatureRange, Function1<? super ValidTemperatureRangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(validTemperatureRange, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ValidTemperatureRangeKt.Dsl.Companion companion = ValidTemperatureRangeKt.Dsl.INSTANCE;
        Alexa.ValidTemperatureRange.Builder builderM6378toBuilder = validTemperatureRange.m6378toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6378toBuilder, "this.toBuilder()");
        ValidTemperatureRangeKt.Dsl dsl_create = companion._create(builderM6378toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AlexaTemperatureSensor.Temperature getMinimumValueOrNull(Alexa.ValidTemperatureRangeOrBuilder validTemperatureRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(validTemperatureRangeOrBuilder, "<this>");
        if (validTemperatureRangeOrBuilder.hasMinimumValue()) {
            return validTemperatureRangeOrBuilder.getMinimumValue();
        }
        return null;
    }

    public static final AlexaTemperatureSensor.Temperature getMaximumValueOrNull(Alexa.ValidTemperatureRangeOrBuilder validTemperatureRangeOrBuilder) {
        Intrinsics.checkNotNullParameter(validTemperatureRangeOrBuilder, "<this>");
        if (validTemperatureRangeOrBuilder.hasMaximumValue()) {
            return validTemperatureRangeOrBuilder.getMaximumValue();
        }
        return null;
    }
}
