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
import p261u.O;
import p261u.n0;

/* JADX INFO: compiled from: PreviewTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final PreviewView.d f17100i = PreviewView.d.FILL_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Size f17101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f17102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f17104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PreviewView.d f17108h = f17100i;

    /* JADX INFO: compiled from: PreviewTransformation.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17109a;

        static {
            int[] iArr = new int[PreviewView.d.values().length];
            f17109a = iArr;
            try {
                iArr[PreviewView.d.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17109a[PreviewView.d.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17109a[PreviewView.d.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17109a[PreviewView.d.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17109a[PreviewView.d.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17109a[PreviewView.d.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    e() {
    }

    private static RectF b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    private int e() {
        return !this.f17107g ? this.f17103c : -p313y.c.b(this.f17105e);
    }

    private Size f() {
        return p313y.q.i(this.f17103c) ? new Size(this.f17102b.height(), this.f17102b.width()) : new Size(this.f17102b.width(), this.f17102b.height());
    }

    private RectF l(Size size, int i10) {
        p146l0.h.i(m());
        Matrix matrixJ = j(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.f17101a.getWidth(), this.f17101a.getHeight());
        matrixJ.mapRect(rectF);
        return rectF;
    }

    private boolean m() {
        return (this.f17102b == null || this.f17101a == null || !(!this.f17107g || this.f17105e != -1)) ? false : true;
    }

    private static void p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.d dVar) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f17109a[dVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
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

    Bitmap a(Bitmap bitmap, Size size, int i10) {
        if (!m()) {
            return bitmap;
        }
        Matrix matrixK = k();
        RectF rectFL = l(size, i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixK);
        matrix.postScale(rectFL.width() / this.f17101a.getWidth(), rectFL.height() / this.f17101a.getHeight());
        matrix.postTranslate(rectFL.left, rectFL.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    Matrix c(Size size, int i10, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    RectF d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeF = f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.f17108h);
        matrix.mapRect(rectF2);
        return i10 == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    PreviewView.d g() {
        return this.f17108h;
    }

    Matrix h(Size size, int i10) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f17104d);
        matrix.postConcat(j(size, i10));
        return matrix;
    }

    Rect i() {
        return this.f17102b;
    }

    Matrix j(Size size, int i10) {
        p146l0.h.i(m());
        Matrix matrixD = p313y.q.d(new RectF(this.f17102b), n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : d(size, i10), this.f17103c);
        if (this.f17106f && this.f17107g) {
            if (p313y.q.i(this.f17103c)) {
                matrixD.preScale(1.0f, -1.0f, this.f17102b.centerX(), this.f17102b.centerY());
                return matrixD;
            }
            matrixD.preScale(-1.0f, 1.0f, this.f17102b.centerX(), this.f17102b.centerY());
        }
        return matrixD;
    }

    Matrix k() {
        p146l0.h.i(m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f17101a.getWidth(), this.f17101a.getHeight());
        return p313y.q.d(rectF, rectF, e());
    }

    boolean n(Size size) {
        return p313y.q.k(size, true, f(), false);
    }

    void o(int i10, int i11) {
        if (this.f17107g) {
            this.f17103c = i10;
            this.f17105e = i11;
        }
    }

    void q(PreviewView.d dVar) {
        this.f17108h = dVar;
    }

    void r(n0.h hVar, Size size, boolean z10) {
        O.a("PreviewTransform", "Transformation info set: " + hVar + " " + size + " " + z10);
        this.f17102b = hVar.a();
        this.f17103c = hVar.b();
        this.f17105e = hVar.d();
        this.f17101a = size;
        this.f17106f = z10;
        this.f17107g = hVar.e();
        this.f17104d = hVar.c();
    }

    void s(Size size, int i10, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            O.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z10 = false;
                boolean z11 = (!this.f17107g || display == null || display.getRotation() == this.f17105e) ? false : true;
                if (!this.f17107g && e() != 0) {
                    z10 = true;
                }
                if (z11 || z10) {
                    O.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFL = l(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFL.width() / this.f17101a.getWidth());
            view.setScaleY(rectFL.height() / this.f17101a.getHeight());
            view.setTranslationX(rectFL.left - view.getLeft());
            view.setTranslationY(rectFL.top - view.getTop());
        }
    }
}
