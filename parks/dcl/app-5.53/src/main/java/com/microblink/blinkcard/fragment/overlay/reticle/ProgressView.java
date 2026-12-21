package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ProgressView extends View {
    private RectF IIlIIIllIl;
    private Runnable IlIllIlIIl;
    private Paint IllIIIIllI;
    private boolean IllIIIllII;
    private int lIlIIIIlIl;
    ProgressAnimator llIIIlllll;
    private Float llIIlIIlll;
    private final Handler llIIlIlIIl;

    public ProgressView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IlIllIlIIl() {
        if (this.llIIIlllll.IllIIIIllI() || !this.IllIIIllII) {
            return;
        }
        Runnable runnable = this.IlIllIlIIl;
        if (runnable != null) {
            this.llIIlIlIIl.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ProgressView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        };
        this.IlIllIlIIl = runnable2;
        this.llIIlIlIIl.postDelayed(runnable2, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IllIIIllII() {
        this.llIIlIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ProgressView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl();
            }
        });
    }

    @Override // android.view.View
    @SuppressLint({"CanvasSize"})
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.IIlIIIllIl == null) {
            this.IIlIIIllIl = new RectF((canvas.getWidth() / 2.0f) - this.llIIlIIlll.floatValue(), (canvas.getHeight() / 2.0f) - this.llIIlIIlll.floatValue(), this.llIIlIIlll.floatValue() + (canvas.getWidth() / 2.0f), this.llIIlIIlll.floatValue() + (canvas.getHeight() / 2.0f));
        }
        float fIllIIIllII = this.llIIIlllll.IllIIIllII();
        float fLlIIIlllll = this.llIIIlllll.llIIIlllll();
        this.IllIIIIllI.setAlpha(this.lIlIIIIlIl);
        canvas.drawArc(this.IIlIIIllIl, 0.0f, fLlIIIlllll * 360.0f, false, this.IllIIIIllI);
        this.IllIIIIllI.setAlpha(this.llIIIlllll.IlIllIlIIl() * 255);
        canvas.drawArc(this.IIlIIIllIl, fIllIIIllII * 360.0f, 45.0f, false, this.IllIIIIllI);
    }

    public void onConfigurationChanged() {
        this.IIlIIIllIl = null;
    }

    public void setAnimationEnabled(boolean z) {
        this.IllIIIllII = z;
        if (z && !this.llIIIlllll.IllIIIIllI()) {
            IllIIIllII();
        } else {
            if (this.IllIIIllII) {
                return;
            }
            this.llIIIlllll.llIIlIlIIl();
        }
    }

    public void setup(int i) {
        Paint paint = new Paint();
        this.IllIIIIllI = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.IllIIIIllI.setColor(i);
        this.IllIIIIllI.setAlpha(127);
        this.IllIIIIllI.setStrokeWidth(6.0f);
        this.IllIIIIllI.setAntiAlias(true);
        this.llIIlIIlll = Float.valueOf(getContext().getResources().getDimension(R.dimen.mb_inner_reticle_margin));
        this.lIlIIIIlIl = this.IllIIIIllI.getAlpha();
        ProgressAnimator progressAnimator = new ProgressAnimator(this);
        this.llIIIlllll = progressAnimator;
        progressAnimator.addListener(new AnimationEndListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ProgressView.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ProgressView.this.llIIIlllll.lIlIIIIlIl();
                ProgressView.this.IllIIIllII();
            }
        });
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl() {
        if (this.llIIIlllll.IllIIIIllI() || !this.IllIIIllII) {
            return;
        }
        this.llIIIlllll.llIIlIIlll();
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.llIIlIlIIl = new Handler(Looper.getMainLooper());
        this.IllIIIllII = true;
        this.IIlIIIllIl = null;
    }
}
