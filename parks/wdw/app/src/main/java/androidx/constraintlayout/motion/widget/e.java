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
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6516h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6517i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6518j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6519k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6520l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6521m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6522n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6523o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6524p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6525q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6526r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6527s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6528t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6529u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6530v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6531w = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6532a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6532a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.KeyAttribute_android_alpha, 1);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_elevation, 2);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_rotation, 4);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_rotationX, 5);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_rotationY, 6);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_transformPivotX, 19);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_transformPivotY, 20);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_scaleX, 7);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_transitionPathRotate, 8);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_transitionEasing, 9);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_motionTarget, 10);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_framePosition, 12);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_curveFit, 13);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_scaleY, 14);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_translationX, 15);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_translationY, 16);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_android_translationZ, 17);
            f6532a.append(androidx.constraintlayout.widget.f.KeyAttribute_motionProgress, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6532a.get(index)) {
                    case 1:
                        eVar.f6518j = typedArray.getFloat(index, eVar.f6518j);
                        break;
                    case 2:
                        eVar.f6519k = typedArray.getDimension(index, eVar.f6519k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f6532a.get(index);
                        break;
                    case 4:
                        eVar.f6520l = typedArray.getFloat(index, eVar.f6520l);
                        break;
                    case 5:
                        eVar.f6521m = typedArray.getFloat(index, eVar.f6521m);
                        break;
                    case 6:
                        eVar.f6522n = typedArray.getFloat(index, eVar.f6522n);
                        break;
                    case 7:
                        eVar.f6526r = typedArray.getFloat(index, eVar.f6526r);
                        break;
                    case 8:
                        eVar.f6525q = typedArray.getFloat(index, eVar.f6525q);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        eVar.f6515g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, eVar.f6511b);
                            eVar.f6511b = resourceId;
                            if (resourceId == -1) {
                                eVar.f6512c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f6512c = typedArray.getString(index);
                        } else {
                            eVar.f6511b = typedArray.getResourceId(index, eVar.f6511b);
                        }
                        break;
                    case 12:
                        eVar.f6510a = typedArray.getInt(index, eVar.f6510a);
                        break;
                    case 13:
                        eVar.f6516h = typedArray.getInteger(index, eVar.f6516h);
                        break;
                    case 14:
                        eVar.f6527s = typedArray.getFloat(index, eVar.f6527s);
                        break;
                    case 15:
                        eVar.f6528t = typedArray.getDimension(index, eVar.f6528t);
                        break;
                    case 16:
                        eVar.f6529u = typedArray.getDimension(index, eVar.f6529u);
                        break;
                    case 17:
                        eVar.f6530v = typedArray.getDimension(index, eVar.f6530v);
                        break;
                    case 18:
                        eVar.f6531w = typedArray.getFloat(index, eVar.f6531w);
                        break;
                    case 19:
                        eVar.f6523o = typedArray.getDimension(index, eVar.f6523o);
                        break;
                    case 20:
                        eVar.f6524p = typedArray.getDimension(index, eVar.f6524p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f6513d = 1;
        this.f6514e = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, g4.d> map) {
        for (String str : map.keySet()) {
            g4.d dVar = map.get(str);
            if (dVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f6521m)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6521m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f6522n)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6522n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f6528t)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6528t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f6529u)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6529u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f6530v)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6530v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f6531w)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6531w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f6526r)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6526r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f6527s)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6527s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f6521m)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6523o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f6522n)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6524p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f6520l)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6520l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f6519k)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6519k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f6525q)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6525q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f6518j)) {
                                break;
                            } else {
                                dVar.b(this.f6510a, this.f6518j);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f6514e.get(str.substring(7));
                    if (aVar != null) {
                        ((g4.d.b) dVar).h(this.f6510a, aVar);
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
        this.f6516h = eVar.f6516h;
        this.f6517i = eVar.f6517i;
        this.f6518j = eVar.f6518j;
        this.f6519k = eVar.f6519k;
        this.f6520l = eVar.f6520l;
        this.f6521m = eVar.f6521m;
        this.f6522n = eVar.f6522n;
        this.f6523o = eVar.f6523o;
        this.f6524p = eVar.f6524p;
        this.f6525q = eVar.f6525q;
        this.f6526r = eVar.f6526r;
        this.f6527s = eVar.f6527s;
        this.f6528t = eVar.f6528t;
        this.f6529u = eVar.f6529u;
        this.f6530v = eVar.f6530v;
        this.f6531w = eVar.f6531w;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6518j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6519k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6520l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6521m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6522n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6523o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f6524p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f6528t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6529u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6530v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f6525q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6526r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6527s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6531w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.KeyAttribute));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f6516h == -1) {
            return;
        }
        if (!Float.isNaN(this.f6518j)) {
            map.put("alpha", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6519k)) {
            map.put("elevation", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6520l)) {
            map.put("rotation", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6521m)) {
            map.put("rotationX", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6522n)) {
            map.put("rotationY", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6523o)) {
            map.put("transformPivotX", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6524p)) {
            map.put("transformPivotY", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6528t)) {
            map.put("translationX", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6529u)) {
            map.put("translationY", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6530v)) {
            map.put("translationZ", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6525q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6526r)) {
            map.put("scaleX", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6527s)) {
            map.put("scaleY", Integer.valueOf(this.f6516h));
        }
        if (!Float.isNaN(this.f6531w)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f6516h));
        }
        if (this.f6514e.size() > 0) {
            Iterator<String> it = this.f6514e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f6516h));
            }
        }
    }
}
