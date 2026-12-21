package p173n2;

import S.l;
import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p238s2.c;
import p238s2.h;
import p329z2.g;

/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<p277v2.d>> f48745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, f> f48746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, c> f48747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<h> f48748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l<p238s2.d> f48749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private S.h<p277v2.d> f48750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<p277v2.d> f48751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f48752j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f48753k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f48754l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f48755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f48756n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f48743a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f48744b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f48757o = 0;

    public void a(String str) {
        p329z2.d.c(str);
        this.f48744b.add(str);
    }

    public Rect b() {
        return this.f48752j;
    }

    public l<p238s2.d> c() {
        return this.f48749g;
    }

    public float d() {
        return (long) ((e() / this.f48755m) * 1000.0f);
    }

    public float e() {
        return this.f48754l - this.f48753k;
    }

    public float f() {
        return this.f48754l;
    }

    public Map<String, c> g() {
        return this.f48747e;
    }

    public float h(float f10) {
        return g.k(this.f48753k, this.f48754l, f10);
    }

    public float i() {
        return this.f48755m;
    }

    public Map<String, f> j() {
        return this.f48746d;
    }

    public List<p277v2.d> k() {
        return this.f48751i;
    }

    public h l(String str) {
        int size = this.f48748f.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = this.f48748f.get(i10);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f48757o;
    }

    public l n() {
        return this.f48743a;
    }

    public List<p277v2.d> o(String str) {
        return this.f48745c.get(str);
    }

    public float p() {
        return this.f48753k;
    }

    public boolean q() {
        return this.f48756n;
    }

    public void r(int i10) {
        this.f48757o += i10;
    }

    public void s(Rect rect, float f10, float f11, float f12, List<p277v2.d> list, S.h<p277v2.d> hVar, Map<String, List<p277v2.d>> map, Map<String, f> map2, l<p238s2.d> lVar, Map<String, c> map3, List<h> list2) {
        this.f48752j = rect;
        this.f48753k = f10;
        this.f48754l = f11;
        this.f48755m = f12;
        this.f48751i = list;
        this.f48750h = hVar;
        this.f48745c = map;
        this.f48746d = map2;
        this.f48749g = lVar;
        this.f48747e = map3;
        this.f48748f = list2;
    }

    public p277v2.d t(long j10) {
        return this.f48750h.f(j10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<p277v2.d> it = this.f48751i.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().w("\t"));
        }
        return sb2.toString();
    }

    public void u(boolean z10) {
        this.f48756n = z10;
    }

    public void v(boolean z10) {
        this.f48743a.b(z10);
    }
}
