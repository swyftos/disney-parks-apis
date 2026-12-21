package com.microblink.blinkcard.uisettings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.microblink.blinkcard.activity.BlinkCardActivity;
import com.microblink.blinkcard.activity.edit.BlinkCardEditFieldConfiguration;
import com.microblink.blinkcard.activity.edit.BlinkCardEditStrings;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayController;
import com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlaySettings;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayStrings;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView;
import com.microblink.blinkcard.image.CurrentImageListener;
import com.microblink.blinkcard.image.DebugImageListener;
import com.microblink.blinkcard.resources.Layouts;
import com.microblink.blinkcard.uisettings.options.BeepSoundUIOptions;
import com.microblink.blinkcard.uisettings.options.CurrentImageListenerUIOptions;
import com.microblink.blinkcard.uisettings.options.DebugImageListenerUIOptions;
import com.microblink.blinkcard.uisettings.options.HighResSuccessFrameCaptureUIOptions;
import com.microblink.blinkcard.uisettings.options.OcrResultDisplayMode;
import com.microblink.blinkcard.uisettings.options.OcrResultDisplayUIOptions;
import com.microblink.blinkcard.uisettings.options.SplashScreenUIOptions;
import com.microblink.blinkcard.uisettings.options.StringsUIOptions;
import com.microblink.blinkcard.uisettings.options.StyleUIOptions;
import com.microblink.blinkcard.view.recognition.ScanResultListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class BlinkCardUISettings extends UISettings<BlinkCardOverlayController> implements BeepSoundUIOptions, DebugImageListenerUIOptions, CurrentImageListenerUIOptions, HighResSuccessFrameCaptureUIOptions, SplashScreenUIOptions, OcrResultDisplayUIOptions, StyleUIOptions, StringsUIOptions<BlinkCardReticleOverlayStrings> {
    private final RecognizerBundle lIlIIIIlIl;
    private static final long llIIlIIlll = BlinkCardOverlaySettings.DEFAULT_TIMEOUT_MS;
    private static final String IIlIIIllIl = UISettings.llIIlIlIIl("BlinkCardUISettings", "style");
    private static final String lIIIIIllll = UISettings.llIIlIlIIl("BlinkCardUISettings", "strings");
    private static final String lllIIIlIlI = UISettings.llIIlIlIIl("BlinkCardUISettings", "beepResource");
    private static final String IlIllIlllI = UISettings.llIIlIlIIl("BlinkCardUISettings", "debugImageListener");
    private static final String lllIlIlIIl = UISettings.llIIlIlIIl("BlinkCardUISettings", "currentImageListener");
    private static final String IllIIlIIII = UISettings.llIIlIlIIl("BlinkCardUISettings", "highResCapture");
    private static final String lIIIIIlIlI = UISettings.llIIlIlIIl("BlinkCardUISettings", "splashResource");
    private static final String IlIlllllII = UISettings.llIIlIlIIl("BlinkCardUISettings", "showOcrResultMode");
    private static final String llIIlIIIll = UISettings.llIIlIlIIl("BlinkCardUISettings", "showEditSCreen");
    private static final String IlIIlllIIl = UISettings.llIIlIlIIl("BlinkCardUISettings", "editScreenConfig");
    private static final String llIllIIlll = UISettings.llIIlIlIIl("BlinkCardUISettings", "editScreenStrings");
    private static final String lllllIlIll = UISettings.llIIlIlIIl("BlinkCardUISettings", "editScreenTheme");
    private static final String lIlllIlIlI = UISettings.llIIlIlIIl("BlinkCardUISettings", "glareWarningEnabled");
    private static final String lIllIIlIIl = UISettings.llIIlIlIIl("BlinkCardUISettings", "showKeepCardVisibleDialog");
    private static final String lllIIlIIlI = UISettings.llIIlIlIIl("BlinkCardUISettings", "showOnboardingInfo");
    private static final String IlIIlIIIII = UISettings.llIIlIlIIl("BlinkCardUISettings", "backSideScanningTimeoutMs");
    private static final String IlllIIIllI = UISettings.llIIlIlIIl("BlinkCardUISettings", "showTooltipTimeIntervalMs");

    public BlinkCardUISettings(RecognizerBundle recognizerBundle) {
        this.lIlIIIIlIl = recognizerBundle;
    }

    @Override // com.microblink.blinkcard.uisettings.options.HighResSuccessFrameCaptureUIOptions
    public void enableHighResSuccessFrameCapture(boolean z) {
        llIIlIlIIl(IllIIlIIII, z);
    }

    public BlinkCardEditFieldConfiguration getEditScreenFieldConfiguration() {
        return (BlinkCardEditFieldConfiguration) llIIlIlIIl(IlIIlllIIl, new BlinkCardEditFieldConfiguration(), BlinkCardEditFieldConfiguration.class);
    }

    public BlinkCardEditStrings getEditScreenStrings(Context context) {
        return (BlinkCardEditStrings) llIIlIlIIl(llIllIIlll, BlinkCardEditStrings.createDefault(context), BlinkCardEditStrings.class);
    }

    public int getEditScreenTheme() {
        return IlIllIlIIl(lllllIlIll, 0);
    }

    public RecognizerBundle getRecognizerBundle() {
        return this.lIlIIIIlIl;
    }

    public long getShowTooltipTimeIntervalMs() {
        return IlIllIlIIl(IlllIIIllI, BlinkCardOverlaySettings.DEFAULT_SHOW_TOOLTIP_TIME_INTERVAL_MS);
    }

    @Override // com.microblink.blinkcard.uisettings.UISettings
    public Class<?> getTargetActivity() {
        return BlinkCardActivity.class;
    }

    public boolean isEditScreenEnabled() {
        return IlIllIlIIl(llIIlIIIll, false);
    }

    protected boolean isLockedToPortrait() {
        return false;
    }

    @Override // com.microblink.blinkcard.uisettings.UISettings
    public void saveToIntent(Intent intent) {
        super.saveToIntent(intent);
        RecognizerBundle recognizerBundle = this.lIlIIIIlIl;
        if (recognizerBundle != null) {
            recognizerBundle.saveToIntent(intent);
        }
    }

    public void setBackSideScanningTimeoutMs(long j) {
        llIIlIlIIl(IlIIlIIIII, j);
    }

    @Override // com.microblink.blinkcard.uisettings.options.BeepSoundUIOptions
    public void setBeepSoundResourceID(int i) {
        llIIlIlIIl(lllIIIlIlI, i);
    }

    @Override // com.microblink.blinkcard.uisettings.options.CurrentImageListenerUIOptions
    public void setCurrentImageListener(CurrentImageListener currentImageListener) {
        llIIlIlIIl(lllIlIlIIl, currentImageListener);
    }

    @Override // com.microblink.blinkcard.uisettings.options.DebugImageListenerUIOptions
    public void setDebugImageListener(DebugImageListener debugImageListener) {
        llIIlIlIIl(IlIllIlllI, debugImageListener);
    }

    public void setEditScreenEnabled(boolean z) {
        llIIlIlIIl(llIIlIIIll, z);
    }

    public void setEditScreenFieldConfiguration(BlinkCardEditFieldConfiguration blinkCardEditFieldConfiguration) {
        if (!blinkCardEditFieldConfiguration.isValid()) {
            throw new IllegalArgumentException("At least one field needs to be enabled");
        }
        llIIlIlIIl(IlIIlllIIl, blinkCardEditFieldConfiguration);
    }

    public void setEditScreenStrings(BlinkCardEditStrings blinkCardEditStrings) {
        llIIlIlIIl(llIllIIlll, blinkCardEditStrings);
    }

    public void setEditScreenTheme(int i) {
        llIIlIlIIl(lllllIlIll, i);
    }

    @Override // com.microblink.blinkcard.uisettings.options.OcrResultDisplayUIOptions
    public void setOcrResultDisplayMode(OcrResultDisplayMode ocrResultDisplayMode) {
        llIIlIlIIl(IlIlllllII, ocrResultDisplayMode);
    }

    @Override // com.microblink.blinkcard.uisettings.options.StyleUIOptions
    public void setOverlayViewStyle(int i) {
        llIIlIlIIl(IIlIIIllIl, i);
    }

    public void setShowGlareWarning(boolean z) {
        llIIlIlIIl(lIlllIlIlI, z);
    }

    public void setShowIntroductionDialog(boolean z) {
        llIIlIlIIl(lIllIIlIIl, z);
    }

    public void setShowOnboardingInfo(boolean z) {
        llIIlIlIIl(lllIIlIIlI, z);
    }

    public void setShowTooltipTimeIntervalMs(long j) {
        llIIlIlIIl(IlllIIIllI, j);
    }

    @Override // com.microblink.blinkcard.uisettings.options.SplashScreenUIOptions
    public void setSplashScreenLayoutResourceID(int i) {
        llIIlIlIIl(lIIIIIlIlI, i);
    }

    @Override // com.microblink.blinkcard.uisettings.UISettings
    public BlinkCardOverlayController createOverlayController(Activity activity, ScanResultListener scanResultListener) {
        return new BlinkCardOverlayController(new BlinkCardOverlaySettings.Builder(this.lIlIIIIlIl).setSplashResourceId(IlIllIlIIl(lIIIIIlIlI, Layouts.IllIIIIllI)).setBeepResourceId(IlIllIlIIl(lllIIIlIlI, 0)).setCameraSettings(llIIlIlIIl()).isHighResSuccessFrameCaptureEnabled(IlIllIlIIl(IllIIlIIII, false)).setDebugImageListener((DebugImageListener) llIIlIlIIl(IlIllIlllI, DebugImageListener.class)).setCurrentImageListener((CurrentImageListener) llIIlIlIIl(lllIlIlIIl, CurrentImageListener.class)).setOcrResultDisplayMode((OcrResultDisplayMode) llIIlIlIIl(IlIlllllII, OcrResultDisplayMode.ANIMATED_DOTS, OcrResultDisplayMode.class)).setShouldShowManualEntryButton(isEditScreenEnabled()).setIsEditScreenEnabled(isEditScreenEnabled()).setLockedToPortrait(isLockedToPortrait()).setBackSideScanningTimeoutMs(IlIllIlIIl(IlIIlIIIII, llIIlIIlll)).setShowTooltipTimeIntervalMs(getShowTooltipTimeIntervalMs()).build(), scanResultListener, new BlinkCardReticleOverlayView(true, IlIllIlIIl(lIlllIlIlI, true), IlIllIlIIl(lIllIIlIIl, true), IlIllIlIIl(lllIIlIIlI, true), (BlinkCardReticleOverlayStrings) llIIlIlIIl(lIIIIIllll, BlinkCardReticleOverlayStrings.class), IlIllIlIIl(IIlIIIllIl, 0)));
    }

    @Override // com.microblink.blinkcard.uisettings.options.StringsUIOptions
    public void setStrings(BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings) {
        llIIlIlIIl(lIIIIIllll, blinkCardReticleOverlayStrings);
    }

    public BlinkCardUISettings(Intent intent) {
        super(intent);
        RecognizerBundle recognizerBundle = new RecognizerBundle(new Recognizer[0]);
        this.lIlIIIIlIl = recognizerBundle;
        recognizerBundle.loadFromIntent(intent);
    }
}
