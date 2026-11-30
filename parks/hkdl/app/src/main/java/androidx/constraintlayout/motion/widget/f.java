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
public class f extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6459g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6460h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6461i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6462j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6463k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6464l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6465m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6466n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6467o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6468p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6469q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6470r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6471s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6472t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6473u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6474v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6475w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6476x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6477y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6478z = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6479a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6479a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.W5, 1);
            f6479a.append(androidx.constraintlayout.widget.f.U5, 2);
            f6479a.append(androidx.constraintlayout.widget.f.X5, 3);
            f6479a.append(androidx.constraintlayout.widget.f.T5, 4);
            f6479a.append(androidx.constraintlayout.widget.f.f6969c6, 5);
            f6479a.append(androidx.constraintlayout.widget.f.f6953a6, 6);
            f6479a.append(androidx.constraintlayout.widget.f.Z5, 7);
            f6479a.append(androidx.constraintlayout.widget.f.f6977d6, 8);
            f6479a.append(androidx.constraintlayout.widget.f.J5, 9);
            f6479a.append(androidx.constraintlayout.widget.f.S5, 10);
            f6479a.append(androidx.constraintlayout.widget.f.O5, 11);
            f6479a.append(androidx.constraintlayout.widget.f.P5, 12);
            f6479a.append(androidx.constraintlayout.widget.f.Q5, 13);
            f6479a.append(androidx.constraintlayout.widget.f.Y5, 14);
            f6479a.append(androidx.constraintlayout.widget.f.M5, 15);
            f6479a.append(androidx.constraintlayout.widget.f.N5, 16);
            f6479a.append(androidx.constraintlayout.widget.f.K5, 17);
            f6479a.append(androidx.constraintlayout.widget.f.L5, 18);
            f6479a.append(androidx.constraintlayout.widget.f.R5, 19);
            f6479a.append(androidx.constraintlayout.widget.f.V5, 20);
            f6479a.append(androidx.constraintlayout.widget.f.f6961b6, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6479a.get(index)) {
                    case 1:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, fVar.f6437b);
                            fVar.f6437b = resourceId;
                            if (resourceId == -1) {
                                fVar.f6438c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f6438c = typedArray.getString(index);
                        } else {
                            fVar.f6437b = typedArray.getResourceId(index, fVar.f6437b);
                        }
                        break;
                    case 2:
                        fVar.f6436a = typedArray.getInt(index, fVar.f6436a);
                        break;
                    case 3:
                        fVar.f6459g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f6460h = typedArray.getInteger(index, fVar.f6460h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f6462j = typedArray.getString(index);
                            fVar.f6461i = 7;
                        } else {
                            fVar.f6461i = typedArray.getInt(index, fVar.f6461i);
                        }
                        break;
                    case 6:
                        fVar.f6463k = typedArray.getFloat(index, fVar.f6463k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f6464l = typedArray.getDimension(index, fVar.f6464l);
                        } else {
                            fVar.f6464l = typedArray.getFloat(index, fVar.f6464l);
                        }
                        break;
                    case 8:
                        fVar.f6467o = typedArray.getInt(index, fVar.f6467o);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        fVar.f6468p = typedArray.getFloat(index, fVar.f6468p);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        fVar.f6469q = typedArray.getDimension(index, fVar.f6469q);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                        fVar.f6470r = typedArray.getFloat(index, fVar.f6470r);
                        break;
                    case 12:
                        fVar.f6472t = typedArray.getFloat(index, fVar.f6472t);
                        break;
                    case 13:
                        fVar.f6473u = typedArray.getFloat(index, fVar.f6473u);
                        break;
                    case 14:
                        fVar.f6471s = typedArray.getFloat(index, fVar.f6471s);
                        break;
                    case 15:
                        fVar.f6474v = typedArray.getFloat(index, fVar.f6474v);
                        break;
                    case 16:
                        fVar.f6475w = typedArray.getFloat(index, fVar.f6475w);
                        break;
                    case 17:
                        fVar.f6476x = typedArray.getDimension(index, fVar.f6476x);
                        break;
                    case 18:
                        fVar.f6477y = typedArray.getDimension(index, fVar.f6477y);
                        break;
                    case 19:
                        fVar.f6478z = typedArray.getDimension(index, fVar.f6478z);
                        break;
                    case 20:
                        fVar.f6466n = typedArray.getFloat(index, fVar.f6466n);
                        break;
                    case 21:
                        fVar.f6465m = typedArray.getFloat(index, fVar.f6465m) / 360.0f;
                        break;
                    default:
                        Integer.toHexString(index);
                        f6479a.get(index);
                        break;
                }
            }
        }
    }

    public f() {
        this.f6439d = 4;
        this.f6440e = new HashMap<>();
    }

    public void U(HashMap<String, c4.c> map) {
        c4.c cVar;
        c4.c cVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.f6440e.get(str.substring(7));
                if (aVar != null && aVar.d() == androidx.constraintlayout.widget.a.b.FLOAT_TYPE && (cVar = map.get(str)) != null) {
                    cVar.d(this.f6436a, this.f6461i, this.f6462j, this.f6467o, this.f6463k, this.f6464l, this.f6465m, aVar.e(), aVar);
                }
            } else {
                float fV = V(str);
                if (!Float.isNaN(fV) && (cVar2 = map.get(str)) != null) {
                    cVar2.c(this.f6436a, this.f6461i, this.f6462j, this.f6467o, this.f6463k, this.f6464l, this.f6465m, fV);
                }
            }
        }
    }

    public float V(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f6472t;
            case "rotationY":
                return this.f6473u;
            case "translationX":
                return this.f6476x;
            case "translationY":
                return this.f6477y;
            case "translationZ":
                return this.f6478z;
            case "progress":
                return this.f6466n;
            case "scaleX":
                return this.f6474v;
            case "scaleY":
                return this.f6475w;
            case "rotation":
                return this.f6470r;
            case "elevation":
                return this.f6469q;
            case "transitionPathRotate":
                return this.f6471s;
            case "alpha":
                return this.f6468p;
            case "waveOffset":
                return this.f6464l;
            case "wavePhase":
                return this.f6465m;
            default:
                str.startsWith("CUSTOM");
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, c4.d> map) {
        androidx.constraintlayout.motion.widget.a.g("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            c4.d dVar = map.get(str);
            if (dVar != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        dVar.b(this.f6436a, this.f6472t);
                        break;
                    case "rotationY":
                        dVar.b(this.f6436a, this.f6473u);
                        break;
                    case "translationX":
                        dVar.b(this.f6436a, this.f6476x);
                        break;
                    case "translationY":
                        dVar.b(this.f6436a, this.f6477y);
                        break;
                    case "translationZ":
                        dVar.b(this.f6436a, this.f6478z);
                        break;
                    case "progress":
                        dVar.b(this.f6436a, this.f6466n);
                        break;
                    case "scaleX":
                        dVar.b(this.f6436a, this.f6474v);
                        break;
                    case "scaleY":
                        dVar.b(this.f6436a, this.f6475w);
                        break;
                    case "rotation":
                        dVar.b(this.f6436a, this.f6470r);
                        break;
                    case "elevation":
                        dVar.b(this.f6436a, this.f6469q);
                        break;
                    case "transitionPathRotate":
                        dVar.b(this.f6436a, this.f6471s);
                        break;
                    case "alpha":
                        dVar.b(this.f6436a, this.f6468p);
                        break;
                    case "waveOffset":
                        dVar.b(this.f6436a, this.f6464l);
                        break;
                    case "wavePhase":
                        dVar.b(this.f6436a, this.f6465m);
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
        this.f6459g = fVar.f6459g;
        this.f6460h = fVar.f6460h;
        this.f6461i = fVar.f6461i;
        this.f6462j = fVar.f6462j;
        this.f6463k = fVar.f6463k;
        this.f6464l = fVar.f6464l;
        this.f6465m = fVar.f6465m;
        this.f6466n = fVar.f6466n;
        this.f6467o = fVar.f6467o;
        this.f6468p = fVar.f6468p;
        this.f6469q = fVar.f6469q;
        this.f6470r = fVar.f6470r;
        this.f6471s = fVar.f6471s;
        this.f6472t = fVar.f6472t;
        this.f6473u = fVar.f6473u;
        this.f6474v = fVar.f6474v;
        this.f6475w = fVar.f6475w;
        this.f6476x = fVar.f6476x;
        this.f6477y = fVar.f6477y;
        this.f6478z = fVar.f6478z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f6468p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f6469q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f6470r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f6472t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f6473u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f6474v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f6475w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f6471s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f6476x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f6477y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f6478z)) {
            hashSet.add("translationZ");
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
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.I5));
    }
}
