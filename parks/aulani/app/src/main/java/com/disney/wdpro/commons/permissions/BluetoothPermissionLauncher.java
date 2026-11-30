package com.disney.wdpro.commons.permissions;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: BluetoothPermissionLauncher.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/permissions/BluetoothPermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "bluetoothPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "getBluetoothPermissionLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface BluetoothPermissionLauncher extends ResultLauncher {
    ActivityResultLauncher<String[]> getBluetoothPermissionLauncher();

    /* JADX INFO: compiled from: BluetoothPermissionLauncher.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static Context asContext(BluetoothPermissionLauncher bluetoothPermissionLauncher) throws UnsupportedOperationException {
            return ResultLauncher.DefaultImpls.asContext(bluetoothPermissionLauncher);
        }
    }
}
