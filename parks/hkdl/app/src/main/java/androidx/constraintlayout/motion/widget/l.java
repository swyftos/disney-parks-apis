package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import com.baidu.location.LocationClient;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class l implements Comparable<l> {
    static String[] D = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6538c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private y3.c f6551p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6557v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6536a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6537b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6539d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6540e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6541f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6542g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6543h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6544i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6545j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6546k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6547l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6548m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6549n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6550o = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6552q = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6558w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6559x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6560y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f6561z = new LinkedHashMap<>();
    int A = 0;
    double[] B = new double[18];
    double[] C = new double[18];

    private boolean f(float f6, float f7) {
        if (Float.isNaN(f6) || Float.isNaN(f7)) {
            return Float.isNaN(f6) != Float.isNaN(f7);
        }
        return Math.abs(f6 - f7) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void b(HashMap<String, c4.d> map, int i6) {
        for (String str : map.keySet()) {
            c4.d dVar = map.get(str);
            str.getClass();
            byte b7 = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b7 = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b7 = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b7 = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b7 = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b7 = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b7 = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b7 = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b7 = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b7 = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b7 = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b7 = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b7 = 11;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b7 = 12;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b7 = 13;
                    }
                    break;
            }
            switch (b7) {
                case 0:
                    dVar.b(i6, Float.isNaN(this.f6542g) ? 0.0f : this.f6542g);
                    break;
                case 1:
                    dVar.b(i6, Float.isNaN(this.f6543h) ? 0.0f : this.f6543h);
                    break;
                case 2:
                    dVar.b(i6, Float.isNaN(this.f6548m) ? 0.0f : this.f6548m);
                    break;
                case 3:
                    dVar.b(i6, Float.isNaN(this.f6549n) ? 0.0f : this.f6549n);
                    break;
                case 4:
                    dVar.b(i6, Float.isNaN(this.f6550o) ? 0.0f : this.f6550o);
                    break;
                case 5:
                    dVar.b(i6, Float.isNaN(this.f6559x) ? 0.0f : this.f6559x);
                    break;
                case 6:
                    dVar.b(i6, Float.isNaN(this.f6544i) ? 1.0f : this.f6544i);
                    break;
                case 7:
                    dVar.b(i6, Float.isNaN(this.f6545j) ? 1.0f : this.f6545j);
                    break;
                case 8:
                    dVar.b(i6, Float.isNaN(this.f6546k) ? 0.0f : this.f6546k);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    dVar.b(i6, Float.isNaN(this.f6547l) ? 0.0f : this.f6547l);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    dVar.b(i6, Float.isNaN(this.f6541f) ? 0.0f : this.f6541f);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    dVar.b(i6, Float.isNaN(this.f6540e) ? 0.0f : this.f6540e);
                    break;
                case 12:
                    dVar.b(i6, Float.isNaN(this.f6558w) ? 0.0f : this.f6558w);
                    break;
                case 13:
                    dVar.b(i6, Float.isNaN(this.f6536a) ? 1.0f : this.f6536a);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f6561z.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = this.f6561z.get(str2);
                            if (dVar instanceof c4.d.b) {
                                ((c4.d.b) dVar).h(i6, aVar);
                            } else {
                                aVar.e();
                                Objects.toString(dVar);
                            }
                        }
                    }
                    break;
            }
        }
    }

    public void c(View view) {
        this.f6538c = view.getVisibility();
        this.f6536a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f6539d = false;
        this.f6540e = view.getElevation();
        this.f6541f = view.getRotation();
        this.f6542g = view.getRotationX();
        this.f6543h = view.getRotationY();
        this.f6544i = view.getScaleX();
        this.f6545j = view.getScaleY();
        this.f6546k = view.getPivotX();
        this.f6547l = view.getPivotY();
        this.f6548m = view.getTranslationX();
        this.f6549n = view.getTranslationY();
        this.f6550o = view.getTranslationZ();
    }

    public void d(androidx.constraintlayout.widget.c.a aVar) {
        androidx.constraintlayout.widget.c.d dVar = aVar.f6847c;
        int i6 = dVar.f6926c;
        this.f6537b = i6;
        int i7 = dVar.f6925b;
        this.f6538c = i7;
        this.f6536a = (i7 == 0 || i6 != 0) ? dVar.f6927d : 0.0f;
        androidx.constraintlayout.widget.c.e eVar = aVar.f6850f;
        this.f6539d = eVar.f6942m;
        this.f6540e = eVar.f6943n;
        this.f6541f = eVar.f6931b;
        this.f6542g = eVar.f6932c;
        this.f6543h = eVar.f6933d;
        this.f6544i = eVar.f6934e;
        this.f6545j = eVar.f6935f;
        this.f6546k = eVar.f6936g;
        this.f6547l = eVar.f6937h;
        this.f6548m = eVar.f6939j;
        this.f6549n = eVar.f6940k;
        this.f6550o = eVar.f6941l;
        this.f6551p = y3.c.c(aVar.f6848d.f6913d);
        androidx.constraintlayout.widget.c.C0090c c0090c = aVar.f6848d;
        this.f6558w = c0090c.f6918i;
        this.f6552q = c0090c.f6915f;
        this.f6560y = c0090c.f6911b;
        this.f6559x = aVar.f6847c.f6928e;
        for (String str : aVar.f6851g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f6851g.get(str);
            if (aVar2.g()) {
                this.f6561z.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.f6553r, lVar.f6553r);
    }

    void g(l lVar, HashSet<String> hashSet) {
        if (f(this.f6536a, lVar.f6536a)) {
            hashSet.add("alpha");
        }
        if (f(this.f6540e, lVar.f6540e)) {
            hashSet.add("elevation");
        }
        int i6 = this.f6538c;
        int i7 = lVar.f6538c;
        if (i6 != i7 && this.f6537b == 0 && (i6 == 0 || i7 == 0)) {
            hashSet.add("alpha");
        }
        if (f(this.f6541f, lVar.f6541f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6558w) || !Float.isNaN(lVar.f6558w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6559x) || !Float.isNaN(lVar.f6559x)) {
            hashSet.add("progress");
        }
        if (f(this.f6542g, lVar.f6542g)) {
            hashSet.add("rotationX");
        }
        if (f(this.f6543h, lVar.f6543h)) {
            hashSet.add("rotationY");
        }
        if (f(this.f6546k, lVar.f6546k)) {
            hashSet.add("transformPivotX");
        }
        if (f(this.f6547l, lVar.f6547l)) {
            hashSet.add("transformPivotY");
        }
        if (f(this.f6544i, lVar.f6544i)) {
            hashSet.add("scaleX");
        }
        if (f(this.f6545j, lVar.f6545j)) {
            hashSet.add("scaleY");
        }
        if (f(this.f6548m, lVar.f6548m)) {
            hashSet.add("translationX");
        }
        if (f(this.f6549n, lVar.f6549n)) {
            hashSet.add("translationY");
        }
        if (f(this.f6550o, lVar.f6550o)) {
            hashSet.add("translationZ");
        }
    }

    void h(float f6, float f7, float f8, float f9) {
        this.f6554s = f6;
        this.f6555t = f7;
        this.f6556u = f8;
        this.f6557v = f9;
    }

    public void j(Rect rect, View view, int i6, float f6) {
        h(rect.left, rect.top, rect.width(), rect.height());
        c(view);
        this.f6546k = Float.NaN;
        this.f6547l = Float.NaN;
        if (i6 == 1) {
            this.f6541f = f6 - 90.0f;
        } else {
            if (i6 != 2) {
                return;
            }
            this.f6541f = f6 + 90.0f;
        }
    }

    public void l(Rect rect, androidx.constraintlayout.widget.c cVar, int i6, int i7) {
        h(rect.left, rect.top, rect.width(), rect.height());
        d(cVar.E(i7));
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return;
                    }
                }
            }
            float f6 = this.f6541f + 90.0f;
            this.f6541f = f6;
            if (f6 > 180.0f) {
                this.f6541f = f6 - 360.0f;
                return;
            }
            return;
        }
        this.f6541f -= 90.0f;
    }

    public void m(View view) {
        h(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        c(view);
    }
}
