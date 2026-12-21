package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustRangeValueKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"rangeValueDeltaOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$AdjustRangeValueOrBuilder;", "getRangeValueDeltaOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$AdjustRangeValueOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "adjustRangeValue", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$AdjustRangeValue;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdjustRangeValueKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeadjustRangeValue", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AdjustRangeValueKtKt {
    @JvmName(name = "-initializeadjustRangeValue")
    /* JADX INFO: renamed from: -initializeadjustRangeValue, reason: not valid java name */
    public static final AlexaRangeController.AdjustRangeValue m5928initializeadjustRangeValue(Function1<? super AdjustRangeValueKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AdjustRangeValueKt.Dsl.Companion companion = AdjustRangeValueKt.Dsl.INSTANCE;
        AlexaRangeController.AdjustRangeValue.Builder builderNewBuilder = AlexaRangeController.AdjustRangeValue.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        AdjustRangeValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.AdjustRangeValue copy(AlexaRangeController.AdjustRangeValue adjustRangeValue, Function1<? super AdjustRangeValueKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(adjustRangeValue, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        AdjustRangeValueKt.Dsl.Companion companion = AdjustRangeValueKt.Dsl.INSTANCE;
        AlexaRangeController.AdjustRangeValue.Builder builderM8409toBuilder = adjustRangeValue.m8409toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8409toBuilder, "this.toBuilder()");
        AdjustRangeValueKt.Dsl dsl_create = companion._create(builderM8409toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NumberOuterClass.Number getRangeValueDeltaOrNull(AlexaRangeController.AdjustRangeValueOrBuilder adjustRangeValueOrBuilder) {
        Intrinsics.checkNotNullParameter(adjustRangeValueOrBuilder, "<this>");
        if (adjustRangeValueOrBuilder.hasRangeValueDelta()) {
            return adjustRangeValueOrBuilder.getRangeValueDelta();
        }
        return null;
    }
}
