package ws;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lws/f;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c;)[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTDiscoverDirectiveRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTDiscoverDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDiscoverDirectiveRequestComposer\n+ 2 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKtKt\n+ 5 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n*L\n1#1,37:1\n8#2:38\n1#3:39\n1#3:41\n1#3:43\n8#4:40\n8#5:42\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTDiscoverDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDiscoverDirectiveRequestComposer\n*L\n16#1:38\n16#1:39\n25#1:41\n32#1:43\n25#1:40\n32#1:42\n*E\n"})
public final class f implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.c> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.c directive) throws v2 {
        Intrinsics.checkNotNullParameter(directive, "directive");
        HeaderKt.Dsl.Companion companion = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        HeaderKt.Dsl dsl_create = companion._create(builderNewBuilder);
        us.a aVar = us.a.INSTANCE;
        dsl_create.setMessageId(aVar.e());
        dsl_create.setCorrelationToken(aVar.d());
        dsl_create.setPayloadVersion(us.a.INTERFACE_VERSION);
        HeaderOuterClass.Header.Builder builderM8777toBuilder = dsl_create._build().m8777toBuilder();
        builderM8777toBuilder.setName(directive.getDescriptor().getDirectiveName());
        builderM8777toBuilder.setNamespace(directive.getDescriptor().getDirectiveNamespace());
        ScopeKt.Dsl.Companion companion2 = ScopeKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.Builder builderNewBuilder2 = ScopeOuterClass.Scope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        ScopeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        ScopeOuterClass.Scope.BearerToken bearerTokenM9047build = ScopeOuterClass.Scope.BearerToken.newBuilder().setToken(aVar.g()).m9047build();
        Intrinsics.checkNotNullExpressionValue(bearerTokenM9047build, "build(...)");
        dsl_create2.setBearerToken(bearerTokenM9047build);
        ScopeOuterClass.Scope.Builder builderM9037toBuilder = dsl_create2._build().m9037toBuilder();
        AlexaDiscovery.Discover.Builder builderNewBuilder3 = AlexaDiscovery.Discover.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder(...)");
        com.google.protobuf.j jVarO = com.google.protobuf.j.o(builderNewBuilder3.setScope(builderM9037toBuilder.m9125build()).m6866build().toByteArray());
        EnvelopeKt.Dsl.Companion companion3 = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder4 = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create3 = companion3._create(builderNewBuilder4);
        HeaderOuterClass.Header headerM8781build = builderM8777toBuilder.m8781build();
        Intrinsics.checkNotNullExpressionValue(headerM8781build, "build(...)");
        dsl_create3.setHeader(headerM8781build);
        Intrinsics.checkNotNull(jVarO);
        dsl_create3.setPayload(jVarO);
        byte[] byteArray = dsl_create3._build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
