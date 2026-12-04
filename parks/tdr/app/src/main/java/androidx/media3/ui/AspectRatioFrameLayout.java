package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f11535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11536c;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f11537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f11538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11540d;

        private c() {
        }

        public void a(float f5, float f6, boolean z4) {
            this.f11537a = f5;
            this.f11538b = f6;
            this.f11539c = z4;
            if (this.f11540d) {
                return;
            }
            this.f11540d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11540d = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11536c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f11536c = typedArrayObtainStyledAttributes.getInt(R$styleable.AspectRatioFrameLayout_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f11534a = new c();
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f11536c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        float f5;
        float f6;
        super.onMeasure(i5, i6);
        if (this.f11535b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f7 = measuredWidth;
        float f8 = measuredHeight;
        float f9 = f7 / f8;
        float f10 = (this.f11535b / f9) - 1.0f;
        if (Math.abs(f10) <= 0.01f) {
            this.f11534a.a(this.f11535b, f9, false);
            return;
        }
        int i7 = this.f11536c;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 == 2) {
                    f5 = this.f11535b;
                } else if (i7 == 4) {
                    if (f10 > 0.0f) {
                        f5 = this.f11535b;
                    } else {
                        f6 = this.f11535b;
                    }
                }
                measuredWidth = (int) (f8 * f5);
            } else {
                f6 = this.f11535b;
            }
            measuredHeight = (int) (f7 / f6);
        } else if (f10 > 0.0f) {
            f6 = this.f11535b;
            measuredHeight = (int) (f7 / f6);
        } else {
            f5 = this.f11535b;
            measuredWidth = (int) (f8 * f5);
        }
        this.f11534a.a(this.f11535b, f9, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f5) {
        if (this.f11535b != f5) {
            this.f11535b = f5;
            requestLayout();
        }
    }

    public void setResizeMode(int i5) {
        if (this.f11536c != i5) {
            this.f11536c = i5;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
    }
}
