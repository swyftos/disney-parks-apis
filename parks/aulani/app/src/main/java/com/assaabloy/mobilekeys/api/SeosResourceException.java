package com.assaabloy.mobilekeys.api;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/assaabloy/mobilekeys/api/SeosResourceException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/Throwable;)V", "mobilekeys-android-sdk_release"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
public final class SeosResourceException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeosResourceException(String str, Throwable th) {
        super(str, th);
        Intrinsics.checkParameterIsNotNull(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkParameterIsNotNull(th, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeosResourceException(Throwable th) {
        super(th);
        Intrinsics.checkParameterIsNotNull(th, "cause");
    }
}
