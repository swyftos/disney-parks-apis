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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"setRangeValue", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$SetRangeValue;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetRangeValueKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesetRangeValue", "copy", "rangeValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$SetRangeValueOrBuilder;", "getRangeValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$SetRangeValueOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetRangeValueKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetRangeValueKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetRangeValueKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class SetRangeValueKtKt {
    @JvmName(name = "-initializesetRangeValue")
    @NotNull
    /* JADX INFO: renamed from: -initializesetRangeValue, reason: not valid java name */
    public static final AlexaRangeController.SetRangeValue m8625initializesetRangeValue(@NotNull Function1<? super SetRangeValueKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SetRangeValueKt.Dsl.Companion companion = SetRangeValueKt.Dsl.INSTANCE;
        AlexaRangeController.SetRangeValue.Builder builderNewBuilder = AlexaRangeController.SetRangeValue.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SetRangeValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaRangeController.SetRangeValue copy(AlexaRangeController.SetRangeValue setRangeValue, Function1<? super SetRangeValueKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(setRangeValue, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SetRangeValueKt.Dsl.Companion companion = SetRangeValueKt.Dsl.INSTANCE;
        AlexaRangeController.SetRangeValue.Builder builderM8375toBuilder = setRangeValue.m8375toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8375toBuilder, "toBuilder(...)");
        SetRangeValueKt.Dsl dsl_create = companion._create(builderM8375toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final NumberOuterClass.Number getRangeValueOrNull(@NotNull AlexaRangeController.SetRangeValueOrBuilder setRangeValueOrBuilder) {
        Intrinsics.checkNotNullParameter(setRangeValueOrBuilder, "<this>");
        if (setRangeValueOrBuilder.hasRangeValue()) {
            return setRangeValueOrBuilder.getRangeValue();
        }
        return null;
    }
}
