package com.microblink.blinkcard.directApi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.Toast;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.hardware.camera.memory.BitmapCameraFrame;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.image.ImageFrame;
import com.microblink.blinkcard.image.InputImage;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.recognition.FrameAnalyzers;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.secured.IIIIlIlIII;
import com.microblink.blinkcard.secured.IIlIlIlIlI;
import com.microblink.blinkcard.secured.IIllIlIIII;
import com.microblink.blinkcard.secured.IllIllIIll;
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.secured.lIIlIIIIlI;
import com.microblink.blinkcard.secured.lIIllllIIl;
import com.microblink.blinkcard.secured.lIllIIlIII;
import com.microblink.blinkcard.secured.llIIllllII;
import com.microblink.blinkcard.secured.llIlIlllll;
import com.microblink.blinkcard.secured.llllllIlll;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.recognition.ScanResultListener;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RecognizerRunner {
    private static final RecognizerRunner lIIIIIlIlI = new RecognizerRunner();
    private final RecognitionLicenseAndErrorCallback IlIllIlllI;
    private State IllIIlIIII;
    private final RecognitionProcessCallback lllIlIlIIl;
    private NativeRecognizerWrapper llIIlIlIIl = null;
    private ScanResultListener IlIllIlIIl = null;
    private DirectApiErrorListener IllIIIllII = null;
    private RecognizerBundle llIIIlllll = null;
    private FrameAnalyzers IllIIIIllI = null;
    private MicroblinkDeviceManager lIlIIIIlIl = null;
    private MetadataCallbacks llIIlIIlll = new MetadataCallbacks();
    private long IIlIIIllIl = Constants.Network.MAX_PAYLOAD_SIZE;
    private boolean lIIIIIllll = false;
    private Context lllIIIlIlI = null;

    /* JADX INFO: compiled from: line */
    public class RecognitionLicenseAndErrorCallback implements IIllIlIIII, IIlIlIlIlI, llllllIlll {
        RecognitionLicenseAndErrorCallback() {
        }

        @Override // com.microblink.blinkcard.secured.llllllIlll
        public void onLicenseInformation(String str) {
            if (RecognizerRunner.this.lllIIIlIlI != null) {
                Toast.makeText(RecognizerRunner.this.lllIIIlIlI, str, 1).show();
            }
        }

        @Override // com.microblink.blinkcard.secured.IIlIlIlIlI
        public void onRecognitionDone(RecognitionSuccessType recognitionSuccessType) {
            RecognizerRunner.llIIlIlIIl(RecognizerRunner.this, recognitionSuccessType);
        }

        @Override // com.microblink.blinkcard.secured.IIlIlIlIlI
        public void onRecognitionDoneWithTimeout(RecognitionSuccessType recognitionSuccessType) {
            RecognizerRunner.llIIlIlIIl(RecognizerRunner.this, recognitionSuccessType);
        }

        @Override // com.microblink.blinkcard.secured.IIllIlIIII
        public void onRecognizerError(Throwable th) {
            RecognizerRunner.this.IllIIIllII.onRecognizerError(th);
            synchronized (RecognizerRunner.this) {
                try {
                    if (RecognizerRunner.this.IllIIlIIII == State.WORKING) {
                        RecognizerRunner.this.IllIIlIIII = State.READY;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: line */
    public enum State {
        OFFLINE,
        READY,
        WORKING
    }

    private RecognizerRunner() {
        RecognitionLicenseAndErrorCallback recognitionLicenseAndErrorCallback = new RecognitionLicenseAndErrorCallback();
        this.IlIllIlllI = recognitionLicenseAndErrorCallback;
        this.lllIlIlIIl = new RecognitionProcessCallback(recognitionLicenseAndErrorCallback, this.llIIlIIlll, Rectangle.getDefaultROI(), RecognizerBundle.RecognitionDebugMode.RECOGNITION);
        this.IllIIlIIII = State.OFFLINE;
    }

    public static RecognizerRunner getSingletonInstance() {
        return lIIIIIlIlI;
    }

    public synchronized void cancel() {
        if (this.IllIIlIIII == State.WORKING) {
            this.lllIlIlIIl.getCancelDelegate().llIIlIlIIl(true);
            this.IllIIlIIII = State.READY;
        }
    }

    public final synchronized State getCurrentState() {
        return this.IllIIlIIII;
    }

    public final synchronized void initialize(Context context, RecognizerBundle recognizerBundle, DirectApiErrorListener directApiErrorListener) {
        try {
            if (this.IllIIlIIII != State.OFFLINE) {
                throw new IllegalStateException("Cannot initialize already initialized recognizer!");
            }
            if (context == null) {
                throw new NullPointerException("Context cannot be null");
            }
            if (directApiErrorListener == null) {
                throw new NullPointerException("Error listener cannot be null!");
            }
            if (recognizerBundle == null) {
                recognizerBundle = new RecognizerBundle(new Recognizer[0]);
            }
            llIIlIlIIl(recognizerBundle);
            if (NativeLibraryInfo.isProtectionEnabled() && !RightsManager.llIIlIlIIl(Right.ALLOW_CUSTOM_UI)) {
                Log.e(this, "Direct API requires license key that allows creation of custom UI!", new Object[0]);
                throw new InvalidLicenceKeyException("Direct API requires license key that allows creation of custom UI!");
            }
            this.llIIIlllll = recognizerBundle;
            this.IllIIIllII = directApiErrorListener;
            this.llIIlIlIIl = NativeRecognizerWrapper.INSTANCE;
            this.lllIIIlIlI = context;
            this.lIlIIIIlIl = MicroblinkDeviceManager.llIIlIlIIl(context);
            RecognizerBundle recognizerBundle2 = this.llIIIlllll;
            IllIllIIll illIllIIllLlIIlIlIIl = this.lIlIIIIlIl.llIIlIlIIl();
            this.IllIIIIllI = new FrameAnalyzers(recognizerBundle2, illIllIIllLlIIlIlIIl != null ? illIllIIllLlIIlIlIIl.llIIlIlIIl : 1.0d);
            if (NativeLibraryInfo.isProtectionEnabled() && !RightsManager.llIIlIlIIl(Right.ALLOW_REMOVE_DEMO_OVERLAY)) {
                Toast.makeText(this.lllIIIlIlI, "Powered by Microblink SDK", 1).show();
            }
            this.llIIlIlIIl.llIIlIlIIl(context, recognizerBundle, this.IlIllIlllI);
            this.IllIIlIIII = State.READY;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void recognizeBitmap(Bitmap bitmap, Orientation orientation, ScanResultListener scanResultListener) {
        recognizeBitmapWithRecognizers(bitmap, orientation, new Rectangle(0.0f, 0.0f, 1.0f, 1.0f), scanResultListener, this.llIIIlllll);
    }

    public final void recognizeBitmapWithRecognizers(Bitmap bitmap, Orientation orientation, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        recognizeBitmapWithRecognizers(bitmap, orientation, new Rectangle(0.0f, 0.0f, 1.0f, 1.0f), scanResultListener, recognizerBundle);
    }

    public final void recognizeStillImage(InputImage inputImage, ScanResultListener scanResultListener) {
        llIIlIlIIl(inputImage, false, scanResultListener, this.llIIIlllll);
    }

    public final void recognizeStillImageWithRecognizers(InputImage inputImage, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        llIIlIlIIl(inputImage, false, scanResultListener, recognizerBundle);
    }

    public final void recognizeString(String str, ScanResultListener scanResultListener) {
        recognizeStringWithRecognizers(str, scanResultListener, this.llIIIlllll);
    }

    public final void recognizeStringWithRecognizers(String str, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        if (this.IllIIlIIII != State.READY) {
            throw new IllegalStateException("Cannot recognize string. RecognizerRunner not ready!");
        }
        if (scanResultListener == null) {
            throw new NullPointerException("Result listener cannot be null!");
        }
        if (recognizerBundle != this.llIIIlllll) {
            if (recognizerBundle == null) {
                recognizerBundle = new RecognizerBundle(new Recognizer[0]);
            }
            llIIlIlIIl(recognizerBundle);
        }
        RecognizerBundle recognizerBundle2 = recognizerBundle;
        this.IlIllIlIIl = scanResultListener;
        this.lllIlIlIIl.getCancelDelegate().llIIlIlIIl(false);
        this.llIIlIlIIl.IIlIIIllIl.set(false);
        NativeRecognizerWrapper nativeRecognizerWrapper = this.llIIlIlIIl;
        RecognitionProcessCallback recognitionProcessCallback = this.lllIlIlIIl;
        RecognitionLicenseAndErrorCallback recognitionLicenseAndErrorCallback = this.IlIllIlllI;
        llIlIlllll llililllll = nativeRecognizerWrapper.IllIIIIllI;
        if (llililllll != null) {
            llililllll.llIIlIlIIl(new lIIllllIIl(nativeRecognizerWrapper, recognizerBundle2, recognitionLicenseAndErrorCallback, str, recognitionProcessCallback, recognitionLicenseAndErrorCallback));
        } else {
            Log.wtf(nativeRecognizerWrapper, "Processing thread is null! Unable to perform recognition!", new Object[0]);
        }
        this.IllIIlIIII = State.WORKING;
        this.lIIIIIllll = false;
    }

    public final void recognizeVideoBitmap(Bitmap bitmap, Orientation orientation, ScanResultListener scanResultListener) {
        recognizeVideoBitmapWithRecognizers(bitmap, orientation, new Rectangle(0.0f, 0.0f, 1.0f, 1.0f), scanResultListener, this.llIIIlllll);
    }

    public final void recognizeVideoBitmapWithRecognizers(Bitmap bitmap, Orientation orientation, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        recognizeVideoBitmapWithRecognizers(bitmap, orientation, new Rectangle(0.0f, 0.0f, 1.0f, 1.0f), scanResultListener, recognizerBundle);
    }

    public final void recognizeVideoImage(InputImage inputImage, ScanResultListener scanResultListener) {
        llIIlIlIIl(inputImage, true, scanResultListener, this.llIIIlllll);
    }

    public final void recognizeVideoImageWithRecognizers(InputImage inputImage, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        llIIlIlIIl(inputImage, true, scanResultListener, recognizerBundle);
    }

    public final void resetRecognitionState() {
        resetRecognitionState(true);
    }

    public void setMetadataCallbacks(MetadataCallbacks metadataCallbacks) {
        if (metadataCallbacks == null) {
            metadataCallbacks = new MetadataCallbacks();
        }
        this.llIIlIIlll = metadataCallbacks;
        this.lllIlIlIIl.setMetadataCallbacks(metadataCallbacks);
    }

    public synchronized void terminate() {
        State state = this.IllIIlIIII;
        State state2 = State.OFFLINE;
        if (state != state2) {
            this.lllIlIlIIl.getCancelDelegate().llIIlIlIIl(true);
            this.llIIlIlIIl.llIIlIlIIl();
            this.IllIIlIIII = state2;
            this.llIIlIlIIl = null;
            this.llIIIlllll = null;
            this.IlIllIlIIl = null;
            this.IllIIIllII = null;
            this.llIIlIIlll = new MetadataCallbacks();
            this.IllIIIIllI.llIIlIlIIl();
            this.IllIIIIllI = null;
            this.lllIIIlIlI = null;
            this.lllIlIlIIl.setMetadataCallbacks(this.llIIlIIlll);
        }
    }

    public final void recognizeBitmap(Bitmap bitmap, Orientation orientation, Rectangle rectangle, ScanResultListener scanResultListener) {
        recognizeBitmapWithRecognizers(bitmap, orientation, rectangle, scanResultListener, this.llIIIlllll);
    }

    public final synchronized void recognizeBitmapWithRecognizers(Bitmap bitmap, Orientation orientation, Rectangle rectangle, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        try {
            if (this.IllIIlIIII != State.READY) {
                throw new IllegalStateException("Cannot recognize image. RecognizerRunner not ready!");
            }
            if (scanResultListener == null) {
                throw new NullPointerException("Result listener cannot be null!");
            }
            if (rectangle == null) {
                throw new NullPointerException("Scan region cannot be null!");
            }
            if (orientation == null || orientation == Orientation.ORIENTATION_UNKNOWN) {
                throw new IllegalArgumentException("Bitmap orientation cannot be null nor unknown!");
            }
            if (!rectangle.isRelative()) {
                throw new IllegalArgumentException("Scanning region must be given in relative coordinates, i.e. following must hold true: x + width <= 1.f && y + height <= 1.f");
            }
            if (recognizerBundle != this.llIIIlllll) {
                if (recognizerBundle == null) {
                    recognizerBundle = new RecognizerBundle(new Recognizer[0]);
                }
                llIIlIlIIl(recognizerBundle);
            }
            RecognizerBundle recognizerBundle2 = recognizerBundle;
            this.IlIllIlIIl = scanResultListener;
            this.lllIlIlIIl.getCancelDelegate().llIIlIlIIl(false);
            this.llIIlIlIIl.IIlIIIllIl.set(false);
            this.lllIlIlIIl.setScanningRegion(rectangle);
            this.IllIIIIllI.llIIlIlIIl(this.llIIIlllll);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.llIIlIlIIl;
            long j = this.IIlIIIllIl;
            this.IIlIIIllIl = 1 + j;
            BitmapCameraFrame bitmapCameraFrame = new BitmapCameraFrame(bitmap, j, true);
            RectF rectF = rectangle.toRectF();
            bitmapCameraFrame.IllIIIllII = rectF;
            IlllllIIll.llIIlIlIIl(rectF);
            bitmapCameraFrame.lIlIIIIlIl = orientation;
            if (!bitmapCameraFrame.llIIlIlIIl(this.IllIIIIllI.llIIlIlIIl)) {
                bitmapCameraFrame.IlIllIlIIl();
                throw new RuntimeException("Failed to process given bitmap. See ADB log for more info.");
            }
            RecognitionProcessCallback recognitionProcessCallback = this.lllIlIlIIl;
            RecognitionLicenseAndErrorCallback recognitionLicenseAndErrorCallback = this.IlIllIlllI;
            nativeRecognizerWrapper.llIIlIlIIl(bitmapCameraFrame, recognizerBundle2, recognitionProcessCallback, recognitionLicenseAndErrorCallback, recognitionLicenseAndErrorCallback, true);
            this.IllIIlIIII = State.WORKING;
            this.lIIIIIllll = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void recognizeVideoBitmap(Bitmap bitmap, Orientation orientation, Rectangle rectangle, ScanResultListener scanResultListener) {
        recognizeVideoBitmapWithRecognizers(bitmap, orientation, rectangle, scanResultListener, this.llIIIlllll);
    }

    public final synchronized void recognizeVideoBitmapWithRecognizers(Bitmap bitmap, Orientation orientation, Rectangle rectangle, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        try {
            if (this.IllIIlIIII != State.READY) {
                throw new IllegalStateException("Cannot recognize image. RecognizerRunner not ready!");
            }
            if (scanResultListener == null) {
                throw new NullPointerException("Result listener cannot be null!");
            }
            if (rectangle == null) {
                throw new NullPointerException("Scan region cannot be null!");
            }
            if (orientation == null || orientation == Orientation.ORIENTATION_UNKNOWN) {
                throw new IllegalArgumentException("Bitmap orientation cannot be null nor unknown!");
            }
            if (!rectangle.isRelative()) {
                throw new IllegalArgumentException("Scanning region must be given in relative coordinates, i.e. following must hold true: x + width <= 1.f && y + height <= 1.f");
            }
            if (recognizerBundle != this.llIIIlllll) {
                if (recognizerBundle == null) {
                    recognizerBundle = new RecognizerBundle(new Recognizer[0]);
                }
                llIIlIlIIl(recognizerBundle);
            }
            RecognizerBundle recognizerBundle2 = recognizerBundle;
            this.IlIllIlIIl = scanResultListener;
            this.lllIlIlIIl.getCancelDelegate().llIIlIlIIl(false);
            this.llIIlIlIIl.IIlIIIllIl.set(false);
            this.lllIlIlIIl.setScanningRegion(rectangle);
            this.IllIIIIllI.llIIlIlIIl(this.llIIIlllll);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.llIIlIlIIl;
            long j = this.IIlIIIllIl;
            this.IIlIIIllIl = 1 + j;
            BitmapCameraFrame bitmapCameraFrame = new BitmapCameraFrame(bitmap, j, false);
            RectF rectF = rectangle.toRectF();
            bitmapCameraFrame.IllIIIllII = rectF;
            IlllllIIll.llIIlIlIIl(rectF);
            bitmapCameraFrame.lIlIIIIlIl = orientation;
            if (!bitmapCameraFrame.llIIlIlIIl(this.IllIIIIllI.llIIlIlIIl)) {
                bitmapCameraFrame.IlIllIlIIl();
                throw new RuntimeException("Failed to process given bitmap. See ADB log for more info.");
            }
            RecognitionProcessCallback recognitionProcessCallback = this.lllIlIlIIl;
            RecognitionLicenseAndErrorCallback recognitionLicenseAndErrorCallback = this.IlIllIlllI;
            nativeRecognizerWrapper.llIIlIlIIl(bitmapCameraFrame, recognizerBundle2, recognitionProcessCallback, recognitionLicenseAndErrorCallback, recognitionLicenseAndErrorCallback, true);
            this.IllIIlIIII = State.WORKING;
            this.lIIIIIllll = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void resetRecognitionState(boolean z) {
        if (this.llIIlIlIIl != null) {
            Log.d(this, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.llIIlIlIIl;
            llIlIlllll llililllll = nativeRecognizerWrapper.IllIIIIllI;
            if (llililllll != null) {
                llililllll.llIIlIlIIl(new lIIlIIIIlI(nativeRecognizerWrapper, z));
            } else {
                Log.wtf(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
    }

    private static void llIIlIlIIl(RecognizerBundle recognizerBundle) {
        Recognizer<Recognizer.Result>[] recognizers = recognizerBundle.getRecognizers();
        if (recognizers == null || recognizers.length == 0) {
            throw new NullPointerException("RecognizerRunner recognizer array inside RecognizerBundle cannot be null nor empty!");
        }
    }

    private void llIIlIlIIl(InputImage inputImage, boolean z, ScanResultListener scanResultListener, RecognizerBundle recognizerBundle) {
        if (this.IllIIlIIII != State.READY) {
            throw new IllegalStateException("Cannot recognize image. RecognizerRunner not ready!");
        }
        if (scanResultListener != null) {
            if (recognizerBundle != this.llIIIlllll) {
                if (recognizerBundle == null) {
                    recognizerBundle = new RecognizerBundle(new Recognizer[0]);
                }
                llIIlIlIIl(recognizerBundle);
            }
            RecognizerBundle recognizerBundle2 = recognizerBundle;
            this.IlIllIlIIl = scanResultListener;
            this.lllIlIlIIl.getCancelDelegate().llIIlIlIIl(false);
            this.llIIlIlIIl.IIlIIIllIl.set(false);
            Rect rectIlIllIlIIl = inputImage.IlIllIlIIl();
            this.lllIlIlIIl.setScanningRegion(new Rectangle(rectIlIllIlIIl.left / inputImage.IllIIIllII(), rectIlIllIlIIl.top / inputImage.llIIlIlIIl(), rectIlIllIlIIl.width() / inputImage.IllIIIllII(), rectIlIllIlIIl.height() / inputImage.llIIlIlIIl()));
            this.IllIIIIllI.llIIlIlIIl(this.llIIIlllll);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.llIIlIlIIl;
            if (inputImage.llIIIlllll != 0) {
                long j = this.IIlIIIllIl;
                this.IIlIIIllIl = 1 + j;
                ImageFrame imageFrame = new ImageFrame(inputImage, z, j);
                if (imageFrame.llIIlIlIIl(this.IllIIIIllI.llIIlIlIIl)) {
                    RecognitionProcessCallback recognitionProcessCallback = this.lllIlIlIIl;
                    RecognitionLicenseAndErrorCallback recognitionLicenseAndErrorCallback = this.IlIllIlllI;
                    nativeRecognizerWrapper.llIIlIlIIl(imageFrame, recognizerBundle2, recognitionProcessCallback, recognitionLicenseAndErrorCallback, recognitionLicenseAndErrorCallback, true);
                    this.IllIIlIIII = State.WORKING;
                    this.lIIIIIllll = z;
                    return;
                }
                imageFrame.IlIllIlIIl();
                throw new RuntimeException("Failed to process given image. See ADB log for more info.");
            }
            throw new IllegalStateException("Cannot recognize disposed image!");
        }
        throw new NullPointerException("Result listener cannot be null!");
    }

    static void llIIlIlIIl(RecognizerRunner recognizerRunner, RecognitionSuccessType recognitionSuccessType) {
        if (!recognizerRunner.lllIlIlIIl.getCancelDelegate().IlIllIlIIl) {
            synchronized (recognizerRunner) {
                try {
                    if (recognizerRunner.llIIlIlIIl != null) {
                        recognizerRunner.IllIIlIIII = State.READY;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = recognizerRunner.llIIlIlIIl;
        if (nativeRecognizerWrapper != null) {
            int i = recognizerRunner.lIIIIIllll ? 3 : 2;
            SignedPayload signedPayloadLlIIlIlIIl = nativeRecognizerWrapper.llIIlIlIIl(new lIllIIlIII(recognizerRunner.lllIIIlIlI, i));
            if (signedPayloadLlIIlIlIIl != null) {
                llIIllllII.llIIlIlIIl().llIIlIlIIl(i, recognitionSuccessType, signedPayloadLlIIlIlIIl);
            }
            recognizerRunner.IlIllIlIIl.onScanningDone(recognitionSuccessType);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = recognizerRunner.llIIlIlIIl;
            llIlIlllll llililllll = nativeRecognizerWrapper2.IllIIIIllI;
            if (llililllll != null) {
                llililllll.llIIlIlIIl(new IIIIlIlIII(nativeRecognizerWrapper2));
            } else {
                Log.wtf(nativeRecognizerWrapper2, "Processing thread is null! Unable to prepare for next recognition!", new Object[0]);
            }
        }
    }
}
