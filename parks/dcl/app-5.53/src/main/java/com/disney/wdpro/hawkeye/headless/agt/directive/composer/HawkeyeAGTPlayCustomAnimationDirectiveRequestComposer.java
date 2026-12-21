package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.PlayCustomAnimationDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayCustomAnimation;", "()V", "compose", "", "directive", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer implements HawkeyeAGTDirectiveRequestComposer<HawkeyeAGTDirective.PlayCustomAnimation> {
    public HeaderOuterClass.Header getHeader(HawkeyeAGTDirective.PlayCustomAnimation playCustomAnimation) {
        return HawkeyeAGTDirectiveRequestComposer.DefaultImpls.getHeader(this, playCustomAnimation);
    }

    public byte[] compose(HawkeyeAGTDirective.PlayCustomAnimation directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderOuterClass.Header header = getHeader((HawkeyeAGTDirective) directive);
        PlayCustomAnimationDirectivePayloadKt.Dsl.Companion companion = PlayCustomAnimationDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayCustomAnimationDirectivePayload.Builder builderNewBuilder = Messages.PlayCustomAnimationDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        PlayCustomAnimationDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        ByteString byteStringCopyFrom = ByteString.copyFrom(directive.getAnimationData());
        Intrinsics.checkNotNullExpressionValue(byteStringCopyFrom, "copyFrom(directive.animationData)");
        dsl_create.setData(byteStringCopyFrom);
        Messages.PlayCustomAnimationDirectivePayload.AnimationType animationTypeForNumber = Messages.PlayCustomAnimationDirectivePayload.AnimationType.forNumber(directive.getAnimationType().getType());
        Intrinsics.checkNotNullExpressionValue(animationTypeForNumber, "forNumber(directive.animationType.type)");
        dsl_create.setType(animationTypeForNumber);
        dsl_create.setOffsetInMilliseconds(directive.getOffsetInMilliseconds());
        dsl_create.setLayer(directive.getLayer());
        dsl_create.setLoop(directive.getLoop());
        dsl_create.setAfterglowTimeoutMs(directive.getAfterglowTimeoutMs());
        String strTrimIndent = StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(dsl_create._build().toByteArray(), 0) + '}');
        EnvelopeKt.Dsl.Companion companion2 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder2 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        EnvelopeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setHeader(header);
        EndpointKt.Dsl.Companion companion3 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder3 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        EndpointKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setId(directive.getGadget().getEndpointId());
        dsl_create2.setEndpoint(dsl_create3._build());
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(strTrimIndent);
        Intrinsics.checkNotNullExpressionValue(byteStringCopyFromUtf8, "copyFromUtf8(dataJson)");
        dsl_create2.setPayload(byteStringCopyFromUtf8);
        byte[] byteArray = dsl_create2._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "envelope {\n            h…)\n        }.toByteArray()");
        return byteArray;
    }
}
