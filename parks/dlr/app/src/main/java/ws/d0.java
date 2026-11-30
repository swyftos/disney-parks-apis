package ws;

import com.disney.wdpro.hawkeye.headless.agt.proto.disney.InteractiveWasCompletedEventPayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/d0;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c0;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c0;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTWasCompletedInteractiveDirectiveComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTWasCompletedInteractiveDirectiveComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTWasCompletedInteractiveDirectiveComposer\n+ 2 InteractiveWasCompletedEventPayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/InteractiveWasCompletedEventPayloadKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 5 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,21:1\n8#2:22\n1#3:23\n1#3:25\n1#3:27\n8#4:24\n8#5:26\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTWasCompletedInteractiveDirectiveComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTWasCompletedInteractiveDirectiveComposer\n*L\n12#1:22\n12#1:23\n13#1:25\n15#1:27\n13#1:24\n15#1:26\n*E\n"})
public final class d0 implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.WasCompletedInteractive> {
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.WasCompletedInteractive directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderOuterClass.Header headerB = b(directive);
        InteractiveWasCompletedEventPayloadKt.Dsl.Companion companion = InteractiveWasCompletedEventPayloadKt.Dsl.INSTANCE;
        Messages.InteractiveWasCompletedEventPayload.Builder builderNewBuilder = Messages.InteractiveWasCompletedEventPayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        byte[] byteArray = companion._create(builderNewBuilder)._build().toByteArray();
        EnvelopeKt.Dsl.Companion companion2 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder2 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create = companion2._create(builderNewBuilder2);
        dsl_create.setHeader(headerB);
        EndpointKt.Dsl.Companion companion3 = EndpointKt.Dsl.INSTANCE;
        EndpointOuterClass.Endpoint.Builder builderNewBuilder3 = EndpointOuterClass.Endpoint.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
        EndpointKt.Dsl dsl_create2 = companion3._create(builderNewBuilder3);
        dsl_create2.setId(directive.getGadget().getEndpointId());
        dsl_create.setEndpoint(dsl_create2._build());
        Intrinsics.checkNotNull(byteArray);
        dsl_create.setPayload(c(byteArray));
        byte[] byteArray2 = dsl_create._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
        return byteArray2;
    }
}
