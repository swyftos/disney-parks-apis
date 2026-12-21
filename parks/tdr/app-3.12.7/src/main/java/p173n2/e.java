package p173n2;

import Eb.n;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p303x2.t;
import p329z2.h;

/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, com.airbnb.lottie.b<p173n2.d>> f48758a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f48759b = {80, 75, 3, 4};

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class a implements p173n2.g<p173n2.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f48760a;

        a(String str) {
            this.f48760a = str;
        }

        @Override // p173n2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p173n2.d dVar) {
            e.f48758a.remove(this.f48760a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class b implements p173n2.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f48761a;

        b(String str) {
            this.f48761a = str;
        }

        @Override // p173n2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            e.f48758a.remove(this.f48761a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class c implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f48762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f48763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f48764c;

        c(Context context, String str, String str2) {
            this.f48762a = context;
            this.f48763b = str;
            this.f48764c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            k<p173n2.d> kVarC = p173n2.c.d(this.f48762a).c(this.f48763b, this.f48764c);
            if (this.f48764c != null && kVarC.b() != null) {
                p238s2.g.b().c(this.f48764c, kVarC.b());
            }
            return kVarC;
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class d implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f48765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f48766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f48767c;

        d(Context context, String str, String str2) {
            this.f48765a = context;
            this.f48766b = str;
            this.f48767c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            return e.g(this.f48765a, this.f48766b, this.f48767c);
        }
    }

    /* JADX INFO: renamed from: n2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class CallableC0453e implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f48768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f48769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f48770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f48771d;

        CallableC0453e(WeakReference weakReference, Context context, int i10, String str) {
            this.f48768a = weakReference;
            this.f48769b = context;
            this.f48770c = i10;
            this.f48771d = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            Context context = (Context) this.f48768a.get();
            if (context == null) {
                context = this.f48769b;
            }
            return e.p(context, this.f48770c, this.f48771d);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class f implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f48772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f48773b;

        f(InputStream inputStream, String str) {
            this.f48772a = inputStream;
            this.f48773b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            return e.i(this.f48772a, this.f48773b);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class g implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p173n2.d f48774a;

        g(p173n2.d dVar) {
            this.f48774a = dVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            return new k<>(this.f48774a);
        }
    }

    private static com.airbnb.lottie.b<p173n2.d> b(String str, Callable<k<p173n2.d>> callable) {
        p173n2.d dVarA = str == null ? null : p238s2.g.b().a(str);
        if (dVarA != null) {
            return new com.airbnb.lottie.b<>(new g(dVarA));
        }
        if (str != null) {
            Map<String, com.airbnb.lottie.b<p173n2.d>> map = f48758a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.airbnb.lottie.b<p173n2.d> bVar = new com.airbnb.lottie.b<>(callable);
        if (str != null) {
            bVar.f(new a(str));
            bVar.e(new b(str));
            f48758a.put(str, bVar);
        }
        return bVar;
    }

    private static p173n2.f c(p173n2.d dVar, String str) {
        for (p173n2.f fVar : dVar.j().values()) {
            if (fVar.b().equals(str)) {
                return fVar;
            }
        }
        return null;
    }

    public static com.airbnb.lottie.b<p173n2.d> d(Context context, String str) {
        return e(context, str, "asset_" + str);
    }

    public static com.airbnb.lottie.b<p173n2.d> e(Context context, String str, String str2) {
        return b(str2, new d(context.getApplicationContext(), str, str2));
    }

    public static k<p173n2.d> f(Context context, String str) {
        return g(context, str, "asset_" + str);
    }

    public static k<p173n2.d> g(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return i(context.getAssets().open(str), str2);
            }
            return s(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new k<>((Throwable) e10);
        }
    }

    public static com.airbnb.lottie.b<p173n2.d> h(InputStream inputStream, String str) {
        return b(str, new f(inputStream, str));
    }

    public static k<p173n2.d> i(InputStream inputStream, String str) {
        return j(inputStream, str, true);
    }

    private static k<p173n2.d> j(InputStream inputStream, String str, boolean z10) {
        try {
            return k(p316y2.c.T(n.b(n.f(inputStream))), str);
        } finally {
            if (z10) {
                h.c(inputStream);
            }
        }
    }

    public static k<p173n2.d> k(p316y2.c cVar, String str) {
        return l(cVar, str, true);
    }

    private static k<p173n2.d> l(p316y2.c cVar, String str, boolean z10) {
        try {
            p173n2.d dVarA = t.a(cVar);
            if (str != null) {
                p238s2.g.b().c(str, dVarA);
            }
            return new k<>(dVarA);
        } catch (Exception e10) {
            return new k<>((Throwable) e10);
        } finally {
            if (z10) {
                h.c(cVar);
            }
        }
    }

    public static com.airbnb.lottie.b<p173n2.d> m(Context context, int i10) {
        return n(context, i10, w(context, i10));
    }

    public static com.airbnb.lottie.b<p173n2.d> n(Context context, int i10, String str) {
        return b(str, new CallableC0453e(new WeakReference(context), context.getApplicationContext(), i10, str));
    }

    public static k<p173n2.d> o(Context context, int i10) {
        return p(context, i10, w(context, i10));
    }

    public static k<p173n2.d> p(Context context, int i10, String str) {
        try {
            Eb.f fVarB = n.b(n.f(context.getResources().openRawResource(i10)));
            return v(fVarB).booleanValue() ? s(new ZipInputStream(fVarB.U0()), str) : i(fVarB.U0(), str);
        } catch (Resources.NotFoundException e10) {
            return new k<>((Throwable) e10);
        }
    }

    public static com.airbnb.lottie.b<p173n2.d> q(Context context, String str) {
        return r(context, str, "url_" + str);
    }

    public static com.airbnb.lottie.b<p173n2.d> r(Context context, String str, String str2) {
        return b(str2, new c(context, str, str2));
    }

    public static k<p173n2.d> s(ZipInputStream zipInputStream, String str) {
        try {
            return t(zipInputStream, str);
        } finally {
            h.c(zipInputStream);
        }
    }

    private static k<p173n2.d> t(ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            p173n2.d dVarB = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    dVarB = l(p316y2.c.T(n.b(n.f(zipInputStream))), null, false).b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (dVarB == null) {
                return new k<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                p173n2.f fVarC = c(dVarB, (String) entry.getKey());
                if (fVarC != null) {
                    fVarC.f(h.l((Bitmap) entry.getValue(), fVarC.e(), fVarC.c()));
                }
            }
            for (Map.Entry<String, p173n2.f> entry2 : dVarB.j().entrySet()) {
                if (entry2.getValue().a() == null) {
                    return new k<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().b()));
                }
            }
            if (str != null) {
                p238s2.g.b().c(str, dVarB);
            }
            return new k<>(dVarB);
        } catch (IOException e10) {
            return new k<>((Throwable) e10);
        }
    }

    private static boolean u(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean v(Eb.f fVar) {
        try {
            Eb.f fVarPeek = fVar.peek();
            for (byte b10 : f48759b) {
                if (fVarPeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            fVarPeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            p329z2.d.b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        }
    }

    private static String w(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(u(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }
}
