package q4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.d0;
import androidx.collection.l1;
import com.baidu.location.LocationClientOption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d0<String, Typeface> f21136a = new d0<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f21137b = j.a("fonts-androidx", 10, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f21138c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final l1<String, ArrayList<t4.b<e>>> f21139d = new l1<>();

    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f21141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q4.e f21142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f21143d;

        a(String str, Context context, q4.e eVar, int i6) {
            this.f21140a = str;
            this.f21141b = context;
            this.f21142c = eVar;
            this.f21143d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return h.c(this.f21140a, this.f21141b, g.a(new Object[]{this.f21142c}), this.f21143d);
        }
    }

    class b implements t4.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q4.a f21144a;

        b(q4.a aVar) {
            this.f21144a = aVar;
        }

        @Override // t4.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f21144a.b(eVar);
        }
    }

    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f21146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f21147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f21148d;

        c(String str, Context context, List list, int i6) {
            this.f21145a = str;
            this.f21146b = context;
            this.f21147c = list;
            this.f21148d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return h.c(this.f21145a, this.f21146b, this.f21147c, this.f21148d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements t4.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21149a;

        d(String str) {
            this.f21149a = str;
        }

        @Override // t4.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (h.f21138c) {
                try {
                    l1<String, ArrayList<t4.b<e>>> l1Var = h.f21139d;
                    ArrayList<t4.b<e>> arrayList = l1Var.get(this.f21149a);
                    if (arrayList == null) {
                        return;
                    }
                    l1Var.remove(this.f21149a);
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        arrayList.get(i6).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List<q4.e> list, int i6) {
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
    private static int b(i.a aVar) {
        int i6 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        i.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i6 = 0;
            for (i.b bVar : bVarArrC) {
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

    static e c(String str, Context context, List<q4.e> list, int i6) {
        q9.a.b("getFontSync");
        try {
            d0<String, Typeface> d0Var = f21136a;
            Typeface typeface = d0Var.get(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                q9.a.d();
                return eVar;
            }
            try {
                i.a aVarE = q4.d.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    q9.a.d();
                    return eVar2;
                }
                Typeface typefaceC = aVarE.f() ? i4.j.c(context, null, aVarE.d(), i6) : i4.j.b(context, null, aVarE.c(), i6);
                if (typefaceC == null) {
                    e eVar3 = new e(-3);
                    q9.a.d();
                    return eVar3;
                }
                d0Var.put(str, typefaceC);
                e eVar4 = new e(typefaceC);
                q9.a.d();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                q9.a.d();
                return eVar5;
            }
        } catch (Throwable th) {
            q9.a.d();
            throw th;
        }
    }

    static Typeface d(Context context, List<q4.e> list, int i6, Executor executor, q4.a aVar) {
        String strA = a(list, i6);
        Typeface typeface = f21136a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f21138c) {
            try {
                l1<String, ArrayList<t4.b<e>>> l1Var = f21139d;
                ArrayList<t4.b<e>> arrayList = l1Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<t4.b<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                l1Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i6);
                if (executor == null) {
                    executor = f21137b;
                }
                j.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, q4.e eVar, q4.a aVar, int i6, int i7) {
        String strA = a(g.a(new Object[]{eVar}), i6);
        Typeface typeface = f21136a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i7 == -1) {
            e eVarC = c(strA, context, g.a(new Object[]{eVar}), i6);
            aVar.b(eVarC);
            return eVarC.f21150a;
        }
        try {
            e eVar2 = (e) j.d(f21137b, new a(strA, context, eVar, i6), i7);
            aVar.b(eVar2);
            return eVar2.f21150a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f21150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f21151b;

        e(int i6) {
            this.f21150a = null;
            this.f21151b = i6;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f21151b == 0;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f21150a = typeface;
            this.f21151b = 0;
        }
    }
}
