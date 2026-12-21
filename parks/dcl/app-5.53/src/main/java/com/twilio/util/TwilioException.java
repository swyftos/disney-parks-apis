package com.twilio.util;

import com.newrelic.agent.android.agentdata.HexAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwilioException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/twilio/util/TwilioException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorInfo", "Lcom/twilio/util/ErrorInfo;", HexAttribute.HEX_ATTR_CAUSE, "", "(Lcom/twilio/util/ErrorInfo;Ljava/lang/Throwable;)V", "getErrorInfo", "()Lcom/twilio/util/ErrorInfo;", "shared-public_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TwilioException extends Exception {
    private final ErrorInfo errorInfo;

    public /* synthetic */ TwilioException(ErrorInfo errorInfo, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(errorInfo, (i & 2) != 0 ? null : th);
    }

    public final ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwilioException(ErrorInfo errorInfo, Throwable th) {
        super(String.valueOf(errorInfo), th);
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        this.errorInfo = errorInfo;
    }
}
