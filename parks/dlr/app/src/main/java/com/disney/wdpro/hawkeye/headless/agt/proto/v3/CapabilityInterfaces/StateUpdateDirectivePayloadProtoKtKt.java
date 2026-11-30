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
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"stateUpdateDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializestateUpdateDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStateUpdateDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateUpdateDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n1#2:161\n*E\n"})
public final class StateUpdateDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializestateUpdateDirectivePayloadProto")
    @NotNull
    /* JADX INFO: renamed from: -initializestateUpdateDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetStateListener.StateUpdateDirectivePayloadProto m8630initializestateUpdateDirectivePayloadProto(@NotNull Function1<? super StateUpdateDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        StateUpdateDirectivePayloadProtoKt.Dsl.Companion companion = StateUpdateDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        StateUpdateDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetStateListener.StateUpdateDirectivePayloadProto copy(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto, Function1<? super StateUpdateDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(stateUpdateDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        StateUpdateDirectivePayloadProtoKt.Dsl.Companion companion = StateUpdateDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builderM7619toBuilder = stateUpdateDirectivePayloadProto.m7619toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7619toBuilder, "toBuilder(...)");
        StateUpdateDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7619toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States copy(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States states, Function1<? super StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(states, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl.Companion companion = StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder builderM7661toBuilder = states.m7661toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7661toBuilder, "toBuilder(...)");
        StateUpdateDirectivePayloadProtoKt.StatesKt.Dsl dsl_create = companion._create(builderM7661toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
