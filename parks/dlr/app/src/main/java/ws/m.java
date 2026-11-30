package ws;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.GetHapticsStatusDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/m;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$j;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$j;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTGetHapticsStatusDirectiveRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTGetHapticsStatusDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTGetHapticsStatusDirectiveRequestComposer\n+ 2 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GetHapticsStatusDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/GetHapticsStatusDirectivePayloadKtKt\n+ 5 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 6 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,34:1\n8#2:35\n1#3:36\n1#3:38\n1#3:40\n1#3:42\n8#4:37\n8#5:39\n8#6:41\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTGetHapticsStatusDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTGetHapticsStatusDirectiveRequestComposer\n*L\n14#1:35\n14#1:36\n22#1:38\n26#1:40\n28#1:42\n22#1:37\n26#1:39\n28#1:41\n*E\n"})
public final class m implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.GetHapticStatus> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.GetHapticStatus directive) throws v2 {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderKt.Dsl.Companion companion = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        HeaderKt.Dsl dsl_create = companion._create(builderNewBuilder);
        us.a aVar = us.a.INSTANCE;
        dsl_create.setMessageId(aVar.e());
        dsl_create.setCorrelationToken(aVar.d());
        dsl_create.setPayloadVersion(us.a.INTERFACE_VERSION);
        dsl_create.setName(directive.getDescriptor().getDirectiveName());
        dsl_create.setNamespace(directive.getDescriptor().getDirectiveNamespace());
        HeaderOuterClass.Header header_build = dsl_create._build();
        GetHapticsStatusDirectivePayloadKt.Dsl.Companion companion2 = GetHapticsStatusDirectivePayloadKt.Dsl.INSTANCE;
        Messages.GetHapticsStatusDirectivePayload.Builder builderNewBuilder2 = Messages.GetHapticsStatusDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        String strTrimIndent = StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(companion2._create(builderNewBuilder2)._build().toByteArray(), 0) + "}");
        EnvelopeKt.Dsl.Companion companion3 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder3 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create2 = companion3._create(builderNewBuilder3);
        dsl_create2.setHeader(header_build);
        EndpointKt.Dsl.Companion companion4 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder4 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder(...)");
        EndpointKt.Dsl dsl_create3 = companion4._create(builderNewBuilder4);
        dsl_create3.setId(directive.getGadget().getEndpointId());
        dsl_create2.setEndpoint(dsl_create3._build());
        com.google.protobuf.j jVarQ = com.google.protobuf.j.q(strTrimIndent);
        Intrinsics.checkNotNullExpressionValue(jVarQ, "copyFromUtf8(...)");
        dsl_create2.setPayload(jVarQ);
        byte[] byteArray = dsl_create2._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
