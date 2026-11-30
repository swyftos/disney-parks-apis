package n80;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import o80.i;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class d {
    protected final Set<String> a;
    protected final c.b b;
    protected final c.a c;
    protected boolean d;
    protected boolean e;
    protected c.d f;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        a(Context context, String str, String str2, c.InterfaceC0002c interfaceC0002c) {
            this.a = context;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            try {
                d.this.g(this.a, this.b, this.c);
                throw null;
            } catch (UnsatisfiedLinkError unused) {
                throw null;
            } catch (n80.b unused2) {
                throw null;
            }
        }
    }

    class b implements FilenameFilter {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.a);
        }
    }

    protected d() {
        this(new e(), new n80.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context, String str, String str2) throws Throwable {
        d dVar;
        Context context2;
        i iVar;
        Throwable th;
        if (this.a.contains(str) && !this.d) {
            j("%s already loaded previously!", str);
            return;
        }
        try {
            this.b.loadLibrary(str);
            this.a.add(str);
            j("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            j("Loading the library normally failed: %s", Log.getStackTraceString(e));
            j("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileD = d(context, str, str2);
            if (!fileD.exists() || this.d) {
                if (this.d) {
                    j("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                dVar = this;
                context2 = context;
                this.c.a(context2, this.b.b(), this.b.d(str), fileD, dVar);
            } else {
                dVar = this;
                context2 = context;
            }
            try {
                if (dVar.e) {
                    try {
                        iVar = new i(fileD);
                        try {
                            List<String> listN = iVar.n();
                            iVar.close();
                            Iterator<String> it = listN.iterator();
                            while (it.hasNext()) {
                                dVar.e(context2, dVar.b.a(it.next()));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (iVar == null) {
                                throw th;
                            }
                            iVar.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        iVar = null;
                        th = th3;
                    }
                }
            } catch (IOException unused) {
            }
            dVar.b.c(fileD.getAbsolutePath());
            dVar.a.add(str);
            dVar.j("%s (%s) was re-linked!", str, str2);
        }
    }

    protected void b(Context context, String str, String str2) {
        File fileC = c(context);
        File fileD = d(context, str, str2);
        File[] fileArrListFiles = fileC.listFiles(new b(this.b.d(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    protected File c(Context context) {
        return context.getDir("lib", 0);
    }

    protected File d(Context context, String str, String str2) {
        String strD = this.b.d(str);
        if (f.a(str2)) {
            return new File(c(context), strD);
        }
        return new File(c(context), strD + "." + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, c.InterfaceC0002c interfaceC0002c) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (f.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        j("Beginning load of %s...", str);
        if (interfaceC0002c == null) {
            g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, interfaceC0002c)).start();
        }
    }

    public d h(c.d dVar) {
        this.f = dVar;
        return this;
    }

    public void i(String str) {
        c.d dVar = this.f;
        if (dVar != null) {
            dVar.log(str);
        }
    }

    public void j(String str, Object... objArr) {
        i(String.format(Locale.US, str, objArr));
    }

    protected d(c.b bVar, c.a aVar) {
        this.a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.b = bVar;
        this.c = aVar;
    }
}
