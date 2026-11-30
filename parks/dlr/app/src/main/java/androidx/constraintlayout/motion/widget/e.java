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
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6522h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6523i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6524j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6525k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6526l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6527m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6528n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6529o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6530p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6531q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6532r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6533s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6534t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6535u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6536v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6537w = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6538a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6538a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.D5, 1);
            f6538a.append(androidx.constraintlayout.widget.f.O5, 2);
            f6538a.append(androidx.constraintlayout.widget.f.K5, 4);
            f6538a.append(androidx.constraintlayout.widget.f.L5, 5);
            f6538a.append(androidx.constraintlayout.widget.f.M5, 6);
            f6538a.append(androidx.constraintlayout.widget.f.E5, 19);
            f6538a.append(androidx.constraintlayout.widget.f.F5, 20);
            f6538a.append(androidx.constraintlayout.widget.f.I5, 7);
            f6538a.append(androidx.constraintlayout.widget.f.U5, 8);
            f6538a.append(androidx.constraintlayout.widget.f.T5, 9);
            f6538a.append(androidx.constraintlayout.widget.f.S5, 10);
            f6538a.append(androidx.constraintlayout.widget.f.Q5, 12);
            f6538a.append(androidx.constraintlayout.widget.f.P5, 13);
            f6538a.append(androidx.constraintlayout.widget.f.J5, 14);
            f6538a.append(androidx.constraintlayout.widget.f.G5, 15);
            f6538a.append(androidx.constraintlayout.widget.f.H5, 16);
            f6538a.append(androidx.constraintlayout.widget.f.N5, 17);
            f6538a.append(androidx.constraintlayout.widget.f.R5, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6538a.get(index)) {
                    case 1:
                        eVar.f6524j = typedArray.getFloat(index, eVar.f6524j);
                        break;
                    case 2:
                        eVar.f6525k = typedArray.getDimension(index, eVar.f6525k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f6538a.get(index);
                        break;
                    case 4:
                        eVar.f6526l = typedArray.getFloat(index, eVar.f6526l);
                        break;
                    case 5:
                        eVar.f6527m = typedArray.getFloat(index, eVar.f6527m);
                        break;
                    case 6:
                        eVar.f6528n = typedArray.getFloat(index, eVar.f6528n);
                        break;
                    case 7:
                        eVar.f6532r = typedArray.getFloat(index, eVar.f6532r);
                        break;
                    case 8:
                        eVar.f6531q = typedArray.getFloat(index, eVar.f6531q);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        eVar.f6521g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, eVar.f6517b);
                            eVar.f6517b = resourceId;
                            if (resourceId == -1) {
                                eVar.f6518c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f6518c = typedArray.getString(index);
                        } else {
                            eVar.f6517b = typedArray.getResourceId(index, eVar.f6517b);
                        }
                        break;
                    case 12:
                        eVar.f6516a = typedArray.getInt(index, eVar.f6516a);
                        break;
                    case 13:
                        eVar.f6522h = typedArray.getInteger(index, eVar.f6522h);
                        break;
                    case 14:
                        eVar.f6533s = typedArray.getFloat(index, eVar.f6533s);
                        break;
                    case 15:
                        eVar.f6534t = typedArray.getDimension(index, eVar.f6534t);
                        break;
                    case 16:
                        eVar.f6535u = typedArray.getDimension(index, eVar.f6535u);
                        break;
                    case 17:
                        eVar.f6536v = typedArray.getDimension(index, eVar.f6536v);
                        break;
                    case 18:
                        eVar.f6537w = typedArray.getFloat(index, eVar.f6537w);
                        break;
                    case 19:
                        eVar.f6529o = typedArray.getDimension(index, eVar.f6529o);
                        break;
                    case 20:
                        eVar.f6530p = typedArray.getDimension(index, eVar.f6530p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f6519d = 1;
        this.f6520e = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, g4.d> map) {
        for (String str : map.keySet()) {
            g4.d dVar = map.get(str);
            if (dVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f6527m)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6527m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f6528n)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6528n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f6534t)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6534t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f6535u)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6535u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f6536v)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6536v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f6537w)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6537w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f6532r)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6532r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f6533s)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6533s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f6527m)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6529o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f6528n)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6530p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f6526l)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6526l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f6525k)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6525k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f6531q)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6531q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f6524j)) {
                                break;
                            } else {
                                dVar.b(this.f6516a, this.f6524j);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f6520e.get(str.substring(7));
                    if (aVar != null) {
                        ((g4.d.b) dVar).h(this.f6516a, aVar);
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
        this.f6522h = eVar.f6522h;
        this.f6523i = eVar.f6523i;
        this.f6524j = eVar.f6524j;
        this.f6525k = eVar.f6525k;
        this.f6526l = eVar.f6526l;
        this.f6527m = eVar.f6527m;
        this.f6528n = eVar.f6528n;
        this.f6529o = eVar.f6529o;
        this.f6530p = eVar.f6530p;
        this.f6531q = eVar.f6531q;
        this.f6532r = eVar.f6532r;
        this.f6533s = eVar.f6533s;
        this.f6534t = eVar.f6534t;
        this.f6535u = eVar.f6535u;
        this.f6536v = eVar.f6536v;
        this.f6537w = eVar.f6537w;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6524j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6525k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6526l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6527m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6528n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6529o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f6530p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f6534t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6535u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6536v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f6531q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6532r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6533s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6537w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.C5));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f6522h == -1) {
            return;
        }
        if (!Float.isNaN(this.f6524j)) {
            map.put("alpha", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6525k)) {
            map.put("elevation", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6526l)) {
            map.put("rotation", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6527m)) {
            map.put("rotationX", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6528n)) {
            map.put("rotationY", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6529o)) {
            map.put("transformPivotX", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6530p)) {
            map.put("transformPivotY", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6534t)) {
            map.put("translationX", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6535u)) {
            map.put("translationY", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6536v)) {
            map.put("translationZ", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6531q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6532r)) {
            map.put("scaleX", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6533s)) {
            map.put("scaleY", Integer.valueOf(this.f6522h));
        }
        if (!Float.isNaN(this.f6537w)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f6522h));
        }
        if (this.f6520e.size() > 0) {
            Iterator<String> it = this.f6520e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f6522h));
            }
        }
    }
}
