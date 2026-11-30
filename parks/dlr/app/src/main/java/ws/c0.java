package ws;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.UpdateAssetDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lws/c0;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b0;", "Lxs/a;", "<init>", "()V", "directive", StringUtils.EMPTY, "d", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b0;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeAGTUpdateAssetRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTUpdateAssetRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTUpdateAssetRequestComposer\n+ 2 UpdateAssetDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/UpdateAssetDirectivePayloadKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 5 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 6 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,54:1\n8#2:55\n1#3:56\n1#3:58\n1#3:60\n1#3:62\n8#4:57\n8#5:59\n8#6:61\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTUpdateAssetRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTUpdateAssetRequestComposer\n*L\n18#1:55\n18#1:56\n41#1:58\n42#1:60\n46#1:62\n41#1:57\n42#1:59\n46#1:61\n*E\n"})
public final class c0 implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.UpdateAsset>, xs.a {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[dt.b.values().length];
            try {
                iArr[dt.b.LED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public byte[] d(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.UpdateAsset directive) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(directive, "directive");
        UpdateAssetDirectivePayloadKt.Dsl.Companion companion = UpdateAssetDirectivePayloadKt.Dsl.INSTANCE;
        Messages.UpdateAssetDirectivePayload.Builder builderNewBuilder = Messages.UpdateAssetDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        UpdateAssetDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        if (a.$EnumSwitchMapping$0[directive.getTypeOfAsset().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        dsl_create.setType(Messages.UpdateAssetDirectivePayload.AssetType.LED_ANIMATION);
        dsl_create.setId(directive.getAsset().getSlotId());
        com.google.protobuf.j jVarO = com.google.protobuf.j.o(directive.getAsset().getEncodedAsset());
        Intrinsics.checkNotNullExpressionValue(jVarO, "copyFrom(...)");
        dsl_create.setData(jVarO);
        byte[] byteArray = dsl_create._build().toByteArray();
        LogInstrumentation.d("**AssetOTA**", "The size of the updateAssetDirectivePayload before being encoded to b64, for slot " + directive.getAsset().getSlotId() + " is: " + byteArray.length);
        String strEncodeToString = Base64.encodeToString(byteArray, 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        LogInstrumentation.d("**AssetOTA**", "The size of the updateAssetDirectivePayload for slot slot " + directive.getAsset().getSlotId() + " encoded to b64 is: " + bytes.length);
        Intrinsics.checkNotNullExpressionValue(byteArray, "also(...)");
        com.google.protobuf.j jVarA = a(byteArray);
        LogInstrumentation.d("**AssetOTA**", "The size of the updateAssetDirectivePayload for slot " + directive.getAsset().getSlotId() + " after adding the data json is: " + jVarA.size());
        EnvelopeKt.Dsl.Companion companion2 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder2 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        HeaderKt.Dsl.Companion companion3 = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder3 = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
        HeaderKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setName(directive.getDescriptor().getDirectiveName());
        dsl_create3.setNamespace(directive.getDescriptor().getDirectiveNamespace());
        dsl_create2.setHeader(dsl_create3._build());
        EndpointKt.Dsl.Companion companion4 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder4 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder(...)");
        EndpointKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setId(directive.getEndpointId());
        dsl_create2.setEndpoint(dsl_create4._build());
        dsl_create2.setPayload(jVarA);
        byte[] byteArray2 = dsl_create2._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
        return byteArray2;
    }
}
