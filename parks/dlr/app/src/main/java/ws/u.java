package ws;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.SetBLETokensDirectivePayloadKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.v2;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0000\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lws/u;", "Lws/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$s;", "<init>", "()V", "directive", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$s;)[B", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeAGTSetBleTokensDirectiveComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTSetBleTokensDirectiveComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetBleTokensDirectiveComposer\n+ 2 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 SetBLETokensDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetBLETokensDirectivePayloadKtKt\n+ 6 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 7 EndpointKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKtKt\n*L\n1#1,55:1\n8#2:56\n1#3:57\n1#3:70\n1#3:72\n1#3:74\n1563#4:58\n1634#4,3:59\n2783#4,7:62\n8#5:69\n8#6:71\n8#7:73\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTSetBleTokensDirectiveComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetBleTokensDirectiveComposer\n*L\n17#1:56\n17#1:57\n35#1:70\n42#1:72\n44#1:74\n28#1:58\n28#1:59,3\n29#1:62,7\n35#1:69\n42#1:71\n44#1:73\n*E\n"})
public final class u implements e<com.disney.wdpro.hawkeye.headless.agt.directive.f.SetBLETokens> {
    public static final byte UNENCRYPTED_TOKENS_TYPE = 1;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
    @NotNull
    public byte[] a(@NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f.SetBLETokens directive) throws v2 {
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
        LogInstrumentation.d("*** BLETokens", "the tokens that are gonna be advertised are: " + directive.c());
        List<String> listC = directive.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(com.disney.wdpro.hawkeye.headless.agt.extensions.a.a((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            next = ArraysKt.plus((byte[]) next, (byte[]) it2.next());
        }
        byte[] bArrPlus = ArraysKt.plus(new byte[]{1, (byte) directive.c().size()}, (byte[]) next);
        SetBLETokensDirectivePayloadKt.Dsl.Companion companion2 = SetBLETokensDirectivePayloadKt.Dsl.INSTANCE;
        Messages.SetBLETokensDirectivePayload.Builder builderNewBuilder2 = Messages.SetBLETokensDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        SetBLETokensDirectivePayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setType(Messages.SetBLETokensDirectivePayload.AssetType.BLE_TOKENS);
        com.google.protobuf.j jVarO = com.google.protobuf.j.o(bArrPlus);
        Intrinsics.checkNotNullExpressionValue(jVarO, "copyFrom(...)");
        dsl_create2.setData(jVarO);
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
