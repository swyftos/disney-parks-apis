package com.disney.wdpro.support.permissions;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import kotlin.Metadata;

/* JADX INFO: compiled from: BluetoothServiceLauncher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "bluetoothServiceLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "getBluetoothServiceLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BluetoothServiceLauncher extends ResultLauncher {
    ActivityResultLauncher<Intent> getBluetoothServiceLauncher();

    /* JADX INFO: compiled from: BluetoothServiceLauncher.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static Context asContext(BluetoothServiceLauncher bluetoothServiceLauncher) {
            return ResultLauncher.DefaultImpls.asContext(bluetoothServiceLauncher);
        }
    }
}
