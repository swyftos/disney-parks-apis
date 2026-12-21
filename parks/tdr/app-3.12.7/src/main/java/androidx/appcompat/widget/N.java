package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.resources.R$drawable;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourceManagerInternal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class N {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static N f16086i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, S.l<ColorStateList>> f16088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private S.k<String, b> f16089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private S.l<String> f16090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, S.h<WeakReference<Drawable.ConstantState>>> f16091d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f16092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f16094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f16085h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f16087j = new a(6);

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private static class a extends S.j<Integer, PorterDuffColorFilter> {
        public a(int i10) {
            super(i10);
        }

        private static int k(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter l(int i10, PorterDuff.Mode mode) {
            return d(Integer.valueOf(k(i10, mode)));
        }

        PorterDuffColorFilter m(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return e(Integer.valueOf(k(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public interface c {
        Drawable a(N n10, Context context, int i10);

        ColorStateList b(Context context, int i10);

        boolean c(Context context, int i10, Drawable drawable);

        PorterDuff.Mode d(int i10);

        boolean e(Context context, int i10, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            S.h<WeakReference<Drawable.ConstantState>> hVar = this.f16091d.get(context);
            if (hVar == null) {
                hVar = new S.h<>();
                this.f16091d.put(context, hVar);
            }
            hVar.l(j10, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i10, ColorStateList colorStateList) {
        if (this.f16088a == null) {
            this.f16088a = new WeakHashMap<>();
        }
        S.l<ColorStateList> lVar = this.f16088a.get(context);
        if (lVar == null) {
            lVar = new S.l<>();
            this.f16088a.put(context, lVar);
        }
        lVar.b(i10, colorStateList);
    }

    private void c(Context context) {
        if (this.f16093f) {
            return;
        }
        this.f16093f = true;
        Drawable drawableI = i(context, R$drawable.abc_vector_test);
        if (drawableI == null || !p(drawableI)) {
            this.f16093f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(Context context, int i10) {
        if (this.f16092e == null) {
            this.f16092e = new TypedValue();
        }
        TypedValue typedValue = this.f16092e;
        context.getResources().getValue(i10, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f16094g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i10);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized N g() {
        try {
            if (f16086i == null) {
                N n10 = new N();
                f16086i = n10;
                o(n10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16086i;
    }

    private synchronized Drawable h(Context context, long j10) {
        S.h<WeakReference<Drawable.ConstantState>> hVar = this.f16091d.get(context);
        if (hVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceF = hVar.f(j10);
        if (weakReferenceF != null) {
            Drawable.ConstantState constantState = weakReferenceF.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            hVar.m(j10);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterL;
        a aVar = f16087j;
        porterDuffColorFilterL = aVar.l(i10, mode);
        if (porterDuffColorFilterL == null) {
            porterDuffColorFilterL = new PorterDuffColorFilter(i10, mode);
            aVar.m(i10, mode, porterDuffColorFilterL);
        }
        return porterDuffColorFilterL;
    }

    private ColorStateList m(Context context, int i10) {
        S.l<ColorStateList> lVar;
        WeakHashMap<Context, S.l<ColorStateList>> weakHashMap = this.f16088a;
        if (weakHashMap == null || (lVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return lVar.g(i10);
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof X1.c) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i10) {
        int next;
        S.k<String, b> kVar = this.f16089b;
        if (kVar == null || kVar.isEmpty()) {
            return null;
        }
        S.l<String> lVar = this.f16090c;
        if (lVar != null) {
            String strG = lVar.g(i10);
            if ("appcompat_skip_skip".equals(strG) || (strG != null && this.f16089b.get(strG) == null)) {
                return null;
            }
        } else {
            this.f16090c = new S.l<>();
        }
        if (this.f16092e == null) {
            this.f16092e = new TypedValue();
        }
        TypedValue typedValue = this.f16092e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f16090c.b(i10, name);
                b bVar = this.f16089b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableH == null) {
            this.f16090c.b(i10, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i10);
        if (colorStateListL == null) {
            c cVar = this.f16094g;
            if ((cVar == null || !cVar.e(context, i10, drawable)) && !w(context, i10, drawable) && z10) {
                return null;
            }
            return drawable;
        }
        if (G.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableL = p028c0.a.l(drawable);
        p028c0.a.i(drawableL, colorStateListL);
        PorterDuff.Mode modeN = n(i10);
        if (modeN != null) {
            p028c0.a.j(drawableL, modeN);
        }
        return drawableL;
    }

    static void v(Drawable drawable, W w10, int[] iArr) {
        int[] state = drawable.getState();
        if (G.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = w10.f16338d;
        if (z10 || w10.f16337c) {
            drawable.setColorFilter(f(z10 ? w10.f16335a : null, w10.f16337c ? w10.f16336b : f16085h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i10) {
        return j(context, i10, false);
    }

    synchronized Drawable j(Context context, int i10, boolean z10) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i10);
            if (drawableQ == null) {
                drawableQ = e(context, i10);
            }
            if (drawableQ == null) {
                drawableQ = androidx.core.content.a.e(context, i10);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i10, z10, drawableQ);
            }
            if (drawableQ != null) {
                G.b(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i10) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i10);
        if (colorStateListM == null) {
            c cVar = this.f16094g;
            colorStateListM = cVar == null ? null : cVar.b(context, i10);
            if (colorStateListM != null) {
                b(context, i10, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i10) {
        c cVar = this.f16094g;
        if (cVar == null) {
            return null;
        }
        return cVar.d(i10);
    }

    public synchronized void r(Context context) {
        S.h<WeakReference<Drawable.ConstantState>> hVar = this.f16091d.get(context);
        if (hVar != null) {
            hVar.b();
        }
    }

    synchronized Drawable s(Context context, e0 e0Var, int i10) {
        try {
            Drawable drawableQ = q(context, i10);
            if (drawableQ == null) {
                drawableQ = e0Var.a(i10);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i10, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f16094g = cVar;
    }

    boolean w(Context context, int i10, Drawable drawable) {
        c cVar = this.f16094g;
        return cVar != null && cVar.c(context, i10, drawable);
    }

    private static void o(N n10) {
    }
}
