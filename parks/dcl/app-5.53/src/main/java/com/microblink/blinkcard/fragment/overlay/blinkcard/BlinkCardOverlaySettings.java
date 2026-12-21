package com.microblink.blinkcard.fragment.overlay.blinkcard;

import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.fragment.overlay.components.settings.OverlayCameraSettings;
import com.microblink.blinkcard.image.CurrentImageListener;
import com.microblink.blinkcard.image.DebugImageListener;
import com.microblink.blinkcard.uisettings.options.OcrResultDisplayMode;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class BlinkCardOverlaySettings {
    public static final int TIMEOUT_INFINITY = 0;
    private final OcrResultDisplayMode IIlIIIllIl;
    private final RecognizerBundle IlIllIlIIl;
    private final boolean IlIllIlllI;
    private final boolean IllIIIIllI;
    private final DebugImageListener IllIIIllII;
    private final long IllIIlIIII;
    private final boolean lIIIIIllll;
    private final int lIlIIIIlIl;
    private final CurrentImageListener llIIIlllll;
    private final int llIIlIIlll;
    private final OverlayCameraSettings llIIlIlIIl;
    private final boolean lllIIIlIlI;
    private final long lllIlIlIIl;
    public static final long DEFAULT_TIMEOUT_MS = TimeUnit.SECONDS.toMillis(17);
    public static long DEFAULT_SHOW_TOOLTIP_TIME_INTERVAL_MS = 12000;

    /* JADX INFO: compiled from: line */
    public static class Builder {
        final RecognizerBundle IlIllIlIIl;
        boolean IlIllIlllI;
        DebugImageListener IllIIIllII;
        int lIlIIIIlIl;
        CurrentImageListener llIIIlllll;
        int llIIlIIlll;
        OverlayCameraSettings llIIlIlIIl = new OverlayCameraSettings.Builder().build();
        boolean IllIIIIllI = false;
        OcrResultDisplayMode IIlIIIllIl = OcrResultDisplayMode.ANIMATED_DOTS;
        private boolean lIIIIIllll = false;
        private boolean lllIIIlIlI = false;
        long lllIlIlIIl = BlinkCardOverlaySettings.DEFAULT_TIMEOUT_MS;
        long IllIIlIIII = BlinkCardOverlaySettings.DEFAULT_SHOW_TOOLTIP_TIME_INTERVAL_MS;

        public Builder(RecognizerBundle recognizerBundle) {
            this.IlIllIlIIl = recognizerBundle;
        }

        public BlinkCardOverlaySettings build() {
            return new BlinkCardOverlaySettings(this.llIIlIIlll, this.llIIlIlIIl, this.IlIllIlIIl, this.IllIIIllII, this.llIIIlllll, this.IllIIIIllI, this.lIlIIIIlIl, this.IIlIIIllIl, this.lIIIIIllll, this.lllIIIlIlI, this.IlIllIlllI, this.lllIlIlIIl, this.IllIIlIIII);
        }

        public Builder isHighResSuccessFrameCaptureEnabled(boolean z) {
            this.IllIIIIllI = z;
            return this;
        }

        public Builder setBackSideScanningTimeoutMs(long j) {
            this.lllIlIlIIl = j;
            return this;
        }

        public Builder setBeepResourceId(int i) {
            this.lIlIIIIlIl = i;
            return this;
        }

        public Builder setCameraSettings(OverlayCameraSettings overlayCameraSettings) {
            this.llIIlIlIIl = overlayCameraSettings;
            return this;
        }

        public Builder setCurrentImageListener(CurrentImageListener currentImageListener) {
            this.llIIIlllll = currentImageListener;
            return this;
        }

        public Builder setDebugImageListener(DebugImageListener debugImageListener) {
            this.IllIIIllII = debugImageListener;
            return this;
        }

        public Builder setIsEditScreenEnabled(boolean z) {
            this.lllIIIlIlI = z;
            return this;
        }

        public Builder setLockedToPortrait(boolean z) {
            this.IlIllIlllI = z;
            return this;
        }

        public Builder setOcrResultDisplayMode(OcrResultDisplayMode ocrResultDisplayMode) {
            this.IIlIIIllIl = ocrResultDisplayMode;
            return this;
        }

        public Builder setShouldShowManualEntryButton(boolean z) {
            this.lIIIIIllll = z;
            return this;
        }

        public Builder setShowTooltipTimeIntervalMs(long j) {
            this.IllIIlIIII = j;
            return this;
        }

        public Builder setSplashResourceId(int i) {
            this.llIIlIIlll = i;
            return this;
        }
    }

    BlinkCardOverlaySettings(int i, OverlayCameraSettings overlayCameraSettings, RecognizerBundle recognizerBundle, DebugImageListener debugImageListener, CurrentImageListener currentImageListener, boolean z, int i2, OcrResultDisplayMode ocrResultDisplayMode, boolean z2, boolean z3, boolean z4, long j, long j2) {
        this.llIIlIlIIl = overlayCameraSettings;
        this.IlIllIlIIl = recognizerBundle;
        this.IllIIIllII = debugImageListener;
        this.llIIIlllll = currentImageListener;
        this.IllIIIIllI = z;
        this.lIlIIIIlIl = i2;
        this.llIIlIIlll = i;
        this.IIlIIIllIl = ocrResultDisplayMode;
        this.lllIIIlIlI = z2;
        this.IlIllIlllI = z4;
        this.lIIIIIllll = z3;
        this.lllIlIlIIl = j;
        this.IllIIlIIII = j2;
        if (z3 || z2) {
            Recognizer<Recognizer.Result>[] recognizers = recognizerBundle.getRecognizers();
            BlinkCardRecognizer blinkCardRecognizer = null;
            for (Recognizer<Recognizer.Result> recognizer : recognizers) {
                blinkCardRecognizer = recognizer instanceof BlinkCardRecognizer ? (BlinkCardRecognizer) recognizer : blinkCardRecognizer;
                if (recognizer instanceof SuccessFrameGrabberRecognizer) {
                    Recognizer<?> slaveRecognizer = ((SuccessFrameGrabberRecognizer) recognizer).getSlaveRecognizer();
                    if (slaveRecognizer instanceof BlinkCardRecognizer) {
                        blinkCardRecognizer = (BlinkCardRecognizer) slaveRecognizer;
                    }
                }
            }
            if (blinkCardRecognizer == null) {
                throw new IllegalArgumentException("Edit screen can only be used with BlinkCardRecognizer");
            }
        }
    }

    final int IIlIIIllIl() {
        return this.llIIlIIlll;
    }

    final int IlIllIlIIl() {
        return this.lIlIIIIlIl;
    }

    final DebugImageListener IllIIIIllI() {
        return this.IllIIIllII;
    }

    final OverlayCameraSettings IllIIIllII() {
        return this.llIIlIlIIl;
    }

    public long getShowTooltipTimeIntervalMs() {
        return this.IllIIlIIII;
    }

    public boolean isEditScreenEnabled() {
        return this.lIIIIIllll;
    }

    final boolean lIIIIIllll() {
        return this.IllIIIIllI;
    }

    final OcrResultDisplayMode lIlIIIIlIl() {
        return this.IIlIIIllIl;
    }

    final CurrentImageListener llIIIlllll() {
        return this.llIIIlllll;
    }

    final RecognizerBundle llIIlIIlll() {
        return this.IlIllIlIIl;
    }

    final long llIIlIlIIl() {
        return this.lllIlIlIIl;
    }

    final boolean lllIIIlIlI() {
        return this.IlIllIlllI;
    }

    public boolean shouldShowManualEntryButton() {
        return this.lllIIIlIlI;
    }
}
