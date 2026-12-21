package p045d4;

import android.content.Context;
import android.util.Log;
import com.getkeepsafe.relinker.MissingLibraryException;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p058e4.i;

/* JADX INFO: compiled from: ReLinkerInstance.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Set<String> f32782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final p045d4.b.InterfaceC0320b f32783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final d4.b.a f32784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f32785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f32786e;

    /* JADX INFO: compiled from: ReLinkerInstance.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f32787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f32788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f32789c;

        a(Context context, String str, String str2, d4.b.c cVar) {
            this.f32787a = context;
            this.f32788b = str;
            this.f32789c = str2;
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
                c.this.g(this.f32787a, this.f32788b, this.f32789c);
                throw null;
            } catch (MissingLibraryException unused) {
                throw null;
            } catch (UnsatisfiedLinkError unused2) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: ReLinkerInstance.java */
    class b implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f32791a;

        b(String str) {
            this.f32791a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f32791a);
        }
    }

    protected c() {
        this(new d(), new p045d4.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context, String str, String str2) throws Throwable {
        c cVar;
        Context context2;
        i iVar;
        Throwable th;
        if (this.f32782a.contains(str) && !this.f32785d) {
            i("%s already loaded previously!", str);
            return;
        }
        try {
            this.f32783b.a(str);
            this.f32782a.add(str);
            i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e10) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e10));
            i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileD = d(context, str, str2);
            if (!fileD.exists() || this.f32785d) {
                if (this.f32785d) {
                    i("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                cVar = this;
                context2 = context;
                this.f32784c.a(context2, this.f32783b.d(), this.f32783b.b(str), fileD, cVar);
            } else {
                cVar = this;
                context2 = context;
            }
            try {
                if (cVar.f32786e) {
                    try {
                        iVar = new i(fileD);
                        try {
                            List<String> listH = iVar.h();
                            iVar.close();
                            Iterator<String> it = listH.iterator();
                            while (it.hasNext()) {
                                cVar.e(context2, cVar.f32783b.c(it.next()));
                            }
                        } catch (Throwable th2) {
                            th = th2;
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
            cVar.f32783b.e(fileD.getAbsolutePath());
            cVar.f32782a.add(str);
            cVar.i("%s (%s) was re-linked!", str, str2);
        }
    }

    protected void b(Context context, String str, String str2) {
        File fileC = c(context);
        File fileD = d(context, str, str2);
        File[] fileArrListFiles = fileC.listFiles(new b(this.f32783b.b(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.f32785d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    protected File c(Context context) {
        return context.getDir("lib", 0);
    }

    protected File d(Context context, String str, String str2) {
        String strB = this.f32783b.b(str);
        if (e.a(str2)) {
            return new File(c(context), strB);
        }
        return new File(c(context), strB + "." + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, d4.b.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (e.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        i("Beginning load of %s...", str);
        if (cVar == null) {
            g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    public void i(String str, Object... objArr) {
        h(String.format(Locale.US, str, objArr));
    }

    protected c(p045d4.b.InterfaceC0320b interfaceC0320b, d4.b.a aVar) {
        this.f32782a = new HashSet();
        if (interfaceC0320b == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f32783b = interfaceC0320b;
        this.f32784c = aVar;
    }

    public void h(String str) {
    }
}
