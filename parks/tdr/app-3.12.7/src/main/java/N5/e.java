package N5;

import I5.o;
import J5.h;
import K5.A;
import K5.B;
import L5.g;
import P5.i;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f9250d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9251e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f9252f = new g();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Comparator<? super File> f9253g = new Comparator() { // from class: N5.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final FilenameFilter f9254h = new FilenameFilter() { // from class: N5.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f9255a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f9256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f9257c;

    public e(f fVar, i iVar) {
        this.f9256b = fVar;
        this.f9257c = iVar;
    }

    private void A(String str, long j10) {
        boolean z10;
        List<File> listP = this.f9256b.p(str, f9254h);
        if (listP.isEmpty()) {
            F5.f.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listP);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listP.iterator();
        loop0: while (true) {
            z10 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File next = it.next();
                try {
                    arrayList.add(f9252f.g(y(next)));
                    if (z10 || s(next.getName())) {
                        z10 = true;
                    }
                } catch (IOException e10) {
                    F5.f.f().l("Could not add event to report for " + next, e10);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            B(this.f9256b.o(str, "report"), arrayList, j10, z10, h.f(str, this.f9256b));
            return;
        }
        F5.f.f().k("Could not parse event files for session " + str);
    }

    private void B(File file, List<A.e.d> list, long j10, boolean z10, String str) {
        try {
            g gVar = f9252f;
            A aL = gVar.D(y(file)).n(j10, z10, str).l(B.a(list));
            A.e eVarJ = aL.j();
            if (eVarJ == null) {
                return;
            }
            D(z10 ? this.f9256b.j(eVarJ.h()) : this.f9256b.l(eVarJ.h()), gVar.E(aL));
        } catch (IOException e10) {
            F5.f.f().l("Could not synthesize final report file for " + file, e10);
        }
    }

    private int C(String str, int i10) {
        List<File> listP = this.f9256b.p(str, new FilenameFilter() { // from class: N5.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return e.t(file, str2);
            }
        });
        Collections.sort(listP, new Comparator() { // from class: N5.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.v((File) obj, (File) obj2);
            }
        });
        return f(listP, i10);
    }

    private static void D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f9250d);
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

    private static void E(File file, String str, long j10) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f9250d);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j10));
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
        this.f9256b.b();
        SortedSet<String> sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() > 8) {
            while (sortedSetP.size() > 8) {
                String strLast = sortedSetP.last();
                F5.f.f().b("Removing session over cap: " + strLast);
                this.f9256b.c(strLast);
                sortedSetP.remove(strLast);
            }
        }
        return sortedSetP;
    }

    private static int f(List<File> list, int i10) {
        int size = list.size();
        for (File file : list) {
            if (size <= i10) {
                break;
            }
            f.s(file);
            size--;
        }
        return size;
    }

    private void g() {
        int i10 = this.f9257c.b().f9785a.f9796b;
        List<File> listN = n();
        int size = listN.size();
        if (size <= i10) {
            return;
        }
        Iterator<File> it = listN.subList(i10, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static long h(long j10) {
        return j10 * 1000;
    }

    private void j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static String m(int i10, boolean z10) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i10)) + (z10 ? "_" : "");
    }

    private List<File> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f9256b.k());
        arrayList.addAll(this.f9256b.h());
        Comparator<? super File> comparator = f9253g;
        Collections.sort(arrayList, comparator);
        List<File> listM = this.f9256b.m();
        Collections.sort(listM, comparator);
        arrayList.addAll(listM);
        return arrayList;
    }

    private static String o(String str) {
        return str.substring(0, f9251e);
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
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f9250d);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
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
            g gVar = f9252f;
            D(this.f9256b.g(str), gVar.E(gVar.D(y(file)).m(dVar)));
        } catch (IOException e10) {
            F5.f.f().l("Could not synthesize final native report file for " + file, e10);
        }
    }

    public void i() {
        j(this.f9256b.m());
        j(this.f9256b.k());
        j(this.f9256b.h());
    }

    public void k(String str, long j10) {
        for (String str2 : e(str)) {
            F5.f.f().i("Finalizing report for session " + str2);
            A(str2, j10);
            this.f9256b.c(str2);
        }
        g();
    }

    public void l(String str, A.d dVar) {
        File fileO = this.f9256b.o(str, "report");
        F5.f.f().b("Writing native session report for " + str + " to file: " + fileO);
        z(fileO, dVar, str);
    }

    public SortedSet<String> p() {
        return new TreeSet(this.f9256b.d()).descendingSet();
    }

    public long q(String str) {
        return this.f9256b.o(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.f9256b.m().isEmpty() && this.f9256b.k().isEmpty() && this.f9256b.h().isEmpty()) ? false : true;
    }

    public List<o> u() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        for (File file : listN) {
            try {
                arrayList.add(o.a(f9252f.D(y(file)), file.getName(), file));
            } catch (IOException e10) {
                F5.f.f().l("Could not load report file " + file + "; deleting", e10);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(A.e.d dVar, String str, boolean z10) {
        int i10 = this.f9257c.b().f9785a.f9795a;
        try {
            D(this.f9256b.o(str, m(this.f9255a.getAndIncrement(), z10)), f9252f.h(dVar));
        } catch (IOException e10) {
            F5.f.f().l("Could not persist event for session " + str, e10);
        }
        C(str, i10);
    }

    public void x(A a10) {
        A.e eVarJ = a10.j();
        if (eVarJ == null) {
            F5.f.f().b("Could not get session for report");
            return;
        }
        String strH = eVarJ.h();
        try {
            D(this.f9256b.o(strH, "report"), f9252f.E(a10));
            E(this.f9256b.o(strH, "start-time"), "", eVarJ.k());
        } catch (IOException e10) {
            F5.f.f().c("Could not persist report for session " + strH, e10);
        }
    }
}
