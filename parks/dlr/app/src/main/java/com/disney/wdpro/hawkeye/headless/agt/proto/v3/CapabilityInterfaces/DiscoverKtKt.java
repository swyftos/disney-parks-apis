package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"discover", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Discover;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/DiscoverKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializediscover", "copy", "scopeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverOrBuilder;", "getScopeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiscoverKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscoverKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/DiscoverKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class DiscoverKtKt {
    @JvmName(name = "-initializediscover")
    @NotNull
    /* JADX INFO: renamed from: -initializediscover, reason: not valid java name */
    public static final AlexaDiscovery.Discover m8598initializediscover(@NotNull Function1<? super DiscoverKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        DiscoverKt.Dsl.Companion companion = DiscoverKt.Dsl.INSTANCE;
        AlexaDiscovery.Discover.Builder builderNewBuilder = AlexaDiscovery.Discover.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        DiscoverKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaDiscovery.Discover copy(AlexaDiscovery.Discover discover, Function1<? super DiscoverKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(discover, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        DiscoverKt.Dsl.Companion companion = DiscoverKt.Dsl.INSTANCE;
        AlexaDiscovery.Discover.Builder builderM6862toBuilder = discover.m6862toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6862toBuilder, "toBuilder(...)");
        DiscoverKt.Dsl dsl_create = companion._create(builderM6862toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final ScopeOuterClass.Scope getScopeOrNull(@NotNull AlexaDiscovery.DiscoverOrBuilder discoverOrBuilder) {
        Intrinsics.checkNotNullParameter(discoverOrBuilder, "<this>");
        if (discoverOrBuilder.hasScope()) {
            return discoverOrBuilder.getScope();
        }
        return null;
    }
}
