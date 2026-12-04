package Q5;

import L5.o;
import M5.h;
import N5.A;
import N5.B;
import O5.g;
import S5.i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class e {
    private static final Charset d = Charset.forName("UTF-8");
    private static final int e = 15;
    private static final g f = new g();
    private static final Comparator<? super File> g = new Comparator() { // from class: Q5.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };
    private static final FilenameFilter h = new FilenameFilter() { // from class: Q5.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };
    private final AtomicInteger a = new AtomicInteger(0);
    private final f b;
    private final i c;

    public e(f fVar, i iVar) {
        this.b = fVar;
        this.c = iVar;
    }

    private void A(String str, long j) {
        boolean z;
        List<File> listP = this.b.p(str, h);
        if (listP.isEmpty()) {
            I5.f.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listP);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listP.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File next = it.next();
                try {
                    arrayList.add(f.g(y(next)));
                    if (z || s(next.getName())) {
                        z = true;
                    }
                } catch (IOException e2) {
                    I5.f.f().l("Could not add event to report for " + next, e2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            B(this.b.o(str, "report"), arrayList, j, z, h.f(str, this.b));
            return;
        }
        I5.f.f().k("Could not parse event files for session " + str);
    }

    private void B(File file, List<A.e.d> list, long j, boolean z, String str) {
        try {
            g gVar = f;
            A aL = gVar.D(y(file)).n(j, z, str).l(B.a(list));
            A.e eVarJ = aL.j();
            if (eVarJ == null) {
                return;
            }
            D(z ? this.b.j(eVarJ.h()) : this.b.l(eVarJ.h()), gVar.E(aL));
        } catch (IOException e2) {
            I5.f.f().l("Could not synthesize final report file for " + file, e2);
        }
    }

    private int C(String str, int i) {
        List<File> listP = this.b.p(str, new FilenameFilter() { // from class: Q5.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return e.t(file, str2);
            }
        });
        Collections.sort(listP, new Comparator() { // from class: Q5.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.v((File) obj, (File) obj2);
            }
        });
        return f(listP, i);
    }

    private static void D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void E(File file, String str, long j) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private SortedSet<String> e(String str) {
        this.b.b();
        SortedSet<String> sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() > 8) {
            while (sortedSetP.size() > 8) {
                String strLast = sortedSetP.last();
                I5.f.f().b("Removing session over cap: " + strLast);
                this.b.c(strLast);
                sortedSetP.remove(strLast);
            }
        }
        return sortedSetP;
    }

    private static int f(List<File> list, int i) {
        int size = list.size();
        for (File file : list) {
            if (size <= i) {
                break;
            }
            f.s(file);
            size--;
        }
        return size;
    }

    private void g() {
        int i = this.c.b().a.b;
        List<File> listN = n();
        int size = listN.size();
        if (size <= i) {
            return;
        }
        Iterator<File> it = listN.subList(i, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static long h(long j) {
        return j * 1000;
    }

    private void j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static String m(int i, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i)) + (z ? "_" : "");
    }

    private List<File> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.k());
        arrayList.addAll(this.b.h());
        Comparator<? super File> comparator = g;
        Collections.sort(arrayList, comparator);
        List<File> listM = this.b.m();
        Collections.sort(listM, comparator);
        arrayList.addAll(listM);
        return arrayList;
    }

    private static String o(String str) {
        return str.substring(0, e);
    }

    private static boolean s(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int v(File file, File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    private static String y(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), d);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private void z(File file, A.d dVar, String str) {
        try {
            g gVar = f;
            D(this.b.g(str), gVar.E(gVar.D(y(file)).m(dVar)));
        } catch (IOException e2) {
            I5.f.f().l("Could not synthesize final native report file for " + file, e2);
        }
    }

    public void i() {
        j(this.b.m());
        j(this.b.k());
        j(this.b.h());
    }

    public void k(String str, long j) {
        for (String str2 : e(str)) {
            I5.f.f().i("Finalizing report for session " + str2);
            A(str2, j);
            this.b.c(str2);
        }
        g();
    }

    public void l(String str, A.d dVar) {
        File fileO = this.b.o(str, "report");
        I5.f.f().b("Writing native session report for " + str + " to file: " + fileO);
        z(fileO, dVar, str);
    }

    public SortedSet<String> p() {
        return new TreeSet(this.b.d()).descendingSet();
    }

    public long q(String str) {
        return this.b.o(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.b.m().isEmpty() && this.b.k().isEmpty() && this.b.h().isEmpty()) ? false : true;
    }

    public List<o> u() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        for (File file : listN) {
            try {
                arrayList.add(o.a(f.D(y(file)), file.getName(), file));
            } catch (IOException e2) {
                I5.f.f().l("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(A.e.d dVar, String str, boolean z) {
        int i = this.c.b().a.a;
        try {
            D(this.b.o(str, m(this.a.getAndIncrement(), z)), f.h(dVar));
        } catch (IOException e2) {
            I5.f.f().l("Could not persist event for session " + str, e2);
        }
        C(str, i);
    }

    public void x(A a) {
        A.e eVarJ = a.j();
        if (eVarJ == null) {
            I5.f.f().b("Could not get session for report");
            return;
        }
        String strH = eVarJ.h();
        try {
            D(this.b.o(strH, "report"), f.E(a));
            E(this.b.o(strH, "start-time"), "", eVarJ.k());
        } catch (IOException e2) {
            I5.f.f().c("Could not persist report for session " + strH, e2);
        }
    }
}
