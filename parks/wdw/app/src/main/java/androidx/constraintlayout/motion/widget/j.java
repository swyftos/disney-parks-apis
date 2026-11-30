package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class j extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6571h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6572i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6573j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6574k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6575l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6576m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6577n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6578o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6579p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6580q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6581r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6582s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6583t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6584u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6585v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6586w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6587x = 0.0f;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6588a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6588a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_alpha, 1);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_elevation, 2);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_rotation, 4);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_rotationX, 5);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_rotationY, 6);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_scaleX, 7);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_transitionPathRotate, 8);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_transitionEasing, 9);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_motionTarget, 10);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_framePosition, 12);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_curveFit, 13);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_scaleY, 14);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_translationX, 15);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_translationY, 16);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_android_translationZ, 17);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_motionProgress, 18);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_wavePeriod, 20);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_waveOffset, 21);
            f6588a.append(androidx.constraintlayout.widget.f.KeyTimeCycle_waveShape, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6588a.get(index)) {
                    case 1:
                        jVar.f6572i = typedArray.getFloat(index, jVar.f6572i);
                        break;
                    case 2:
                        jVar.f6573j = typedArray.getDimension(index, jVar.f6573j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f6588a.get(index);
                        break;
                    case 4:
                        jVar.f6574k = typedArray.getFloat(index, jVar.f6574k);
                        break;
                    case 5:
                        jVar.f6575l = typedArray.getFloat(index, jVar.f6575l);
                        break;
                    case 6:
                        jVar.f6576m = typedArray.getFloat(index, jVar.f6576m);
                        break;
                    case 7:
                        jVar.f6578o = typedArray.getFloat(index, jVar.f6578o);
                        break;
                    case 8:
                        jVar.f6577n = typedArray.getFloat(index, jVar.f6577n);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        jVar.f6570g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, jVar.f6511b);
                            jVar.f6511b = resourceId;
                            if (resourceId == -1) {
                                jVar.f6512c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f6512c = typedArray.getString(index);
                        } else {
                            jVar.f6511b = typedArray.getResourceId(index, jVar.f6511b);
                        }
                        break;
                    case 12:
                        jVar.f6510a = typedArray.getInt(index, jVar.f6510a);
                        break;
                    case 13:
                        jVar.f6571h = typedArray.getInteger(index, jVar.f6571h);
                        break;
                    case 14:
                        jVar.f6579p = typedArray.getFloat(index, jVar.f6579p);
                        break;
                    case 15:
                        jVar.f6580q = typedArray.getDimension(index, jVar.f6580q);
                        break;
                    case 16:
                        jVar.f6581r = typedArray.getDimension(index, jVar.f6581r);
                        break;
                    case 17:
                        jVar.f6582s = typedArray.getDimension(index, jVar.f6582s);
                        break;
                    case 18:
                        jVar.f6583t = typedArray.getFloat(index, jVar.f6583t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f6585v = typedArray.getString(index);
                            jVar.f6584u = 7;
                        } else {
                            jVar.f6584u = typedArray.getInt(index, jVar.f6584u);
                        }
                        break;
                    case 20:
                        jVar.f6586w = typedArray.getFloat(index, jVar.f6586w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f6587x = typedArray.getDimension(index, jVar.f6587x);
                        } else {
                            jVar.f6587x = typedArray.getFloat(index, jVar.f6587x);
                        }
                        break;
                }
            }
        }
    }

    public j() {
        this.f6513d = 3;
        this.f6514e = new HashMap<>();
    }

    public void Q(HashMap<String, g4.f> map) {
        for (String str : map.keySet()) {
            g4.f fVar = map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f6575l)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6575l, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f6576m)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6576m, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f6580q)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6580q, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f6581r)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6581r, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f6582s)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6582s, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f6583t)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6583t, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f6578o)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6578o, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f6579p)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6579p, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f6574k)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6574k, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f6573j)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6573j, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f6577n)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6577n, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f6572i)) {
                                break;
                            } else {
                                fVar.b(this.f6510a, this.f6572i, this.f6586w, this.f6584u, this.f6587x);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f6514e.get(str.substring(7));
                    if (aVar != null) {
                        ((g4.f.b) fVar).j(this.f6510a, aVar, this.f6586w, this.f6584u, this.f6587x);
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
        this.f6570g = jVar.f6570g;
        this.f6571h = jVar.f6571h;
        this.f6584u = jVar.f6584u;
        this.f6586w = jVar.f6586w;
        this.f6587x = jVar.f6587x;
        this.f6583t = jVar.f6583t;
        this.f6572i = jVar.f6572i;
        this.f6573j = jVar.f6573j;
        this.f6574k = jVar.f6574k;
        this.f6577n = jVar.f6577n;
        this.f6575l = jVar.f6575l;
        this.f6576m = jVar.f6576m;
        this.f6578o = jVar.f6578o;
        this.f6579p = jVar.f6579p;
        this.f6580q = jVar.f6580q;
        this.f6581r = jVar.f6581r;
        this.f6582s = jVar.f6582s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6572i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6573j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6574k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6575l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6576m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6580q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6581r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6582s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f6577n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6578o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6579p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6583t)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (this.f6514e.size() > 0) {
            Iterator<String> it = this.f6514e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.KeyTimeCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f6571h == -1) {
            return;
        }
        if (!Float.isNaN(this.f6572i)) {
            map.put("alpha", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6573j)) {
            map.put("elevation", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6574k)) {
            map.put("rotation", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6575l)) {
            map.put("rotationX", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6576m)) {
            map.put("rotationY", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6580q)) {
            map.put("translationX", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6581r)) {
            map.put("translationY", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6582s)) {
            map.put("translationZ", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6577n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6578o)) {
            map.put("scaleX", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6578o)) {
            map.put("scaleY", Integer.valueOf(this.f6571h));
        }
        if (!Float.isNaN(this.f6583t)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f6571h));
        }
        if (this.f6514e.size() > 0) {
            Iterator<String> it = this.f6514e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f6571h));
            }
        }
    }
}
