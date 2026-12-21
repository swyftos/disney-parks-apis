package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.Animator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ReticleView extends AppCompatImageView {
    private Drawable IlIllIlIIl;
    private Drawable IllIIIllII;
    private Drawable llIIlIlIIl;

    /* JADX INFO: renamed from: com.microblink.blinkcard.fragment.overlay.reticle.ReticleView$3, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] llIIlIlIIl;

        static {
            int[] iArr = new int[Type.values().length];
            llIIlIlIIl = iArr;
            try {
                iArr[Type.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                llIIlIlIIl[Type.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                llIIlIlIIl[Type.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                llIIlIlIIl[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: line */
    public enum Type {
        HIDDEN,
        DEFAULT,
        SUCCESS,
        ERROR
    }

    public ReticleView(Context context) {
        this(context, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void llIIlIlIIl(final Drawable drawable) {
        animate().cancel();
        if (drawable == getDrawable()) {
            animate().alpha(1.0f).setDuration(0L).start();
        } else if (drawable == this.IlIllIlIIl) {
            animate().scaleX(0.0f).scaleY(0.0f).setDuration(200L).setListener(new AnimationEndListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ReticleView.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ReticleView.this.setImageDrawable(drawable);
                    ReticleView.this.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new AnimationEndListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ReticleView.1.1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            ReticleView.this.animate().alpha(0.0f).setDuration(100L).setListener(null).start();
                        }
                    }).start();
                }
            }).start();
        } else {
            animate().alpha(0.0f).setDuration(0L).setListener(new AnimationEndListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ReticleView.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ReticleView.this.setImageDrawable(drawable);
                    ReticleView.this.animate().alpha(1.0f).setDuration(0L).setListener(null).start();
                }
            }).start();
        }
    }

    public void setColors(int i, int i2) {
        Drawable drawable = this.llIIlIlIIl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(i, mode);
        this.IllIIIllII.setColorFilter(i2, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3) {
        this.llIIlIlIIl = drawable;
        this.IlIllIlIIl = drawable2;
        this.IllIIIllII = drawable3;
        setImageDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setType(Type type) {
        int i = AnonymousClass3.llIIlIlIIl[type.ordinal()];
        if (i == 1) {
            animate().cancel();
            animate().alpha(0.0f).setDuration(0L).start();
        } else if (i == 2) {
            llIIlIlIIl(this.llIIlIlIIl);
        } else if (i == 3) {
            llIIlIlIIl(this.IlIllIlIIl);
        } else {
            if (i != 4) {
                return;
            }
            llIIlIlIIl(this.IllIIIllII);
        }
    }

    public ReticleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ReticleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
