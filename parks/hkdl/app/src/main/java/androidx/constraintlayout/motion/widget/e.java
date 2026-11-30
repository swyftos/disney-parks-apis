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
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6442h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6443i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6444j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6445k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6446l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6447m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6448n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6449o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6450p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6451q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6452r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6453s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6454t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6455u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6456v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6457w = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6458a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6458a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.f7069q5, 1);
            f6458a.append(androidx.constraintlayout.widget.f.B5, 2);
            f6458a.append(androidx.constraintlayout.widget.f.f7118x5, 4);
            f6458a.append(androidx.constraintlayout.widget.f.f7125y5, 5);
            f6458a.append(androidx.constraintlayout.widget.f.f7132z5, 6);
            f6458a.append(androidx.constraintlayout.widget.f.f7076r5, 19);
            f6458a.append(androidx.constraintlayout.widget.f.f7083s5, 20);
            f6458a.append(androidx.constraintlayout.widget.f.f7104v5, 7);
            f6458a.append(androidx.constraintlayout.widget.f.H5, 8);
            f6458a.append(androidx.constraintlayout.widget.f.G5, 9);
            f6458a.append(androidx.constraintlayout.widget.f.F5, 10);
            f6458a.append(androidx.constraintlayout.widget.f.D5, 12);
            f6458a.append(androidx.constraintlayout.widget.f.C5, 13);
            f6458a.append(androidx.constraintlayout.widget.f.f7111w5, 14);
            f6458a.append(androidx.constraintlayout.widget.f.f7090t5, 15);
            f6458a.append(androidx.constraintlayout.widget.f.f7097u5, 16);
            f6458a.append(androidx.constraintlayout.widget.f.A5, 17);
            f6458a.append(androidx.constraintlayout.widget.f.E5, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6458a.get(index)) {
                    case 1:
                        eVar.f6444j = typedArray.getFloat(index, eVar.f6444j);
                        break;
                    case 2:
                        eVar.f6445k = typedArray.getDimension(index, eVar.f6445k);
                        break;
                    case 3:
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    default:
                        Integer.toHexString(index);
                        f6458a.get(index);
                        break;
                    case 4:
                        eVar.f6446l = typedArray.getFloat(index, eVar.f6446l);
                        break;
                    case 5:
                        eVar.f6447m = typedArray.getFloat(index, eVar.f6447m);
                        break;
                    case 6:
                        eVar.f6448n = typedArray.getFloat(index, eVar.f6448n);
                        break;
                    case 7:
                        eVar.f6452r = typedArray.getFloat(index, eVar.f6452r);
                        break;
                    case 8:
                        eVar.f6451q = typedArray.getFloat(index, eVar.f6451q);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        eVar.f6441g = typedArray.getString(index);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, eVar.f6437b);
                            eVar.f6437b = resourceId;
                            if (resourceId == -1) {
                                eVar.f6438c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f6438c = typedArray.getString(index);
                        } else {
                            eVar.f6437b = typedArray.getResourceId(index, eVar.f6437b);
                        }
                        break;
                    case 12:
                        eVar.f6436a = typedArray.getInt(index, eVar.f6436a);
                        break;
                    case 13:
                        eVar.f6442h = typedArray.getInteger(index, eVar.f6442h);
                        break;
                    case 14:
                        eVar.f6453s = typedArray.getFloat(index, eVar.f6453s);
                        break;
                    case 15:
                        eVar.f6454t = typedArray.getDimension(index, eVar.f6454t);
                        break;
                    case 16:
                        eVar.f6455u = typedArray.getDimension(index, eVar.f6455u);
                        break;
                    case 17:
                        eVar.f6456v = typedArray.getDimension(index, eVar.f6456v);
                        break;
                    case 18:
                        eVar.f6457w = typedArray.getFloat(index, eVar.f6457w);
                        break;
                    case 19:
                        eVar.f6449o = typedArray.getDimension(index, eVar.f6449o);
                        break;
                    case 20:
                        eVar.f6450p = typedArray.getDimension(index, eVar.f6450p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f6439d = 1;
        this.f6440e = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, c4.d> map) {
        for (String str : map.keySet()) {
            c4.d dVar = map.get(str);
            if (dVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f6447m)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6447m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f6448n)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6448n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f6454t)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6454t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f6455u)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6455u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f6456v)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6456v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f6457w)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6457w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f6452r)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6452r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f6453s)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6453s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f6447m)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6449o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f6448n)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6450p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f6446l)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6446l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f6445k)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6445k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f6451q)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6451q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f6444j)) {
                                break;
                            } else {
                                dVar.b(this.f6436a, this.f6444j);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f6440e.get(str.substring(7));
                    if (aVar != null) {
                        ((c4.d.b) dVar).h(this.f6436a, aVar);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new e().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        e eVar = (e) dVar;
        this.f6442h = eVar.f6442h;
        this.f6443i = eVar.f6443i;
        this.f6444j = eVar.f6444j;
        this.f6445k = eVar.f6445k;
        this.f6446l = eVar.f6446l;
        this.f6447m = eVar.f6447m;
        this.f6448n = eVar.f6448n;
        this.f6449o = eVar.f6449o;
        this.f6450p = eVar.f6450p;
        this.f6451q = eVar.f6451q;
        this.f6452r = eVar.f6452r;
        this.f6453s = eVar.f6453s;
        this.f6454t = eVar.f6454t;
        this.f6455u = eVar.f6455u;
        this.f6456v = eVar.f6456v;
        this.f6457w = eVar.f6457w;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6444j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6445k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6446l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6447m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6448n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6449o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f6450p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f6454t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6455u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6456v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f6451q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6452r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6453s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6457w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.f7062p5));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f6442h == -1) {
            return;
        }
        if (!Float.isNaN(this.f6444j)) {
            map.put("alpha", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6445k)) {
            map.put("elevation", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6446l)) {
            map.put("rotation", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6447m)) {
            map.put("rotationX", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6448n)) {
            map.put("rotationY", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6449o)) {
            map.put("transformPivotX", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6450p)) {
            map.put("transformPivotY", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6454t)) {
            map.put("translationX", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6455u)) {
            map.put("translationY", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6456v)) {
            map.put("translationZ", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6451q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6452r)) {
            map.put("scaleX", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6453s)) {
            map.put("scaleY", Integer.valueOf(this.f6442h));
        }
        if (!Float.isNaN(this.f6457w)) {
            map.put("progress", Integer.valueOf(this.f6442h));
        }
        if (this.f6440e.size() > 0) {
            Iterator<String> it = this.f6440e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f6442h));
            }
        }
    }
}
