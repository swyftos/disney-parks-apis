package com.go.disney.disneycruise.notification;

import android.os.Bundle;
import com.braze.models.inappmessage.InAppMessageBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"isChatPushNotification", "", InAppMessageBase.EXTRAS, "Landroid/os/Bundle;", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NotificationUtilsKt {
    public static final boolean isChatPushNotification(Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return Intrinsics.areEqual(extras.getString("type", ""), "chat");
    }
}
