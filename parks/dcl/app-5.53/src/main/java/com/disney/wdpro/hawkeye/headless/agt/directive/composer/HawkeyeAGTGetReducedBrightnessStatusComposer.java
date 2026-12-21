package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.GetReducedBrightnessStatusDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTGetReducedBrightnessStatusComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTGetReducedBrightnessStatusComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetReducedBrightnessStatus;", "()V", "compose", "", "directive", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTGetReducedBrightnessStatusComposer implements HawkeyeAGTDirectiveRequestComposer<HawkeyeAGTDirective.GetReducedBrightnessStatus> {
    public ByteString getEncodedPayloadDataJson(byte[] bArr) {
        return HawkeyeAGTDirectiveRequestComposer.DefaultImpls.getEncodedPayloadDataJson(this, bArr);
    }

    public HeaderOuterClass.Header getHeader(HawkeyeAGTDirective.GetReducedBrightnessStatus getReducedBrightnessStatus) {
        return HawkeyeAGTDirectiveRequestComposer.DefaultImpls.getHeader(this, getReducedBrightnessStatus);
    }

    public byte[] compose(HawkeyeAGTDirective.GetReducedBrightnessStatus directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderOuterClass.Header header = getHeader((HawkeyeAGTDirective) directive);
        GetReducedBrightnessStatusDirectivePayloadKt.Dsl.Companion companion = GetReducedBrightnessStatusDirectivePayloadKt.Dsl.INSTANCE;
        Messages.GetReducedBrightnessStatusDirectivePayload.Builder builderNewBuilder = Messages.GetReducedBrightnessStatusDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        byte[] rawPayload = companion._create(builderNewBuilder)._build().toByteArray();
        EnvelopeKt.Dsl.Companion companion2 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder2 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        EnvelopeKt.Dsl dsl_create = companion2._create(builderNewBuilder2);
        dsl_create.setHeader(header);
        EndpointKt.Dsl.Companion companion3 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder3 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        EndpointKt.Dsl dsl_create2 = companion3._create(builderNewBuilder3);
        dsl_create2.setId(directive.getGadget().getEndpointId());
        dsl_create.setEndpoint(dsl_create2._build());
        Intrinsics.checkNotNullExpressionValue(rawPayload, "rawPayload");
        dsl_create.setPayload(getEncodedPayloadDataJson(rawPayload));
        byte[] byteArray = dsl_create._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "envelope {\n            h…)\n        }.toByteArray()");
        return byteArray;
    }
}
