package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingPermissionsPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/perission/PairingPermissionsPreferences;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "setNeverAskAgainLocationPermission", "", "neverAskAgain", "", "getNeverAskAgainLocationPermission", "setNeverAskAgainBluetoothScanningPermission", "getNeverAskAgainBluetoothPermission", "setFirstTimeAskingLocationPermission", "locationPermissionAsked", "setFirstTimeAskingBluetoothScanningPermission", "bleScanningPermissionAsked", "isFirstTimeAskingLocationPermission", "isFirstTimeAskingBluetoothPermission", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PairingPermissionsPreferences {
    private final SharedPreferences sharedPreferences;

    @Inject
    public PairingPermissionsPreferences(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setNeverAskAgainLocationPermission(boolean neverAskAgain) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        editorEdit.putBoolean("PREFS_KEYS_LOCATION_PERMISSION_DONT_ASK", neverAskAgain);
        editorEdit.apply();
    }

    public final boolean getNeverAskAgainLocationPermission() {
        return this.sharedPreferences.getBoolean("PREFS_KEYS_LOCATION_PERMISSION_DONT_ASK", true);
    }

    public final void setNeverAskAgainBluetoothScanningPermission(boolean neverAskAgain) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        editorEdit.putBoolean("PREFS_KEYS_BLE_SCANNING_PERMISSION_DONT_ASK", neverAskAgain);
        editorEdit.apply();
    }

    public final boolean getNeverAskAgainBluetoothPermission() {
        return this.sharedPreferences.getBoolean("PREFS_KEYS_BLE_SCANNING_PERMISSION_DONT_ASK", true);
    }

    public final void setFirstTimeAskingLocationPermission(boolean locationPermissionAsked) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        editorEdit.putBoolean("PREFS_KEYS_LOCATION_PERMISSION", locationPermissionAsked);
        editorEdit.apply();
    }

    public final void setFirstTimeAskingBluetoothScanningPermission(boolean bleScanningPermissionAsked) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        editorEdit.putBoolean("PREFS_KEYS_BLE_SCANNING_PERMISSION", bleScanningPermissionAsked);
        editorEdit.apply();
    }

    public final boolean isFirstTimeAskingLocationPermission() {
        return this.sharedPreferences.getBoolean("PREFS_KEYS_LOCATION_PERMISSION", true);
    }

    public final boolean isFirstTimeAskingBluetoothPermission() {
        return this.sharedPreferences.getBoolean("PREFS_KEYS_BLE_SCANNING_PERMISSION", true);
    }
}
