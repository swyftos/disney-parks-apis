package ws;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.PlayCustomAnimationDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/s;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$q;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$q;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTPlayCustomAnimationDirectiveRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer\n+ 2 PlayCustomAnimationDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 5 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,35:1\n8#2:36\n1#3:37\n1#3:39\n1#3:41\n8#4:38\n8#5:40\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer\n*L\n15#1:36\n15#1:37\n27#1:39\n29#1:41\n27#1:38\n29#1:40\n*E\n"})
public final class s implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayCustomAnimation> {
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayCustomAnimation directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderOuterClass.Header headerB = b(directive);
        PlayCustomAnimationDirectivePayloadKt.Dsl.Companion companion = PlayCustomAnimationDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayCustomAnimationDirectivePayload.Builder builderNewBuilder = Messages.PlayCustomAnimationDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        PlayCustomAnimationDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        com.google.protobuf.j jVarO = com.google.protobuf.j.o(directive.getAnimationData());
        Intrinsics.checkNotNullExpressionValue(jVarO, "copyFrom(...)");
        dsl_create.setData(jVarO);
        Messages.PlayCustomAnimationDirectivePayload.AnimationType animationTypeForNumber = Messages.PlayCustomAnimationDirectivePayload.AnimationType.forNumber(directive.getAnimationType().getType());
        Intrinsics.checkNotNullExpressionValue(animationTypeForNumber, "forNumber(...)");
        dsl_create.setType(animationTypeForNumber);
        dsl_create.setOffsetInMilliseconds(directive.getOffsetInMilliseconds());
        dsl_create.setLayer(directive.getLayer());
        dsl_create.setLoop(directive.getLoop());
        dsl_create.setAfterglowTimeoutMs(directive.getAfterglowTimeoutMs());
        String strTrimIndent = StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(dsl_create._build().toByteArray(), 0) + "}");
        EnvelopeKt.Dsl.Companion companion2 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder2 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setHeader(headerB);
        EndpointKt.Dsl.Companion companion3 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder3 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
        EndpointKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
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
