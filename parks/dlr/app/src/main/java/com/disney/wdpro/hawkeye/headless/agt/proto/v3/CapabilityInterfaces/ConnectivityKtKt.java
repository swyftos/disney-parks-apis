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
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"connectivity", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$Connectivity;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectivityKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeconnectivity", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$Connectivity$ConnectivityValue;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectivityKt$ConnectivityValueKt$Dsl;", "valueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$ConnectivityOrBuilder;", "getValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$ConnectivityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaEndpointHealth$Connectivity$ConnectivityValue;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectivityKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectivityKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ConnectivityKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class ConnectivityKtKt {
    @JvmName(name = "-initializeconnectivity")
    @NotNull
    /* JADX INFO: renamed from: -initializeconnectivity, reason: not valid java name */
    public static final AlexaEndpointHealth.Connectivity m8591initializeconnectivity(@NotNull Function1<? super ConnectivityKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ConnectivityKt.Dsl.Companion companion = ConnectivityKt.Dsl.INSTANCE;
        AlexaEndpointHealth.Connectivity.Builder builderNewBuilder = AlexaEndpointHealth.Connectivity.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ConnectivityKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaEndpointHealth.Connectivity copy(AlexaEndpointHealth.Connectivity connectivity, Function1<? super ConnectivityKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(connectivity, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ConnectivityKt.Dsl.Companion companion = ConnectivityKt.Dsl.INSTANCE;
        AlexaEndpointHealth.Connectivity.Builder builderM7114toBuilder = connectivity.m7114toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7114toBuilder, "toBuilder(...)");
        ConnectivityKt.Dsl dsl_create = companion._create(builderM7114toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final AlexaEndpointHealth.Connectivity.ConnectivityValue getValueOrNull(@NotNull AlexaEndpointHealth.ConnectivityOrBuilder connectivityOrBuilder) {
        Intrinsics.checkNotNullParameter(connectivityOrBuilder, "<this>");
        if (connectivityOrBuilder.hasValue()) {
            return connectivityOrBuilder.getValue();
        }
        return null;
    }

    public static final /* synthetic */ AlexaEndpointHealth.Connectivity.ConnectivityValue copy(AlexaEndpointHealth.Connectivity.ConnectivityValue connectivityValue, Function1<? super ConnectivityKt.ConnectivityValueKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(connectivityValue, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ConnectivityKt.ConnectivityValueKt.Dsl.Companion companion = ConnectivityKt.ConnectivityValueKt.Dsl.INSTANCE;
        AlexaEndpointHealth.Connectivity.ConnectivityValue.Builder builderM7156toBuilder = connectivityValue.m7156toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7156toBuilder, "toBuilder(...)");
        ConnectivityKt.ConnectivityValueKt.Dsl dsl_create = companion._create(builderM7156toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
