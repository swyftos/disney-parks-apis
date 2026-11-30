package com.disney.wdpro.ma.support.core.graphics;

import com.coroutines.InMobileRootLogCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MAUnableToParseContextWasNullException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAUnableToParseContextWasNullException extends Exception {
    public MAUnableToParseContextWasNullException() {
        super("The color was a resource but the context was null");
    }
}
