package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateUpdateDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"stateUpdateDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializestateUpdateDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StateUpdateDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializestateUpdateDirectivePayloadProto")
    /* JADX INFO: renamed from: -initializestateUpdateDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetStateListener.StateUpdateDirectivePayloadProto m8939initializestateUpdateDirectivePayloadProto(Function1<? super StateUpdateDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateUpdateDirectivePayloadProtoKt.Dsl.Companion companion = StateUpdateDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        StateUpdateDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetStateListener.StateUpdateDirectivePayloadProto copy(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto, Function1<? super StateUpdateDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(stateUpdateDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        StateUpdateDirectivePayloadProtoKt.Dsl.Companion companion = StateUpdateDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builderM7879toBuilder = stateUpdateDirectivePayloadProto.m7879toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7879toBuilder, "this.toBuilder()");
        StateUpdateDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7879toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States copy(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States states, Function1<? super StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(states, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl.Companion companion = StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder builderM7923toBuilder = states.m7923toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7923toBuilder, "this.toBuilder()");
        StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl dsl_create = companion._create(builderM7923toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
