package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"synchronizeState", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeState;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SynchronizeStateKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesynchronizeState", "copy", "stateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeStateOrBuilder;", "getStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeStateOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSynchronizeStateKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SynchronizeStateKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SynchronizeStateKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class SynchronizeStateKtKt {
    @JvmName(name = "-initializesynchronizeState")
    @NotNull
    /* JADX INFO: renamed from: -initializesynchronizeState, reason: not valid java name */
    public static final StateOuterClass.SynchronizeState m5039initializesynchronizeState(@NotNull Function1<? super SynchronizeStateKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SynchronizeStateKt.Dsl.Companion companion = SynchronizeStateKt.Dsl.INSTANCE;
        StateOuterClass.SynchronizeState.Builder builderNewBuilder = StateOuterClass.SynchronizeState.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SynchronizeStateKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ StateOuterClass.SynchronizeState copy(StateOuterClass.SynchronizeState synchronizeState, Function1<? super SynchronizeStateKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(synchronizeState, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SynchronizeStateKt.Dsl.Companion companion = SynchronizeStateKt.Dsl.INSTANCE;
        StateOuterClass.SynchronizeState.Builder builderM4997toBuilder = synchronizeState.m4997toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4997toBuilder, "toBuilder(...)");
        SynchronizeStateKt.Dsl dsl_create = companion._create(builderM4997toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final StateOuterClass.State getStateOrNull(@NotNull StateOuterClass.SynchronizeStateOrBuilder synchronizeStateOrBuilder) {
        Intrinsics.checkNotNullParameter(synchronizeStateOrBuilder, "<this>");
        if (synchronizeStateOrBuilder.hasState()) {
            return synchronizeStateOrBuilder.getState();
        }
        return null;
    }
}
