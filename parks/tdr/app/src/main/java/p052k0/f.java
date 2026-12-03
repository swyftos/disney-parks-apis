package p052k0;

import S.j;
import S.k;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p012c0.i;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j<String, Typeface> f17953a = new j<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f17954b = h.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f17955c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final k<String, ArrayList<p062m0.a<e>>> f17956d = new k<>();

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f17958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p052k0.e f17959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f17960d;

        a(String str, Context context, p052k0.e eVar, int i5) {
            this.f17957a = str;
            this.f17958b = context;
            this.f17959c = eVar;
            this.f17960d = i5;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f17957a, this.f17958b, List.of(this.f17959c), this.f17960d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class b implements p062m0.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p052k0.a f17961a;

        b(p052k0.a aVar) {
            this.f17961a = aVar;
        }

        @Override // p062m0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f17961a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f17963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f17964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f17965d;

        c(String str, Context context, List list, int i5) {
            this.f17962a = str;
            this.f17963b = context;
            this.f17964c = list;
            this.f17965d = i5;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f17962a, this.f17963b, this.f17964c, this.f17965d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class d implements p062m0.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17966a;

        d(String str) {
            this.f17966a = str;
        }

        @Override // p062m0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f17955c) {
                try {
                    k<String, ArrayList<p062m0.a<e>>> kVar = f.f17956d;
                    ArrayList<p062m0.a<e>> arrayList = kVar.get(this.f17966a);
                    if (arrayList == null) {
                        return;
                    }
                    kVar.remove(this.f17966a);
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        arrayList.get(i5).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List<p052k0.e> list, int i5) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < list.size(); i6++) {
            sb.append(list.get(i6).d());
            sb.append("-");
            sb.append(i5);
            if (i6 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    @SuppressLint({"WrongConstant"})
    private static int b(g.a aVar) {
        int i5 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        g.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i5 = 0;
            for (g.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i5;
    }

    static e c(String str, Context context, List<p052k0.e> list, int i5) {
        W1.a.a("getFontSync");
        try {
            j<String, Typeface> jVar = f17953a;
            Typeface typefaceD = jVar.d(str);
            if (typefaceD != null) {
                e eVar = new e(typefaceD);
                W1.a.b();
                return eVar;
            }
            try {
                g.a aVarE = p052k0.d.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    W1.a.b();
                    return eVar2;
                }
                Typeface typefaceC = aVarE.f() ? i.c(context, null, aVarE.d(), i5) : i.b(context, null, aVarE.c(), i5);
                if (typefaceC == null) {
                    e eVar3 = new e(-3);
                    W1.a.b();
                    return eVar3;
                }
                jVar.e(str, typefaceC);
                e eVar4 = new e(typefaceC);
                W1.a.b();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                W1.a.b();
                return eVar5;
            }
        } catch (Throwable th) {
            W1.a.b();
            throw th;
        }
    }

    static Typeface d(Context context, List<p052k0.e> list, int i5, Executor executor, p052k0.a aVar) {
        String strA = a(list, i5);
        Typeface typefaceD = f17953a.d(strA);
        if (typefaceD != null) {
            aVar.b(new e(typefaceD));
            return typefaceD;
        }
        b bVar = new b(aVar);
        synchronized (f17955c) {
            try {
                k<String, ArrayList<p062m0.a<e>>> kVar = f17956d;
                ArrayList<p062m0.a<e>> arrayList = kVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<p062m0.a<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                kVar.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i5);
                if (executor == null) {
                    executor = f17954b;
                }
                h.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, p052k0.e eVar, p052k0.a aVar, int i5, int i6) {
        String strA = a(List.of(eVar), i5);
        Typeface typefaceD = f17953a.d(strA);
        if (typefaceD != null) {
            aVar.b(new e(typefaceD));
            return typefaceD;
        }
        if (i6 == -1) {
            e eVarC = c(strA, context, List.of(eVar), i5);
            aVar.b(eVarC);
            return eVarC.f17967a;
        }
        try {
            e eVar2 = (e) h.d(f17954b, new a(strA, context, eVar, i5), i6);
            aVar.b(eVar2);
            return eVar2.f17967a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f17967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f17968b;

        e(int i5) {
            this.f17967a = null;
            this.f17968b = i5;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f17968b == 0;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f17967a = typeface;
            this.f17968b = 0;
        }
    }
}
