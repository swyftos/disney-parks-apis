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
public class f extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6539g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6540h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6541i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6542j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6543k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6544l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6545m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6546n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6547o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6548p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6549q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6550r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6551s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6552t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6553u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6554v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6555w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6556x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6557y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6558z = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6559a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6559a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.j6, 1);
            f6559a.append(androidx.constraintlayout.widget.f.h6, 2);
            f6559a.append(androidx.constraintlayout.widget.f.k6, 3);
            f6559a.append(androidx.constraintlayout.widget.f.g6, 4);
            f6559a.append(androidx.constraintlayout.widget.f.p6, 5);
            f6559a.append(androidx.constraintlayout.widget.f.n6, 6);
            f6559a.append(androidx.constraintlayout.widget.f.m6, 7);
            f6559a.append(androidx.constraintlayout.widget.f.q6, 8);
            f6559a.append(androidx.constraintlayout.widget.f.W5, 9);
            f6559a.append(androidx.constraintlayout.widget.f.f6, 10);
            f6559a.append(androidx.constraintlayout.widget.f.b6, 11);
            f6559a.append(androidx.constraintlayout.widget.f.c6, 12);
            f6559a.append(androidx.constraintlayout.widget.f.d6, 13);
            f6559a.append(androidx.constraintlayout.widget.f.l6, 14);
            f6559a.append(androidx.constraintlayout.widget.f.Z5, 15);
            f6559a.append(androidx.constraintlayout.widget.f.a6, 16);
            f6559a.append(androidx.constraintlayout.widget.f.X5, 17);
            f6559a.append(androidx.constraintlayout.widget.f.Y5, 18);
            f6559a.append(androidx.constraintlayout.widget.f.e6, 19);
            f6559a.append(androidx.constraintlayout.widget.f.i6, 20);
            f6559a.append(androidx.constraintlayout.widget.f.o6, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6559a.get(index)) {
                    case 1:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, fVar.f6517b);
                            fVar.f6517b = resourceId;
                            if (resourceId == -1) {
                                fVar.f6518c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f6518c = typedArray.getString(index);
                        } else {
                            fVar.f6517b = typedArray.getResourceId(index, fVar.f6517b);
                        }
                        break;
                    case 2:
                        fVar.f6516a = typedArray.getInt(index, fVar.f6516a);
                        break;
                    case 3:
                        fVar.f6539g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f6540h = typedArray.getInteger(index, fVar.f6540h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f6542j = typedArray.getString(index);
                            fVar.f6541i = 7;
                        } else {
                            fVar.f6541i = typedArray.getInt(index, fVar.f6541i);
                        }
                        break;
                    case 6:
                        fVar.f6543k = typedArray.getFloat(index, fVar.f6543k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f6544l = typedArray.getDimension(index, fVar.f6544l);
                        } else {
                            fVar.f6544l = typedArray.getFloat(index, fVar.f6544l);
                        }
                        break;
                    case 8:
                        fVar.f6547o = typedArray.getInt(index, fVar.f6547o);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        fVar.f6548p = typedArray.getFloat(index, fVar.f6548p);
                        break;
                    case 10:
                        fVar.f6549q = typedArray.getDimension(index, fVar.f6549q);
                        break;
                    case 11:
                        fVar.f6550r = typedArray.getFloat(index, fVar.f6550r);
                        break;
                    case 12:
                        fVar.f6552t = typedArray.getFloat(index, fVar.f6552t);
                        break;
                    case 13:
                        fVar.f6553u = typedArray.getFloat(index, fVar.f6553u);
                        break;
                    case 14:
                        fVar.f6551s = typedArray.getFloat(index, fVar.f6551s);
                        break;
                    case 15:
                        fVar.f6554v = typedArray.getFloat(index, fVar.f6554v);
                        break;
                    case 16:
                        fVar.f6555w = typedArray.getFloat(index, fVar.f6555w);
                        break;
                    case 17:
                        fVar.f6556x = typedArray.getDimension(index, fVar.f6556x);
                        break;
                    case 18:
                        fVar.f6557y = typedArray.getDimension(index, fVar.f6557y);
                        break;
                    case 19:
                        fVar.f6558z = typedArray.getDimension(index, fVar.f6558z);
                        break;
                    case 20:
                        fVar.f6546n = typedArray.getFloat(index, fVar.f6546n);
                        break;
                    case 21:
                        fVar.f6545m = typedArray.getFloat(index, fVar.f6545m) / 360.0f;
                        break;
                    default:
                        Integer.toHexString(index);
                        f6559a.get(index);
                        break;
                }
            }
        }
    }

    public f() {
        this.f6519d = 4;
        this.f6520e = new HashMap<>();
    }

    public void U(HashMap<String, g4.c> map) {
        g4.c cVar;
        g4.c cVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.f6520e.get(str.substring(7));
                if (aVar != null && aVar.d() == androidx.constraintlayout.widget.a.b.FLOAT_TYPE && (cVar = map.get(str)) != null) {
                    cVar.d(this.f6516a, this.f6541i, this.f6542j, this.f6547o, this.f6543k, this.f6544l, this.f6545m, aVar.e(), aVar);
                }
            } else {
                float fV = V(str);
                if (!Float.isNaN(fV) && (cVar2 = map.get(str)) != null) {
                    cVar2.c(this.f6516a, this.f6541i, this.f6542j, this.f6547o, this.f6543k, this.f6544l, this.f6545m, fV);
                }
            }
        }
    }

    public float V(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f6552t;
            case "rotationY":
                return this.f6553u;
            case "translationX":
                return this.f6556x;
            case "translationY":
                return this.f6557y;
            case "translationZ":
                return this.f6558z;
            case "progress":
                return this.f6546n;
            case "scaleX":
                return this.f6554v;
            case "scaleY":
                return this.f6555w;
            case "rotation":
                return this.f6550r;
            case "elevation":
                return this.f6549q;
            case "transitionPathRotate":
                return this.f6551s;
            case "alpha":
                return this.f6548p;
            case "waveOffset":
                return this.f6544l;
            case "wavePhase":
                return this.f6545m;
            default:
                str.startsWith("CUSTOM");
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, g4.d> map) {
        androidx.constraintlayout.motion.widget.a.g("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            g4.d dVar = map.get(str);
            if (dVar != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        dVar.b(this.f6516a, this.f6552t);
                        break;
                    case "rotationY":
                        dVar.b(this.f6516a, this.f6553u);
                        break;
                    case "translationX":
                        dVar.b(this.f6516a, this.f6556x);
                        break;
                    case "translationY":
                        dVar.b(this.f6516a, this.f6557y);
                        break;
                    case "translationZ":
                        dVar.b(this.f6516a, this.f6558z);
                        break;
                    case "progress":
                        dVar.b(this.f6516a, this.f6546n);
                        break;
                    case "scaleX":
                        dVar.b(this.f6516a, this.f6554v);
                        break;
                    case "scaleY":
                        dVar.b(this.f6516a, this.f6555w);
                        break;
                    case "rotation":
                        dVar.b(this.f6516a, this.f6550r);
                        break;
                    case "elevation":
                        dVar.b(this.f6516a, this.f6549q);
                        break;
                    case "transitionPathRotate":
                        dVar.b(this.f6516a, this.f6551s);
                        break;
                    case "alpha":
                        dVar.b(this.f6516a, this.f6548p);
                        break;
                    case "waveOffset":
                        dVar.b(this.f6516a, this.f6544l);
                        break;
                    case "wavePhase":
                        dVar.b(this.f6516a, this.f6545m);
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        break;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new f().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        f fVar = (f) dVar;
        this.f6539g = fVar.f6539g;
        this.f6540h = fVar.f6540h;
        this.f6541i = fVar.f6541i;
        this.f6542j = fVar.f6542j;
        this.f6543k = fVar.f6543k;
        this.f6544l = fVar.f6544l;
        this.f6545m = fVar.f6545m;
        this.f6546n = fVar.f6546n;
        this.f6547o = fVar.f6547o;
        this.f6548p = fVar.f6548p;
        this.f6549q = fVar.f6549q;
        this.f6550r = fVar.f6550r;
        this.f6551s = fVar.f6551s;
        this.f6552t = fVar.f6552t;
        this.f6553u = fVar.f6553u;
        this.f6554v = fVar.f6554v;
        this.f6555w = fVar.f6555w;
        this.f6556x = fVar.f6556x;
        this.f6557y = fVar.f6557y;
        this.f6558z = fVar.f6558z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6548p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6549q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6550r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6552t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6553u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6554v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6555w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6551s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6556x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6557y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6558z)) {
            hashSet.add("translationZ");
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
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.V5));
    }
}
