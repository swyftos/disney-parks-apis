package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoverKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"scopeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverOrBuilder;", "getScopeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "discover", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Discover;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/DiscoverKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializediscover", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DiscoverKtKt {
    @JvmName(name = "-initializediscover")
    /* JADX INFO: renamed from: -initializediscover, reason: not valid java name */
    public static final AlexaDiscovery.Discover m8907initializediscover(Function1<? super DiscoverKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DiscoverKt.Dsl.Companion companion = DiscoverKt.Dsl.INSTANCE;
        AlexaDiscovery.Discover.Builder builderNewBuilder = AlexaDiscovery.Discover.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        DiscoverKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaDiscovery.Discover copy(AlexaDiscovery.Discover discover, Function1<? super DiscoverKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(discover, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        DiscoverKt.Dsl.Companion companion = DiscoverKt.Dsl.INSTANCE;
        AlexaDiscovery.Discover.Builder builderM7084toBuilder = discover.m7084toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7084toBuilder, "this.toBuilder()");
        DiscoverKt.Dsl dsl_create = companion._create(builderM7084toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ScopeOuterClass.Scope getScopeOrNull(AlexaDiscovery.DiscoverOrBuilder discoverOrBuilder) {
        Intrinsics.checkNotNullParameter(discoverOrBuilder, "<this>");
        if (discoverOrBuilder.hasScope()) {
            return discoverOrBuilder.getScope();
        }
        return null;
    }
}
