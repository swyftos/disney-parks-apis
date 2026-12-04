package p024e2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p019d2.e;
import p019d2.l;
import p019d2.o;
import p019d2.t;
import p019d2.w;
import p064m2.b;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f17203j = l.f("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f17204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f17206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<? extends w> f17207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f17208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f17209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<g> f17210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o f17212i;

    public g(i iVar, List<? extends w> list) {
        this(iVar, null, e.KEEP, list, null);
    }

    private static boolean i(g gVar, Set<String> set) {
        set.addAll(gVar.c());
        Set<String> setL = l(gVar);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setL.contains(it.next())) {
                return true;
            }
        }
        List<g> listE = gVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator<g> it2 = listE.iterator();
            while (it2.hasNext()) {
                if (i(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.c());
        return false;
    }

    public static Set<String> l(g gVar) {
        HashSet hashSet = new HashSet();
        List<g> listE = gVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator<g> it = listE.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().c());
            }
        }
        return hashSet;
    }

    public o a() {
        if (this.f17211h) {
            l.c().h(f17203j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f17208e)), new Throwable[0]);
        } else {
            b bVar = new b(this);
            this.f17204a.u().b(bVar);
            this.f17212i = bVar.d();
        }
        return this.f17212i;
    }

    public e b() {
        return this.f17206c;
    }

    public List<String> c() {
        return this.f17208e;
    }

    public String d() {
        return this.f17205b;
    }

    public List<g> e() {
        return this.f17210g;
    }

    public List<? extends w> f() {
        return this.f17207d;
    }

    public i g() {
        return this.f17204a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f17211h;
    }

    public void k() {
        this.f17211h = true;
    }

    public g(i iVar, String str, e eVar, List<? extends w> list) {
        this(iVar, str, eVar, list, null);
    }

    public g(i iVar, String str, e eVar, List<? extends w> list, List<g> list2) {
        this.f17204a = iVar;
        this.f17205b = str;
        this.f17206c = eVar;
        this.f17207d = list;
        this.f17210g = list2;
        this.f17208e = new ArrayList(list.size());
        this.f17209f = new ArrayList();
        if (list2 != null) {
            Iterator<g> it = list2.iterator();
            while (it.hasNext()) {
                this.f17209f.addAll(it.next().f17209f);
            }
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            String strB = list.get(i5).b();
            this.f17208e.add(strB);
            this.f17209f.add(strB);
        }
    }
}
