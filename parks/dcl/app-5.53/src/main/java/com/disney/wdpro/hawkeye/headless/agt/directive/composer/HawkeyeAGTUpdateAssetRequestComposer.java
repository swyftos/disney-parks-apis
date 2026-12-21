package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.custom.HawkeyeAGTCustomDirectiveComposerExt;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetType;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.UpdateAssetDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.ByteString;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HawkeyeAGTUpdateAssetRequestComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTUpdateAssetRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$UpdateAsset;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/custom/HawkeyeAGTCustomDirectiveComposerExt;", "()V", "compose", "", "directive", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeAGTUpdateAssetRequestComposer implements HawkeyeAGTDirectiveRequestComposer<HawkeyeAGTDirective.UpdateAsset>, HawkeyeAGTCustomDirectiveComposerExt {

    /* JADX INFO: compiled from: HawkeyeAGTUpdateAssetRequestComposer.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeAGTAssetType.values().length];
            try {
                iArr[HawkeyeAGTAssetType.LED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public byte[] compose(HawkeyeAGTDirective.UpdateAsset directive) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(directive, "directive");
        UpdateAssetDirectivePayloadKt.Dsl.Companion companion = UpdateAssetDirectivePayloadKt.Dsl.INSTANCE;
        Messages.UpdateAssetDirectivePayload.Builder builderNewBuilder = Messages.UpdateAssetDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        UpdateAssetDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        if (WhenMappings.$EnumSwitchMapping$0[directive.getTypeOfAsset().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        dsl_create.setType(Messages.UpdateAssetDirectivePayload.AssetType.LED_ANIMATION);
        dsl_create.setId(directive.getAsset().getSlotId());
        ByteString byteStringCopyFrom = ByteString.copyFrom(directive.getAsset().getEncodedAsset());
        Intrinsics.checkNotNullExpressionValue(byteStringCopyFrom, "copyFrom(directive.asset.encodedAsset)");
        dsl_create.setData(byteStringCopyFrom);
        byte[] byteArray = dsl_create._build().toByteArray();
        LogInstrumentation.d("**AssetOTA**", "The size of the updateAssetDirectivePayload before being encoded to b64, for slot " + directive.getAsset().getSlotId() + " is: " + byteArray.length);
        String strEncodeToString = Base64.encodeToString(byteArray, 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(it, Base64.DEFAULT)");
        byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        LogInstrumentation.d("**AssetOTA**", "The size of the updateAssetDirectivePayload for slot slot " + directive.getAsset().getSlotId() + " encoded to b64 is: " + bytes.length);
        Intrinsics.checkNotNullExpressionValue(byteArray, "updateAssetDirectivePayl…\"\n            )\n        }");
        ByteString payloadByteString = toPayloadByteString(byteArray);
        LogInstrumentation.d("**AssetOTA**", "The size of the updateAssetDirectivePayload for slot " + directive.getAsset().getSlotId() + " after adding the data json is: " + payloadByteString.size());
        EnvelopeKt.Dsl.Companion companion2 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder2 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        EnvelopeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        HeaderKt.Dsl.Companion companion3 = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder3 = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        HeaderKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setName(directive.getDescriptor().getDirectiveName());
        dsl_create3.setNamespace(directive.getDescriptor().getDirectiveNamespace());
        dsl_create2.setHeader(dsl_create3._build());
        EndpointKt.Dsl.Companion companion4 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder4 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder()");
        EndpointKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setId(directive.getEndpointId());
        dsl_create2.setEndpoint(dsl_create4._build());
        dsl_create2.setPayload(payloadByteString);
        byte[] byteArray2 = dsl_create2._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "completeMessage.toByteArray()");
        return byteArray2;
    }

    public ByteString toPayloadByteString(byte[] bArr) {
        return HawkeyeAGTCustomDirectiveComposerExt.DefaultImpls.toPayloadByteString(this, bArr);
    }
}
