package ws;

import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.SetGestureAccessibilityDirectivePayloadKt;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/w;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$u;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$u;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTSetGestureAccessibilityComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTSetGestureAccessibilityComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetGestureAccessibilityComposer\n+ 2 SetGestureAccessibilityDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetGestureAccessibilityDirectivePayloadKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 5 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,24:1\n8#2:25\n1#3:26\n1#3:28\n1#3:30\n8#4:27\n8#5:29\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTSetGestureAccessibilityComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetGestureAccessibilityComposer\n*L\n12#1:25\n12#1:26\n15#1:28\n17#1:30\n15#1:27\n17#1:29\n*E\n"})
public final class w implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.SetGestureAccessibility> {
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.SetGestureAccessibility directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderOuterClass.Header headerB = b(directive);
        SetGestureAccessibilityDirectivePayloadKt.Dsl.Companion companion = SetGestureAccessibilityDirectivePayloadKt.Dsl.INSTANCE;
        Messages.SetGestureAccessibilityDirectivePayload.Builder builderNewBuilder = Messages.SetGestureAccessibilityDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SetGestureAccessibilityDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setEnable(directive.getIsEnabled());
        byte[] byteArray = dsl_create._build().toByteArray();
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
        Intrinsics.checkNotNull(byteArray);
        dsl_create2.setPayload(c(byteArray));
        byte[] byteArray2 = dsl_create2._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
        return byteArray2;
    }
}
