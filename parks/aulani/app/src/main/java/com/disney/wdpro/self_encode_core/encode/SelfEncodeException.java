package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/SelfEncodeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "logData", "Lcom/disney/wdpro/self_encode_core/encode/LogData;", "(Lcom/disney/wdpro/self_encode_core/encode/LogData;)V", "getLogData", "()Lcom/disney/wdpro/self_encode_core/encode/LogData;", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SelfEncodeException extends Exception {
    private final LogData logData;

    public SelfEncodeException(LogData logData) {
        Intrinsics.checkNotNullParameter(logData, "logData");
        this.logData = logData;
    }

    public final LogData getLogData() {
        return this.logData;
    }
}
