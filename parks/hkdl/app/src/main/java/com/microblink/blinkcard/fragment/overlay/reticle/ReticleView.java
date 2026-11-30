package com.microblink.blinkcard.fragment.overlay.reticle;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class ReticleView extends AppCompatImageView {
    private Drawable a;
    private Drawable b;
    private Drawable c;

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        HIDDEN,
        DEFAULT,
        SUCCESS,
        ERROR
    }

    public ReticleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(Drawable drawable) {
        animate().cancel();
        if (drawable == getDrawable()) {
            animate().alpha(1.0f).setDuration(0L).start();
        } else if (drawable == this.b) {
            animate().scaleX(0.0f).scaleY(0.0f).setDuration(200L).setListener(new c(this, drawable)).start();
        } else {
            animate().alpha(0.0f).setDuration(0L).setListener(new d(this, drawable)).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(Drawable drawable, Drawable drawable2, Drawable drawable3) {
        this.a = drawable;
        this.b = drawable2;
        this.c = drawable3;
        setImageDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setType(b bVar) {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            animate().cancel();
            animate().alpha(0.0f).setDuration(0L).start();
        } else if (i == 2) {
            c(this.a);
        } else if (i == 3) {
            c(this.b);
        } else {
            if (i != 4) {
                return;
            }
            c(this.c);
        }
    }

    public ReticleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
