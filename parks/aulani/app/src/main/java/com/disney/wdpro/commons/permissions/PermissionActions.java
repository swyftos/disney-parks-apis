package com.disney.wdpro.commons.permissions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/permissions/PermissionActions;", "", "denied", "", "permission", "Lcom/disney/wdpro/commons/permissions/Permissions;", "deniedPermanently", "granted", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface PermissionActions {

    /* JADX INFO: compiled from: PermissionsHelper.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static void denied(PermissionActions permissionActions, Permissions permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permission");
        }

        public static void deniedPermanently(PermissionActions permissionActions, Permissions permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permission");
        }

        public static void granted(PermissionActions permissionActions, Permissions permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permission");
        }
    }

    void denied(Permissions permission);

    void deniedPermanently(Permissions permission);

    void granted(Permissions permission);
}
