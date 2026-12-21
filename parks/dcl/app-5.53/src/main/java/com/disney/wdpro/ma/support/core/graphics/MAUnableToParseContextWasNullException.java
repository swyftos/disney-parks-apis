package com.disney.wdpro.ma.support.core.graphics;

import kotlin.Metadata;

/* JADX INFO: compiled from: MAColorType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MAUnableToParseContextWasNullException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAUnableToParseContextWasNullException extends Exception {
    public MAUnableToParseContextWasNullException() {
        super("The color was a resource but the context was null");
    }
}
