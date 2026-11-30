package db0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;
import android.util.Xml;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import i.j;
import i4.i;
import l4.h;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class d {
    public final ColorStateList a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final String d;
    public String e;
    public final int f;
    public final int g;
    public final boolean h;
    public final float i;
    public final float j;
    public final float k;
    public final boolean l;
    public final float m;
    private ColorStateList n;
    private float o;
    private final int p;
    private boolean q = false;
    private boolean r = false;
    private Typeface s;

    class a extends h.c {
        final /* synthetic */ f a;

        a(f fVar) {
            this.a = fVar;
        }

        public void f(int i) {
            d.this.q = true;
            this.a.a(i);
        }

        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.s = Typeface.create(typeface, dVar.f);
            d.this.q = true;
            this.a.b(d.this.s, false);
        }
    }

    class b extends f {
        final /* synthetic */ Context a;
        final /* synthetic */ TextPaint b;
        final /* synthetic */ f c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.a = context;
            this.b = textPaint;
            this.c = fVar;
        }

        @Override // db0.f
        public void a(int i) {
            this.c.a(i);
        }

        @Override // db0.f
        public void b(Typeface typeface, boolean z) {
            d.this.r(this.a, this.b, typeface);
            this.c.b(typeface, z);
        }
    }

    public d(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, j.TextAppearance);
        o(typedArrayObtainStyledAttributes.getDimension(j.TextAppearance_android_textSize, BitmapDescriptorFactory.HUE_RED));
        n(c.a(context, typedArrayObtainStyledAttributes, j.TextAppearance_android_textColor));
        this.a = c.a(context, typedArrayObtainStyledAttributes, j.TextAppearance_android_textColorHint);
        this.b = c.a(context, typedArrayObtainStyledAttributes, j.TextAppearance_android_textColorLink);
        this.f = typedArrayObtainStyledAttributes.getInt(j.TextAppearance_android_textStyle, 0);
        this.g = typedArrayObtainStyledAttributes.getInt(j.TextAppearance_android_typeface, 1);
        int iF = c.f(typedArrayObtainStyledAttributes, j.TextAppearance_fontFamily, j.TextAppearance_android_fontFamily);
        this.p = typedArrayObtainStyledAttributes.getResourceId(iF, 0);
        this.d = typedArrayObtainStyledAttributes.getString(iF);
        this.h = typedArrayObtainStyledAttributes.getBoolean(j.TextAppearance_textAllCaps, false);
        this.c = c.a(context, typedArrayObtainStyledAttributes, j.TextAppearance_android_shadowColor);
        this.i = typedArrayObtainStyledAttributes.getFloat(j.TextAppearance_android_shadowDx, BitmapDescriptorFactory.HUE_RED);
        this.j = typedArrayObtainStyledAttributes.getFloat(j.TextAppearance_android_shadowDy, BitmapDescriptorFactory.HUE_RED);
        this.k = typedArrayObtainStyledAttributes.getFloat(j.TextAppearance_android_shadowRadius, BitmapDescriptorFactory.HUE_RED);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, m.MaterialTextAppearance);
        this.l = typedArrayObtainStyledAttributes2.hasValue(m.MaterialTextAppearance_android_letterSpacing);
        this.m = typedArrayObtainStyledAttributes2.getFloat(m.MaterialTextAppearance_android_letterSpacing, BitmapDescriptorFactory.HUE_RED);
        this.e = typedArrayObtainStyledAttributes2.getString(c.f(typedArrayObtainStyledAttributes2, m.MaterialTextAppearance_fontVariationSettings, m.MaterialTextAppearance_android_fontVariationSettings));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.s == null && (str = this.d) != null) {
            this.s = Typeface.create(str, this.f);
        }
        if (this.s == null) {
            int i = this.g;
            if (i == 1) {
                this.s = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.s = Typeface.SERIF;
            } else if (i != 3) {
                this.s = Typeface.DEFAULT;
            } else {
                this.s = Typeface.MONOSPACE;
            }
            this.s = Typeface.create(this.s, this.f);
        }
    }

    private Typeface i(Context context) {
        Typeface typefaceCreate;
        if (this.r) {
            return null;
        }
        this.r = true;
        String strM = m(context, this.p);
        if (strM == null || (typefaceCreate = Typeface.create(strM, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f);
    }

    private boolean l(Context context) {
        if (e.a()) {
            f(context);
            return true;
        }
        if (this.q) {
            return true;
        }
        int i = this.p;
        if (i == 0) {
            return false;
        }
        Typeface typefaceC = h.c(context, i);
        if (typefaceC != null) {
            this.s = typefaceC;
            this.q = true;
            return true;
        }
        Typeface typefaceI = i(context);
        if (typefaceI == null) {
            return false;
        }
        this.s = typefaceI;
        this.q = true;
        return true;
    }

    @SuppressLint({"ResourceType"})
    private static String m(Context context, int i) {
        Resources resources = context.getResources();
        if (i != 0 && resources.getResourceTypeName(i).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), i.FontFamily);
                        String string = typedArrayObtainAttributes.getString(i.FontFamily_fontProviderSystemFontFamily);
                        typedArrayObtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Typeface e() {
        d();
        return this.s;
    }

    public Typeface f(Context context) {
        if (this.q) {
            return this.s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = h.h(context, this.p);
                this.s = typefaceH;
                if (typefaceH != null) {
                    this.s = Typeface.create(typefaceH, this.f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                LogInstrumentation.d("TextAppearance", "Error loading font " + this.d, e);
            }
        }
        d();
        this.q = true;
        return this.s;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        r(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (!l(context)) {
            d();
        }
        int i = this.p;
        if (i == 0) {
            this.q = true;
        }
        if (this.q) {
            fVar.b(this.s, true);
            return;
        }
        try {
            h.j(context, i, new a(fVar), (Handler) null);
        } catch (Resources.NotFoundException unused) {
            this.q = true;
            fVar.a(1);
        } catch (Exception e) {
            LogInstrumentation.d("TextAppearance", "Error loading font " + this.d, e);
            this.q = true;
            fVar.a(-3);
        }
    }

    public ColorStateList j() {
        return this.n;
    }

    public float k() {
        return this.o;
    }

    public void n(ColorStateList colorStateList) {
        this.n = colorStateList;
    }

    public void o(float f) {
        this.o = f;
    }

    public void p(Context context, TextPaint textPaint, f fVar) {
        q(context, textPaint, fVar);
        ColorStateList colorStateList = this.n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.k;
        float f2 = this.i;
        float f3 = this.j;
        ColorStateList colorStateList2 = this.c;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void q(Context context, TextPaint textPaint, f fVar) {
        Typeface typeface;
        if (l(context) && this.q && (typeface = this.s) != null) {
            r(context, textPaint, typeface);
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void r(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = g.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i = this.f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : BitmapDescriptorFactory.HUE_RED);
        textPaint.setTextSize(this.o);
        textPaint.setFontVariationSettings(this.e);
        if (this.l) {
            textPaint.setLetterSpacing(this.m);
        }
    }
}
