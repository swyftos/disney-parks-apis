package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class l implements Comparable<l> {
    static String[] D = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6612c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c4.c f6625p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6627r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6628s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6629t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6630u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6631v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6610a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6611b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6613d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6614e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6615f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6616g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6617h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6618i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6619j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6620k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6621l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6622m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6623n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6624o = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6626q = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6632w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6633x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6634y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f6635z = new LinkedHashMap<>();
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
    public void a(HashMap<String, g4.d> map, int i6) {
        for (String str : map.keySet()) {
            g4.d dVar = map.get(str);
            str.getClass();
            byte b6 = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b6 = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b6 = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b6 = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b6 = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b6 = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                        b6 = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b6 = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b6 = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b6 = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b6 = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b6 = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b6 = 11;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b6 = 12;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b6 = 13;
                    }
                    break;
            }
            switch (b6) {
                case 0:
                    dVar.b(i6, Float.isNaN(this.f6616g) ? 0.0f : this.f6616g);
                    break;
                case 1:
                    dVar.b(i6, Float.isNaN(this.f6617h) ? 0.0f : this.f6617h);
                    break;
                case 2:
                    dVar.b(i6, Float.isNaN(this.f6622m) ? 0.0f : this.f6622m);
                    break;
                case 3:
                    dVar.b(i6, Float.isNaN(this.f6623n) ? 0.0f : this.f6623n);
                    break;
                case 4:
                    dVar.b(i6, Float.isNaN(this.f6624o) ? 0.0f : this.f6624o);
                    break;
                case 5:
                    dVar.b(i6, Float.isNaN(this.f6633x) ? 0.0f : this.f6633x);
                    break;
                case 6:
                    dVar.b(i6, Float.isNaN(this.f6618i) ? 1.0f : this.f6618i);
                    break;
                case 7:
                    dVar.b(i6, Float.isNaN(this.f6619j) ? 1.0f : this.f6619j);
                    break;
                case 8:
                    dVar.b(i6, Float.isNaN(this.f6620k) ? 0.0f : this.f6620k);
                    break;
                case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                    dVar.b(i6, Float.isNaN(this.f6621l) ? 0.0f : this.f6621l);
                    break;
                case 10:
                    dVar.b(i6, Float.isNaN(this.f6615f) ? 0.0f : this.f6615f);
                    break;
                case 11:
                    dVar.b(i6, Float.isNaN(this.f6614e) ? 0.0f : this.f6614e);
                    break;
                case 12:
                    dVar.b(i6, Float.isNaN(this.f6632w) ? 0.0f : this.f6632w);
                    break;
                case 13:
                    dVar.b(i6, Float.isNaN(this.f6610a) ? 1.0f : this.f6610a);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f6635z.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = this.f6635z.get(str2);
                            if (dVar instanceof g4.d.b) {
                                ((g4.d.b) dVar).h(i6, aVar);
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
        this.f6612c = view.getVisibility();
        this.f6610a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f6613d = false;
        this.f6614e = view.getElevation();
        this.f6615f = view.getRotation();
        this.f6616g = view.getRotationX();
        this.f6617h = view.getRotationY();
        this.f6618i = view.getScaleX();
        this.f6619j = view.getScaleY();
        this.f6620k = view.getPivotX();
        this.f6621l = view.getPivotY();
        this.f6622m = view.getTranslationX();
        this.f6623n = view.getTranslationY();
        this.f6624o = view.getTranslationZ();
    }

    public void d(androidx.constraintlayout.widget.c.a aVar) {
        androidx.constraintlayout.widget.c.d dVar = aVar.f6946c;
        int i6 = dVar.f7025c;
        this.f6611b = i6;
        int i7 = dVar.f7024b;
        this.f6612c = i7;
        this.f6610a = (i7 == 0 || i6 != 0) ? dVar.f7026d : 0.0f;
        androidx.constraintlayout.widget.c.e eVar = aVar.f6949f;
        this.f6613d = eVar.f7041m;
        this.f6614e = eVar.f7042n;
        this.f6615f = eVar.f7030b;
        this.f6616g = eVar.f7031c;
        this.f6617h = eVar.f7032d;
        this.f6618i = eVar.f7033e;
        this.f6619j = eVar.f7034f;
        this.f6620k = eVar.f7035g;
        this.f6621l = eVar.f7036h;
        this.f6622m = eVar.f7038j;
        this.f6623n = eVar.f7039k;
        this.f6624o = eVar.f7040l;
        this.f6625p = c4.c.c(aVar.f6947d.f7012d);
        androidx.constraintlayout.widget.c.C0086c c0086c = aVar.f6947d;
        this.f6632w = c0086c.f7017i;
        this.f6626q = c0086c.f7014f;
        this.f6634y = c0086c.f7010b;
        this.f6633x = aVar.f6946c.f7027e;
        for (String str : aVar.f6950g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f6950g.get(str);
            if (aVar2.g()) {
                this.f6635z.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.f6627r, lVar.f6627r);
    }

    void g(l lVar, HashSet<String> hashSet) {
        if (f(this.f6610a, lVar.f6610a)) {
            hashSet.add("alpha");
        }
        if (f(this.f6614e, lVar.f6614e)) {
            hashSet.add("elevation");
        }
        int i6 = this.f6612c;
        int i7 = lVar.f6612c;
        if (i6 != i7 && this.f6611b == 0 && (i6 == 0 || i7 == 0)) {
            hashSet.add("alpha");
        }
        if (f(this.f6615f, lVar.f6615f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6632w) || !Float.isNaN(lVar.f6632w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6633x) || !Float.isNaN(lVar.f6633x)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (f(this.f6616g, lVar.f6616g)) {
            hashSet.add("rotationX");
        }
        if (f(this.f6617h, lVar.f6617h)) {
            hashSet.add("rotationY");
        }
        if (f(this.f6620k, lVar.f6620k)) {
            hashSet.add("transformPivotX");
        }
        if (f(this.f6621l, lVar.f6621l)) {
            hashSet.add("transformPivotY");
        }
        if (f(this.f6618i, lVar.f6618i)) {
            hashSet.add("scaleX");
        }
        if (f(this.f6619j, lVar.f6619j)) {
            hashSet.add("scaleY");
        }
        if (f(this.f6622m, lVar.f6622m)) {
            hashSet.add("translationX");
        }
        if (f(this.f6623n, lVar.f6623n)) {
            hashSet.add("translationY");
        }
        if (f(this.f6624o, lVar.f6624o)) {
            hashSet.add("translationZ");
        }
    }

    void h(float f6, float f7, float f8, float f9) {
        this.f6628s = f6;
        this.f6629t = f7;
        this.f6630u = f8;
        this.f6631v = f9;
    }

    public void i(Rect rect, View view, int i6, float f6) {
        h(rect.left, rect.top, rect.width(), rect.height());
        c(view);
        this.f6620k = Float.NaN;
        this.f6621l = Float.NaN;
        if (i6 == 1) {
            this.f6615f = f6 - 90.0f;
        } else {
            if (i6 != 2) {
                return;
            }
            this.f6615f = f6 + 90.0f;
        }
    }

    public void j(Rect rect, androidx.constraintlayout.widget.c cVar, int i6, int i7) {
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
            float f6 = this.f6615f + 90.0f;
            this.f6615f = f6;
            if (f6 > 180.0f) {
                this.f6615f = f6 - 360.0f;
                return;
            }
            return;
        }
        this.f6615f -= 90.0f;
    }

    public void k(View view) {
        h(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        c(view);
    }
}
