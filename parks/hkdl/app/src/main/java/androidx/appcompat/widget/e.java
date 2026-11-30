package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1804b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f1805c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y f1806a;

    class a implements y.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1807a = {i.e.R, i.e.P, i.e.f16808a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1808b = {i.e.f16822o, i.e.B, i.e.f16827t, i.e.f16823p, i.e.f16824q, i.e.f16826s, i.e.f16825r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1809c = {i.e.O, i.e.Q, i.e.f16818k, i.e.K, i.e.L, i.e.M, i.e.N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1810d = {i.e.f16830w, i.e.f16816i, i.e.f16829v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1811e = {i.e.J, i.e.S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1812f = {i.e.f16810c, i.e.f16814g, i.e.f16811d, i.e.f16815h};

        a() {
        }

        private boolean f(int[] iArr, int i6) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i6) {
            int iC = c0.c(context, i.a.f16784w);
            return new ColorStateList(new int[][]{c0.f1789b, c0.f1792e, c0.f1790c, c0.f1796i}, new int[]{c0.b(context, i.a.f16782u), i4.d.h(iC, i6), i4.d.h(iC, i6), i6});
        }

        private ColorStateList i(Context context) {
            return h(context, c0.c(context, i.a.f16781t));
        }

        private ColorStateList j(Context context) {
            return h(context, c0.c(context, i.a.f16782u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = c0.e(context, i.a.A);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = c0.f1789b;
                iArr2[0] = c0.b(context, i.a.A);
                iArr[1] = c0.f1793f;
                iArr2[1] = c0.c(context, i.a.f16783v);
                iArr[2] = c0.f1796i;
                iArr2[2] = c0.c(context, i.a.A);
            } else {
                int[] iArr3 = c0.f1789b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = c0.f1793f;
                iArr2[1] = c0.c(context, i.a.f16783v);
                iArr[2] = c0.f1796i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(y yVar, Context context, int i6) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
            Drawable drawableI = yVar.i(context, i.e.F);
            Drawable drawableI2 = yVar.i(context, i.e.G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i6, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = e.f1804b;
            }
            drawableMutate.setColorFilter(e.e(i6, mode));
        }

        @Override // androidx.appcompat.widget.y.c
        public Drawable a(y yVar, Context context, int i6) {
            if (i6 == i.e.f16817j) {
                return new LayerDrawable(new Drawable[]{yVar.i(context, i.e.f16816i), yVar.i(context, i.e.f16818k)});
            }
            if (i6 == i.e.f16832y) {
                return l(yVar, context, i.d.f16805i);
            }
            if (i6 == i.e.f16831x) {
                return l(yVar, context, i.d.f16806j);
            }
            if (i6 == i.e.f16833z) {
                return l(yVar, context, i.d.f16807k);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public ColorStateList b(Context context, int i6) {
            if (i6 == i.e.f16820m) {
                return j.a.a(context, i.c.f16793e);
            }
            if (i6 == i.e.I) {
                return j.a.a(context, i.c.f16796h);
            }
            if (i6 == i.e.H) {
                return k(context);
            }
            if (i6 == i.e.f16813f) {
                return j(context);
            }
            if (i6 == i.e.f16809b) {
                return g(context);
            }
            if (i6 == i.e.f16812e) {
                return i(context);
            }
            if (i6 == i.e.D || i6 == i.e.E) {
                return j.a.a(context, i.c.f16795g);
            }
            if (f(this.f1808b, i6)) {
                return c0.e(context, i.a.f16785x);
            }
            if (f(this.f1811e, i6)) {
                return j.a.a(context, i.c.f16792d);
            }
            if (f(this.f1812f, i6)) {
                return j.a.a(context, i.c.f16791c);
            }
            if (i6 == i.e.A) {
                return j.a.a(context, i.c.f16794f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public PorterDuff.Mode c(int i6) {
            if (i6 == i.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public boolean d(Context context, int i6, Drawable drawable) {
            if (i6 == i.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), c0.c(context, i.a.f16785x), e.f1804b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, i.a.f16785x), e.f1804b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), c0.c(context, i.a.f16783v), e.f1804b);
                return true;
            }
            if (i6 != i.e.f16832y && i6 != i.e.f16831x && i6 != i.e.f16833z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), c0.b(context, i.a.f16785x), e.f1804b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, i.a.f16783v), e.f1804b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), c0.c(context, i.a.f16783v), e.f1804b);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
        @Override // androidx.appcompat.widget.y.c
        public boolean e(Context context, int i6, Drawable drawable) {
            int i7;
            boolean z6;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = e.f1804b;
            if (f(this.f1807a, i6)) {
                i7 = i.a.f16785x;
            } else if (f(this.f1809c, i6)) {
                i7 = i.a.f16783v;
            } else {
                if (!f(this.f1810d, i6)) {
                    if (i6 == i.e.f16828u) {
                        iRound = Math.round(40.8f);
                        i7 = 16842800;
                        z6 = true;
                    } else {
                        if (i6 != i.e.f16819l) {
                            i7 = 0;
                            z6 = false;
                        }
                        iRound = -1;
                    }
                    if (z6) {
                        return false;
                    }
                    drawableMutate = drawable.mutate();
                    drawableMutate.setColorFilter(e.e(c0.c(context, i7), mode));
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
                i7 = 16842801;
            }
            z6 = true;
            iRound = -1;
            if (z6) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(e.e(c0.c(context, i7), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }
    }

    public static synchronized e b() {
        try {
            if (f1805c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1805c;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        return y.k(i6, mode);
    }

    public static synchronized void h() {
        if (f1805c == null) {
            e eVar = new e();
            f1805c = eVar;
            eVar.f1806a = y.g();
            f1805c.f1806a.t(new a());
        }
    }

    static void i(Drawable drawable, f0 f0Var, int[] iArr) {
        y.v(drawable, f0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i6) {
        return this.f1806a.i(context, i6);
    }

    synchronized Drawable d(Context context, int i6, boolean z6) {
        return this.f1806a.j(context, i6, z6);
    }

    synchronized ColorStateList f(Context context, int i6) {
        return this.f1806a.l(context, i6);
    }

    public synchronized void g(Context context) {
        this.f1806a.r(context);
    }
}
