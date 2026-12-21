package com.microblink.blinkcard.fragment.overlay.components;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.microblink.blinkcard.fragment.overlay.verification.OverlayTorchStateListener;
import com.microblink.blinkcard.hardware.SuccessCallback;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class TorchController {
    private RecognizerRunnerView IlIllIlIIl;
    private boolean IllIIIIllI;
    private Drawable IllIIIllII;
    private OverlayTorchStateListener lIlIIIIlIl;
    private Drawable llIIIlllll;
    private ImageView llIIlIlIIl;

    /* JADX INFO: renamed from: com.microblink.blinkcard.fragment.overlay.components.TorchController$2, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TorchController torchController = TorchController.this;
            torchController.updateTorchState(!torchController.IllIIIIllI);
        }
    }

    /* JADX INFO: renamed from: com.microblink.blinkcard.fragment.overlay.components.TorchController$3, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TorchController.this.IllIIIIllI) {
                TorchController.this.llIIlIlIIl.setImageDrawable(TorchController.this.llIIIlllll);
            } else {
                TorchController.this.llIIlIlIIl.setImageDrawable(TorchController.this.IllIIIllII);
            }
            TorchController.this.llIIlIlIIl.requestLayout();
        }
    }

    static void IlIllIlIIl(TorchController torchController) {
        ImageView imageView = torchController.llIIlIlIIl;
        if (imageView == null) {
            return;
        }
        imageView.post(torchController.new AnonymousClass3());
    }

    public void onTorchSupportStatusAvailable() {
        RecognizerRunnerView recognizerRunnerView = this.IlIllIlIIl;
        if (recognizerRunnerView == null) {
            return;
        }
        boolean z = this.IllIIIIllI;
        this.IllIIIIllI = false;
        boolean zIsCameraTorchSupported = recognizerRunnerView.isCameraTorchSupported();
        ImageView imageView = this.llIIlIlIIl;
        if (imageView != null) {
            if (zIsCameraTorchSupported) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        if (zIsCameraTorchSupported) {
            ImageView imageView2 = this.llIIlIlIIl;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new AnonymousClass2());
            }
            ImageView imageView3 = this.llIIlIlIIl;
            if (imageView3 != null) {
                imageView3.post(new AnonymousClass3());
            }
        }
        OverlayTorchStateListener overlayTorchStateListener = this.lIlIIIIlIl;
        if (overlayTorchStateListener != null) {
            overlayTorchStateListener.onTorchStateInitialised(zIsCameraTorchSupported);
            if (z) {
                this.lIlIIIIlIl.onTorchStateChanged(this.IllIIIIllI);
            }
        }
    }

    public void setTorchStateListener(OverlayTorchStateListener overlayTorchStateListener) {
        this.lIlIIIIlIl = overlayTorchStateListener;
    }

    public void setup(RecognizerRunnerView recognizerRunnerView) {
        setup(null, recognizerRunnerView);
    }

    public void toggleTorchState() {
        updateTorchState(!this.IllIIIIllI);
    }

    public void updateTorchState(final boolean z) {
        RecognizerRunnerView recognizerRunnerView = this.IlIllIlIIl;
        if (recognizerRunnerView == null) {
            return;
        }
        recognizerRunnerView.setTorchState(z, new SuccessCallback() { // from class: com.microblink.blinkcard.fragment.overlay.components.TorchController.1
            @Override // com.microblink.blinkcard.hardware.SuccessCallback
            public void onOperationDone(boolean z2) {
                Log.d(this, "Setting torch to {}. Success: {}", Boolean.valueOf(z), Boolean.valueOf(z2));
                if (z2) {
                    TorchController.this.IllIIIIllI = z;
                    TorchController.IlIllIlIIl(TorchController.this);
                    if (TorchController.this.lIlIIIIlIl != null) {
                        TorchController.this.lIlIIIIlIl.onTorchStateChanged(TorchController.this.IllIIIIllI);
                    }
                }
            }
        });
    }

    public void setup(ImageView imageView, RecognizerRunnerView recognizerRunnerView) {
        if (imageView == null) {
            setup(null, recognizerRunnerView, null, null);
        } else {
            Context context = imageView.getContext();
            setup(imageView, recognizerRunnerView, ContextCompat.getDrawable(context, R.drawable.mb_ic_flash_off), ContextCompat.getDrawable(context, R.drawable.mb_ic_flash_on));
        }
    }

    public void setup(ImageView imageView, RecognizerRunnerView recognizerRunnerView, Drawable drawable, Drawable drawable2) {
        if (recognizerRunnerView == null) {
            return;
        }
        this.llIIlIlIIl = imageView;
        this.IlIllIlIIl = recognizerRunnerView;
        this.IllIIIllII = drawable;
        this.llIIIlllll = drawable2;
        boolean zIsCameraTorchSupported = recognizerRunnerView.isCameraTorchSupported();
        ImageView imageView2 = this.llIIlIlIIl;
        if (imageView2 != null) {
            if (zIsCameraTorchSupported) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
        if (zIsCameraTorchSupported) {
            ImageView imageView3 = this.llIIlIlIIl;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new AnonymousClass2());
            }
        } else {
            this.IllIIIIllI = false;
        }
        ImageView imageView4 = this.llIIlIlIIl;
        if (imageView4 == null) {
            return;
        }
        imageView4.post(new AnonymousClass3());
    }
}
