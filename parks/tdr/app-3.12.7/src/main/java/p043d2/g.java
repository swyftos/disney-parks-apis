package p043d2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p030c2.e;
import p030c2.l;
import p030c2.o;
import p030c2.t;
import p030c2.w;
import p148l2.b;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f32710j = l.f("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f32711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f32713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<? extends w> f32714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f32715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f32716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<g> f32717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f32718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o f32719i;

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
        if (this.f32718h) {
            l.c().h(f32710j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f32715e)), new Throwable[0]);
        } else {
            b bVar = new b(this);
            this.f32711a.u().b(bVar);
            this.f32719i = bVar.d();
        }
        return this.f32719i;
    }

    public e b() {
        return this.f32713c;
    }

    public List<String> c() {
        return this.f32715e;
    }

    public String d() {
        return this.f32712b;
    }

    public List<g> e() {
        return this.f32717g;
    }

    public List<? extends w> f() {
        return this.f32714d;
    }

    public i g() {
        return this.f32711a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f32718h;
    }

    public void k() {
        this.f32718h = true;
    }

    public g(i iVar, String str, e eVar, List<? extends w> list) {
        this(iVar, str, eVar, list, null);
    }

    public g(i iVar, String str, e eVar, List<? extends w> list, List<g> list2) {
        this.f32711a = iVar;
        this.f32712b = str;
        this.f32713c = eVar;
        this.f32714d = list;
        this.f32717g = list2;
        this.f32715e = new ArrayList(list.size());
        this.f32716f = new ArrayList();
        if (list2 != null) {
            Iterator<g> it = list2.iterator();
            while (it.hasNext()) {
                this.f32716f.addAll(it.next().f32716f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String strB = list.get(i10).b();
            this.f32715e.add(strB);
            this.f32716f.add(strB);
        }
    }
}
