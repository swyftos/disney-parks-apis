package com.disney.wdpro.commons.permissions;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationsPermissionLauncher.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/permissions/NotificationsPermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "notificationsPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "getNotificationsPermissionLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface NotificationsPermissionLauncher extends ResultLauncher {
    ActivityResultLauncher<String> getNotificationsPermissionLauncher();

    /* JADX INFO: compiled from: NotificationsPermissionLauncher.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static Context asContext(NotificationsPermissionLauncher notificationsPermissionLauncher) throws UnsupportedOperationException {
            return ResultLauncher.DefaultImpls.asContext(notificationsPermissionLauncher);
        }
    }
}
