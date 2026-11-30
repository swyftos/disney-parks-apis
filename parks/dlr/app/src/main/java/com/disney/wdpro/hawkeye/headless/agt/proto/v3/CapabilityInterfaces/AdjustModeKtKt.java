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
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"adjustMode", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$AdjustMode;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdjustModeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeadjustMode", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdjustModeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustModeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AdjustModeKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class AdjustModeKtKt {
    @JvmName(name = "-initializeadjustMode")
    @NotNull
    /* JADX INFO: renamed from: -initializeadjustMode, reason: not valid java name */
    public static final AlexaModeController.AdjustMode m5763initializeadjustMode(@NotNull Function1<? super AdjustModeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        AdjustModeKt.Dsl.Companion companion = AdjustModeKt.Dsl.INSTANCE;
        AlexaModeController.AdjustMode.Builder builderNewBuilder = AlexaModeController.AdjustMode.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        AdjustModeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaModeController.AdjustMode copy(AlexaModeController.AdjustMode adjustMode, Function1<? super AdjustModeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(adjustMode, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        AdjustModeKt.Dsl.Companion companion = AdjustModeKt.Dsl.INSTANCE;
        AlexaModeController.AdjustMode.Builder builderM7703toBuilder = adjustMode.m7703toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7703toBuilder, "toBuilder(...)");
        AdjustModeKt.Dsl dsl_create = companion._create(builderM7703toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
