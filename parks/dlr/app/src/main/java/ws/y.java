package ws;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.SetInParkStatusDirectivePayloadKt;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/y;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$w;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$w;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTSetParkExperiencesDirectiveRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTSetParkExperiencesDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetParkExperiencesDirectiveRequestComposer\n+ 2 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SetInParkStatusDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetInParkStatusDirectivePayloadKtKt\n+ 5 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 6 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,37:1\n8#2:38\n1#3:39\n1#3:41\n1#3:43\n1#3:45\n8#4:40\n8#5:42\n8#6:44\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTSetParkExperiencesDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetParkExperiencesDirectiveRequestComposer\n*L\n15#1:38\n15#1:39\n23#1:41\n29#1:43\n31#1:45\n23#1:40\n29#1:42\n31#1:44\n*E\n"})
public final class y implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.SetInParkExperiences> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.SetInParkExperiences directive) throws v2 {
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
        SetInParkStatusDirectivePayloadKt.Dsl.Companion companion2 = SetInParkStatusDirectivePayloadKt.Dsl.INSTANCE;
        Messages.SetInParkStatusDirectivePayload.Builder builderNewBuilder2 = Messages.SetInParkStatusDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        SetInParkStatusDirectivePayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setEnable(directive.getEnabled());
        String strTrimIndent = StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(dsl_create2._build().toByteArray(), 0) + "}");
        EnvelopeKt.Dsl.Companion companion3 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder3 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setHeader(header_build);
        EndpointKt.Dsl.Companion companion4 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder4 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder(...)");
        EndpointKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setId(directive.getGadget().getEndpointId());
        dsl_create3.setEndpoint(dsl_create4._build());
        com.google.protobuf.j jVarQ = com.google.protobuf.j.q(strTrimIndent);
        Intrinsics.checkNotNullExpressionValue(jVarQ, "copyFromUtf8(...)");
        dsl_create3.setPayload(jVarQ);
        byte[] byteArray = dsl_create3._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
