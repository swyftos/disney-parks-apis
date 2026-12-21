package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapabilityKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\r\u001a\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0014\u001a)\u0010\u0015\u001a\u00020\u000e*\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"capabilityResourcesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;", "getCapabilityResourcesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "propertiesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "getPropertiesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "semanticsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "getSemanticsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "capability", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializecapability", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CapabilityKtKt {
    @JvmName(name = "-initializecapability")
    /* JADX INFO: renamed from: -initializecapability, reason: not valid java name */
    public static final AlexaDiscovery.Capability m8890initializecapability(Function1<? super CapabilityKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        CapabilityKt.Dsl.Companion companion = CapabilityKt.Dsl.INSTANCE;
        AlexaDiscovery.Capability.Builder builderNewBuilder = AlexaDiscovery.Capability.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        CapabilityKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaDiscovery.Capability copy(AlexaDiscovery.Capability capability, Function1<? super CapabilityKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(capability, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        CapabilityKt.Dsl.Companion companion = CapabilityKt.Dsl.INSTANCE;
        AlexaDiscovery.Capability.Builder builderM6906toBuilder = capability.m6906toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6906toBuilder, "this.toBuilder()");
        CapabilityKt.Dsl dsl_create = companion._create(builderM6906toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AlexaDiscovery.Properties getPropertiesOrNull(AlexaDiscovery.CapabilityOrBuilder capabilityOrBuilder) {
        Intrinsics.checkNotNullParameter(capabilityOrBuilder, "<this>");
        if (capabilityOrBuilder.hasProperties()) {
            return capabilityOrBuilder.getProperties();
        }
        return null;
    }

    public static final AlexaDiscovery.CapabilityResources getCapabilityResourcesOrNull(AlexaDiscovery.CapabilityOrBuilder capabilityOrBuilder) {
        Intrinsics.checkNotNullParameter(capabilityOrBuilder, "<this>");
        if (capabilityOrBuilder.hasCapabilityResources()) {
            return capabilityOrBuilder.getCapabilityResources();
        }
        return null;
    }

    public static final SemanticsOuterClass.Semantics getSemanticsOrNull(AlexaDiscovery.CapabilityOrBuilder capabilityOrBuilder) {
        Intrinsics.checkNotNullParameter(capabilityOrBuilder, "<this>");
        if (capabilityOrBuilder.hasSemantics()) {
            return capabilityOrBuilder.getSemantics();
        }
        return null;
    }
}
