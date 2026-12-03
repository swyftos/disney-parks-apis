package p072o2;

import A2.h;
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
import p120y2.t;

/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, com.airbnb.lottie.b<p072o2.d>> f19164a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f19165b = {80, 75, 3, 4};

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class a implements p072o2.g<p072o2.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19166a;

        a(String str) {
            this.f19166a = str;
        }

        @Override // p072o2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p072o2.d dVar) {
            e.f19164a.remove(this.f19166a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class b implements p072o2.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19167a;

        b(String str) {
            this.f19167a = str;
        }

        @Override // p072o2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            e.f19164a.remove(this.f19167a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class c implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f19170c;

        c(Context context, String str, String str2) {
            this.f19168a = context;
            this.f19169b = str;
            this.f19170c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            k<p072o2.d> kVarC = p072o2.c.d(this.f19168a).c(this.f19169b, this.f19170c);
            if (this.f19170c != null && kVarC.b() != null) {
                p097t2.g.b().c(this.f19170c, kVarC.b());
            }
            return kVarC;
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class d implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f19173c;

        d(Context context, String str, String str2) {
            this.f19171a = context;
            this.f19172b = str;
            this.f19173c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            return e.g(this.f19171a, this.f19172b, this.f19173c);
        }
    }

    /* JADX INFO: renamed from: o2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class CallableC0198e implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f19174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f19175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f19176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f19177d;

        CallableC0198e(WeakReference weakReference, Context context, int i5, String str) {
            this.f19174a = weakReference;
            this.f19175b = context;
            this.f19176c = i5;
            this.f19177d = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            Context context = (Context) this.f19174a.get();
            if (context == null) {
                context = this.f19175b;
            }
            return e.p(context, this.f19176c, this.f19177d);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class f implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f19178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19179b;

        f(InputStream inputStream, String str) {
            this.f19178a = inputStream;
            this.f19179b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            return e.i(this.f19178a, this.f19179b);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class g implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p072o2.d f19180a;

        g(p072o2.d dVar) {
            this.f19180a = dVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            return new k<>(this.f19180a);
        }
    }

    private static com.airbnb.lottie.b<p072o2.d> b(String str, Callable<k<p072o2.d>> callable) {
        p072o2.d dVarA = str == null ? null : p097t2.g.b().a(str);
        if (dVarA != null) {
            return new com.airbnb.lottie.b<>(new g(dVarA));
        }
        if (str != null) {
            Map<String, com.airbnb.lottie.b<p072o2.d>> map = f19164a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.airbnb.lottie.b<p072o2.d> bVar = new com.airbnb.lottie.b<>(callable);
        if (str != null) {
            bVar.f(new a(str));
            bVar.e(new b(str));
            f19164a.put(str, bVar);
        }
        return bVar;
    }

    private static p072o2.f c(p072o2.d dVar, String str) {
        for (p072o2.f fVar : dVar.j().values()) {
            if (fVar.b().equals(str)) {
                return fVar;
            }
        }
        return null;
    }

    public static com.airbnb.lottie.b<p072o2.d> d(Context context, String str) {
        return e(context, str, "asset_" + str);
    }

    public static com.airbnb.lottie.b<p072o2.d> e(Context context, String str, String str2) {
        return b(str2, new d(context.getApplicationContext(), str, str2));
    }

    public static k<p072o2.d> f(Context context, String str) {
        return g(context, str, "asset_" + str);
    }

    public static k<p072o2.d> g(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return i(context.getAssets().open(str), str2);
            }
            return s(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e5) {
            return new k<>((Throwable) e5);
        }
    }

    public static com.airbnb.lottie.b<p072o2.d> h(InputStream inputStream, String str) {
        return b(str, new f(inputStream, str));
    }

    public static k<p072o2.d> i(InputStream inputStream, String str) {
        return j(inputStream, str, true);
    }

    private static k<p072o2.d> j(InputStream inputStream, String str, boolean z4) {
        try {
            return k(p125z2.c.T(n.b(n.f(inputStream))), str);
        } finally {
            if (z4) {
                h.c(inputStream);
            }
        }
    }

    public static k<p072o2.d> k(p125z2.c cVar, String str) {
        return l(cVar, str, true);
    }

    private static k<p072o2.d> l(p125z2.c cVar, String str, boolean z4) {
        try {
            p072o2.d dVarA = t.a(cVar);
            if (str != null) {
                p097t2.g.b().c(str, dVarA);
            }
            return new k<>(dVarA);
        } catch (Exception e5) {
            return new k<>((Throwable) e5);
        } finally {
            if (z4) {
                h.c(cVar);
            }
        }
    }

    public static com.airbnb.lottie.b<p072o2.d> m(Context context, int i5) {
        return n(context, i5, w(context, i5));
    }

    public static com.airbnb.lottie.b<p072o2.d> n(Context context, int i5, String str) {
        return b(str, new CallableC0198e(new WeakReference(context), context.getApplicationContext(), i5, str));
    }

    public static k<p072o2.d> o(Context context, int i5) {
        return p(context, i5, w(context, i5));
    }

    public static k<p072o2.d> p(Context context, int i5, String str) {
        try {
            Eb.f fVarB = n.b(n.f(context.getResources().openRawResource(i5)));
            return v(fVarB).booleanValue() ? s(new ZipInputStream(fVarB.T0()), str) : i(fVarB.T0(), str);
        } catch (Resources.NotFoundException e5) {
            return new k<>((Throwable) e5);
        }
    }

    public static com.airbnb.lottie.b<p072o2.d> q(Context context, String str) {
        return r(context, str, "url_" + str);
    }

    public static com.airbnb.lottie.b<p072o2.d> r(Context context, String str, String str2) {
        return b(str2, new c(context, str, str2));
    }

    public static k<p072o2.d> s(ZipInputStream zipInputStream, String str) {
        try {
            return t(zipInputStream, str);
        } finally {
            h.c(zipInputStream);
        }
    }

    private static k<p072o2.d> t(ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            p072o2.d dVarB = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    dVarB = l(p125z2.c.T(n.b(n.f(zipInputStream))), null, false).b();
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
                p072o2.f fVarC = c(dVarB, (String) entry.getKey());
                if (fVarC != null) {
                    fVarC.f(h.l((Bitmap) entry.getValue(), fVarC.e(), fVarC.c()));
                }
            }
            for (Map.Entry<String, p072o2.f> entry2 : dVarB.j().entrySet()) {
                if (entry2.getValue().a() == null) {
                    return new k<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().b()));
                }
            }
            if (str != null) {
                p097t2.g.b().c(str, dVarB);
            }
            return new k<>(dVarB);
        } catch (IOException e5) {
            return new k<>((Throwable) e5);
        }
    }

    private static boolean u(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean v(Eb.f fVar) {
        try {
            Eb.f fVarPeek = fVar.peek();
            for (byte b5 : f19165b) {
                if (fVarPeek.readByte() != b5) {
                    return Boolean.FALSE;
                }
            }
            fVarPeek.close();
            return Boolean.TRUE;
        } catch (Exception e5) {
            A2.d.b("Failed to check zip file header", e5);
            return Boolean.FALSE;
        }
    }

    private static String w(Context context, int i5) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(u(context) ? "_night_" : "_day_");
        sb.append(i5);
        return sb.toString();
    }
}
