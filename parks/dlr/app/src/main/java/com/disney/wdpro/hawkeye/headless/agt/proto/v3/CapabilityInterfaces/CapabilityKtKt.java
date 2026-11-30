package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass;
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
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"capability", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializecapability", "copy", "propertiesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;", "getPropertiesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "capabilityResourcesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "getCapabilityResourcesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "semanticsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "getSemanticsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCapabilityKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapabilityKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class CapabilityKtKt {
    @JvmName(name = "-initializecapability")
    @NotNull
    /* JADX INFO: renamed from: -initializecapability, reason: not valid java name */
    public static final AlexaDiscovery.Capability m8581initializecapability(@NotNull Function1<? super CapabilityKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        CapabilityKt.Dsl.Companion companion = CapabilityKt.Dsl.INSTANCE;
        AlexaDiscovery.Capability.Builder builderNewBuilder = AlexaDiscovery.Capability.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        CapabilityKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaDiscovery.Capability copy(AlexaDiscovery.Capability capability, Function1<? super CapabilityKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(capability, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        CapabilityKt.Dsl.Companion companion = CapabilityKt.Dsl.INSTANCE;
        AlexaDiscovery.Capability.Builder builderM6694toBuilder = capability.m6694toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6694toBuilder, "toBuilder(...)");
        CapabilityKt.Dsl dsl_create = companion._create(builderM6694toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final AlexaDiscovery.CapabilityResources getCapabilityResourcesOrNull(@NotNull AlexaDiscovery.CapabilityOrBuilder capabilityOrBuilder) {
        Intrinsics.checkNotNullParameter(capabilityOrBuilder, "<this>");
        if (capabilityOrBuilder.hasCapabilityResources()) {
            return capabilityOrBuilder.getCapabilityResources();
        }
        return null;
    }

    @Nullable
    public static final AlexaDiscovery.Properties getPropertiesOrNull(@NotNull AlexaDiscovery.CapabilityOrBuilder capabilityOrBuilder) {
        Intrinsics.checkNotNullParameter(capabilityOrBuilder, "<this>");
        if (capabilityOrBuilder.hasProperties()) {
            return capabilityOrBuilder.getProperties();
        }
        return null;
    }

    @Nullable
    public static final SemanticsOuterClass.Semantics getSemanticsOrNull(@NotNull AlexaDiscovery.CapabilityOrBuilder capabilityOrBuilder) {
        Intrinsics.checkNotNullParameter(capabilityOrBuilder, "<this>");
        if (capabilityOrBuilder.hasSemantics()) {
            return capabilityOrBuilder.getSemantics();
        }
        return null;
    }
}
