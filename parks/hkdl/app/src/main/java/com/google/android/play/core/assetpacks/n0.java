package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class n0 {
    private static final xa0.h0 c = new xa0.h0("AssetPackStorage");
    private static final long d;
    private static final long e;
    private final Context a;
    private final e3 b;

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        d = timeUnit.toMillis(14L);
        e = timeUnit.toMillis(28L);
    }

    n0(Context context, e3 e3Var) {
        this.a = context;
        this.b = e3Var;
    }

    private static long h(File file, boolean z) {
        if (!file.exists()) {
            return -1L;
        }
        ArrayList arrayList = new ArrayList();
        if (z && file.listFiles().length > 1) {
            c.e("Multiple pack versions found, using highest version code.", new Object[0]);
        }
        try {
            for (File file2 : file.listFiles()) {
                if (!file2.getName().equals("stale.tmp")) {
                    arrayList.add(Long.valueOf(file2.getName()));
                }
            }
        } catch (NumberFormatException e2) {
            c.c(e2, "Corrupt asset pack directories.", new Object[0]);
        }
        if (arrayList.isEmpty()) {
            return -1L;
        }
        Collections.sort(arrayList);
        return ((Long) arrayList.get(arrayList.size() - 1)).longValue();
    }

    private final File i(String str) {
        return new File(l(), str);
    }

    private final File j(String str, int i, long j) {
        return new File(x(str, i, j), "merge.tmp");
    }

    private final File k(String str, int i, long j) {
        return new File(new File(new File(m(), str), String.valueOf(i)), String.valueOf(j));
    }

    private final File l() {
        return new File(this.a.getFilesDir(), "assetpacks");
    }

    private final File m() {
        return new File(l(), "_tmp");
    }

    private final List n() {
        ArrayList arrayList = new ArrayList();
        try {
            if (l().exists() && l().listFiles() != null) {
                for (File file : l().listFiles()) {
                    if (!file.getCanonicalPath().equals(m().getCanonicalPath())) {
                        arrayList.add(file);
                    }
                }
            }
            return arrayList;
        } catch (IOException e2) {
            c.b("Could not process directory while scanning installed packs. %s", e2);
            return arrayList;
        }
    }

    private static void o(File file) {
        if (file.listFiles() == null || file.listFiles().length <= 1) {
            return;
        }
        long jH = h(file, false);
        for (File file2 : file.listFiles()) {
            if (!file2.getName().equals(String.valueOf(jH)) && !file2.getName().equals("stale.tmp")) {
                p(file2);
            }
        }
    }

    private static boolean p(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zP = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                zP &= p(file2);
            }
        }
        if (file.delete()) {
            return zP;
        }
        return false;
    }

    final File A(String str, int i, long j, String str2) {
        return new File(C(str, i, j, str2), "checkpoint_ext.dat");
    }

    final File B(String str, int i, long j, String str2) {
        return new File(C(str, i, j, str2), "checkpoint.dat");
    }

    final File C(String str, int i, long j, String str2) {
        return new File(z(str, i, j), str2);
    }

    final File D(String str, int i, long j, String str2) {
        return new File(new File(new File(k(str, i, j), "_slices"), "_unverified"), str2);
    }

    final File E(String str, int i, long j, String str2) {
        return new File(new File(new File(k(str, i, j), "_slices"), "_verified"), str2);
    }

    final String F(String str) throws IOException {
        int length;
        File file = new File(l(), str);
        if (!file.exists()) {
            c.a("Pack not found with pack name: %s", str);
            return null;
        }
        File file2 = new File(file, String.valueOf(this.b.a()));
        if (!file2.exists()) {
            c.a("Pack not found with pack name: %s app version: %s", str, Integer.valueOf(this.b.a()));
            return null;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null || (length = fileArrListFiles.length) == 0) {
            c.a("No pack version found for pack name: %s app version: %s", str, Integer.valueOf(this.b.a()));
            return null;
        }
        if (length <= 1) {
            return fileArrListFiles[0].getCanonicalPath();
        }
        c.b("Multiple pack versions found for pack name: %s app version: %s", str, Integer.valueOf(this.b.a()));
        return null;
    }

    final Map G() {
        HashMap map = new HashMap();
        Iterator it = n().iterator();
        while (it.hasNext()) {
            String name = ((File) it.next()).getName();
            int iH = (int) h(i(name), true);
            long jH = h(u(name, iH), true);
            if (v(name, iH, jH).exists()) {
                map.put(name, Long.valueOf(jH));
            }
        }
        return map;
    }

    final Map H() {
        HashMap map = new HashMap();
        for (String str : I().keySet()) {
            map.put(str, Long.valueOf(s(str)));
        }
        return map;
    }

    final Map I() {
        HashMap map = new HashMap();
        try {
            for (File file : n()) {
                b bVarT = t(file.getName());
                if (bVarT != null) {
                    map.put(file.getName(), bVarT);
                }
            }
            return map;
        } catch (IOException e2) {
            c.b("Could not process directory while scanning installed packs: %s", e2);
            return map;
        }
    }

    final void J() {
        for (File file : n()) {
            if (file.listFiles() != null) {
                o(file);
                long jH = h(file, false);
                if (this.b.a() != jH) {
                    try {
                        new File(new File(file, String.valueOf(jH)), "stale.tmp").createNewFile();
                    } catch (IOException unused) {
                        c.b("Could not write staleness marker.", new Object[0]);
                    }
                }
                for (File file2 : file.listFiles()) {
                    o(file2);
                }
            }
        }
    }

    final void K() {
        if (m().exists()) {
            for (File file : m().listFiles()) {
                if (System.currentTimeMillis() - file.lastModified() > d) {
                    p(file);
                } else {
                    o(file);
                }
            }
        }
    }

    final void L() {
        for (File file : n()) {
            if (file.listFiles() != null) {
                for (File file2 : file.listFiles()) {
                    File file3 = new File(file2, "stale.tmp");
                    if (file3.exists() && System.currentTimeMillis() - file3.lastModified() > e) {
                        p(file2);
                    }
                }
            }
        }
    }

    final void M() {
        p(l());
    }

    final void a(String str, int i, long j, int i2) throws IOException {
        File fileJ = j(str, i, j);
        Properties properties = new Properties();
        properties.put("numberOfMerges", String.valueOf(i2));
        fileJ.getParentFile().mkdirs();
        fileJ.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(fileJ);
        properties.store(fileOutputStream, (String) null);
        fileOutputStream.close();
    }

    final void b(String str, int i, long j) {
        File fileI = i(str);
        if (fileI.exists()) {
            for (File file : fileI.listFiles()) {
                if (!file.getName().equals(String.valueOf(i)) && !file.getName().equals("stale.tmp")) {
                    p(file);
                } else if (file.getName().equals(String.valueOf(i))) {
                    for (File file2 : file.listFiles()) {
                        if (!file2.getName().equals(String.valueOf(j))) {
                            p(file2);
                        }
                    }
                }
            }
        }
    }

    final void c(List list) {
        int iA = this.b.a();
        for (File file : n()) {
            if (!list.contains(file.getName()) && h(file, true) != iA) {
                p(file);
            }
        }
    }

    final boolean d(String str) {
        if (i(str).exists()) {
            return p(i(str));
        }
        return true;
    }

    final boolean e(String str, int i, long j) {
        if (k(str, i, j).exists()) {
            return p(k(str, i, j));
        }
        return true;
    }

    final boolean f(String str, int i, long j) {
        if (v(str, i, j).exists()) {
            return p(v(str, i, j));
        }
        return true;
    }

    final boolean g(String str) {
        try {
            return F(str) != null;
        } catch (IOException unused) {
        }
    }

    final int q(String str) {
        return (int) h(i(str), true);
    }

    final int r(String str, int i, long j) throws IOException {
        File fileJ = j(str, i, j);
        if (!fileJ.exists()) {
            return 0;
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(fileJ);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("numberOfMerges") == null) {
                throw new m1("Merge checkpoint file corrupt.");
            }
            try {
                return Integer.parseInt(properties.getProperty("numberOfMerges"));
            } catch (NumberFormatException e2) {
                throw new m1("Merge checkpoint file corrupt.", e2);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    final long s(String str) {
        return h(u(str, (int) h(i(str), true)), true);
    }

    final b t(String str) throws IOException {
        String strF = F(str);
        if (strF == null) {
            return null;
        }
        File file = new File(strF, "assets");
        if (file.isDirectory()) {
            return new r0(0, strF, file.getCanonicalPath());
        }
        c.b("Failed to find assets directory: %s", file);
        return null;
    }

    final File u(String str, int i) {
        return new File(i(str), String.valueOf(i));
    }

    final File v(String str, int i, long j) {
        return new File(u(str, i), String.valueOf(j));
    }

    final File w(String str, int i, long j) {
        return new File(v(str, i, j), "_metadata");
    }

    final File x(String str, int i, long j) {
        return new File(k(str, i, j), "_packs");
    }

    final File y(String str, int i, long j) {
        return new File(w(str, i, j), "properties.dat");
    }

    final File z(String str, int i, long j) {
        return new File(new File(k(str, i, j), "_slices"), "_metadata");
    }
}
