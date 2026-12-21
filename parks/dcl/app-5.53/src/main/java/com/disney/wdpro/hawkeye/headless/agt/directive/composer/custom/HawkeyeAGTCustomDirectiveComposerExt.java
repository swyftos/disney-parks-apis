package com.disney.wdpro.hawkeye.headless.agt.directive.composer.custom;

import android.util.Base64;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeAGTCustomDirectiveComposerExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/custom/HawkeyeAGTCustomDirectiveComposerExt;", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeAGTCustomDirectiveComposerExt {

    /* JADX INFO: compiled from: HawkeyeAGTCustomDirectiveComposerExt.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static ByteString toPayloadByteString(HawkeyeAGTCustomDirectiveComposerExt hawkeyeAGTCustomDirectiveComposerExt, byte[] receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(receiver, 0) + '}'));
            Intrinsics.checkNotNullExpressionValue(byteStringCopyFromUtf8, "copyFromUtf8(dataJson)");
            return byteStringCopyFromUtf8;
        }
    }
}
