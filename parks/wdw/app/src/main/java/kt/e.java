package kt;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.directive.f;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0013\u0010\u0005\u001a\u00020\u0004*\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lkt/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "T", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "b", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "", "rawPayload", "Lcom/google/protobuf/j;", "c", "([B)Lcom/google/protobuf/j;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTDirectiveRequestComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer\n+ 2 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n8#2:29\n1#3:30\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTDirectiveRequestComposer.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer\n*L\n15#1:29\n15#1:30\n*E\n"})
public interface e<T extends com.disney.wdpro.hawkeye.headless.agt.directive.f> {
    @NotNull
    default HeaderOuterClass.Header b(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        HeaderKt.Dsl.Companion companion = HeaderKt.Dsl.INSTANCE;
        HeaderOuterClass.Header.Builder builderNewBuilder = HeaderOuterClass.Header.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        HeaderKt.Dsl dsl_create = companion._create(builderNewBuilder);
        ht.a aVar = ht.a.INSTANCE;
        dsl_create.setMessageId(aVar.e());
        dsl_create.setCorrelationToken(aVar.d());
        dsl_create.setPayloadVersion(ht.a.INTERFACE_VERSION);
        dsl_create.setName(t.getDescriptor().getDirectiveName());
        dsl_create.setNamespace(t.getDescriptor().getDirectiveNamespace());
        return dsl_create._build();
    }

    @NotNull
    default com.google.protobuf.j c(@NotNull byte[] rawPayload) {
        Intrinsics.checkNotNullParameter(rawPayload, "rawPayload");
        com.google.protobuf.j jVarR = com.google.protobuf.j.r(StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(rawPayload, 0) + "}"));
        Intrinsics.checkNotNullExpressionValue(jVarR, "copyFromUtf8(...)");
        return jVarR;
    }
}
