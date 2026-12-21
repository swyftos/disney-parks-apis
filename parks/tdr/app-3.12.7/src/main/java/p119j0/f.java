package p119j0;

import S.j;
import S.k;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p015b0.i;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j<String, Typeface> f37546a = new j<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f37547b = h.a("fonts-androidx", 10, ModuleDescriptor.MODULE_VERSION);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f37548c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final k<String, ArrayList<p146l0.a<e>>> f37549d = new k<>();

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f37551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p119j0.e f37552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37553d;

        a(String str, Context context, p119j0.e eVar, int i10) {
            this.f37550a = str;
            this.f37551b = context;
            this.f37552c = eVar;
            this.f37553d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f37550a, this.f37551b, List.of(this.f37552c), this.f37553d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class b implements p146l0.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p119j0.a f37554a;

        b(p119j0.a aVar) {
            this.f37554a = aVar;
        }

        @Override // p146l0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f37554a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f37556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f37557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37558d;

        c(String str, Context context, List list, int i10) {
            this.f37555a = str;
            this.f37556b = context;
            this.f37557c = list;
            this.f37558d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f37555a, this.f37556b, this.f37557c, this.f37558d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class d implements p146l0.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37559a;

        d(String str) {
            this.f37559a = str;
        }

        @Override // p146l0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f37548c) {
                try {
                    k<String, ArrayList<p146l0.a<e>>> kVar = f.f37549d;
                    ArrayList<p146l0.a<e>> arrayList = kVar.get(this.f37559a);
                    if (arrayList == null) {
                        return;
                    }
                    kVar.remove(this.f37559a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        arrayList.get(i10).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List<p119j0.e> list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    @SuppressLint({"WrongConstant"})
    private static int b(g.a aVar) {
        int i10 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        g.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i10 = 0;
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
        return i10;
    }

    static e c(String str, Context context, List<p119j0.e> list, int i10) {
        V1.a.a("getFontSync");
        try {
            j<String, Typeface> jVar = f37546a;
            Typeface typefaceD = jVar.d(str);
            if (typefaceD != null) {
                e eVar = new e(typefaceD);
                V1.a.b();
                return eVar;
            }
            try {
                g.a aVarE = p119j0.d.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    V1.a.b();
                    return eVar2;
                }
                Typeface typefaceC = aVarE.f() ? i.c(context, null, aVarE.d(), i10) : i.b(context, null, aVarE.c(), i10);
                if (typefaceC == null) {
                    e eVar3 = new e(-3);
                    V1.a.b();
                    return eVar3;
                }
                jVar.e(str, typefaceC);
                e eVar4 = new e(typefaceC);
                V1.a.b();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                V1.a.b();
                return eVar5;
            }
        } catch (Throwable th) {
            V1.a.b();
            throw th;
        }
    }

    static Typeface d(Context context, List<p119j0.e> list, int i10, Executor executor, p119j0.a aVar) {
        String strA = a(list, i10);
        Typeface typefaceD = f37546a.d(strA);
        if (typefaceD != null) {
            aVar.b(new e(typefaceD));
            return typefaceD;
        }
        b bVar = new b(aVar);
        synchronized (f37548c) {
            try {
                k<String, ArrayList<p146l0.a<e>>> kVar = f37549d;
                ArrayList<p146l0.a<e>> arrayList = kVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<p146l0.a<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                kVar.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i10);
                if (executor == null) {
                    executor = f37547b;
                }
                h.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, p119j0.e eVar, p119j0.a aVar, int i10, int i11) {
        String strA = a(List.of(eVar), i10);
        Typeface typefaceD = f37546a.d(strA);
        if (typefaceD != null) {
            aVar.b(new e(typefaceD));
            return typefaceD;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, List.of(eVar), i10);
            aVar.b(eVarC);
            return eVarC.f37560a;
        }
        try {
            e eVar2 = (e) h.d(f37547b, new a(strA, context, eVar, i10), i11);
            aVar.b(eVar2);
            return eVar2.f37560a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f37560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37561b;

        e(int i10) {
            this.f37560a = null;
            this.f37561b = i10;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f37561b == 0;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f37560a = typeface;
            this.f37561b = 0;
        }
    }
}
