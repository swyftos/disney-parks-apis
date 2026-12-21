package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeError;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: AdobeErrorExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/AdobeErrorExt;", "Lcom/adobe/marketing/mobile/AdobeError;", "errorName", "", "errorCode", "", "(Ljava/lang/String;I)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AdobeErrorExt extends AdobeError {
    public static final int $stable = 0;

    @JvmField
    public static final AdobeError INVALID_REQUEST = new AdobeErrorExt("general.invalid.request", 6);

    public AdobeErrorExt(String str, int i) {
        super(str, i);
    }
}
