package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"endpoint", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeendpoint", "copy", "scopeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$EndpointOrBuilder;", "getScopeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$EndpointOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEndpointKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final class EndpointKtKt {
    @JvmName(name = "-initializeendpoint")
    @NotNull
    /* JADX INFO: renamed from: -initializeendpoint, reason: not valid java name */
    public static final EndpointOuterClass.Endpoint m8685initializeendpoint(@NotNull Function1<? super EndpointKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        EndpointKt.Dsl.Companion companion = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        EndpointKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ EndpointOuterClass.Endpoint copy(EndpointOuterClass.Endpoint endpoint, Function1<? super EndpointKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(endpoint, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        EndpointKt.Dsl.Companion companion = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderM8691toBuilder = endpoint.m8691toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8691toBuilder, "toBuilder(...)");
        EndpointKt.Dsl dsl_create = companion._create(builderM8691toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final ScopeOuterClass.Scope getScopeOrNull(@NotNull EndpointOuterClass.EndpointOrBuilder endpointOrBuilder) {
        Intrinsics.checkNotNullParameter(endpointOrBuilder, "<this>");
        if (endpointOrBuilder.hasScope()) {
            return endpointOrBuilder.getScope();
        }
        return null;
    }
}
