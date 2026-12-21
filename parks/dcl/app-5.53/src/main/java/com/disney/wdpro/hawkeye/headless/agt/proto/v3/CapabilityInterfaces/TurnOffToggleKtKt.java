package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TurnOffToggleKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"turnOffToggle", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaToggleController$TurnOffToggle;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TurnOffToggleKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeturnOffToggle", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TurnOffToggleKtKt {
    @JvmName(name = "-initializeturnOffToggle")
    /* JADX INFO: renamed from: -initializeturnOffToggle, reason: not valid java name */
    public static final AlexaToggleController.TurnOffToggle m8946initializeturnOffToggle(Function1<? super TurnOffToggleKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TurnOffToggleKt.Dsl.Companion companion = TurnOffToggleKt.Dsl.INSTANCE;
        AlexaToggleController.TurnOffToggle.Builder builderNewBuilder = AlexaToggleController.TurnOffToggle.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        TurnOffToggleKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaToggleController.TurnOffToggle copy(AlexaToggleController.TurnOffToggle turnOffToggle, Function1<? super TurnOffToggleKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(turnOffToggle, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TurnOffToggleKt.Dsl.Companion companion = TurnOffToggleKt.Dsl.INSTANCE;
        AlexaToggleController.TurnOffToggle.Builder builderM8807toBuilder = turnOffToggle.m8807toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8807toBuilder, "this.toBuilder()");
        TurnOffToggleKt.Dsl dsl_create = companion._create(builderM8807toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
