package l4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f18111a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<b, SparseArray<a>> f18112b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f18113c = new Object();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f18114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f18115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f18116c;

        a(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f18114a = colorStateList;
            this.f18115b = configuration;
            this.f18116c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Resources f18117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Resources.Theme f18118b;

        b(Resources resources, Resources.Theme theme) {
            this.f18117a = resources;
            this.f18118b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f18117a.equals(bVar.f18117a) && x4.d.a(this.f18118b, bVar.f18118b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return x4.d.b(this.f18117a, this.f18118b);
        }
    }

    public static abstract class c {
        public static Handler e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void c(final int i6, Handler handler) {
            e(handler).post(new Runnable() { // from class: l4.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18121a.f(i6);
                }
            });
        }

        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: l4.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18119a.g(typeface);
                }
            });
        }

        public abstract void f(int i6);

        public abstract void g(Typeface typeface);
    }

    public static final class d {

        static class a {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            a.a(theme);
        }
    }

    private static void a(b bVar, int i6, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f18113c) {
            try {
                WeakHashMap<b, SparseArray<a>> weakHashMap = f18112b;
                SparseArray<a> sparseArray = weakHashMap.get(bVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(bVar, sparseArray);
                }
                sparseArray.append(i6, new a(colorStateList, bVar.f18117a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f18116c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList b(b bVar, int i6) {
        a aVar;
        synchronized (f18113c) {
            try {
                SparseArray<a> sparseArray = f18112b.get(bVar);
                if (sparseArray != null && sparseArray.size() > 0 && (aVar = sparseArray.get(i6)) != null) {
                    if (aVar.f18115b.equals(bVar.f18117a.getConfiguration())) {
                        Resources.Theme theme = bVar.f18118b;
                        if (theme != null || aVar.f18116c != 0) {
                            if (theme != null) {
                            }
                        }
                        return aVar.f18114a;
                    }
                    sparseArray.remove(i6);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface c(Context context, int i6) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return n(context, i6, new TypedValue(), 0, null, null, false, true);
    }

    public static int d(Resources resources, int i6, Resources.Theme theme) throws Resources.NotFoundException {
        return resources.getColor(i6, theme);
    }

    public static ColorStateList e(Resources resources, int i6, Resources.Theme theme) throws Resources.NotFoundException {
        b bVar = new b(resources, theme);
        ColorStateList colorStateListB = b(bVar, i6);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListL = l(resources, i6, theme);
        if (colorStateListL == null) {
            return resources.getColorStateList(i6, theme);
        }
        a(bVar, i6, colorStateListL, theme);
        return colorStateListL;
    }

    public static Drawable f(Resources resources, int i6, Resources.Theme theme) throws Resources.NotFoundException {
        return resources.getDrawable(i6, theme);
    }

    public static Drawable g(Resources resources, int i6, int i7, Resources.Theme theme) throws Resources.NotFoundException {
        return resources.getDrawableForDensity(i6, i7, theme);
    }

    public static Typeface h(Context context, int i6) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return n(context, i6, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface i(Context context, int i6, TypedValue typedValue, int i7, c cVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return n(context, i6, typedValue, i7, cVar, null, true, false);
    }

    public static void j(Context context, int i6, c cVar, Handler handler) throws Resources.NotFoundException {
        x4.j.j(cVar);
        if (context.isRestricted()) {
            cVar.c(-4, handler);
        } else {
            n(context, i6, new TypedValue(), 0, cVar, handler, false, false);
        }
    }

    private static TypedValue k() {
        ThreadLocal<TypedValue> threadLocal = f18111a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList l(Resources resources, int i6, Resources.Theme theme) {
        if (m(resources, i6)) {
            return null;
        }
        try {
            return l4.c.a(resources, resources.getXml(i6), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean m(Resources resources, int i6) {
        TypedValue typedValueK = k();
        resources.getValue(i6, typedValueK, true);
        int i7 = typedValueK.type;
        return i7 >= 28 && i7 <= 31;
    }

    private static Typeface n(Context context, int i6, TypedValue typedValue, int i7, c cVar, Handler handler, boolean z5, boolean z6) {
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        Typeface typefaceO = o(context, resources, typedValue, i6, i7, cVar, handler, z5, z6);
        if (typefaceO != null || cVar != null || z6) {
            return typefaceO;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i6) + " could not be retrieved.");
    }

    private static Typeface o(Context context, Resources resources, TypedValue typedValue, int i6, int i7, c cVar, Handler handler, boolean z5, boolean z6) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i6) + "\" (" + Integer.toHexString(i6) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (cVar != null) {
                cVar.c(-3, handler);
            }
            return null;
        }
        Typeface typefaceG = m4.j.g(resources, i6, string, typedValue.assetCookie, i7);
        if (typefaceG != null) {
            if (cVar != null) {
                cVar.d(typefaceG, handler);
            }
            return typefaceG;
        }
        if (z6) {
            return null;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                e.a aVarB = e.b(resources.getXml(i6), resources);
                if (aVarB != null) {
                    return m4.j.d(context, aVarB, resources, i6, string, typedValue.assetCookie, i7, cVar, handler, z5);
                }
                if (cVar != null) {
                    cVar.c(-3, handler);
                }
                return null;
            }
            Typeface typefaceE = m4.j.e(context, resources, i6, string, typedValue.assetCookie, i7);
            if (cVar != null) {
                if (typefaceE != null) {
                    cVar.d(typefaceE, handler);
                    return typefaceE;
                }
                cVar.c(-3, handler);
            }
            return typefaceE;
        } catch (IOException | XmlPullParserException unused) {
            if (cVar != null) {
                cVar.c(-3, handler);
            }
            return null;
        }
    }
}
