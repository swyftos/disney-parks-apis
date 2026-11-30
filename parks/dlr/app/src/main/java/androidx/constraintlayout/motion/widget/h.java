package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f6562h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f6563i = d.f6515f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f6564j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f6565k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f6566l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6567m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f6568n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6569o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f6570p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f6571q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6572r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6573s = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6574a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6574a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.z6, 1);
            f6574a.append(androidx.constraintlayout.widget.f.x6, 2);
            f6574a.append(androidx.constraintlayout.widget.f.G6, 3);
            f6574a.append(androidx.constraintlayout.widget.f.v6, 4);
            f6574a.append(androidx.constraintlayout.widget.f.w6, 5);
            f6574a.append(androidx.constraintlayout.widget.f.D6, 6);
            f6574a.append(androidx.constraintlayout.widget.f.E6, 7);
            f6574a.append(androidx.constraintlayout.widget.f.y6, 9);
            f6574a.append(androidx.constraintlayout.widget.f.F6, 8);
            f6574a.append(androidx.constraintlayout.widget.f.C6, 11);
            f6574a.append(androidx.constraintlayout.widget.f.B6, 12);
            f6574a.append(androidx.constraintlayout.widget.f.A6, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6574a.get(index)) {
                    case 1:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, hVar.f6517b);
                            hVar.f6517b = resourceId;
                            if (resourceId == -1) {
                                hVar.f6518c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f6518c = typedArray.getString(index);
                        } else {
                            hVar.f6517b = typedArray.getResourceId(index, hVar.f6517b);
                        }
                        break;
                    case 2:
                        hVar.f6516a = typedArray.getInt(index, hVar.f6516a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f6562h = typedArray.getString(index);
                        } else {
                            hVar.f6562h = c4.c.f10338c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        hVar.f6575g = typedArray.getInteger(index, hVar.f6575g);
                        break;
                    case 5:
                        hVar.f6564j = typedArray.getInt(index, hVar.f6564j);
                        break;
                    case 6:
                        hVar.f6567m = typedArray.getFloat(index, hVar.f6567m);
                        break;
                    case 7:
                        hVar.f6568n = typedArray.getFloat(index, hVar.f6568n);
                        break;
                    case 8:
                        float f6 = typedArray.getFloat(index, hVar.f6566l);
                        hVar.f6565k = f6;
                        hVar.f6566l = f6;
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        hVar.f6571q = typedArray.getInt(index, hVar.f6571q);
                        break;
                    case 10:
                        hVar.f6563i = typedArray.getInt(index, hVar.f6563i);
                        break;
                    case 11:
                        hVar.f6565k = typedArray.getFloat(index, hVar.f6565k);
                        break;
                    case 12:
                        hVar.f6566l = typedArray.getFloat(index, hVar.f6566l);
                        break;
                    default:
                        Integer.toHexString(index);
                        f6574a.get(index);
                        break;
                }
            }
            int i7 = hVar.f6516a;
        }
    }

    public h() {
        this.f6519d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, g4.d> map) {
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
        this.f6562h = hVar.f6562h;
        this.f6563i = hVar.f6563i;
        this.f6564j = hVar.f6564j;
        this.f6565k = hVar.f6565k;
        this.f6566l = Float.NaN;
        this.f6567m = hVar.f6567m;
        this.f6568n = hVar.f6568n;
        this.f6569o = hVar.f6569o;
        this.f6570p = hVar.f6570p;
        this.f6572r = hVar.f6572r;
        this.f6573s = hVar.f6573s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.u6));
    }
}
