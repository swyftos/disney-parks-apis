package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTDiscoverDirectiveRequestComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDiscoverDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$Discover;", "()V", "compose", "", "directive", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTDiscoverDirectiveRequestComposer implements HawkeyeAGTDirectiveRequestComposer<HawkeyeAGTDirective.Discover> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
    public byte[] compose(HawkeyeAGTDirective.Discover directive) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderKt.Dsl.Companion companion = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        HeaderKt.Dsl dsl_create = companion._create(builderNewBuilder);
        AGTConstants aGTConstants = AGTConstants.INSTANCE;
        dsl_create.setMessageId(aGTConstants.getMessageId$hawkeye_headless_agt_release());
        dsl_create.setCorrelationToken(aGTConstants.getCorrelationToken$hawkeye_headless_agt_release());
        dsl_create.setPayloadVersion("3.0");
        HeaderOuterClass.Header.Builder builderM9093toBuilder = dsl_create._build().m9093toBuilder();
        builderM9093toBuilder.setName(directive.getDescriptor().getDirectiveName());
        builderM9093toBuilder.setNamespace(directive.getDescriptor().getDirectiveNamespace());
        ScopeKt.Dsl.Companion companion2 = ScopeKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.Builder builderNewBuilder2 = ScopeOuterClass.Scope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        ScopeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        ScopeOuterClass.Scope.BearerToken bearerTokenM9378build = ScopeOuterClass.Scope.BearerToken.newBuilder().setToken(aGTConstants.getToken$hawkeye_headless_agt_release()).m9378build();
        Intrinsics.checkNotNullExpressionValue(bearerTokenM9378build, "newBuilder().setToken(AGTConstants.token).build()");
        dsl_create2.setBearerToken(bearerTokenM9378build);
        ScopeOuterClass.Scope.Builder builderM9365toBuilder = dsl_create2._build().m9365toBuilder();
        AlexaDiscovery.Discover.Builder builderNewBuilder3 = AlexaDiscovery.Discover.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        ByteString directivePayloadBytes = ByteString.copyFrom(builderNewBuilder3.setScope(builderM9365toBuilder.m9458build()).m7089build().toByteArray());
        EnvelopeKt.Dsl.Companion companion3 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder4 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder()");
        EnvelopeKt.Dsl dsl_create3 = companion3._create(builderNewBuilder4);
        HeaderOuterClass.Header headerM9098build = builderM9093toBuilder.m9098build();
        Intrinsics.checkNotNullExpressionValue(headerM9098build, "headerBuilder.build()");
        dsl_create3.setHeader(headerM9098build);
        Intrinsics.checkNotNullExpressionValue(directivePayloadBytes, "directivePayloadBytes");
        dsl_create3.setPayload(directivePayloadBytes);
        byte[] byteArray = dsl_create3._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "envelope {\n            h…s\n        }.toByteArray()");
        return byteArray;
    }
}
