package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f20886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f20887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20888c;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f20889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f20890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20892d;

        private c() {
        }

        public void a(float f10, float f11, boolean z10) {
            this.f20889a = f10;
            this.f20890b = f11;
            this.f20891c = z10;
            if (this.f20892d) {
                return;
            }
            this.f20892d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20892d = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20888c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f20888c = typedArrayObtainStyledAttributes.getInt(R$styleable.AspectRatioFrameLayout_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f20886a = new c();
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f20888c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f20887b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = f12 / f13;
        float f15 = (this.f20887b / f14) - 1.0f;
        if (Math.abs(f15) <= 0.01f) {
            this.f20886a.a(this.f20887b, f14, false);
            return;
        }
        int i12 = this.f20888c;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f20887b;
                } else if (i12 == 4) {
                    if (f15 > 0.0f) {
                        f10 = this.f20887b;
                    } else {
                        f11 = this.f20887b;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f20887b;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f15 > 0.0f) {
            f11 = this.f20887b;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f20887b;
            measuredWidth = (int) (f13 * f10);
        }
        this.f20886a.a(this.f20887b, f14, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f10) {
        if (this.f20887b != f10) {
            this.f20887b = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i10) {
        if (this.f20888c != i10) {
            this.f20888c = i10;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
    }
}
