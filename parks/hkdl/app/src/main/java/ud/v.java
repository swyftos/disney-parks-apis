package ud;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.q0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class v {
    private static final Map<String, com.airbnb.lottie.r<j>> a = new HashMap();
    private static final Set<h0> b = new HashSet();
    private static final byte[] c = {80, 75, 3, 4};
    private static final byte[] d = {31, -117, 8};

    private static f0<j> A(he.c cVar, String str, boolean z) {
        try {
            j jVarB = str == null ? null : be.g.c().b(str);
            if (jVarB != null) {
                return new f0<>(jVarB);
            }
            j jVarA = ge.w.a(cVar);
            if (str != null) {
                be.g.c().d(str, jVarA);
            }
            return new f0<>(jVarA);
        } catch (Exception e) {
            return new f0<>((Throwable) e);
        } finally {
            if (z) {
                ie.l.c(cVar);
            }
        }
    }

    public static f0<j> B(q0 q0Var, String str) {
        return C(q0Var, str, true);
    }

    public static f0<j> C(q0 q0Var, String str, boolean z) {
        return A(he.c.F(okio.a0.c(q0Var)), str, z);
    }

    public static com.airbnb.lottie.r<j> D(final String str, final String str2) {
        return l(str2, new Callable() { // from class: ud.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.E(str, str2);
            }
        }, null);
    }

    public static f0<j> E(String str, String str2) {
        return B(okio.a0.j(new ByteArrayInputStream(str.getBytes())), str2);
    }

    public static com.airbnb.lottie.r<j> F(Context context, int i) {
        return G(context, i, V(context, i));
    }

    public static com.airbnb.lottie.r<j> G(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return l(str, new Callable() { // from class: ud.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.d(weakReference, applicationContext, i, str);
            }
        }, null);
    }

    public static f0<j> H(Context context, int i) {
        return I(context, i, V(context, i));
    }

    public static f0<j> I(Context context, int i, String str) {
        j jVarB = str == null ? null : be.g.c().b(str);
        if (jVarB != null) {
            return new f0<>(jVarB);
        }
        try {
            BufferedSource bufferedSourceC = okio.a0.c(okio.a0.j(context.getResources().openRawResource(i)));
            if (S(bufferedSourceC).booleanValue()) {
                return N(context, new ZipInputStream(bufferedSourceC.i2()), str);
            }
            if (!Q(bufferedSourceC).booleanValue()) {
                return y(he.c.F(bufferedSourceC), str);
            }
            try {
                return w(new GZIPInputStream(bufferedSourceC.i2()), str);
            } catch (IOException e) {
                return new f0<>((Throwable) e);
            }
        } catch (Resources.NotFoundException e2) {
            return new f0<>((Throwable) e2);
        }
    }

    public static com.airbnb.lottie.r<j> J(Context context, String str) {
        return K(context, str, "url_" + str);
    }

    public static com.airbnb.lottie.r<j> K(final Context context, final String str, final String str2) {
        return l(str2, new Callable() { // from class: ud.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.c(context, str, str2);
            }
        }, null);
    }

    public static com.airbnb.lottie.r<j> L(final Context context, final ZipInputStream zipInputStream, final String str) {
        return l(str, new Callable() { // from class: ud.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.N(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: ud.t
            @Override // java.lang.Runnable
            public final void run() {
                ie.l.c(zipInputStream);
            }
        });
    }

    public static com.airbnb.lottie.r<j> M(ZipInputStream zipInputStream, String str) {
        return L(null, zipInputStream, str);
    }

    public static f0<j> N(Context context, ZipInputStream zipInputStream, String str) {
        return O(context, zipInputStream, str, true);
    }

    public static f0<j> O(Context context, ZipInputStream zipInputStream, String str, boolean z) {
        try {
            return P(context, zipInputStream, str);
        } finally {
            if (z) {
                ie.l.c(zipInputStream);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014b A[Catch: IOException -> 0x02b0, TryCatch #4 {IOException -> 0x02b0, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:131:0x000f, inners: #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x014b, please report this as an issue */
    private static f0<j> P(Context context, ZipInputStream zipInputStream, String str) {
        j jVarB;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            jVarB = null;
        } else {
            try {
                jVarB = be.g.c().b(str);
            } catch (IOException e) {
                return new f0<>((Throwable) e);
            }
        }
        if (jVarB != null) {
            return new f0<>(jVarB);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        j jVarB2 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                jVarB2 = A(he.c.F(okio.a0.c(okio.a0.j(zipInputStream))), null, false).b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactoryInstrumentation.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new f0<>((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                ie.e.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            map2.put(str3, typefaceCreateFromFile);
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    ie.e.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                    Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        ie.e.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile2);
                    nextEntry = zipInputStream.getNextEntry();
                }
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (jVarB2 == null) {
            return new f0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            a0 a0VarO = o(jVarB2, (String) entry.getKey());
            if (a0VarO != null) {
                a0VarO.g(ie.l.m((Bitmap) entry.getValue(), a0VarO.f(), a0VarO.d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (be.c cVar : jVarB2.g().values()) {
                if (cVar.a().equals(entry2.getKey())) {
                    cVar.e((Typeface) entry2.getValue());
                    z = true;
                }
            }
            if (!z) {
                ie.e.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator<Map.Entry<String, a0>> it = jVarB2.j().entrySet().iterator();
            while (it.hasNext()) {
                a0 value = it.next().getValue();
                if (value == null) {
                    return null;
                }
                String strC = value.c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            value.g(ie.l.m(bitmapDecodeByteArray, value.f(), value.d()));
                        }
                    } catch (IllegalArgumentException e2) {
                        ie.e.d("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            be.g.c().d(str, jVarB2);
        }
        return new f0<>(jVarB2);
    }

    private static Boolean Q(BufferedSource bufferedSource) {
        return T(bufferedSource, d);
    }

    private static boolean R(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean S(BufferedSource bufferedSource) {
        return T(bufferedSource, c);
    }

    private static Boolean T(BufferedSource bufferedSource, byte[] bArr) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b2 : bArr) {
                if (bufferedSourcePeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            ie.e.b("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    private static void U(boolean z) {
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < arrayList.size(); i++) {
            ((h0) arrayList.get(i)).a(z);
        }
    }

    private static String V(Context context, int i) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(R(context) ? "_night_" : "_day_");
        sb2.append(i);
        return sb2.toString();
    }

    public static /* synthetic */ void b(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map<String, com.airbnb.lottie.r<j>> map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            U(true);
        }
    }

    public static /* synthetic */ f0 c(Context context, String str, String str2) {
        f0<j> f0VarC = f.j(context).c(context, str, str2);
        if (str2 != null && f0VarC.b() != null) {
            be.g.c().d(str2, f0VarC.b());
        }
        return f0VarC;
    }

    public static /* synthetic */ f0 d(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return I(context, i, str);
    }

    public static /* synthetic */ void k(String str, AtomicBoolean atomicBoolean, j jVar) {
        Map<String, com.airbnb.lottie.r<j>> map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            U(true);
        }
    }

    private static com.airbnb.lottie.r<j> l(final String str, Callable<f0<j>> callable, Runnable runnable) {
        j jVarB = str == null ? null : be.g.c().b(str);
        com.airbnb.lottie.r<j> rVar = jVarB != null ? new com.airbnb.lottie.r<>(jVarB) : null;
        if (str != null) {
            Map<String, com.airbnb.lottie.r<j>> map = a;
            if (map.containsKey(str)) {
                rVar = map.get(str);
            }
        }
        if (rVar != null) {
            if (runnable != null) {
                runnable.run();
            }
            return rVar;
        }
        com.airbnb.lottie.r<j> rVar2 = new com.airbnb.lottie.r<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            rVar2.d(new b0() { // from class: ud.u
                @Override // ud.b0
                public final void onResult(Object obj) {
                    v.k(str, atomicBoolean, (j) obj);
                }
            });
            rVar2.c(new b0() { // from class: ud.l
                @Override // ud.b0
                public final void onResult(Object obj) {
                    v.b(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, com.airbnb.lottie.r<j>> map2 = a;
                map2.put(str, rVar2);
                if (map2.size() == 1) {
                    U(false);
                }
            }
        }
        return rVar2;
    }

    public static void m(Context context) {
        n(context, true);
    }

    public static void n(Context context, boolean z) {
        fe.g gVarI;
        a.clear();
        be.g.c().a();
        if (!z || (gVarI = f.i(context)) == null) {
            return;
        }
        gVarI.a();
    }

    private static a0 o(j jVar, String str) {
        for (a0 a0Var : jVar.j().values()) {
            if (a0Var.c().equals(str)) {
                return a0Var;
            }
        }
        return null;
    }

    public static com.airbnb.lottie.r<j> p(Context context, String str) {
        return q(context, str, "asset_" + str);
    }

    public static com.airbnb.lottie.r<j> q(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return l(str2, new Callable() { // from class: ud.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.s(applicationContext, str, str2);
            }
        }, null);
    }

    public static f0<j> r(Context context, String str) {
        return s(context, str, "asset_" + str);
    }

    public static f0<j> s(Context context, String str, String str2) {
        j jVarB = str2 == null ? null : be.g.c().b(str2);
        if (jVarB != null) {
            return new f0<>(jVarB);
        }
        try {
            return u(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new f0<>((Throwable) e);
        }
    }

    public static com.airbnb.lottie.r<j> t(Context context, final InputStream inputStream, final String str) {
        final Context applicationContext = context == null ? null : context.getApplicationContext();
        return l(str, new Callable() { // from class: ud.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.u(applicationContext, inputStream, str);
            }
        }, null);
    }

    public static f0<j> u(Context context, InputStream inputStream, String str) {
        j jVarB = str == null ? null : be.g.c().b(str);
        if (jVarB != null) {
            return new f0<>(jVarB);
        }
        try {
            BufferedSource bufferedSourceC = okio.a0.c(okio.a0.j(inputStream));
            if (S(bufferedSourceC).booleanValue()) {
                return N(context, new ZipInputStream(bufferedSourceC.i2()), str);
            }
            return Q(bufferedSourceC).booleanValue() ? w(new GZIPInputStream(bufferedSourceC.i2()), str) : y(he.c.F(bufferedSourceC), str);
        } catch (IOException e) {
            return new f0<>((Throwable) e);
        }
    }

    public static com.airbnb.lottie.r<j> v(final InputStream inputStream, final String str) {
        return l(str, new Callable() { // from class: ud.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.w(inputStream, str);
            }
        }, new Runnable() { // from class: ud.n
            @Override // java.lang.Runnable
            public final void run() {
                ie.l.c(inputStream);
            }
        });
    }

    public static f0<j> w(InputStream inputStream, String str) {
        return x(inputStream, str, true);
    }

    public static f0<j> x(InputStream inputStream, String str, boolean z) {
        return C(okio.a0.j(inputStream), str, z);
    }

    public static f0<j> y(he.c cVar, String str) {
        return z(cVar, str, true);
    }

    public static f0<j> z(he.c cVar, String str, boolean z) {
        return A(cVar, str, z);
    }
}
