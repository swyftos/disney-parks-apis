package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectivityKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"valueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$Connectivity$ConnectivityValue;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$ConnectivityOrBuilder;", "getValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$ConnectivityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$Connectivity$ConnectivityValue;", "connectivity", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$Connectivity;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectivityKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeconnectivity", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectivityKt$ConnectivityValueKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConnectivityKtKt {
    @JvmName(name = "-initializeconnectivity")
    /* JADX INFO: renamed from: -initializeconnectivity, reason: not valid java name */
    public static final AlexaEndpointHealth.Connectivity m8900initializeconnectivity(Function1<? super ConnectivityKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ConnectivityKt.Dsl.Companion companion = ConnectivityKt.Dsl.INSTANCE;
        AlexaEndpointHealth.Connectivity.Builder builderNewBuilder = AlexaEndpointHealth.Connectivity.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ConnectivityKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaEndpointHealth.Connectivity copy(AlexaEndpointHealth.Connectivity connectivity, Function1<? super ConnectivityKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(connectivity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ConnectivityKt.Dsl.Companion companion = ConnectivityKt.Dsl.INSTANCE;
        AlexaEndpointHealth.Connectivity.Builder builderM7349toBuilder = connectivity.m7349toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7349toBuilder, "this.toBuilder()");
        ConnectivityKt.Dsl dsl_create = companion._create(builderM7349toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaEndpointHealth.Connectivity.ConnectivityValue copy(AlexaEndpointHealth.Connectivity.ConnectivityValue connectivityValue, Function1<? super ConnectivityKt.ConnectivityValueKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(connectivityValue, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ConnectivityKt.ConnectivityValueKt.Dsl.Companion companion = ConnectivityKt.ConnectivityValueKt.Dsl.INSTANCE;
        AlexaEndpointHealth.Connectivity.ConnectivityValue.Builder builderM7393toBuilder = connectivityValue.m7393toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7393toBuilder, "this.toBuilder()");
        ConnectivityKt.ConnectivityValueKt.Dsl dsl_create = companion._create(builderM7393toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AlexaEndpointHealth.Connectivity.ConnectivityValue getValueOrNull(AlexaEndpointHealth.ConnectivityOrBuilder connectivityOrBuilder) {
        Intrinsics.checkNotNullParameter(connectivityOrBuilder, "<this>");
        if (connectivityOrBuilder.hasValue()) {
            return connectivityOrBuilder.getValue();
        }
        return null;
    }
}
