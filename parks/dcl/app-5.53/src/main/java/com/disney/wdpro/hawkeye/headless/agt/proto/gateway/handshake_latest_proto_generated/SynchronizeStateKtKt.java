package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SynchronizeStateKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"stateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeStateOrBuilder;", "getStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeStateOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "synchronizeState", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeState;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SynchronizeStateKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializesynchronizeState", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SynchronizeStateKtKt {
    @JvmName(name = "-initializesynchronizeState")
    /* JADX INFO: renamed from: -initializesynchronizeState, reason: not valid java name */
    public static final StateOuterClass.SynchronizeState m5169initializesynchronizeState(Function1<? super SynchronizeStateKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SynchronizeStateKt.Dsl.Companion companion = SynchronizeStateKt.Dsl.INSTANCE;
        StateOuterClass.SynchronizeState.Builder builderNewBuilder = StateOuterClass.SynchronizeState.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SynchronizeStateKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ StateOuterClass.SynchronizeState copy(StateOuterClass.SynchronizeState synchronizeState, Function1<? super SynchronizeStateKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(synchronizeState, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SynchronizeStateKt.Dsl.Companion companion = SynchronizeStateKt.Dsl.INSTANCE;
        StateOuterClass.SynchronizeState.Builder builderM5126toBuilder = synchronizeState.m5126toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5126toBuilder, "this.toBuilder()");
        SynchronizeStateKt.Dsl dsl_create = companion._create(builderM5126toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final StateOuterClass.State getStateOrNull(StateOuterClass.SynchronizeStateOrBuilder synchronizeStateOrBuilder) {
        Intrinsics.checkNotNullParameter(synchronizeStateOrBuilder, "<this>");
        if (synchronizeStateOrBuilder.hasState()) {
            return synchronizeStateOrBuilder.getState();
        }
        return null;
    }
}
