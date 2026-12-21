package com.disney.wdpro.hawkeye.headless.agt.directive.composer;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveRequestComposer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b`\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDirectiveRequestComposer;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "T", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeAGTDirectiveRequestComposer<T extends HawkeyeAGTDirective> {

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveRequestComposer.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static <T extends HawkeyeAGTDirective> HeaderOuterClass.Header getHeader(HawkeyeAGTDirectiveRequestComposer<T> hawkeyeAGTDirectiveRequestComposer, T receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            HeaderKt.Dsl.Companion companion = HeaderKt.Dsl.INSTANCE;
            HeaderOuterClass.Header.Builder builderNewBuilder = HeaderOuterClass.Header.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            HeaderKt.Dsl dsl_create = companion._create(builderNewBuilder);
            AGTConstants aGTConstants = AGTConstants.INSTANCE;
            dsl_create.setMessageId(aGTConstants.getMessageId$hawkeye_headless_agt_release());
            dsl_create.setCorrelationToken(aGTConstants.getCorrelationToken$hawkeye_headless_agt_release());
            dsl_create.setPayloadVersion("3.0");
            dsl_create.setName(receiver.getDescriptor().getDirectiveName());
            dsl_create.setNamespace(receiver.getDescriptor().getDirectiveNamespace());
            return dsl_create._build();
        }

        public static <T extends HawkeyeAGTDirective> ByteString getEncodedPayloadDataJson(HawkeyeAGTDirectiveRequestComposer<T> hawkeyeAGTDirectiveRequestComposer, byte[] rawPayload) {
            Intrinsics.checkNotNullParameter(rawPayload, "rawPayload");
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(rawPayload, 0) + '}'));
            Intrinsics.checkNotNullExpressionValue(byteStringCopyFromUtf8, "copyFromUtf8(jsonPayload)");
            return byteStringCopyFromUtf8;
        }
    }
}
