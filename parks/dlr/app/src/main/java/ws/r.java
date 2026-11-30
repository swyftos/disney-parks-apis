package ws;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.PlayAnimationByIdDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/r;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTPlayAnimationDirectiveRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTPlayAnimationDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayAnimationDirectiveRequestComposer\n+ 2 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 PlayAnimationByIdDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 PlayAnimationByIdDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt\n+ 7 PlayAnimationByIdDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl\n+ 8 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 9 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,47:1\n8#2:48\n1#3:49\n1#3:51\n1#3:56\n1#3:61\n1#3:63\n8#4:50\n1563#5:52\n1634#5,2:53\n1636#5:57\n99#6:55\n75#7,2:58\n8#8:60\n8#9:62\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTPlayAnimationDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayAnimationDirectiveRequestComposer\n*L\n17#1:48\n17#1:49\n24#1:51\n26#1:56\n39#1:61\n41#1:63\n24#1:50\n25#1:52\n25#1:53,2\n25#1:57\n26#1:55\n25#1:58,2\n39#1:60\n41#1:62\n*E\n"})
public final class r implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation directive) throws v2 {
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
        PlayAnimationByIdDirectivePayloadKt.Dsl.Companion companion2 = PlayAnimationByIdDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Builder builderNewBuilder2 = Messages.PlayAnimationByIdDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        PlayAnimationByIdDirectivePayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        yc0.a animationSequence = dsl_create2.getAnimationSequence();
        List<com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a> listB = directive.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        for (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a aVar2 : listB) {
            PlayAnimationByIdDirectivePayloadKt playAnimationByIdDirectivePayloadKt = PlayAnimationByIdDirectivePayloadKt.INSTANCE;
            PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl.Companion companion3 = PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl.INSTANCE;
            Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builderNewBuilder3 = Messages.PlayAnimationByIdDirectivePayload.Animation.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
            PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
            dsl_create3.setId(aVar2.getId().getValue());
            Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType animationTypeForNumber = Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType.forNumber(aVar2.getAnimationType().getType());
            Intrinsics.checkNotNullExpressionValue(animationTypeForNumber, "forNumber(...)");
            dsl_create3.setType(animationTypeForNumber);
            dsl_create3.setOffsetInMilliseconds(aVar2.getOffsetInMilliseconds());
            dsl_create3.setLayer(aVar2.getLayer());
            dsl_create3.setLoop(aVar2.getLoop());
            dsl_create3.setAfterglowTimeoutMs(aVar2.getAfterglowTimeoutMs());
            arrayList.add(dsl_create3._build());
        }
        dsl_create2.addAllAnimationSequence(animationSequence, arrayList);
        String strTrimIndent = StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(dsl_create2._build().toByteArray(), 0) + "}");
        EnvelopeKt.Dsl.Companion companion4 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder4 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setHeader(header_build);
        EndpointKt.Dsl.Companion companion5 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder5 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder5, "newBuilder(...)");
        EndpointKt.Dsl dsl_create5 = companion5._create(builderNewBuilder5);
        dsl_create5.setId(directive.getGadget().getEndpointId());
        dsl_create4.setEndpoint(dsl_create5._build());
        com.google.protobuf.j jVarQ = com.google.protobuf.j.q(strTrimIndent);
        Intrinsics.checkNotNullExpressionValue(jVarQ, "copyFromUtf8(...)");
        dsl_create4.setPayload(jVarQ);
        byte[] byteArray = dsl_create4._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
