package u4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.camera.core.j;
import androidx.collection.d0;
import androidx.collection.l1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d0<String, Typeface> f21554a = new d0<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f21555b = h.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f21556c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final l1<String, ArrayList<x4.b<e>>> f21557d = new l1<>();

    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f21559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u4.e f21560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f21561d;

        a(String str, Context context, u4.e eVar, int i6) {
            this.f21558a = str;
            this.f21559b = context;
            this.f21560c = eVar;
            this.f21561d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f21558a, this.f21559b, j.a(new Object[]{this.f21560c}), this.f21561d);
        }
    }

    class b implements x4.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u4.a f21562a;

        b(u4.a aVar) {
            this.f21562a = aVar;
        }

        @Override // x4.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f21562a.b(eVar);
        }
    }

    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f21564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f21565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f21566d;

        c(String str, Context context, List list, int i6) {
            this.f21563a = str;
            this.f21564b = context;
            this.f21565c = list;
            this.f21566d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f21563a, this.f21564b, this.f21565c, this.f21566d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements x4.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21567a;

        d(String str) {
            this.f21567a = str;
        }

        @Override // x4.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f21556c) {
                try {
                    l1<String, ArrayList<x4.b<e>>> l1Var = f.f21557d;
                    ArrayList<x4.b<e>> arrayList = l1Var.get(this.f21567a);
                    if (arrayList == null) {
                        return;
                    }
                    l1Var.remove(this.f21567a);
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        arrayList.get(i6).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List<u4.e> list, int i6) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < list.size(); i7++) {
            sb.append(list.get(i7).d());
            sb.append("-");
            sb.append(i6);
            if (i7 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    @SuppressLint({"WrongConstant"})
    private static int b(g.a aVar) {
        int i6 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        g.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i6 = 0;
            for (g.b bVar : bVarArrC) {
                int iA = bVar.a();
                if (iA != 0) {
                    if (iA < 0) {
                        return -3;
                    }
                    return iA;
                }
            }
        }
        return i6;
    }

    static e c(String str, Context context, List<u4.e> list, int i6) {
        x9.a.b("getFontSync");
        try {
            d0<String, Typeface> d0Var = f21554a;
            Typeface typeface = d0Var.get(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                x9.a.d();
                return eVar;
            }
            try {
                g.a aVarE = u4.d.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    x9.a.d();
                    return eVar2;
                }
                Typeface typefaceC = aVarE.f() ? m4.j.c(context, null, aVarE.d(), i6) : m4.j.b(context, null, aVarE.c(), i6);
                if (typefaceC == null) {
                    e eVar3 = new e(-3);
                    x9.a.d();
                    return eVar3;
                }
                d0Var.put(str, typefaceC);
                e eVar4 = new e(typefaceC);
                x9.a.d();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                x9.a.d();
                return eVar5;
            }
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    static Typeface d(Context context, List<u4.e> list, int i6, Executor executor, u4.a aVar) {
        String strA = a(list, i6);
        Typeface typeface = f21554a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f21556c) {
            try {
                l1<String, ArrayList<x4.b<e>>> l1Var = f21557d;
                ArrayList<x4.b<e>> arrayList = l1Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<x4.b<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                l1Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i6);
                if (executor == null) {
                    executor = f21555b;
                }
                h.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, u4.e eVar, u4.a aVar, int i6, int i7) {
        String strA = a(j.a(new Object[]{eVar}), i6);
        Typeface typeface = f21554a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i7 == -1) {
            e eVarC = c(strA, context, j.a(new Object[]{eVar}), i6);
            aVar.b(eVarC);
            return eVarC.f21568a;
        }
        try {
            e eVar2 = (e) h.d(f21555b, new a(strA, context, eVar, i6), i7);
            aVar.b(eVar2);
            return eVar2.f21568a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f21568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f21569b;

        e(int i6) {
            this.f21568a = null;
            this.f21569b = i6;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f21569b == 0;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f21568a = typeface;
            this.f21569b = 0;
        }
    }
}
