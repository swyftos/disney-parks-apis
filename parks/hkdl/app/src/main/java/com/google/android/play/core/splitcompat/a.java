package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import eb0.f0;
import eb0.i0;
import eb0.j0;
import eb0.o0;
import fb0.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public class a {
    private static final AtomicReference e = new AtomicReference(null);
    public static final /* synthetic */ int f = 0;
    private final g a;
    private final eb0.u b;
    private final Set c = new HashSet();
    private final c d;

    private a(Context context) {
        try {
            g gVar = new g(context);
            this.a = gVar;
            this.d = new c(gVar);
            this.b = new eb0.u(context);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new w("Failed to initialize FileStorage", e2);
        }
    }

    public static boolean a(Context context) {
        return j(context, false);
    }

    public static boolean e(Context context) {
        return j(context, true);
    }

    public static boolean f() {
        return e.get() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set g() {
        HashSet hashSet;
        synchronized (this.c) {
            hashSet = new HashSet(this.c);
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Set set) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            g.l(this.a.g((String) it.next()));
        }
        this.b.b();
    }

    private final synchronized void i(Context context, boolean z) throws IOException {
        ZipFile zipFile;
        try {
            if (z) {
                this.a.k();
            } else {
                f.a().execute(new s(this));
            }
            String packageName = context.getPackageName();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                Set<v> setJ = this.a.j();
                Set setA = this.b.a();
                HashSet hashSet = new HashSet();
                Iterator it = setJ.iterator();
                while (it.hasNext()) {
                    String strB = ((v) it.next()).b();
                    if (arrayList.contains(strB) || setA.contains(j0.a(strB))) {
                        hashSet.add(strB);
                        it.remove();
                    }
                }
                if (z) {
                    h(hashSet);
                } else if (!hashSet.isEmpty()) {
                    f.a().execute(new t(this, hashSet));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = setJ.iterator();
                while (it2.hasNext()) {
                    String strB2 = ((v) it2.next()).b();
                    if (!j0.c(strB2)) {
                        hashSet2.add(strB2);
                    }
                }
                for (String str : arrayList) {
                    if (!j0.c(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<v> hashSet3 = new HashSet(setJ.size());
                for (v vVar : setJ) {
                    String strB3 = vVar.b();
                    int i = j0.d;
                    if (strB3.startsWith("config.") || hashSet2.contains(j0.a(vVar.b()))) {
                        hashSet3.add(vVar);
                    }
                }
                p pVar = new p(this.a);
                fb0.j jVarA = fb0.k.a();
                ClassLoader classLoader = context.getClassLoader();
                if (z) {
                    jVarA.a(classLoader, pVar.c());
                } else {
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        Set setB = pVar.b((v) it3.next());
                        if (setB == null) {
                            it3.remove();
                        } else {
                            jVarA.a(classLoader, setB);
                        }
                    }
                }
                HashSet hashSet4 = new HashSet();
                for (v vVar2 : hashSet3) {
                    try {
                        zipFile = new ZipFile(vVar2.a());
                        try {
                            ZipEntry entry = zipFile.getEntry("classes.dex");
                            zipFile.close();
                            if (entry == null || jVarA.b(classLoader, this.a.a(vVar2.b()), vVar2.a(), z)) {
                                hashSet4.add(vVar2.a());
                            } else {
                                LogInstrumentation.w("SplitCompat", "split was not installed ".concat(vVar2.a().toString()));
                            }
                        } catch (IOException e2) {
                            e = e2;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e3) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        zipFile = null;
                    }
                }
                this.d.a(context, hashSet4);
                HashSet hashSet5 = new HashSet();
                for (v vVar3 : hashSet3) {
                    if (hashSet4.contains(vVar3.a())) {
                        LogInstrumentation.d("SplitCompat", "Split '" + vVar3.b() + "' installation emulated");
                        hashSet5.add(vVar3.b());
                    } else {
                        LogInstrumentation.d("SplitCompat", "Split '" + vVar3.b() + "' installation not emulated.");
                    }
                }
                synchronized (this.c) {
                    this.c.addAll(hashSet5);
                }
            } catch (PackageManager.NameNotFoundException e5) {
                throw new IOException(String.format("Cannot load data for application '%s'", packageName), e5);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean j(Context context, boolean z) {
        boolean z2;
        final Context context2;
        if (k()) {
            return false;
        }
        AtomicReference atomicReference = e;
        a aVar = new a(context);
        while (true) {
            if (androidx.camera.view.i.a(atomicReference, (Object) null, aVar)) {
                z2 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z2 = false;
                break;
            }
        }
        a aVar2 = (a) e.get();
        if (z2) {
            context2 = context;
            f0.INSTANCE.zzb(new fb0.g(context2, f.a(), new fb0.i(context, aVar2.a, new fb0.d()), aVar2.a, new u()));
            i0.b(new r(aVar2));
            f.a().execute(new Runnable() { // from class: com.google.android.play.core.splitcompat.q
                @Override // java.lang.Runnable
                public final void run() {
                    Context context3 = context2;
                    int i = a.f;
                    try {
                        o0.h(context3).c(true);
                    } catch (SecurityException unused) {
                        LogInstrumentation.e("SplitCompat", "Failed to set broadcast receiver to always on.");
                    }
                }
            });
        } else {
            context2 = context;
        }
        try {
            aVar2.i(context2, z);
            return true;
        } catch (Exception e2) {
            LogInstrumentation.e("SplitCompat", "Error installing additional splits", e2);
            return false;
        }
    }

    private static boolean k() {
        return false;
    }
}
