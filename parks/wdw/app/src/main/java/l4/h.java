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

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f17465a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<b, SparseArray<a>> f17466b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f17467c = new Object();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f17468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f17469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f17470c;

        a(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f17468a = colorStateList;
            this.f17469b = configuration;
            this.f17470c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Resources f17471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Resources.Theme f17472b;

        b(Resources resources, Resources.Theme theme) {
            this.f17471a = resources;
            this.f17472b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f17471a.equals(bVar.f17471a) && x4.d.a(this.f17472b, bVar.f17472b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return x4.d.b(this.f17471a, this.f17472b);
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
                    this.f17475a.f(i6);
                }
            });
        }

        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: l4.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17473a.g(typeface);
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
        synchronized (f17467c) {
            try {
                WeakHashMap<b, SparseArray<a>> weakHashMap = f17466b;
                SparseArray<a> sparseArray = weakHashMap.get(bVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(bVar, sparseArray);
                }
                sparseArray.append(i6, new a(colorStateList, bVar.f17471a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f17470c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.res.ColorStateList b(l4.h.b r5, int r6) {
        /*
            java.lang.Object r0 = l4.h.f17467c
            monitor-enter(r0)
            java.util.WeakHashMap<l4.h$b, android.util.SparseArray<l4.h$a>> r1 = l4.h.f17466b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            l4.h$a r2 = (l4.h.a) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f17469b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f17471a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f17472b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f17470c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f17470c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f17468a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.h.b(l4.h$b, int):android.content.res.ColorStateList");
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
        ThreadLocal<TypedValue> threadLocal = f17465a;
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
