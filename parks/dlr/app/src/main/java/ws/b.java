package ws;

import com.disney.wdpro.hawkeye.headless.agt.proto.disney.ApplyUpdateDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lws/b;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b;", "Lxs/a;", "<init>", "()V", "directive", StringUtils.EMPTY, "d", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTApplyAssetsRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTApplyAssetsRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTApplyAssetsRequestComposer\n+ 2 ApplyUpdateDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/ApplyUpdateDirectivePayloadKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 5 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 6 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,37:1\n8#2:38\n1#3:39\n1#3:41\n1#3:43\n1#3:45\n8#4:40\n8#5:42\n8#6:44\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTApplyAssetsRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTApplyAssetsRequestComposer\n*L\n17#1:38\n17#1:39\n24#1:41\n25#1:43\n29#1:45\n24#1:40\n25#1:42\n29#1:44\n*E\n"})
public final class b implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.ApplyAssetUpdate>, xs.a {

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
    public byte[] d(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.ApplyAssetUpdate directive) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(directive, "directive");
        ApplyUpdateDirectivePayloadKt.Dsl.Companion companion = ApplyUpdateDirectivePayloadKt.Dsl.INSTANCE;
        Messages.ApplyUpdateDirectivePayload.Builder builderNewBuilder = Messages.ApplyUpdateDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ApplyUpdateDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        if (a.$EnumSwitchMapping$0[directive.getTypeOfAsset().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        dsl_create.setType(Messages.ApplyUpdateDirectivePayload.AssetType.LED_ANIMATION);
        byte[] byteArray = dsl_create._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        com.google.protobuf.j jVarA = a(byteArray);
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
