package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.baidu.location.LocationClient;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f6482h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f6483i = d.f6435f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f6484j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f6485k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f6486l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6487m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f6488n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6489o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f6490p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f6491q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6492r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6493s = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6494a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6494a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.m6, 1);
            f6494a.append(androidx.constraintlayout.widget.f.k6, 2);
            f6494a.append(androidx.constraintlayout.widget.f.t6, 3);
            f6494a.append(androidx.constraintlayout.widget.f.i6, 4);
            f6494a.append(androidx.constraintlayout.widget.f.j6, 5);
            f6494a.append(androidx.constraintlayout.widget.f.q6, 6);
            f6494a.append(androidx.constraintlayout.widget.f.r6, 7);
            f6494a.append(androidx.constraintlayout.widget.f.l6, 9);
            f6494a.append(androidx.constraintlayout.widget.f.s6, 8);
            f6494a.append(androidx.constraintlayout.widget.f.p6, 11);
            f6494a.append(androidx.constraintlayout.widget.f.o6, 12);
            f6494a.append(androidx.constraintlayout.widget.f.n6, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6494a.get(index)) {
                    case 1:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, hVar.f6437b);
                            hVar.f6437b = resourceId;
                            if (resourceId == -1) {
                                hVar.f6438c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f6438c = typedArray.getString(index);
                        } else {
                            hVar.f6437b = typedArray.getResourceId(index, hVar.f6437b);
                        }
                        break;
                    case 2:
                        hVar.f6436a = typedArray.getInt(index, hVar.f6436a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f6482h = typedArray.getString(index);
                        } else {
                            hVar.f6482h = y3.c.f23859c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        hVar.f6495g = typedArray.getInteger(index, hVar.f6495g);
                        break;
                    case 5:
                        hVar.f6484j = typedArray.getInt(index, hVar.f6484j);
                        break;
                    case 6:
                        hVar.f6487m = typedArray.getFloat(index, hVar.f6487m);
                        break;
                    case 7:
                        hVar.f6488n = typedArray.getFloat(index, hVar.f6488n);
                        break;
                    case 8:
                        float f6 = typedArray.getFloat(index, hVar.f6486l);
                        hVar.f6485k = f6;
                        hVar.f6486l = f6;
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        hVar.f6491q = typedArray.getInt(index, hVar.f6491q);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        hVar.f6483i = typedArray.getInt(index, hVar.f6483i);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                        hVar.f6485k = typedArray.getFloat(index, hVar.f6485k);
                        break;
                    case 12:
                        hVar.f6486l = typedArray.getFloat(index, hVar.f6486l);
                        break;
                    default:
                        Integer.toHexString(index);
                        f6494a.get(index);
                        break;
                }
            }
            int i7 = hVar.f6436a;
        }
    }

    public h() {
        this.f6439d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, c4.d> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new h().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        h hVar = (h) dVar;
        this.f6482h = hVar.f6482h;
        this.f6483i = hVar.f6483i;
        this.f6484j = hVar.f6484j;
        this.f6485k = hVar.f6485k;
        this.f6486l = Float.NaN;
        this.f6487m = hVar.f6487m;
        this.f6488n = hVar.f6488n;
        this.f6489o = hVar.f6489o;
        this.f6490p = hVar.f6490p;
        this.f6492r = hVar.f6492r;
        this.f6493s = hVar.f6493s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.h6));
    }
}
