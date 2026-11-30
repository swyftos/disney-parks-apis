package com.google.android.play.core.splitcompat;

import android.os.Build;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public final class p {
    private static final Pattern b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");
    private final g a;

    p(g gVar) throws IOException {
        this.a = gVar;
    }

    static /* bridge */ /* synthetic */ Set a(p pVar, Set set, v vVar, ZipFile zipFile) throws IOException {
        HashSet hashSet = new HashSet();
        pVar.f(vVar, set, new l(pVar, hashSet, vVar, zipFile));
        return hashSet;
    }

    private static void e(v vVar, m mVar) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(vVar.a());
            try {
                String strB = vVar.b();
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = b.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        LogInstrumentation.d("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", strB, strGroup2, strGroup));
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new o(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str)) {
                        LogInstrumentation.d("SplitCompat", String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", str));
                        for (o oVar : (Set) map.get(str)) {
                            if (map2.containsKey(oVar.a)) {
                                LogInstrumentation.d("SplitCompat", String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", oVar.a, str));
                            } else {
                                map2.put(oVar.a, oVar);
                                LogInstrumentation.d("SplitCompat", String.format("NativeLibraryExtractor: using library %s for ABI %s", oVar.a, str));
                            }
                        }
                    } else {
                        LogInstrumentation.d("SplitCompat", String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", str));
                    }
                }
                mVar.a(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e) {
                e = e;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e2);
                    }
                }
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
            zipFile = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(v vVar, Set set, n nVar) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            File fileC = this.a.c(vVar.b(), oVar.a);
            boolean z = false;
            if (fileC.exists() && fileC.length() == oVar.b.getSize() && g.p(fileC)) {
                z = true;
            }
            nVar.a(oVar, fileC, z);
        }
    }

    final Set b(v vVar) throws IllegalAccessException, IOException, InvocationTargetException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        e(vVar, new j(this, vVar, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }

    final Set c() throws IllegalAccessException, IOException, InvocationTargetException {
        LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: synchronizing native libraries");
        Set<v> setJ = this.a.j();
        for (String str : this.a.h()) {
            Iterator it = setJ.iterator();
            do {
                if (!it.hasNext()) {
                    LogInstrumentation.i("SplitCompat", String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", str));
                    this.a.n(str);
                    break;
                }
            } while (!((v) it.next()).b().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (v vVar : setJ) {
            HashSet hashSet2 = new HashSet();
            e(vVar, new k(this, hashSet2, vVar));
            for (File file : this.a.i(vVar.b())) {
                if (!hashSet2.contains(file)) {
                    LogInstrumentation.i("SplitCompat", String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", file.getAbsolutePath(), vVar.b(), vVar.a().getAbsolutePath()));
                    this.a.o(file);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }
}
