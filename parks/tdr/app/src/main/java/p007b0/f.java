package p007b0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p012c0.i;
import p062m0.h;

/* JADX INFO: compiled from: ResourcesCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f13122a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<d, SparseArray<c>> f13123b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f13124c = new Object();

    /* JADX INFO: compiled from: ResourcesCompat.java */
    static class a {
        static Drawable a(Resources resources, int i5, Resources.Theme theme) {
            return resources.getDrawable(i5, theme);
        }

        static Drawable b(Resources resources, int i5, int i6, Resources.Theme theme) {
            return resources.getDrawableForDensity(i5, i6, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    static class b {
        static int a(Resources resources, int i5, Resources.Theme theme) {
            return resources.getColor(i5, theme);
        }

        static ColorStateList b(Resources resources, int i5, Resources.Theme theme) {
            return resources.getColorStateList(i5, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f13125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f13126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f13127c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f13125a = colorStateList;
            this.f13126b = configuration;
            this.f13127c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Resources f13128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Resources.Theme f13129b;

        d(Resources resources, Resources.Theme theme) {
            this.f13128a = resources;
            this.f13129b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f13128a.equals(dVar.f13128a) && p062m0.c.a(this.f13129b, dVar.f13129b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return p062m0.c.b(this.f13128a, this.f13129b);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static abstract class e {
        public static Handler e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void c(final int i5, Handler handler) {
            e(handler).post(new Runnable() { // from class: b0.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13132a.f(i5);
                }
            });
        }

        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: b0.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13130a.g(typeface);
                }
            });
        }

        public abstract void f(int i5);

        public abstract void g(Typeface typeface);
    }

    /* JADX INFO: renamed from: b0.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static final class C0140f {

        /* JADX INFO: renamed from: b0.f$f$a */
        /* JADX INFO: compiled from: ResourcesCompat.java */
        static class a {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            a.a(theme);
        }
    }

    private static void a(d dVar, int i5, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f13124c) {
            try {
                WeakHashMap<d, SparseArray<c>> weakHashMap = f13123b;
                SparseArray<c> sparseArray = weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i5, new c(colorStateList, dVar.f13128a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f13127c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList b(d dVar, int i5) {
        c cVar;
        synchronized (f13124c) {
            try {
                SparseArray<c> sparseArray = f13123b.get(dVar);
                if (sparseArray != null && sparseArray.size() > 0 && (cVar = sparseArray.get(i5)) != null) {
                    if (cVar.f13126b.equals(dVar.f13128a.getConfiguration())) {
                        Resources.Theme theme = dVar.f13129b;
                        if (theme != null || cVar.f13127c != 0) {
                            if (theme != null) {
                            }
                        }
                        return cVar.f13125a;
                    }
                    sparseArray.remove(i5);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface c(Context context, int i5) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return n(context, i5, new TypedValue(), 0, null, null, false, true);
    }

    public static int d(Resources resources, int i5, Resources.Theme theme) throws Resources.NotFoundException {
        return b.a(resources, i5, theme);
    }

    public static ColorStateList e(Resources resources, int i5, Resources.Theme theme) throws Resources.NotFoundException {
        d dVar = new d(resources, theme);
        ColorStateList colorStateListB = b(dVar, i5);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListL = l(resources, i5, theme);
        if (colorStateListL == null) {
            return b.b(resources, i5, theme);
        }
        a(dVar, i5, colorStateListL, theme);
        return colorStateListL;
    }

    public static Drawable f(Resources resources, int i5, Resources.Theme theme) throws Resources.NotFoundException {
        return a.a(resources, i5, theme);
    }

    public static Drawable g(Resources resources, int i5, int i6, Resources.Theme theme) throws Resources.NotFoundException {
        return a.b(resources, i5, i6, theme);
    }

    public static Typeface h(Context context, int i5) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return n(context, i5, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface i(Context context, int i5, TypedValue typedValue, int i6, e eVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return n(context, i5, typedValue, i6, eVar, null, true, false);
    }

    public static void j(Context context, int i5, e eVar, Handler handler) throws Resources.NotFoundException {
        h.g(eVar);
        if (context.isRestricted()) {
            eVar.c(-4, handler);
        } else {
            n(context, i5, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    private static TypedValue k() {
        ThreadLocal<TypedValue> threadLocal = f13122a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList l(Resources resources, int i5, Resources.Theme theme) {
        if (m(resources, i5)) {
            return null;
        }
        try {
            return p007b0.c.a(resources, resources.getXml(i5), theme);
        } catch (Exception e5) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e5);
            return null;
        }
    }

    private static boolean m(Resources resources, int i5) {
        TypedValue typedValueK = k();
        resources.getValue(i5, typedValueK, true);
        int i6 = typedValueK.type;
        return i6 >= 28 && i6 <= 31;
    }

    private static Typeface n(Context context, int i5, TypedValue typedValue, int i6, e eVar, Handler handler, boolean z4, boolean z5) {
        Resources resources = context.getResources();
        resources.getValue(i5, typedValue, true);
        Typeface typefaceO = o(context, resources, typedValue, i5, i6, eVar, handler, z4, z5);
        if (typefaceO != null || eVar != null || z5) {
            return typefaceO;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i5) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    private static Typeface o(Context context, Resources resources, TypedValue typedValue, int i5, int i6, e eVar, Handler handler, boolean z4, boolean z5) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i5) + "\" (" + Integer.toHexString(i5) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (eVar != null) {
                eVar.c(-3, handler);
            }
            return null;
        }
        Typeface typefaceG = i.g(resources, i5, string, typedValue.assetCookie, i6);
        if (typefaceG != null) {
            if (eVar != null) {
                eVar.d(typefaceG, handler);
            }
            return typefaceG;
        }
        if (z5) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceE = i.e(context, resources, i5, string, typedValue.assetCookie, i6);
                if (eVar != null) {
                    if (typefaceE != null) {
                        eVar.d(typefaceE, handler);
                        return typefaceE;
                    }
                    eVar.c(-3, handler);
                }
                return typefaceE;
            }
            b0.d.b bVarB = p007b0.d.b(resources.getXml(i5), resources);
            if (bVarB == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (eVar != null) {
                    eVar.c(-3, handler);
                }
                return null;
            }
            try {
                return i.d(context, bVarB, resources, i5, string, typedValue.assetCookie, i6, eVar, handler, z4);
            } catch (IOException e5) {
                e = e5;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
                if (eVar != null) {
                    eVar.c(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e6) {
                e = e6;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e);
                if (eVar != null) {
                    eVar.c(-3, handler);
                }
                return null;
            }
        } catch (IOException e7) {
            e = e7;
        } catch (XmlPullParserException e8) {
            e = e8;
        }
    }
}
