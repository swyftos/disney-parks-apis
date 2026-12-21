package com.microblink.blinkcard.uisettings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.os.BundleCompat;
import com.microblink.blinkcard.fragment.overlay.ScanningOverlay;
import com.microblink.blinkcard.fragment.overlay.components.settings.OverlayCameraSettings;
import com.microblink.blinkcard.view.recognition.ScanResultListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class UISettings<ScanOverlayType extends ScanningOverlay> {
    private final Bundle llIIlIlIIl;
    private static final String IlIllIlIIl = llIIlIlIIl("Common", "usingFlagSecure");
    private static final String IllIIIllII = llIIlIlIIl("Common", "filterTouchesWhenObscured");
    private static final String llIIIlllll = llIIlIlIIl("Common", "cameraSettings");
    private static final String IllIIIIllI = llIIlIlIIl("Common", "activityTheme");

    public UISettings() {
        this.llIIlIlIIl = new Bundle();
    }

    final int IlIllIlIIl(String str, int i) {
        return this.llIIlIlIIl.getInt(str, i);
    }

    public abstract ScanOverlayType createOverlayController(Activity activity, ScanResultListener scanResultListener);

    public final int getActivityTheme() {
        return this.llIIlIlIIl.getInt(IllIIIIllI, 0);
    }

    public final boolean getFilterTouchesWhenObscured() {
        return this.llIIlIlIIl.getBoolean(IllIIIllII, false);
    }

    public abstract Class<?> getTargetActivity();

    public final boolean getUsingFlagSecure() {
        return this.llIIlIlIIl.getBoolean(IlIllIlIIl, false);
    }

    final OverlayCameraSettings llIIlIlIIl() {
        CameraSettings cameraSettings = (CameraSettings) ((Parcelable) BundleCompat.getParcelable(this.llIIlIlIIl, llIIIlllll, CameraSettings.class));
        OverlayCameraSettings.Builder builder = new OverlayCameraSettings.Builder();
        if (cameraSettings != null) {
            builder.setAspectMode(cameraSettings.aspectMode);
            builder.setPreviewZoomScale(cameraSettings.previewZoomScale);
            builder.setForceLegacyApi(cameraSettings.forceLegacyApi);
            builder.setIsOptimizedForNearScan(cameraSettings.isOptimizedForNearScan);
            builder.setIsPinchToZoomAllowed(cameraSettings.isPinchToZoomAllowed);
            builder.setSurface(cameraSettings.surface);
            builder.setType(cameraSettings.type);
            builder.setVideoResolutionPreset(cameraSettings.videoResolutionPreset);
        }
        return builder.build();
    }

    public void saveToIntent(Intent intent) {
        intent.putExtra("com.microblink.blinkcard.activity.extras.settingsBundle", this.llIIlIlIIl);
    }

    public final void setActivityTheme(int i) {
        this.llIIlIlIIl.putInt(IllIIIIllI, i);
    }

    public final void setCameraSettings(CameraSettings cameraSettings) {
        this.llIIlIlIIl.putParcelable(llIIIlllll, cameraSettings);
    }

    public final void setFilterTouchesWhenObscured(boolean z) {
        this.llIIlIlIIl.putBoolean(IllIIIllII, z);
    }

    public final void setUsingFlagSecure(boolean z) {
        this.llIIlIlIIl.putBoolean(IlIllIlIIl, z);
    }

    final boolean IlIllIlIIl(String str, boolean z) {
        return this.llIIlIlIIl.getBoolean(str, z);
    }

    UISettings(Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("com.microblink.blinkcard.activity.extras.settingsBundle");
        this.llIIlIlIIl = bundleExtra;
        if (bundleExtra == null) {
            this.llIIlIlIIl = new Bundle();
        }
    }

    final long IlIllIlIIl(String str, long j) {
        return this.llIIlIlIIl.getLong(str, j);
    }

    final void llIIlIlIIl(String str, Parcelable parcelable) {
        this.llIIlIlIIl.putParcelable(str, parcelable);
    }

    final Parcelable llIIlIlIIl(String str, Class cls) {
        return (Parcelable) BundleCompat.getParcelable(this.llIIlIlIIl, str, cls);
    }

    final Parcelable llIIlIlIIl(String str, Parcelable parcelable, Class cls) {
        Parcelable parcelable2 = (Parcelable) BundleCompat.getParcelable(this.llIIlIlIIl, str, cls);
        return parcelable2 == null ? parcelable : parcelable2;
    }

    final void llIIlIlIIl(String str, int i) {
        this.llIIlIlIIl.putInt(str, i);
    }

    final void llIIlIlIIl(String str, boolean z) {
        this.llIIlIlIIl.putBoolean(str, z);
    }

    final void llIIlIlIIl(String str, long j) {
        this.llIIlIlIIl.putLong(str, j);
    }

    static String llIIlIlIIl(String str, String str2) {
        return "mb." + str + "." + str2;
    }
}
