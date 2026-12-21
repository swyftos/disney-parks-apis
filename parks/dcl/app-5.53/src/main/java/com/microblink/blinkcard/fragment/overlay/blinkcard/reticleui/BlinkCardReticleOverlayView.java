package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardProcessingStatus;
import com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView;
import com.microblink.blinkcard.fragment.overlay.components.TorchController;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView;
import com.microblink.blinkcard.fragment.overlay.components.snackbar.SnackbarManager;
import com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextManager;
import com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextStyler;
import com.microblink.blinkcard.fragment.overlay.reticle.InnerReticleView;
import com.microblink.blinkcard.fragment.overlay.reticle.ProgressView;
import com.microblink.blinkcard.fragment.overlay.reticle.ReticleView;
import com.microblink.blinkcard.fragment.overlay.reticle.RetryDialogStrings;
import com.microblink.blinkcard.fragment.overlay.reticle.StatusMessageMode;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.resources.Layouts;
import com.microblink.blinkcard.view.recognition.DetectionStatus;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class BlinkCardReticleOverlayView implements BlinkCardOverlayView {
    private ImageView IlIIlllIIl;
    private final int IlIllIlIIl;
    private final boolean IlIllIlllI;
    private final boolean IllIIIIllI;
    private BlinkCardReticleOverlayResources IllIIIllII;
    private final BlinkCardDialogOnboardingView IllIIlIIII;
    private StatusTextManager lIIIIIlIlI;
    private final boolean lIlIIIIlIl;
    private SnackbarManager lIllIIlIIl;
    private InnerReticleView lIlllIlIlI;
    protected BlinkCardReticleOverlayStrings llIIIlllll;
    private ReticleView llIIlIIIll;
    private ProgressView llIllIIlll;
    private final boolean lllIIIlIlI;
    private TextView lllIIlIIlI;
    private Activity lllIlIlIIl;
    private ImageView lllllIlIll;
    private final Handler llIIlIlIIl = new Handler(Looper.getMainLooper());
    protected BlinkCardReticleUiState llIIlIIlll = BlinkCardReticleUiState.SENSING;
    private long IIlIIIllIl = 0;
    private boolean lIIIIIllll = false;
    private CardAnimator IlIlllllII = CardAnimator.EMPTY;
    private boolean IlIIlIIIII = false;
    private View.OnClickListener IlllIIIllI = null;

    /* JADX INFO: renamed from: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$1, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IlIllIlIIl;
        static final /* synthetic */ int[] llIIlIlIIl;

        static {
            int[] iArr = new int[StatusMessageMode.values().length];
            IlIllIlIIl = iArr;
            try {
                iArr[StatusMessageMode.IMMEDIATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlIllIlIIl[StatusMessageMode.DELAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[DetectionStatus.values().length];
            llIIlIlIIl = iArr2;
            try {
                iArr2[DetectionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                llIIlIlIIl[DetectionStatus.FALLBACK_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                llIIlIlIIl[DetectionStatus.CAMERA_TOO_FAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                llIIlIlIIl[DetectionStatus.CAMERA_TOO_CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                llIIlIlIIl[DetectionStatus.DOCUMENT_PARTIALLY_VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                llIIlIlIIl[DetectionStatus.DOCUMENT_TOO_CLOSE_TO_CAMERA_EDGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                llIIlIlIIl[DetectionStatus.CAMERA_ANGLE_TOO_STEEP.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public BlinkCardReticleOverlayView(boolean z, boolean z2, boolean z3, boolean z4, BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings, int i) {
        this.IllIIIIllI = z;
        this.lIlIIIIlIl = z2;
        this.IlIllIlllI = z3;
        this.lllIIIlIlI = z4;
        this.llIIIlllll = blinkCardReticleOverlayStrings;
        this.IlIllIlIIl = i;
        if (z3 || z4) {
            this.IllIIlIIII = new BlinkCardDialogOnboardingView(z3, z4);
        } else {
            this.IllIIlIIII = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat IlIllIlIIl(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.systemBars());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = insets.top;
        marginLayoutParams.leftMargin = insets.left;
        marginLayoutParams.rightMargin = insets.right;
        view.setLayoutParams(marginLayoutParams);
        return WindowInsetsCompat.CONSUMED;
    }

    private static void IllIIIIllI(ViewGroup viewGroup) {
        if (viewGroup.findViewById(R.id.topBarFull) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewGroup.findViewById(R.id.topBarFull), new OnApplyWindowInsetsListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda0
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return BlinkCardReticleOverlayView.IlIllIlIIl(view, windowInsetsCompat);
                }
            });
        }
    }

    private void IllIIIllII(ViewGroup viewGroup) {
        this.lIllIIlIIl = new SnackbarManager((ViewSwitcher) viewGroup.findViewById(R.id.snackbarViewSwitcher), this.llIIIlllll.flashlightWarning, this.IllIIIllII.IllIIlIIII, new StatusTextStyler() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda9
            @Override // com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextStyler
            public final void applyStyle(TextView textView) {
                this.f$0.llIIlIlIIl(textView);
            }
        });
    }

    private void lIlIIIIlIl(ViewGroup viewGroup) {
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.defaultTorchButton);
        this.IlIIlllIIl = imageView;
        if (this.IllIIIIllI) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            this.IlIIlllIIl = null;
        }
    }

    private void llIIIlllll(ViewGroup viewGroup) {
        TextSwitcher textSwitcher = (TextSwitcher) viewGroup.findViewById(R.id.instructionsView);
        textSwitcher.setBackground(this.IllIIIllII.IlIllIlllI);
        StatusTextManager statusTextManager = new StatusTextManager(textSwitcher, new StatusTextStyler() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda2
            @Override // com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextStyler
            public final void applyStyle(TextView textView) {
                this.f$0.IlIllIlIIl(textView);
            }
        });
        this.lIIIIIlIlI = statusTextManager;
        statusTextManager.setShouldAnimate(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl() {
        if (this.IlIIlIIIII) {
            this.lllIIlIIlI.setOnClickListener(this.IlllIIIllI);
            animateAndShowManualEntryButton();
        }
    }

    public void animateAndShowManualEntryButton() {
        this.lllIIlIIlI.setTranslationY((int) this.lllIlIlIIl.getResources().getDimension(R.dimen.mb_margin_bottom_manual_entry_btn));
        this.lllIIlIIlI.animate().setInterpolator(new OvershootInterpolator()).translationY(0.0f).setDuration(500L);
        this.lllIIlIIlI.setVisibility(0);
    }

    /* JADX INFO: renamed from: changeState, reason: merged with bridge method [inline-methods] */
    public void llIIlIlIIl(final BlinkCardReticleUiState blinkCardReticleUiState, final String str) {
        this.IIlIIIllIl = System.currentTimeMillis();
        final BlinkCardReticleUiState blinkCardReticleUiState2 = this.llIIlIIlll;
        this.llIIlIIlll = blinkCardReticleUiState;
        this.llIIlIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(blinkCardReticleUiState2, blinkCardReticleUiState, str);
            }
        });
    }

    public void changeStateIfRequired(BlinkCardReticleUiState blinkCardReticleUiState, String str) {
        BlinkCardReticleUiState blinkCardReticleUiState2;
        BlinkCardReticleUiState blinkCardReticleUiState3 = this.llIIlIIlll;
        if (blinkCardReticleUiState3 == blinkCardReticleUiState) {
            this.IIlIIIllIl = System.currentTimeMillis();
            return;
        }
        if (blinkCardReticleUiState != BlinkCardReticleUiState.ERROR_DIALOG) {
            BlinkCardReticleUiState blinkCardReticleUiState4 = BlinkCardReticleUiState.SUCCESS;
            if (blinkCardReticleUiState3 == blinkCardReticleUiState4) {
                return;
            }
            if (blinkCardReticleUiState != blinkCardReticleUiState4 && ((!blinkCardReticleUiState3.isDetectionError || blinkCardReticleUiState3 == BlinkCardReticleUiState.DOCUMENT_NOT_IN_HAND || blinkCardReticleUiState != BlinkCardReticleUiState.PROCESSING) && ((blinkCardReticleUiState3 != (blinkCardReticleUiState2 = BlinkCardReticleUiState.PROCESSING) || blinkCardReticleUiState != BlinkCardReticleUiState.DOCUMENT_NOT_IN_HAND) && ((blinkCardReticleUiState3 != blinkCardReticleUiState2 || !blinkCardReticleUiState.isProcessingError) && System.currentTimeMillis() - this.IIlIIIllIl < this.llIIlIIlll.minDurationMs)))) {
                return;
            }
        }
        llIIlIlIIl(blinkCardReticleUiState, str);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void cleanup() {
        this.llIIlIIIll.clearAnimation();
        this.lIlllIlIlI.setAnimationEnabled(false);
        this.llIllIIlll.setAnimationEnabled(false);
        this.llIIlIlIIl.removeCallbacksAndMessages(null);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public ViewGroup createLayout(Activity activity, RecognizerRunnerView recognizerRunnerView) {
        BlinkCardDialogOnboardingView blinkCardDialogOnboardingView;
        this.lllIlIlIIl = activity;
        if (this.llIIIlllll == null) {
            this.llIIIlllll = BlinkCardReticleOverlayStrings.llIIlIlIIl(activity);
        }
        this.IllIIIllII = new BlinkCardReticleOverlayResources(activity, this.IlIllIlIIl);
        ViewGroup viewGroup = (ViewGroup) activity.getLayoutInflater().inflate(Layouts.llIIIlllll, (ViewGroup) recognizerRunnerView, false);
        ReticleView reticleView = (ReticleView) viewGroup.findViewById(R.id.reticleView);
        this.llIIlIIIll = reticleView;
        BlinkCardReticleOverlayResources blinkCardReticleOverlayResources = this.IllIIIllII;
        reticleView.setDrawables(blinkCardReticleOverlayResources.IllIIIllII, blinkCardReticleOverlayResources.llIIIlllll, blinkCardReticleOverlayResources.IllIIIIllI);
        ProgressView progressView = (ProgressView) viewGroup.findViewById(R.id.progressView);
        this.llIllIIlll = progressView;
        progressView.setup(this.IllIIIllII.IlIIlllIIl);
        this.lllllIlIll = (ImageView) viewGroup.findViewById(R.id.cardAnimationView);
        InnerReticleView innerReticleView = (InnerReticleView) viewGroup.findViewById(R.id.innerReticleView);
        this.lIlllIlIlI = innerReticleView;
        innerReticleView.setup(this.IllIIIllII.IlIIlllIIl);
        IlIllIlIIl(viewGroup);
        llIIIlllll(viewGroup);
        llIIlIlIIl(viewGroup, activity);
        lIlIIIIlIl(viewGroup);
        llIIlIlIIl(viewGroup);
        IllIIIllII(viewGroup);
        IllIIIIllI(viewGroup);
        if ((this.lllIIIlIlI || this.IlIllIlllI) && (blinkCardDialogOnboardingView = this.IllIIlIIII) != null) {
            blinkCardDialogOnboardingView.setupOnboarding(viewGroup, (AppCompatActivity) activity, this.IllIIIllII, this.llIIIlllll);
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.manual_entry);
        this.lllIIlIIlI = textView;
        textView.setText(this.llIIIlllll.manualEntry);
        this.llIIlIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        });
        recognizerRunnerView.addChildView(viewGroup, false);
        return viewGroup;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public TorchController createTorchController(RecognizerRunnerView recognizerRunnerView) {
        TorchController torchController = new TorchController();
        ImageView imageView = this.IlIIlllIIl;
        BlinkCardReticleOverlayResources blinkCardReticleOverlayResources = this.IllIIIllII;
        torchController.setup(imageView, recognizerRunnerView, blinkCardReticleOverlayResources.llIIlIIlll, blinkCardReticleOverlayResources.lIlIIIIlIl);
        return torchController;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void disableManualEntryButton() {
        this.lllIIlIIlI.setVisibility(8);
        this.IlIIlIIIII = false;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void enableManualEntryButton(final View.OnClickListener onClickListener) {
        if (this.lllIIlIIlI.getVisibility() == 0) {
            return;
        }
        this.IlIIlIIIII = true;
        animateAndShowManualEntryButton();
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.llIIlIlIIl(onClickListener, view);
            }
        };
        this.lllIIlIIlI.setOnClickListener(onClickListener2);
        this.IlllIIIllI = onClickListener2;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public OnboardingView getOnboardingView() {
        return this.IllIIlIIII;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public RetryDialogStrings getRecognitionTimeoutDialogStrings() {
        BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings = this.llIIIlllll;
        return new RetryDialogStrings(blinkCardReticleOverlayStrings.recognitionTimeoutTitle, blinkCardReticleOverlayStrings.recognitionTimeoutMessage, blinkCardReticleOverlayStrings.retryButton);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onCardDetectionUpdate(DetectionStatus detectionStatus) {
        BlinkCardReticleUiState blinkCardReticleUiState = BlinkCardReticleUiState.SENSING;
        String str = this.lIIIIIllll ? this.llIIIlllll.backSideInstructions : this.llIIIlllll.frontSideInstructions;
        switch (AnonymousClass1.llIIlIlIIl[detectionStatus.ordinal()]) {
            case 1:
            case 2:
                blinkCardReticleUiState = BlinkCardReticleUiState.PROCESSING;
                break;
            case 3:
                blinkCardReticleUiState = BlinkCardReticleUiState.CAMERA_TOO_HIGH;
                str = this.llIIIlllll.errorMoveCloser;
                break;
            case 4:
            case 5:
                blinkCardReticleUiState = BlinkCardReticleUiState.CAMERA_TOO_CLOSE;
                str = this.llIIIlllll.errorMoveFarther;
                break;
            case 6:
                blinkCardReticleUiState = BlinkCardReticleUiState.DOCUMENT_TOO_CLOSE_TO_EDGE;
                str = this.llIIIlllll.errorCardTooCloseToEdge;
                break;
            case 7:
                blinkCardReticleUiState = BlinkCardReticleUiState.CAMERA_ANGLE_TOO_STEEP;
                str = this.llIIIlllll.errorCameraAngleTooSteep;
                break;
        }
        Pair pair = new Pair(blinkCardReticleUiState, str);
        changeStateIfRequired((BlinkCardReticleUiState) pair.first, (String) pair.second);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onConfigurationChanged(int i) {
        this.lIlllIlIlI.onConfigurationChanged();
        this.llIllIIlll.onConfigurationChanged();
        BlinkCardDialogOnboardingView blinkCardDialogOnboardingView = this.IllIIlIIII;
        if (blinkCardDialogOnboardingView != null) {
            blinkCardDialogOnboardingView.onConfigurationChanged();
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onErrorDialogShown() {
        BlinkCardReticleUiState blinkCardReticleUiState = this.llIIlIIlll;
        BlinkCardReticleUiState blinkCardReticleUiState2 = BlinkCardReticleUiState.ERROR_DIALOG;
        if (blinkCardReticleUiState != blinkCardReticleUiState2) {
            llIIlIlIIl(blinkCardReticleUiState2, "");
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onFirstSideScanStarted() {
        this.lIIIIIllll = false;
        llIIlIlIIl(BlinkCardReticleUiState.SENSING, this.llIIIlllll.frontSideInstructions);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onFrameProcessingStatus(BlinkCardProcessingStatus blinkCardProcessingStatus) {
        if (blinkCardProcessingStatus == BlinkCardProcessingStatus.FieldIdentificationFailed) {
            llIIlIlIIl(BlinkCardReticleUiState.DOCUMENT_NOT_FULLY_VISIBLE, this.llIIIlllll.errorCardNotFullyVisible);
        } else if (blinkCardProcessingStatus == BlinkCardProcessingStatus.ScanningWrongSide) {
            llIIlIlIIl(BlinkCardReticleUiState.SCANNING_WRONG_SIDE, this.llIIIlllll.errorScanningWrongSide);
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public long onScanSuccess() {
        BlinkCardReticleUiState blinkCardReticleUiState = this.llIIlIIlll;
        BlinkCardReticleUiState blinkCardReticleUiState2 = BlinkCardReticleUiState.SUCCESS;
        if (blinkCardReticleUiState == blinkCardReticleUiState2) {
            return 0L;
        }
        llIIlIlIIl(blinkCardReticleUiState2, "");
        return blinkCardReticleUiState2.minDurationMs;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onSecondSideScanStarted() {
        this.lIIIIIllll = true;
        BlinkCardReticleUiState blinkCardReticleUiState = this.llIIlIIlll;
        BlinkCardReticleUiState blinkCardReticleUiState2 = BlinkCardReticleUiState.FLIP_CARD;
        if (blinkCardReticleUiState == blinkCardReticleUiState2) {
            return;
        }
        BlinkCardReticleUiState blinkCardReticleUiState3 = BlinkCardReticleUiState.SUCCESS;
        llIIlIlIIl(blinkCardReticleUiState3, "");
        llIIlIlIIl(blinkCardReticleUiState2, this.llIIIlllll.flipCardInstructions, blinkCardReticleUiState3.minDurationMs);
        BlinkCardReticleUiState blinkCardReticleUiState4 = BlinkCardReticleUiState.AFTER_CARD_FLIP;
        llIIlIlIIl(blinkCardReticleUiState4, "", blinkCardReticleUiState2.minDurationMs + blinkCardReticleUiState3.minDurationMs);
        llIIlIlIIl(blinkCardReticleUiState4, this.llIIIlllll.backSideInstructions, blinkCardReticleUiState2.minDurationMs + blinkCardReticleUiState3.minDurationMs + 350);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.BlinkCardOverlayView
    public void onTorchStateChanged(boolean z) {
        if (this.lIlIIIIlIl) {
            if (z) {
                this.lIllIIlIIl.showSnackbar();
            } else {
                this.lIllIIlIIl.hideSnackbar();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(TextView textView) {
        textView.setLineSpacing(4.0f, 1.0f);
        textView.setTextAppearance(textView.getContext(), this.IllIIIllII.lIIIIIlIlI);
    }

    private void llIIlIlIIl(final ViewGroup viewGroup) {
        if (!this.lllIIIlIlI || this.IllIIlIIII == null) {
            return;
        }
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.blinkcardHelpButton);
        imageButton.setImageDrawable(this.IllIIIllII.IlIIIIIlll);
        imageButton.setVisibility(0);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.llIIlIlIIl(view);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(imageButton, new OnApplyWindowInsetsListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda6
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return BlinkCardReticleOverlayView.llIIlIlIIl(view, windowInsetsCompat);
            }
        });
        if (viewGroup.findViewById(R.id.onboardingTooltip) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewGroup.findViewById(R.id.onboardingTooltip), new OnApplyWindowInsetsListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda7
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return BlinkCardReticleOverlayView.llIIlIlIIl(viewGroup, view, windowInsetsCompat);
                }
            });
        }
    }

    private static void IlIllIlIIl(ViewGroup viewGroup) {
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.poweredByMicroblinkView);
        if (RightsManager.llIIIlllll() && RightsManager.llIIlIlIIl(Right.ALLOW_REMOVE_PRODUCTION_OVERLAY)) {
            return;
        }
        imageView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IlIllIlIIl(TextView textView) {
        textView.setLineSpacing(4.0f, 1.0f);
        textView.setTextAppearance(textView.getContext(), this.IllIIIllII.lllIlIlIIl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(View view) {
        this.IllIIlIIII.showOnboarding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat llIIlIlIIl(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.bottomMargin = insets.bottom;
        marginLayoutParams.rightMargin = insets.right;
        marginLayoutParams.leftMargin = insets.left;
        view.setLayoutParams(marginLayoutParams);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat llIIlIlIIl(View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        marginLayoutParams.rightMargin = insets.right + ((int) view.getContext().getResources().getDimension(R.dimen.mb_reticle_overlay_onboarding_tooltip_margin_end));
        marginLayoutParams.leftMargin = insets.left + ((int) view.getContext().getResources().getDimension(R.dimen.mb_reticle_overlay_onboarding_tooltip_margin_end));
        view2.setLayoutParams(marginLayoutParams);
        return WindowInsetsCompat.CONSUMED;
    }

    private void llIIlIlIIl(ViewGroup viewGroup, final Activity activity) {
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.defaultBackButton);
        if (!this.IllIIIIllI) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setImageDrawable(this.IllIIIllII.IIlIIIllIl);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                activity.onBackPressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(View.OnClickListener onClickListener, View view) {
        if (this.lIllIIlIIl.isSnackbarShown()) {
            return;
        }
        onClickListener.onClick(view);
    }

    private void llIIlIlIIl(final BlinkCardReticleUiState blinkCardReticleUiState, final String str, long j) {
        this.llIIlIlIIl.postDelayed(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(blinkCardReticleUiState, str);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void llIIlIlIIl(BlinkCardReticleUiState blinkCardReticleUiState, BlinkCardReticleUiState blinkCardReticleUiState2, String str) {
        this.IlIlllllII.cancel();
        if (this.llIIlIIlll.shouldShowProgress) {
            this.llIllIIlll.setVisibility(0);
        } else {
            this.llIllIIlll.setVisibility(8);
        }
        if (this.llIIlIIlll.shouldShowInnerReticle) {
            this.lIlllIlIlI.setVisibility(0);
        } else {
            this.lIlllIlIlI.setVisibility(8);
        }
        this.llIIlIIIll.setType(blinkCardReticleUiState2.reticleType);
        if (blinkCardReticleUiState.isDetectionError) {
            int i = AnonymousClass1.IlIllIlIIl[this.llIIlIIlll.llIIlIlIIl.hurried().ordinal()];
            if (i == 1) {
                this.lIIIIIlIlI.updateStatusImmediately(str);
            } else if (i == 2) {
                this.lIIIIIlIlI.updateStatus(str);
            }
        } else {
            int i2 = AnonymousClass1.IlIllIlIIl[this.llIIlIIlll.llIIlIlIIl.ordinal()];
            if (i2 == 1) {
                this.lIIIIIlIlI.updateStatusImmediately(str);
            } else if (i2 == 2) {
                this.lIIIIIlIlI.updateStatus(str);
            }
        }
        CardAnimator cardAnimator = this.llIIlIIlll.cardAnimator;
        this.IlIlllllII = cardAnimator;
        cardAnimator.start(this.lllllIlIll, this.IllIIIllII);
        this.lIlllIlIlI.setAnimationEnabled(this.llIIlIIlll.shouldShowInnerReticle);
        this.llIllIIlll.setAnimationEnabled(this.llIIlIIlll.shouldShowProgress);
    }
}
