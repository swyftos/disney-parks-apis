package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class l implements Comparable<l> {
    static String[] D = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6618c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c4.c f6631p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6633r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6634s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6635t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6636u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6637v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6616a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6617b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6619d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6620e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6621f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6622g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6623h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6624i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6625j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6626k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6627l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6628m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6629n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6630o = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6632q = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6638w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6639x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6640y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f6641z = new LinkedHashMap<>();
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
                    dVar.b(i6, Float.isNaN(this.f6622g) ? 0.0f : this.f6622g);
                    break;
                case 1:
                    dVar.b(i6, Float.isNaN(this.f6623h) ? 0.0f : this.f6623h);
                    break;
                case 2:
                    dVar.b(i6, Float.isNaN(this.f6628m) ? 0.0f : this.f6628m);
                    break;
                case 3:
                    dVar.b(i6, Float.isNaN(this.f6629n) ? 0.0f : this.f6629n);
                    break;
                case 4:
                    dVar.b(i6, Float.isNaN(this.f6630o) ? 0.0f : this.f6630o);
                    break;
                case 5:
                    dVar.b(i6, Float.isNaN(this.f6639x) ? 0.0f : this.f6639x);
                    break;
                case 6:
                    dVar.b(i6, Float.isNaN(this.f6624i) ? 1.0f : this.f6624i);
                    break;
                case 7:
                    dVar.b(i6, Float.isNaN(this.f6625j) ? 1.0f : this.f6625j);
                    break;
                case 8:
                    dVar.b(i6, Float.isNaN(this.f6626k) ? 0.0f : this.f6626k);
                    break;
                case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                    dVar.b(i6, Float.isNaN(this.f6627l) ? 0.0f : this.f6627l);
                    break;
                case 10:
                    dVar.b(i6, Float.isNaN(this.f6621f) ? 0.0f : this.f6621f);
                    break;
                case 11:
                    dVar.b(i6, Float.isNaN(this.f6620e) ? 0.0f : this.f6620e);
                    break;
                case 12:
                    dVar.b(i6, Float.isNaN(this.f6638w) ? 0.0f : this.f6638w);
                    break;
                case 13:
                    dVar.b(i6, Float.isNaN(this.f6616a) ? 1.0f : this.f6616a);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f6641z.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = this.f6641z.get(str2);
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
        this.f6618c = view.getVisibility();
        this.f6616a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f6619d = false;
        this.f6620e = view.getElevation();
        this.f6621f = view.getRotation();
        this.f6622g = view.getRotationX();
        this.f6623h = view.getRotationY();
        this.f6624i = view.getScaleX();
        this.f6625j = view.getScaleY();
        this.f6626k = view.getPivotX();
        this.f6627l = view.getPivotY();
        this.f6628m = view.getTranslationX();
        this.f6629n = view.getTranslationY();
        this.f6630o = view.getTranslationZ();
    }

    public void d(androidx.constraintlayout.widget.c.a aVar) {
        androidx.constraintlayout.widget.c.d dVar = aVar.f6952c;
        int i6 = dVar.f7031c;
        this.f6617b = i6;
        int i7 = dVar.f7030b;
        this.f6618c = i7;
        this.f6616a = (i7 == 0 || i6 != 0) ? dVar.f7032d : 0.0f;
        androidx.constraintlayout.widget.c.e eVar = aVar.f6955f;
        this.f6619d = eVar.f7047m;
        this.f6620e = eVar.f7048n;
        this.f6621f = eVar.f7036b;
        this.f6622g = eVar.f7037c;
        this.f6623h = eVar.f7038d;
        this.f6624i = eVar.f7039e;
        this.f6625j = eVar.f7040f;
        this.f6626k = eVar.f7041g;
        this.f6627l = eVar.f7042h;
        this.f6628m = eVar.f7044j;
        this.f6629n = eVar.f7045k;
        this.f6630o = eVar.f7046l;
        this.f6631p = c4.c.c(aVar.f6953d.f7018d);
        androidx.constraintlayout.widget.c.C0086c c0086c = aVar.f6953d;
        this.f6638w = c0086c.f7023i;
        this.f6632q = c0086c.f7020f;
        this.f6640y = c0086c.f7016b;
        this.f6639x = aVar.f6952c.f7033e;
        for (String str : aVar.f6956g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f6956g.get(str);
            if (aVar2.g()) {
                this.f6641z.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.f6633r, lVar.f6633r);
    }

    void g(l lVar, HashSet<String> hashSet) {
        if (f(this.f6616a, lVar.f6616a)) {
            hashSet.add("alpha");
        }
        if (f(this.f6620e, lVar.f6620e)) {
            hashSet.add("elevation");
        }
        int i6 = this.f6618c;
        int i7 = lVar.f6618c;
        if (i6 != i7 && this.f6617b == 0 && (i6 == 0 || i7 == 0)) {
            hashSet.add("alpha");
        }
        if (f(this.f6621f, lVar.f6621f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6638w) || !Float.isNaN(lVar.f6638w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6639x) || !Float.isNaN(lVar.f6639x)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (f(this.f6622g, lVar.f6622g)) {
            hashSet.add("rotationX");
        }
        if (f(this.f6623h, lVar.f6623h)) {
            hashSet.add("rotationY");
        }
        if (f(this.f6626k, lVar.f6626k)) {
            hashSet.add("transformPivotX");
        }
        if (f(this.f6627l, lVar.f6627l)) {
            hashSet.add("transformPivotY");
        }
        if (f(this.f6624i, lVar.f6624i)) {
            hashSet.add("scaleX");
        }
        if (f(this.f6625j, lVar.f6625j)) {
            hashSet.add("scaleY");
        }
        if (f(this.f6628m, lVar.f6628m)) {
            hashSet.add("translationX");
        }
        if (f(this.f6629n, lVar.f6629n)) {
            hashSet.add("translationY");
        }
        if (f(this.f6630o, lVar.f6630o)) {
            hashSet.add("translationZ");
        }
    }

    void h(float f6, float f7, float f8, float f9) {
        this.f6634s = f6;
        this.f6635t = f7;
        this.f6636u = f8;
        this.f6637v = f9;
    }

    public void i(Rect rect, View view, int i6, float f6) {
        h(rect.left, rect.top, rect.width(), rect.height());
        c(view);
        this.f6626k = Float.NaN;
        this.f6627l = Float.NaN;
        if (i6 == 1) {
            this.f6621f = f6 - 90.0f;
        } else {
            if (i6 != 2) {
                return;
            }
            this.f6621f = f6 + 90.0f;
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
            float f6 = this.f6621f + 90.0f;
            this.f6621f = f6;
            if (f6 > 180.0f) {
                this.f6621f = f6 - 360.0f;
                return;
            }
            return;
        }
        this.f6621f -= 90.0f;
    }

    public void k(View view) {
        h(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        c(view);
    }
}
