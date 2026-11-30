package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeError;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/a;", "Lcom/adobe/marketing/mobile/AdobeError;", "", "errorName", "", "errorCode", "<init>", "(Ljava/lang/String;I)V", "l", "a", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a extends AdobeError {

    @JvmField
    @NotNull
    public static final AdobeError m = new a("general.invalid.request", 6);

    public a(@Nullable String str, int i) {
        super(str, i);
    }
}
