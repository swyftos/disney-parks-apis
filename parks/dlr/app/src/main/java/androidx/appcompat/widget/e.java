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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1746b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f1747c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y f1748a;

    class a implements y.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1749a = {i.e.R, i.e.P, i.e.f12193a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1750b = {i.e.f12207o, i.e.B, i.e.f12212t, i.e.f12208p, i.e.f12209q, i.e.f12211s, i.e.f12210r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1751c = {i.e.O, i.e.Q, i.e.f12203k, i.e.K, i.e.L, i.e.M, i.e.N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1752d = {i.e.f12215w, i.e.f12201i, i.e.f12214v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1753e = {i.e.J, i.e.S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1754f = {i.e.f12195c, i.e.f12199g, i.e.f12196d, i.e.f12200h};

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
            int iC = c0.c(context, i.a.f12169w);
            return new ColorStateList(new int[][]{c0.f1731b, c0.f1734e, c0.f1732c, c0.f1738i}, new int[]{c0.b(context, i.a.f12167u), m4.d.h(iC, i6), m4.d.h(iC, i6), i6});
        }

        private ColorStateList i(Context context) {
            return h(context, c0.c(context, i.a.f12166t));
        }

        private ColorStateList j(Context context) {
            return h(context, c0.c(context, i.a.f12167u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = c0.e(context, i.a.A);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = c0.f1731b;
                iArr2[0] = c0.b(context, i.a.A);
                iArr[1] = c0.f1735f;
                iArr2[1] = c0.c(context, i.a.f12168v);
                iArr[2] = c0.f1738i;
                iArr2[2] = c0.c(context, i.a.A);
            } else {
                int[] iArr3 = c0.f1731b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = c0.f1735f;
                iArr2[1] = c0.c(context, i.a.f12168v);
                iArr[2] = c0.f1738i;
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
                mode = e.f1746b;
            }
            drawableMutate.setColorFilter(e.e(i6, mode));
        }

        @Override // androidx.appcompat.widget.y.c
        public Drawable a(y yVar, Context context, int i6) {
            if (i6 == i.e.f12202j) {
                return new LayerDrawable(new Drawable[]{yVar.i(context, i.e.f12201i), yVar.i(context, i.e.f12203k)});
            }
            if (i6 == i.e.f12217y) {
                return l(yVar, context, i.d.f12190i);
            }
            if (i6 == i.e.f12216x) {
                return l(yVar, context, i.d.f12191j);
            }
            if (i6 == i.e.f12218z) {
                return l(yVar, context, i.d.f12192k);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public ColorStateList b(Context context, int i6) {
            if (i6 == i.e.f12205m) {
                return j.a.a(context, i.c.f12178e);
            }
            if (i6 == i.e.I) {
                return j.a.a(context, i.c.f12181h);
            }
            if (i6 == i.e.H) {
                return k(context);
            }
            if (i6 == i.e.f12198f) {
                return j(context);
            }
            if (i6 == i.e.f12194b) {
                return g(context);
            }
            if (i6 == i.e.f12197e) {
                return i(context);
            }
            if (i6 == i.e.D || i6 == i.e.E) {
                return j.a.a(context, i.c.f12180g);
            }
            if (f(this.f1750b, i6)) {
                return c0.e(context, i.a.f12170x);
            }
            if (f(this.f1753e, i6)) {
                return j.a.a(context, i.c.f12177d);
            }
            if (f(this.f1754f, i6)) {
                return j.a.a(context, i.c.f12176c);
            }
            if (i6 == i.e.A) {
                return j.a.a(context, i.c.f12179f);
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
                m(layerDrawable.findDrawableByLayerId(R.id.background), c0.c(context, i.a.f12170x), e.f1746b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, i.a.f12170x), e.f1746b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), c0.c(context, i.a.f12168v), e.f1746b);
                return true;
            }
            if (i6 != i.e.f12217y && i6 != i.e.f12216x && i6 != i.e.f12218z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), c0.b(context, i.a.f12170x), e.f1746b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, i.a.f12168v), e.f1746b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), c0.c(context, i.a.f12168v), e.f1746b);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
        @Override // androidx.appcompat.widget.y.c
        public boolean e(Context context, int i6, Drawable drawable) {
            int i7;
            boolean z5;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = e.f1746b;
            if (f(this.f1749a, i6)) {
                i7 = i.a.f12170x;
            } else if (f(this.f1751c, i6)) {
                i7 = i.a.f12168v;
            } else {
                if (!f(this.f1752d, i6)) {
                    if (i6 == i.e.f12213u) {
                        iRound = Math.round(40.8f);
                        i7 = 16842800;
                        z5 = true;
                    } else {
                        if (i6 != i.e.f12204l) {
                            i7 = 0;
                            z5 = false;
                        }
                        iRound = -1;
                    }
                    if (z5) {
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
            z5 = true;
            iRound = -1;
            if (z5) {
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
            if (f1747c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1747c;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        return y.k(i6, mode);
    }

    public static synchronized void h() {
        if (f1747c == null) {
            e eVar = new e();
            f1747c = eVar;
            eVar.f1748a = y.g();
            f1747c.f1748a.t(new a());
        }
    }

    static void i(Drawable drawable, f0 f0Var, int[] iArr) {
        y.v(drawable, f0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i6) {
        return this.f1748a.i(context, i6);
    }

    synchronized Drawable d(Context context, int i6, boolean z5) {
        return this.f1748a.j(context, i6, z5);
    }

    synchronized ColorStateList f(Context context, int i6) {
        return this.f1748a.l(context, i6);
    }

    public synchronized void g(Context context) {
        this.f1748a.r(context);
    }
}
