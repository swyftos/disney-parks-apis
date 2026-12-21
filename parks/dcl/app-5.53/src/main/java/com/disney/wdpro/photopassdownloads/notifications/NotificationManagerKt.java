package com.disney.wdpro.photopassdownloads.notifications;

import android.widget.RemoteViews;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"setVisibilityValue", "", "Landroid/widget/RemoteViews;", "resourceId", "", "shouldShow", "", "photopass-downloads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NotificationManagerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVisibilityValue(RemoteViews remoteViews, int i, boolean z) {
        remoteViews.setViewVisibility(i, z ? 0 : 8);
    }
}
