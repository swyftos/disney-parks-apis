package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.custom.HawkeyeAGTCustomDirectiveComposerExt;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetType;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.BeginUpdateDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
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

/* JADX INFO: compiled from: HawkeyeAGTBeginAssetOTAUpdateRequestComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTBeginAssetOTAUpdateRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$StartAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/custom/HawkeyeAGTCustomDirectiveComposerExt;", "()V", "compose", "", "directive", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeAGTBeginAssetOTAUpdateRequestComposer implements HawkeyeAGTDirectiveRequestComposer<HawkeyeAGTDirective.StartAssetUpdate>, HawkeyeAGTCustomDirectiveComposerExt {

    /* JADX INFO: compiled from: HawkeyeAGTBeginAssetOTAUpdateRequestComposer.kt */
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

    public ByteString toPayloadByteString(byte[] bArr) {
        return HawkeyeAGTCustomDirectiveComposerExt.DefaultImpls.toPayloadByteString(this, bArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public byte[] compose(HawkeyeAGTDirective.StartAssetUpdate directive) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(directive, "directive");
        LogInstrumentation.d("**AssetOTA**", "The version is: " + directive.getAssetSetVersion());
        BeginUpdateDirectivePayloadKt.Dsl.Companion companion = BeginUpdateDirectivePayloadKt.Dsl.INSTANCE;
        Messages.BeginUpdateDirectivePayload.Builder builderNewBuilder = Messages.BeginUpdateDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        BeginUpdateDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        if (WhenMappings.$EnumSwitchMapping$0[directive.getTypeOfAsset().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        dsl_create.setType(Messages.BeginUpdateDirectivePayload.AssetType.LED_ANIMATION);
        dsl_create.setNewVersion(directive.getAssetSetVersion());
        byte[] byteArray = dsl_create._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "beginUpdateDirectivePayl…n\n        }.toByteArray()");
        ByteString payloadByteString = toPayloadByteString(byteArray);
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
        Intrinsics.checkNotNullExpressionValue(byteArray2, "beginOtaUpdate.toByteArray()");
        return byteArray2;
    }
}
