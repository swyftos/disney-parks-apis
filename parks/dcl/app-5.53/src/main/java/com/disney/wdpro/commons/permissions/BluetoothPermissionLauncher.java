package com.disney.wdpro.commons.permissions;

import androidx.activity.result.ActivityResultLauncher;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: BluetoothPermissionLauncher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/permissions/BluetoothPermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "bluetoothPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "getBluetoothPermissionLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BluetoothPermissionLauncher extends ResultLauncher {
    ActivityResultLauncher<String[]> getBluetoothPermissionLauncher();
}
