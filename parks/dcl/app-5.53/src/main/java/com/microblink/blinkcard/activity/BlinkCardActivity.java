package com.microblink.blinkcard.activity;

import android.content.Intent;
import com.microblink.blinkcard.activity.edit.BlinkCardEditActivity;
import com.microblink.blinkcard.fragment.overlay.ScanningOverlay;
import com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayController;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import com.microblink.blinkcard.uisettings.BlinkCardUISettings;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class BlinkCardActivity extends BaseScanActivity {
    private Intent IllIIIIllI;

    @Override // com.microblink.blinkcard.activity.BaseScanActivity
    protected final void IlIllIlIIl(Intent intent) {
        Intent intent2 = this.IllIIIIllI;
        if (intent2 != null) {
            intent.putExtras(intent2);
        }
        ((BlinkCardUISettings) this.IlIllIlIIl).getRecognizerBundle().saveToIntent(intent);
        ((BlinkCardOverlayController) this.IllIIIllII).getHighResImagesBundle().saveToIntent(intent);
    }

    @Override // com.microblink.blinkcard.activity.BaseScanActivity, com.microblink.blinkcard.fragment.RecognizerRunnerFragment.ScanningOverlayBinder
    public /* bridge */ /* synthetic */ ScanningOverlay getScanningOverlay() {
        return super.getScanningOverlay();
    }

    @Override // com.microblink.blinkcard.activity.BaseScanActivity
    protected final BlinkCardUISettings llIIlIlIIl(Intent intent) {
        return new BlinkCardUISettings(intent);
    }

    protected final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 235) {
            if (i2 == 99) {
                ((BlinkCardOverlayController) this.IllIIIllII).resumeScanning();
            } else {
                this.IllIIIIllI = intent;
                super.llIIlIlIIl(RecognitionSuccessType.SUCCESSFUL);
            }
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
    }

    @Override // com.microblink.blinkcard.activity.BaseScanActivity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microblink.blinkcard.activity.BaseScanActivity
    protected final void llIIlIlIIl(RecognitionSuccessType recognitionSuccessType) {
        if (!((BlinkCardUISettings) this.IlIllIlIIl).isEditScreenEnabled()) {
            super.llIIlIlIIl(recognitionSuccessType);
            return;
        }
        Intent intentBuildIntent = BlinkCardEditActivity.buildIntent(this, ((BlinkCardUISettings) this.IlIllIlIIl).getEditScreenFieldConfiguration(), ((BlinkCardUISettings) this.IlIllIlIIl).getEditScreenStrings(this), ((BlinkCardUISettings) this.IlIllIlIIl).getEditScreenTheme(), ((BlinkCardUISettings) this.IlIllIlIIl).getUsingFlagSecure(), ((BlinkCardUISettings) this.IlIllIlIIl).getFilterTouchesWhenObscured());
        IlIllIlIIl(intentBuildIntent);
        startActivityForResult(intentBuildIntent, 235);
    }
}
