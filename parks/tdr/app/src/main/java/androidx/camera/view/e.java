package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import p098u.O;
import p098u.n0;

/* JADX INFO: compiled from: PreviewTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final PreviewView.d f7748i = PreviewView.d.FILL_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Size f7749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f7750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f7752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PreviewView.d f7756h = f7748i;

    /* JADX INFO: compiled from: PreviewTransformation.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7757a;

        static {
            int[] iArr = new int[PreviewView.d.values().length];
            f7757a = iArr;
            try {
                iArr[PreviewView.d.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7757a[PreviewView.d.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7757a[PreviewView.d.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7757a[PreviewView.d.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7757a[PreviewView.d.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7757a[PreviewView.d.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    e() {
    }

    private static RectF b(RectF rectF, float f5) {
        float f6 = f5 + f5;
        return new RectF(f6 - rectF.right, rectF.top, f6 - rectF.left, rectF.bottom);
    }

    private int e() {
        return !this.f7755g ? this.f7751c : -p117y.c.b(this.f7753e);
    }

    private Size f() {
        return p117y.q.i(this.f7751c) ? new Size(this.f7750b.height(), this.f7750b.width()) : new Size(this.f7750b.width(), this.f7750b.height());
    }

    private RectF l(Size size, int i5) {
        p062m0.h.i(m());
        Matrix matrixJ = j(size, i5);
        RectF rectF = new RectF(0.0f, 0.0f, this.f7749a.getWidth(), this.f7749a.getHeight());
        matrixJ.mapRect(rectF);
        return rectF;
    }

    private boolean m() {
        return (this.f7750b == null || this.f7749a == null || !(!this.f7755g || this.f7753e != -1)) ? false : true;
    }

    private static void p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.d dVar) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f7757a[dVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                O.c("PreviewTransform", "Unexpected crop rect: " + dVar);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (dVar == PreviewView.d.FIT_CENTER || dVar == PreviewView.d.FIT_START || dVar == PreviewView.d.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    Bitmap a(Bitmap bitmap, Size size, int i5) {
        if (!m()) {
            return bitmap;
        }
        Matrix matrixK = k();
        RectF rectFL = l(size, i5);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixK);
        matrix.postScale(rectFL.width() / this.f7749a.getWidth(), rectFL.height() / this.f7749a.getHeight());
        matrix.postTranslate(rectFL.left, rectFL.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    Matrix c(Size size, int i5, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i5).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    RectF d(Size size, int i5) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeF = f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.f7756h);
        matrix.mapRect(rectF2);
        return i5 == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    PreviewView.d g() {
        return this.f7756h;
    }

    Matrix h(Size size, int i5) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f7752d);
        matrix.postConcat(j(size, i5));
        return matrix;
    }

    Rect i() {
        return this.f7750b;
    }

    Matrix j(Size size, int i5) {
        p062m0.h.i(m());
        Matrix matrixD = p117y.q.d(new RectF(this.f7750b), n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : d(size, i5), this.f7751c);
        if (this.f7754f && this.f7755g) {
            if (p117y.q.i(this.f7751c)) {
                matrixD.preScale(1.0f, -1.0f, this.f7750b.centerX(), this.f7750b.centerY());
                return matrixD;
            }
            matrixD.preScale(-1.0f, 1.0f, this.f7750b.centerX(), this.f7750b.centerY());
        }
        return matrixD;
    }

    Matrix k() {
        p062m0.h.i(m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f7749a.getWidth(), this.f7749a.getHeight());
        return p117y.q.d(rectF, rectF, e());
    }

    boolean n(Size size) {
        return p117y.q.k(size, true, f(), false);
    }

    void o(int i5, int i6) {
        if (this.f7755g) {
            this.f7751c = i5;
            this.f7753e = i6;
        }
    }

    void q(PreviewView.d dVar) {
        this.f7756h = dVar;
    }

    void r(n0.h hVar, Size size, boolean z4) {
        O.a("PreviewTransform", "Transformation info set: " + hVar + " " + size + " " + z4);
        this.f7750b = hVar.a();
        this.f7751c = hVar.b();
        this.f7753e = hVar.d();
        this.f7749a = size;
        this.f7754f = z4;
        this.f7755g = hVar.e();
        this.f7752d = hVar.c();
    }

    void s(Size size, int i5, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            O.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z4 = false;
                boolean z5 = (!this.f7755g || display == null || display.getRotation() == this.f7753e) ? false : true;
                if (!this.f7755g && e() != 0) {
                    z4 = true;
                }
                if (z5 || z4) {
                    O.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFL = l(size, i5);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFL.width() / this.f7749a.getWidth());
            view.setScaleY(rectFL.height() / this.f7749a.getHeight());
            view.setTranslationX(rectFL.left - view.getLeft());
            view.setTranslationY(rectFL.top - view.getTop());
        }
    }
}
