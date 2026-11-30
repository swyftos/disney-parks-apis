package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.baidu.location.LocationClient;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6497h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6498i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6499j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6500k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6501l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6502m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6503n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6504o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6505p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6506q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6507r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6508s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6509t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6510u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6511v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6512w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6513x = 0.0f;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6514a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6514a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.v6, 1);
            f6514a.append(androidx.constraintlayout.widget.f.E6, 2);
            f6514a.append(androidx.constraintlayout.widget.f.A6, 4);
            f6514a.append(androidx.constraintlayout.widget.f.B6, 5);
            f6514a.append(androidx.constraintlayout.widget.f.C6, 6);
            f6514a.append(androidx.constraintlayout.widget.f.y6, 7);
            f6514a.append(androidx.constraintlayout.widget.f.K6, 8);
            f6514a.append(androidx.constraintlayout.widget.f.J6, 9);
            f6514a.append(androidx.constraintlayout.widget.f.I6, 10);
            f6514a.append(androidx.constraintlayout.widget.f.G6, 12);
            f6514a.append(androidx.constraintlayout.widget.f.F6, 13);
            f6514a.append(androidx.constraintlayout.widget.f.z6, 14);
            f6514a.append(androidx.constraintlayout.widget.f.w6, 15);
            f6514a.append(androidx.constraintlayout.widget.f.x6, 16);
            f6514a.append(androidx.constraintlayout.widget.f.D6, 17);
            f6514a.append(androidx.constraintlayout.widget.f.H6, 18);
            f6514a.append(androidx.constraintlayout.widget.f.M6, 20);
            f6514a.append(androidx.constraintlayout.widget.f.L6, 21);
            f6514a.append(androidx.constraintlayout.widget.f.N6, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6514a.get(index)) {
                    case 1:
                        jVar.f6498i = typedArray.getFloat(index, jVar.f6498i);
                        break;
                    case 2:
                        jVar.f6499j = typedArray.getDimension(index, jVar.f6499j);
                        break;
                    case 3:
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    default:
                        Integer.toHexString(index);
                        f6514a.get(index);
                        break;
                    case 4:
                        jVar.f6500k = typedArray.getFloat(index, jVar.f6500k);
                        break;
                    case 5:
                        jVar.f6501l = typedArray.getFloat(index, jVar.f6501l);
                        break;
                    case 6:
                        jVar.f6502m = typedArray.getFloat(index, jVar.f6502m);
                        break;
                    case 7:
                        jVar.f6504o = typedArray.getFloat(index, jVar.f6504o);
                        break;
                    case 8:
                        jVar.f6503n = typedArray.getFloat(index, jVar.f6503n);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        jVar.f6496g = typedArray.getString(index);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, jVar.f6437b);
                            jVar.f6437b = resourceId;
                            if (resourceId == -1) {
                                jVar.f6438c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f6438c = typedArray.getString(index);
                        } else {
                            jVar.f6437b = typedArray.getResourceId(index, jVar.f6437b);
                        }
                        break;
                    case 12:
                        jVar.f6436a = typedArray.getInt(index, jVar.f6436a);
                        break;
                    case 13:
                        jVar.f6497h = typedArray.getInteger(index, jVar.f6497h);
                        break;
                    case 14:
                        jVar.f6505p = typedArray.getFloat(index, jVar.f6505p);
                        break;
                    case 15:
                        jVar.f6506q = typedArray.getDimension(index, jVar.f6506q);
                        break;
                    case 16:
                        jVar.f6507r = typedArray.getDimension(index, jVar.f6507r);
                        break;
                    case 17:
                        jVar.f6508s = typedArray.getDimension(index, jVar.f6508s);
                        break;
                    case 18:
                        jVar.f6509t = typedArray.getFloat(index, jVar.f6509t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f6511v = typedArray.getString(index);
                            jVar.f6510u = 7;
                        } else {
                            jVar.f6510u = typedArray.getInt(index, jVar.f6510u);
                        }
                        break;
                    case 20:
                        jVar.f6512w = typedArray.getFloat(index, jVar.f6512w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f6513x = typedArray.getDimension(index, jVar.f6513x);
                        } else {
                            jVar.f6513x = typedArray.getFloat(index, jVar.f6513x);
                        }
                        break;
                }
            }
        }
    }

    public j() {
        this.f6439d = 3;
        this.f6440e = new HashMap<>();
    }

    public void Q(HashMap<String, c4.f> map) {
        for (String str : map.keySet()) {
            c4.f fVar = map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f6501l)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6501l, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f6502m)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6502m, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f6506q)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6506q, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f6507r)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6507r, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f6508s)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6508s, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f6509t)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6509t, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f6504o)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6504o, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f6505p)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6505p, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f6500k)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6500k, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f6499j)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6499j, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f6503n)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6503n, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f6498i)) {
                                break;
                            } else {
                                fVar.b(this.f6436a, this.f6498i, this.f6512w, this.f6510u, this.f6513x);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f6440e.get(str.substring(7));
                    if (aVar != null) {
                        ((c4.f.b) fVar).j(this.f6436a, aVar, this.f6512w, this.f6510u, this.f6513x);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, c4.d> map) {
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
        this.f6496g = jVar.f6496g;
        this.f6497h = jVar.f6497h;
        this.f6510u = jVar.f6510u;
        this.f6512w = jVar.f6512w;
        this.f6513x = jVar.f6513x;
        this.f6509t = jVar.f6509t;
        this.f6498i = jVar.f6498i;
        this.f6499j = jVar.f6499j;
        this.f6500k = jVar.f6500k;
        this.f6503n = jVar.f6503n;
        this.f6501l = jVar.f6501l;
        this.f6502m = jVar.f6502m;
        this.f6504o = jVar.f6504o;
        this.f6505p = jVar.f6505p;
        this.f6506q = jVar.f6506q;
        this.f6507r = jVar.f6507r;
        this.f6508s = jVar.f6508s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6498i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6499j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6500k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6501l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6502m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6506q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6507r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6508s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f6503n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6504o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6505p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6509t)) {
            hashSet.add("progress");
        }
        if (this.f6440e.size() > 0) {
            Iterator<String> it = this.f6440e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.u6));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f6497h == -1) {
            return;
        }
        if (!Float.isNaN(this.f6498i)) {
            map.put("alpha", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6499j)) {
            map.put("elevation", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6500k)) {
            map.put("rotation", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6501l)) {
            map.put("rotationX", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6502m)) {
            map.put("rotationY", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6506q)) {
            map.put("translationX", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6507r)) {
            map.put("translationY", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6508s)) {
            map.put("translationZ", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6503n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6504o)) {
            map.put("scaleX", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6504o)) {
            map.put("scaleY", Integer.valueOf(this.f6497h));
        }
        if (!Float.isNaN(this.f6509t)) {
            map.put("progress", Integer.valueOf(this.f6497h));
        }
        if (this.f6440e.size() > 0) {
            Iterator<String> it = this.f6440e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f6497h));
            }
        }
    }
}
