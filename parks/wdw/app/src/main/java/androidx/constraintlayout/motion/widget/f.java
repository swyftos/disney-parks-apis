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
public class f extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6533g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6534h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6535i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6536j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6537k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6538l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6539m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6540n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6541o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6542p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6543q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6544r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6545s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6546t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6547u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6548v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6549w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6550x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6551y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6552z = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6553a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6553a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.KeyCycle_motionTarget, 1);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_framePosition, 2);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_transitionEasing, 3);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_curveFit, 4);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_waveShape, 5);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_wavePeriod, 6);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_waveOffset, 7);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_waveVariesBy, 8);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_alpha, 9);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_elevation, 10);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_rotation, 11);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_rotationX, 12);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_rotationY, 13);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_transitionPathRotate, 14);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_scaleX, 15);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_scaleY, 16);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_translationX, 17);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_translationY, 18);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_android_translationZ, 19);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_motionProgress, 20);
            f6553a.append(androidx.constraintlayout.widget.f.KeyCycle_wavePhase, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6553a.get(index)) {
                    case 1:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, fVar.f6511b);
                            fVar.f6511b = resourceId;
                            if (resourceId == -1) {
                                fVar.f6512c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f6512c = typedArray.getString(index);
                        } else {
                            fVar.f6511b = typedArray.getResourceId(index, fVar.f6511b);
                        }
                        break;
                    case 2:
                        fVar.f6510a = typedArray.getInt(index, fVar.f6510a);
                        break;
                    case 3:
                        fVar.f6533g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f6534h = typedArray.getInteger(index, fVar.f6534h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f6536j = typedArray.getString(index);
                            fVar.f6535i = 7;
                        } else {
                            fVar.f6535i = typedArray.getInt(index, fVar.f6535i);
                        }
                        break;
                    case 6:
                        fVar.f6537k = typedArray.getFloat(index, fVar.f6537k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f6538l = typedArray.getDimension(index, fVar.f6538l);
                        } else {
                            fVar.f6538l = typedArray.getFloat(index, fVar.f6538l);
                        }
                        break;
                    case 8:
                        fVar.f6541o = typedArray.getInt(index, fVar.f6541o);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        fVar.f6542p = typedArray.getFloat(index, fVar.f6542p);
                        break;
                    case 10:
                        fVar.f6543q = typedArray.getDimension(index, fVar.f6543q);
                        break;
                    case 11:
                        fVar.f6544r = typedArray.getFloat(index, fVar.f6544r);
                        break;
                    case 12:
                        fVar.f6546t = typedArray.getFloat(index, fVar.f6546t);
                        break;
                    case 13:
                        fVar.f6547u = typedArray.getFloat(index, fVar.f6547u);
                        break;
                    case 14:
                        fVar.f6545s = typedArray.getFloat(index, fVar.f6545s);
                        break;
                    case 15:
                        fVar.f6548v = typedArray.getFloat(index, fVar.f6548v);
                        break;
                    case 16:
                        fVar.f6549w = typedArray.getFloat(index, fVar.f6549w);
                        break;
                    case 17:
                        fVar.f6550x = typedArray.getDimension(index, fVar.f6550x);
                        break;
                    case 18:
                        fVar.f6551y = typedArray.getDimension(index, fVar.f6551y);
                        break;
                    case 19:
                        fVar.f6552z = typedArray.getDimension(index, fVar.f6552z);
                        break;
                    case 20:
                        fVar.f6540n = typedArray.getFloat(index, fVar.f6540n);
                        break;
                    case 21:
                        fVar.f6539m = typedArray.getFloat(index, fVar.f6539m) / 360.0f;
                        break;
                    default:
                        Integer.toHexString(index);
                        f6553a.get(index);
                        break;
                }
            }
        }
    }

    public f() {
        this.f6513d = 4;
        this.f6514e = new HashMap<>();
    }

    public void U(HashMap<String, g4.c> map) {
        g4.c cVar;
        g4.c cVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.f6514e.get(str.substring(7));
                if (aVar != null && aVar.d() == androidx.constraintlayout.widget.a.b.FLOAT_TYPE && (cVar = map.get(str)) != null) {
                    cVar.d(this.f6510a, this.f6535i, this.f6536j, this.f6541o, this.f6537k, this.f6538l, this.f6539m, aVar.e(), aVar);
                }
            } else {
                float fV = V(str);
                if (!Float.isNaN(fV) && (cVar2 = map.get(str)) != null) {
                    cVar2.c(this.f6510a, this.f6535i, this.f6536j, this.f6541o, this.f6537k, this.f6538l, this.f6539m, fV);
                }
            }
        }
    }

    public float V(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f6546t;
            case "rotationY":
                return this.f6547u;
            case "translationX":
                return this.f6550x;
            case "translationY":
                return this.f6551y;
            case "translationZ":
                return this.f6552z;
            case "progress":
                return this.f6540n;
            case "scaleX":
                return this.f6548v;
            case "scaleY":
                return this.f6549w;
            case "rotation":
                return this.f6544r;
            case "elevation":
                return this.f6543q;
            case "transitionPathRotate":
                return this.f6545s;
            case "alpha":
                return this.f6542p;
            case "waveOffset":
                return this.f6538l;
            case "wavePhase":
                return this.f6539m;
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
                        dVar.b(this.f6510a, this.f6546t);
                        break;
                    case "rotationY":
                        dVar.b(this.f6510a, this.f6547u);
                        break;
                    case "translationX":
                        dVar.b(this.f6510a, this.f6550x);
                        break;
                    case "translationY":
                        dVar.b(this.f6510a, this.f6551y);
                        break;
                    case "translationZ":
                        dVar.b(this.f6510a, this.f6552z);
                        break;
                    case "progress":
                        dVar.b(this.f6510a, this.f6540n);
                        break;
                    case "scaleX":
                        dVar.b(this.f6510a, this.f6548v);
                        break;
                    case "scaleY":
                        dVar.b(this.f6510a, this.f6549w);
                        break;
                    case "rotation":
                        dVar.b(this.f6510a, this.f6544r);
                        break;
                    case "elevation":
                        dVar.b(this.f6510a, this.f6543q);
                        break;
                    case "transitionPathRotate":
                        dVar.b(this.f6510a, this.f6545s);
                        break;
                    case "alpha":
                        dVar.b(this.f6510a, this.f6542p);
                        break;
                    case "waveOffset":
                        dVar.b(this.f6510a, this.f6538l);
                        break;
                    case "wavePhase":
                        dVar.b(this.f6510a, this.f6539m);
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
        this.f6533g = fVar.f6533g;
        this.f6534h = fVar.f6534h;
        this.f6535i = fVar.f6535i;
        this.f6536j = fVar.f6536j;
        this.f6537k = fVar.f6537k;
        this.f6538l = fVar.f6538l;
        this.f6539m = fVar.f6539m;
        this.f6540n = fVar.f6540n;
        this.f6541o = fVar.f6541o;
        this.f6542p = fVar.f6542p;
        this.f6543q = fVar.f6543q;
        this.f6544r = fVar.f6544r;
        this.f6545s = fVar.f6545s;
        this.f6546t = fVar.f6546t;
        this.f6547u = fVar.f6547u;
        this.f6548v = fVar.f6548v;
        this.f6549w = fVar.f6549w;
        this.f6550x = fVar.f6550x;
        this.f6551y = fVar.f6551y;
        this.f6552z = fVar.f6552z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6542p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6543q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6544r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6546t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6547u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6548v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6549w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6545s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6550x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6551y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6552z)) {
            hashSet.add("translationZ");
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
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.KeyCycle));
    }
}
