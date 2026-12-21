package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralPersonalizedColor;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.SetPersonalizedColorDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeAGTSetPersonalizedColorDirectiveComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetPersonalizedColorDirectiveComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetPersonalizedColor;", "()V", "compose", "", "directive", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTSetPersonalizedColorDirectiveComposer implements HawkeyeAGTDirectiveRequestComposer<HawkeyeAGTDirective.SetPersonalizedColor> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
    public byte[] compose(HawkeyeAGTDirective.SetPersonalizedColor directive) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderKt.Dsl.Companion companion = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        HeaderKt.Dsl dsl_create = companion._create(builderNewBuilder);
        AGTConstants aGTConstants = AGTConstants.INSTANCE;
        dsl_create.setMessageId(aGTConstants.getMessageId$hawkeye_headless_agt_release());
        dsl_create.setCorrelationToken(aGTConstants.getCorrelationToken$hawkeye_headless_agt_release());
        dsl_create.setPayloadVersion("3.0");
        dsl_create.setName(directive.getDescriptor().getDirectiveName());
        dsl_create.setNamespace(directive.getDescriptor().getDirectiveNamespace());
        HeaderOuterClass.Header header_build = dsl_create._build();
        HawkeyePeripheralPersonalizedColor colors = directive.getColors();
        SetPersonalizedColorDirectivePayloadKt.Dsl.Companion companion2 = SetPersonalizedColorDirectivePayloadKt.Dsl.INSTANCE;
        Messages.SetPersonalizedColorDirectivePayload.Builder builderNewBuilder2 = Messages.SetPersonalizedColorDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        SetPersonalizedColorDirectivePayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setBlue0(colors.getBlue_0());
        dsl_create2.setBlue1(colors.getBlue_1());
        dsl_create2.setBlue2(colors.getBlue_2());
        dsl_create2.setGreen0(colors.getGreen_0());
        dsl_create2.setGreen1(colors.getGreen_1());
        dsl_create2.setGreen2(colors.getGreen_2());
        dsl_create2.setRed0(colors.getRed_0());
        dsl_create2.setRed1(colors.getRed_1());
        dsl_create2.setRed2(colors.getRed_2());
        String strTrimIndent = StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(dsl_create2._build().toByteArray(), 0) + '}');
        EnvelopeKt.Dsl.Companion companion3 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder3 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        EnvelopeKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setHeader(header_build);
        EndpointKt.Dsl.Companion companion4 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder4 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder()");
        EndpointKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setId(directive.getGadget().getEndpointId());
        dsl_create3.setEndpoint(dsl_create4._build());
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(strTrimIndent);
        Intrinsics.checkNotNullExpressionValue(byteStringCopyFromUtf8, "copyFromUtf8(dataJson)");
        dsl_create3.setPayload(byteStringCopyFromUtf8);
        byte[] byteArray = dsl_create3._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "envelope {\n            h…)\n        }.toByteArray()");
        return byteArray;
    }
}
