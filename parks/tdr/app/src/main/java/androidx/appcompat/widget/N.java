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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class N {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static N f6734i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, S.l<ColorStateList>> f6736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private S.k<String, b> f6737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private S.l<String> f6738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, S.h<WeakReference<Drawable.ConstantState>>> f6739d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f6740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f6742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f6733h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f6735j = new a(6);

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private static class a extends S.j<Integer, PorterDuffColorFilter> {
        public a(int i5) {
            super(i5);
        }

        private static int k(int i5, PorterDuff.Mode mode) {
            return ((i5 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter l(int i5, PorterDuff.Mode mode) {
            return d(Integer.valueOf(k(i5, mode)));
        }

        PorterDuffColorFilter m(int i5, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return e(Integer.valueOf(k(i5, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public interface c {
        Drawable a(N n5, Context context, int i5);

        ColorStateList b(Context context, int i5);

        boolean c(Context context, int i5, Drawable drawable);

        PorterDuff.Mode d(int i5);

        boolean e(Context context, int i5, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j5, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            S.h<WeakReference<Drawable.ConstantState>> hVar = this.f6739d.get(context);
            if (hVar == null) {
                hVar = new S.h<>();
                this.f6739d.put(context, hVar);
            }
            hVar.l(j5, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i5, ColorStateList colorStateList) {
        if (this.f6736a == null) {
            this.f6736a = new WeakHashMap<>();
        }
        S.l<ColorStateList> lVar = this.f6736a.get(context);
        if (lVar == null) {
            lVar = new S.l<>();
            this.f6736a.put(context, lVar);
        }
        lVar.b(i5, colorStateList);
    }

    private void c(Context context) {
        if (this.f6741f) {
            return;
        }
        this.f6741f = true;
        Drawable drawableI = i(context, R$drawable.abc_vector_test);
        if (drawableI == null || !p(drawableI)) {
            this.f6741f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(Context context, int i5) {
        if (this.f6740e == null) {
            this.f6740e = new TypedValue();
        }
        TypedValue typedValue = this.f6740e;
        context.getResources().getValue(i5, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f6742g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i5);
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
            if (f6734i == null) {
                N n5 = new N();
                f6734i = n5;
                o(n5);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6734i;
    }

    private synchronized Drawable h(Context context, long j5) {
        S.h<WeakReference<Drawable.ConstantState>> hVar = this.f6739d.get(context);
        if (hVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceF = hVar.f(j5);
        if (weakReferenceF != null) {
            Drawable.ConstantState constantState = weakReferenceF.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            hVar.m(j5);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i5, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterL;
        a aVar = f6735j;
        porterDuffColorFilterL = aVar.l(i5, mode);
        if (porterDuffColorFilterL == null) {
            porterDuffColorFilterL = new PorterDuffColorFilter(i5, mode);
            aVar.m(i5, mode, porterDuffColorFilterL);
        }
        return porterDuffColorFilterL;
    }

    private ColorStateList m(Context context, int i5) {
        S.l<ColorStateList> lVar;
        WeakHashMap<Context, S.l<ColorStateList>> weakHashMap = this.f6736a;
        if (weakHashMap == null || (lVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return lVar.g(i5);
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof Y1.c) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i5) {
        int next;
        S.k<String, b> kVar = this.f6737b;
        if (kVar == null || kVar.isEmpty()) {
            return null;
        }
        S.l<String> lVar = this.f6738c;
        if (lVar != null) {
            String strG = lVar.g(i5);
            if ("appcompat_skip_skip".equals(strG) || (strG != null && this.f6737b.get(strG) == null)) {
                return null;
            }
        } else {
            this.f6738c = new S.l<>();
        }
        if (this.f6740e == null) {
            this.f6740e = new TypedValue();
        }
        TypedValue typedValue = this.f6740e;
        Resources resources = context.getResources();
        resources.getValue(i5, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i5);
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
                this.f6738c.b(i5, name);
                b bVar = this.f6737b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e5) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e5);
            }
        }
        if (drawableH == null) {
            this.f6738c.b(i5, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i5, boolean z4, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i5);
        if (colorStateListL == null) {
            c cVar = this.f6742g;
            if ((cVar == null || !cVar.e(context, i5, drawable)) && !w(context, i5, drawable) && z4) {
                return null;
            }
            return drawable;
        }
        if (G.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableL = p017d0.a.l(drawable);
        p017d0.a.i(drawableL, colorStateListL);
        PorterDuff.Mode modeN = n(i5);
        if (modeN != null) {
            p017d0.a.j(drawableL, modeN);
        }
        return drawableL;
    }

    static void v(Drawable drawable, W w4, int[] iArr) {
        int[] state = drawable.getState();
        if (G.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z4 = w4.f6986d;
        if (z4 || w4.f6985c) {
            drawable.setColorFilter(f(z4 ? w4.f6983a : null, w4.f6985c ? w4.f6984b : f6733h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i5) {
        return j(context, i5, false);
    }

    synchronized Drawable j(Context context, int i5, boolean z4) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i5);
            if (drawableQ == null) {
                drawableQ = e(context, i5);
            }
            if (drawableQ == null) {
                drawableQ = androidx.core.content.a.e(context, i5);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i5, z4, drawableQ);
            }
            if (drawableQ != null) {
                G.b(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i5) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i5);
        if (colorStateListM == null) {
            c cVar = this.f6742g;
            colorStateListM = cVar == null ? null : cVar.b(context, i5);
            if (colorStateListM != null) {
                b(context, i5, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i5) {
        c cVar = this.f6742g;
        if (cVar == null) {
            return null;
        }
        return cVar.d(i5);
    }

    public synchronized void r(Context context) {
        S.h<WeakReference<Drawable.ConstantState>> hVar = this.f6739d.get(context);
        if (hVar != null) {
            hVar.b();
        }
    }

    synchronized Drawable s(Context context, e0 e0Var, int i5) {
        try {
            Drawable drawableQ = q(context, i5);
            if (drawableQ == null) {
                drawableQ = e0Var.a(i5);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i5, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f6742g = cVar;
    }

    boolean w(Context context, int i5, Drawable drawable) {
        c cVar = this.f6742g;
        return cVar != null && cVar.c(context, i5, drawable);
    }

    private static void o(N n5) {
    }
}
