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
import android.util.TypedValue;
import android.util.Xml;
import androidx.collection.l1;
import androidx.collection.m1;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static y f1962i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, m1<ColorStateList>> f1964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l1<String, b> f1965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m1<String> f1966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, androidx.collection.b0<WeakReference<Drawable.ConstantState>>> f1967d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f1968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f1970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f1961h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f1963j = new a(6);

    private static class a extends androidx.collection.d0<Integer, PorterDuffColorFilter> {
        public a(int i6) {
            super(i6);
        }

        private static int a(int i6, PorterDuff.Mode mode) {
            return ((i6 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter b(int i6, PorterDuff.Mode mode) {
            return get(Integer.valueOf(a(i6, mode)));
        }

        PorterDuffColorFilter c(int i6, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(a(i6, mode)), porterDuffColorFilter);
        }
    }

    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface c {
        Drawable a(y yVar, Context context, int i6);

        ColorStateList b(Context context, int i6);

        PorterDuff.Mode c(int i6);

        boolean d(Context context, int i6, Drawable drawable);

        boolean e(Context context, int i6, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j6, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            androidx.collection.b0<WeakReference<Drawable.ConstantState>> b0Var = this.f1967d.get(context);
            if (b0Var == null) {
                b0Var = new androidx.collection.b0<>();
                this.f1967d.put(context, b0Var);
            }
            b0Var.j(j6, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i6, ColorStateList colorStateList) {
        if (this.f1964a == null) {
            this.f1964a = new WeakHashMap<>();
        }
        m1<ColorStateList> m1Var = this.f1964a.get(context);
        if (m1Var == null) {
            m1Var = new m1<>();
            this.f1964a.put(context, m1Var);
        }
        m1Var.a(i6, colorStateList);
    }

    private void c(Context context) {
        if (this.f1969f) {
            return;
        }
        this.f1969f = true;
        Drawable drawableI = i(context, l.a.f19500a);
        if (drawableI == null || !p(drawableI)) {
            this.f1969f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(Context context, int i6) {
        if (this.f1968e == null) {
            this.f1968e = new TypedValue();
        }
        TypedValue typedValue = this.f1968e;
        context.getResources().getValue(i6, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f1970g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i6);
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

    public static synchronized y g() {
        try {
            if (f1962i == null) {
                y yVar = new y();
                f1962i = yVar;
                o(yVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1962i;
    }

    private synchronized Drawable h(Context context, long j6) {
        androidx.collection.b0<WeakReference<Drawable.ConstantState>> b0Var = this.f1967d.get(context);
        if (b0Var == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceD = b0Var.d(j6);
        if (weakReferenceD != null) {
            Drawable.ConstantState constantState = weakReferenceD.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            b0Var.l(j6);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterB;
        a aVar = f1963j;
        porterDuffColorFilterB = aVar.b(i6, mode);
        if (porterDuffColorFilterB == null) {
            porterDuffColorFilterB = new PorterDuffColorFilter(i6, mode);
            aVar.c(i6, mode, porterDuffColorFilterB);
        }
        return porterDuffColorFilterB;
    }

    private ColorStateList m(Context context, int i6) {
        m1<ColorStateList> m1Var;
        WeakHashMap<Context, m1<ColorStateList>> weakHashMap = this.f1964a;
        if (weakHashMap == null || (m1Var = weakHashMap.get(context)) == null) {
            return null;
        }
        return m1Var.e(i6);
    }

    private static void o(y yVar) {
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.g) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i6) {
        int next;
        l1<String, b> l1Var = this.f1965b;
        if (l1Var == null || l1Var.isEmpty()) {
            return null;
        }
        m1<String> m1Var = this.f1966c;
        if (m1Var != null) {
            String strE = m1Var.e(i6);
            if ("appcompat_skip_skip".equals(strE) || (strE != null && this.f1965b.get(strE) == null)) {
                return null;
            }
        } else {
            this.f1966c = new m1<>();
        }
        if (this.f1968e == null) {
            this.f1968e = new TypedValue();
        }
        TypedValue typedValue = this.f1968e;
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i6);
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
                this.f1966c.a(i6, name);
                b bVar = this.f1965b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception unused) {
            }
        }
        if (drawableH == null) {
            this.f1966c.a(i6, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i6, boolean z6, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i6);
        if (colorStateListL != null) {
            Drawable drawableR = j4.a.r(drawable.mutate());
            j4.a.o(drawableR, colorStateListL);
            PorterDuff.Mode modeN = n(i6);
            if (modeN != null) {
                j4.a.p(drawableR, modeN);
            }
            return drawableR;
        }
        c cVar = this.f1970g;
        if ((cVar == null || !cVar.d(context, i6, drawable)) && !w(context, i6, drawable) && z6) {
            return null;
        }
        return drawable;
    }

    static void v(Drawable drawable, f0 f0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z6 = f0Var.f1822d;
            if (z6 || f0Var.f1821c) {
                drawable.setColorFilter(f(z6 ? f0Var.f1819a : null, f0Var.f1821c ? f0Var.f1820b : f1961h, iArr));
            } else {
                drawable.clearColorFilter();
            }
        }
    }

    public synchronized Drawable i(Context context, int i6) {
        return j(context, i6, false);
    }

    synchronized Drawable j(Context context, int i6, boolean z6) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i6);
            if (drawableQ == null) {
                drawableQ = e(context, i6);
            }
            if (drawableQ == null) {
                drawableQ = androidx.core.content.a.getDrawable(context, i6);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i6, z6, drawableQ);
            }
            if (drawableQ != null) {
                s.b(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i6) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i6);
        if (colorStateListM == null) {
            c cVar = this.f1970g;
            colorStateListM = cVar == null ? null : cVar.b(context, i6);
            if (colorStateListM != null) {
                b(context, i6, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i6) {
        c cVar = this.f1970g;
        if (cVar == null) {
            return null;
        }
        return cVar.c(i6);
    }

    public synchronized void r(Context context) {
        androidx.collection.b0<WeakReference<Drawable.ConstantState>> b0Var = this.f1967d.get(context);
        if (b0Var != null) {
            b0Var.a();
        }
    }

    synchronized Drawable s(Context context, n0 n0Var, int i6) {
        try {
            Drawable drawableQ = q(context, i6);
            if (drawableQ == null) {
                drawableQ = n0Var.a(i6);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i6, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f1970g = cVar;
    }

    boolean w(Context context, int i6, Drawable drawable) {
        c cVar = this.f1970g;
        return cVar != null && cVar.e(context, i6, drawable);
    }
}
