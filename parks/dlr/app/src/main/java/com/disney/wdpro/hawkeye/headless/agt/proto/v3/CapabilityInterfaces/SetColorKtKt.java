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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"setColor", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaColorController$SetColor;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetColorKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesetColor", "copy", "colorOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaColorController$Color;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaColorController$SetColorOrBuilder;", "getColorOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaColorController$SetColorOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaColorController$Color;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetColorKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetColorKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetColorKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class SetColorKtKt {
    @JvmName(name = "-initializesetColor")
    @NotNull
    /* JADX INFO: renamed from: -initializesetColor, reason: not valid java name */
    public static final AlexaColorController.SetColor m8620initializesetColor(@NotNull Function1<? super SetColorKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SetColorKt.Dsl.Companion companion = SetColorKt.Dsl.INSTANCE;
        AlexaColorController.SetColor.Builder builderNewBuilder = AlexaColorController.SetColor.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SetColorKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaColorController.SetColor copy(AlexaColorController.SetColor setColor, Function1<? super SetColorKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(setColor, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SetColorKt.Dsl.Companion companion = SetColorKt.Dsl.INSTANCE;
        AlexaColorController.SetColor.Builder builderM6400toBuilder = setColor.m6400toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6400toBuilder, "toBuilder(...)");
        SetColorKt.Dsl dsl_create = companion._create(builderM6400toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final AlexaColorController.Color getColorOrNull(@NotNull AlexaColorController.SetColorOrBuilder setColorOrBuilder) {
        Intrinsics.checkNotNullParameter(setColorOrBuilder, "<this>");
        if (setColorOrBuilder.hasColor()) {
            return setColorOrBuilder.getColor();
        }
        return null;
    }
}
