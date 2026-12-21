package p151l5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import com.google.android.material.R$styleable;
import p001a0.f;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f47428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f47429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f47430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f47434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f47435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f47436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f47437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f47438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f47439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f47440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f47441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f47442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f47443p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f47444q;

    /* JADX INFO: compiled from: TextAppearance.java */
    class a extends f.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f47445a;

        a(f fVar) {
            this.f47445a = fVar;
        }

        @Override // a0.f.e
        public void f(int i10) {
            d.this.f47443p = true;
            this.f47445a.a(i10);
        }

        @Override // a0.f.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f47444q = Typeface.create(typeface, dVar.f47432e);
            d.this.f47443p = true;
            this.f47445a.b(d.this.f47444q, false);
        }
    }

    /* JADX INFO: compiled from: TextAppearance.java */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f47447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f47448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f47449c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f47447a = context;
            this.f47448b = textPaint;
            this.f47449c = fVar;
        }

        @Override // p151l5.f
        public void a(int i10) {
            this.f47449c.a(i10);
        }

        @Override // p151l5.f
        public void b(Typeface typeface, boolean z10) {
            d.this.p(this.f47447a, this.f47448b, typeface);
            this.f47449c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.TextAppearance);
        l(typedArrayObtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f));
        k(c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColor));
        this.f47428a = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        this.f47429b = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.f47432e = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.f47433f = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, R$styleable.TextAppearance_fontFamily, R$styleable.TextAppearance_android_fontFamily);
        this.f47442o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f47431d = typedArrayObtainStyledAttributes.getString(iE);
        this.f47434g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.f47430c = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.f47435h = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f47436i = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f47437j = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, R$styleable.MaterialTextAppearance);
        this.f47438k = typedArrayObtainStyledAttributes2.hasValue(R$styleable.MaterialTextAppearance_android_letterSpacing);
        this.f47439l = typedArrayObtainStyledAttributes2.getFloat(R$styleable.MaterialTextAppearance_android_letterSpacing, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f47444q == null && (str = this.f47431d) != null) {
            this.f47444q = Typeface.create(str, this.f47432e);
        }
        if (this.f47444q == null) {
            int i10 = this.f47433f;
            if (i10 == 1) {
                this.f47444q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f47444q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f47444q = Typeface.DEFAULT;
            } else {
                this.f47444q = Typeface.MONOSPACE;
            }
            this.f47444q = Typeface.create(this.f47444q, this.f47432e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f47442o;
        return (i10 != 0 ? f.c(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f47444q;
    }

    public Typeface f(Context context) {
        if (this.f47443p) {
            return this.f47444q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = f.h(context, this.f47442o);
                this.f47444q = typefaceH;
                if (typefaceH != null) {
                    this.f47444q = Typeface.create(typefaceH, this.f47432e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f47431d, e10);
            }
        }
        d();
        this.f47443p = true;
        return this.f47444q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f47442o;
        if (i10 == 0) {
            this.f47443p = true;
        }
        if (this.f47443p) {
            fVar.b(this.f47444q, true);
            return;
        }
        try {
            f.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f47443p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f47431d, e10);
            this.f47443p = true;
            fVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f47440m;
    }

    public float j() {
        return this.f47441n;
    }

    public void k(ColorStateList colorStateList) {
        this.f47440m = colorStateList;
    }

    public void l(float f10) {
        this.f47441n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f47440m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f47437j;
        float f11 = this.f47435h;
        float f12 = this.f47436i;
        ColorStateList colorStateList2 = this.f47430c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = h.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f47432e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f47441n);
        if (this.f47438k) {
            textPaint.setLetterSpacing(this.f47439l);
        }
    }
}
