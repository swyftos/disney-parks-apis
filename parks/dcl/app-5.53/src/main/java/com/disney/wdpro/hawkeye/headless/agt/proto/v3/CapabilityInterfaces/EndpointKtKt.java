package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndpointKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0010\u001a)\u0010\u0011\u001a\u00020\n*\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"additionalAttributesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$EndpointOrBuilder;", "getAdditionalAttributesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$EndpointOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "registrationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", "getRegistrationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$EndpointOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", "endpoint", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeendpoint", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class EndpointKtKt {
    @JvmName(name = "-initializeendpoint")
    /* JADX INFO: renamed from: -initializeendpoint, reason: not valid java name */
    public static final AlexaDiscovery.Endpoint m8909initializeendpoint(Function1<? super EndpointKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        EndpointKt.Dsl.Companion companion = EndpointKt.Dsl.INSTANCE;
        AlexaDiscovery.Endpoint.Builder builderNewBuilder = AlexaDiscovery.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        EndpointKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaDiscovery.Endpoint copy(AlexaDiscovery.Endpoint endpoint, Function1<? super EndpointKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(endpoint, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        EndpointKt.Dsl.Companion companion = EndpointKt.Dsl.INSTANCE;
        AlexaDiscovery.Endpoint.Builder builderM7172toBuilder = endpoint.m7172toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7172toBuilder, "this.toBuilder()");
        EndpointKt.Dsl dsl_create = companion._create(builderM7172toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AlexaDiscovery.AdditionalAttributes getAdditionalAttributesOrNull(AlexaDiscovery.EndpointOrBuilder endpointOrBuilder) {
        Intrinsics.checkNotNullParameter(endpointOrBuilder, "<this>");
        if (endpointOrBuilder.hasAdditionalAttributes()) {
            return endpointOrBuilder.getAdditionalAttributes();
        }
        return null;
    }

    public static final AlexaDiscovery.Registration getRegistrationOrNull(AlexaDiscovery.EndpointOrBuilder endpointOrBuilder) {
        Intrinsics.checkNotNullParameter(endpointOrBuilder, "<this>");
        if (endpointOrBuilder.hasRegistration()) {
            return endpointOrBuilder.getRegistration();
        }
        return null;
    }
}
