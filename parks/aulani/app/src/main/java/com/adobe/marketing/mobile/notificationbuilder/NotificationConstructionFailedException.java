package com.adobe.marketing.mobile.notificationbuilder;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationConstructionFailedException.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/NotificationConstructionFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "(Ljava/lang/String;)V", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NotificationConstructionFailedException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationConstructionFailedException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
    }
}
