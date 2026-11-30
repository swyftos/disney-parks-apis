package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class j extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6577h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6578i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6579j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6580k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6581l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6582m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6583n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6584o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6585p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6586q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6587r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6588s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6589t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6590u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6591v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6592w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6593x = 0.0f;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6594a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6594a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.I6, 1);
            f6594a.append(androidx.constraintlayout.widget.f.R6, 2);
            f6594a.append(androidx.constraintlayout.widget.f.N6, 4);
            f6594a.append(androidx.constraintlayout.widget.f.O6, 5);
            f6594a.append(androidx.constraintlayout.widget.f.P6, 6);
            f6594a.append(androidx.constraintlayout.widget.f.L6, 7);
            f6594a.append(androidx.constraintlayout.widget.f.X6, 8);
            f6594a.append(androidx.constraintlayout.widget.f.W6, 9);
            f6594a.append(androidx.constraintlayout.widget.f.V6, 10);
            f6594a.append(androidx.constraintlayout.widget.f.T6, 12);
            f6594a.append(androidx.constraintlayout.widget.f.S6, 13);
            f6594a.append(androidx.constraintlayout.widget.f.M6, 14);
            f6594a.append(androidx.constraintlayout.widget.f.J6, 15);
            f6594a.append(androidx.constraintlayout.widget.f.K6, 16);
            f6594a.append(androidx.constraintlayout.widget.f.Q6, 17);
            f6594a.append(androidx.constraintlayout.widget.f.U6, 18);
            f6594a.append(androidx.constraintlayout.widget.f.Z6, 20);
            f6594a.append(androidx.constraintlayout.widget.f.Y6, 21);
            f6594a.append(androidx.constraintlayout.widget.f.a7, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6594a.get(index)) {
                    case 1:
                        jVar.f6578i = typedArray.getFloat(index, jVar.f6578i);
                        break;
                    case 2:
                        jVar.f6579j = typedArray.getDimension(index, jVar.f6579j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f6594a.get(index);
                        break;
                    case 4:
                        jVar.f6580k = typedArray.getFloat(index, jVar.f6580k);
                        break;
                    case 5:
                        jVar.f6581l = typedArray.getFloat(index, jVar.f6581l);
                        break;
                    case 6:
                        jVar.f6582m = typedArray.getFloat(index, jVar.f6582m);
                        break;
                    case 7:
                        jVar.f6584o = typedArray.getFloat(index, jVar.f6584o);
                        break;
                    case 8:
                        jVar.f6583n = typedArray.getFloat(index, jVar.f6583n);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        jVar.f6576g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, jVar.f6517b);
                            jVar.f6517b = resourceId;
                            if (resourceId == -1) {
                                jVar.f6518c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f6518c = typedArray.getString(index);
                        } else {
                            jVar.f6517b = typedArray.getResourceId(index, jVar.f6517b);
                        }
                        break;
                    case 12:
                        jVar.f6516a = typedArray.getInt(index, jVar.f6516a);
                        break;
                    case 13:
                        jVar.f6577h = typedArray.getInteger(index, jVar.f6577h);
                        break;
                    case 14:
                        jVar.f6585p = typedArray.getFloat(index, jVar.f6585p);
                        break;
                    case 15:
                        jVar.f6586q = typedArray.getDimension(index, jVar.f6586q);
                        break;
                    case 16:
                        jVar.f6587r = typedArray.getDimension(index, jVar.f6587r);
                        break;
                    case 17:
                        jVar.f6588s = typedArray.getDimension(index, jVar.f6588s);
                        break;
                    case 18:
                        jVar.f6589t = typedArray.getFloat(index, jVar.f6589t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f6591v = typedArray.getString(index);
                            jVar.f6590u = 7;
                        } else {
                            jVar.f6590u = typedArray.getInt(index, jVar.f6590u);
                        }
                        break;
                    case 20:
                        jVar.f6592w = typedArray.getFloat(index, jVar.f6592w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f6593x = typedArray.getDimension(index, jVar.f6593x);
                        } else {
                            jVar.f6593x = typedArray.getFloat(index, jVar.f6593x);
                        }
                        break;
                }
            }
        }
    }

    public j() {
        this.f6519d = 3;
        this.f6520e = new HashMap<>();
    }

    public void Q(HashMap<String, g4.f> map) {
        for (String str : map.keySet()) {
            g4.f fVar = map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f6581l)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6581l, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f6582m)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6582m, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f6586q)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6586q, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f6587r)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6587r, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f6588s)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6588s, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f6589t)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6589t, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f6584o)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6584o, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f6585p)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6585p, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f6580k)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6580k, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f6579j)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6579j, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f6583n)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6583n, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f6578i)) {
                                break;
                            } else {
                                fVar.b(this.f6516a, this.f6578i, this.f6592w, this.f6590u, this.f6593x);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f6520e.get(str.substring(7));
                    if (aVar != null) {
                        ((g4.f.b) fVar).j(this.f6516a, aVar, this.f6592w, this.f6590u, this.f6593x);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, g4.d> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new j().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        j jVar = (j) dVar;
        this.f6576g = jVar.f6576g;
        this.f6577h = jVar.f6577h;
        this.f6590u = jVar.f6590u;
        this.f6592w = jVar.f6592w;
        this.f6593x = jVar.f6593x;
        this.f6589t = jVar.f6589t;
        this.f6578i = jVar.f6578i;
        this.f6579j = jVar.f6579j;
        this.f6580k = jVar.f6580k;
        this.f6583n = jVar.f6583n;
        this.f6581l = jVar.f6581l;
        this.f6582m = jVar.f6582m;
        this.f6584o = jVar.f6584o;
        this.f6585p = jVar.f6585p;
        this.f6586q = jVar.f6586q;
        this.f6587r = jVar.f6587r;
        this.f6588s = jVar.f6588s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6578i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6579j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6580k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6581l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6582m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6586q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6587r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6588s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f6583n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6584o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6585p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6589t)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (this.f6520e.size() > 0) {
            Iterator<String> it = this.f6520e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.H6));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f6577h == -1) {
            return;
        }
        if (!Float.isNaN(this.f6578i)) {
            map.put("alpha", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6579j)) {
            map.put("elevation", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6580k)) {
            map.put("rotation", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6581l)) {
            map.put("rotationX", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6582m)) {
            map.put("rotationY", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6586q)) {
            map.put("translationX", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6587r)) {
            map.put("translationY", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6588s)) {
            map.put("translationZ", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6583n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6584o)) {
            map.put("scaleX", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6584o)) {
            map.put("scaleY", Integer.valueOf(this.f6577h));
        }
        if (!Float.isNaN(this.f6589t)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f6577h));
        }
        if (this.f6520e.size() > 0) {
            Iterator<String> it = this.f6520e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f6577h));
            }
        }
    }
}
