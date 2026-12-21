package com.inmobile.uba;

import com.inmobile.InMobileException;
import com.newrelic.agent.android.agentdata.HexAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/inmobile/uba/UbaUrlNotSetException;", "Lcom/inmobile/InMobileException;", "message", "", HexAttribute.HEX_ATTR_CAUSE, "(Ljava/lang/String;Ljava/lang/String;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UbaUrlNotSetException extends InMobileException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UbaUrlNotSetException(String str, String str2) {
        super(str, str2, InMobileException.EnumC0002.f5040E040E040E);
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, HexAttribute.HEX_ATTR_CAUSE);
    }
}
