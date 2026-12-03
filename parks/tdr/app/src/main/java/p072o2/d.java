package p072o2;

import A2.g;
import S.l;
import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p097t2.c;
import p097t2.h;

/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<p110w2.d>> f19151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, f> f19152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, c> f19153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<h> f19154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l<p097t2.d> f19155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private S.h<p110w2.d> f19156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<p110w2.d> f19157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f19158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f19159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f19160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f19161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f19162n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f19149a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f19150b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f19163o = 0;

    public void a(String str) {
        A2.d.c(str);
        this.f19150b.add(str);
    }

    public Rect b() {
        return this.f19158j;
    }

    public l<p097t2.d> c() {
        return this.f19155g;
    }

    public float d() {
        return (long) ((e() / this.f19161m) * 1000.0f);
    }

    public float e() {
        return this.f19160l - this.f19159k;
    }

    public float f() {
        return this.f19160l;
    }

    public Map<String, c> g() {
        return this.f19153e;
    }

    public float h(float f5) {
        return g.k(this.f19159k, this.f19160l, f5);
    }

    public float i() {
        return this.f19161m;
    }

    public Map<String, f> j() {
        return this.f19152d;
    }

    public List<p110w2.d> k() {
        return this.f19157i;
    }

    public h l(String str) {
        int size = this.f19154f.size();
        for (int i5 = 0; i5 < size; i5++) {
            h hVar = this.f19154f.get(i5);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f19163o;
    }

    public l n() {
        return this.f19149a;
    }

    public List<p110w2.d> o(String str) {
        return this.f19151c.get(str);
    }

    public float p() {
        return this.f19159k;
    }

    public boolean q() {
        return this.f19162n;
    }

    public void r(int i5) {
        this.f19163o += i5;
    }

    public void s(Rect rect, float f5, float f6, float f7, List<p110w2.d> list, S.h<p110w2.d> hVar, Map<String, List<p110w2.d>> map, Map<String, f> map2, l<p097t2.d> lVar, Map<String, c> map3, List<h> list2) {
        this.f19158j = rect;
        this.f19159k = f5;
        this.f19160l = f6;
        this.f19161m = f7;
        this.f19157i = list;
        this.f19156h = hVar;
        this.f19151c = map;
        this.f19152d = map2;
        this.f19155g = lVar;
        this.f19153e = map3;
        this.f19154f = list2;
    }

    public p110w2.d t(long j5) {
        return this.f19156h.f(j5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<p110w2.d> it = this.f19157i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().w("\t"));
        }
        return sb.toString();
    }

    public void u(boolean z4) {
        this.f19162n = z4;
    }

    public void v(boolean z4) {
        this.f19149a.b(z4);
    }
}
