package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f6556h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f6557i = d.f6509f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f6558j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f6559k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f6560l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6561m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f6562n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6563o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f6564p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f6565q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6566r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6567s = Float.NaN;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6568a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6568a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.KeyPosition_motionTarget, 1);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_framePosition, 2);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_transitionEasing, 3);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_curveFit, 4);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_drawPath, 5);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_percentX, 6);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_percentY, 7);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_keyPositionType, 9);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_sizePercent, 8);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_percentWidth, 11);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_percentHeight, 12);
            f6568a.append(androidx.constraintlayout.widget.f.KeyPosition_pathMotionArc, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6568a.get(index)) {
                    case 1:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, hVar.f6511b);
                            hVar.f6511b = resourceId;
                            if (resourceId == -1) {
                                hVar.f6512c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f6512c = typedArray.getString(index);
                        } else {
                            hVar.f6511b = typedArray.getResourceId(index, hVar.f6511b);
                        }
                        break;
                    case 2:
                        hVar.f6510a = typedArray.getInt(index, hVar.f6510a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f6556h = typedArray.getString(index);
                        } else {
                            hVar.f6556h = c4.c.f10107c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        hVar.f6569g = typedArray.getInteger(index, hVar.f6569g);
                        break;
                    case 5:
                        hVar.f6558j = typedArray.getInt(index, hVar.f6558j);
                        break;
                    case 6:
                        hVar.f6561m = typedArray.getFloat(index, hVar.f6561m);
                        break;
                    case 7:
                        hVar.f6562n = typedArray.getFloat(index, hVar.f6562n);
                        break;
                    case 8:
                        float f6 = typedArray.getFloat(index, hVar.f6560l);
                        hVar.f6559k = f6;
                        hVar.f6560l = f6;
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        hVar.f6565q = typedArray.getInt(index, hVar.f6565q);
                        break;
                    case 10:
                        hVar.f6557i = typedArray.getInt(index, hVar.f6557i);
                        break;
                    case 11:
                        hVar.f6559k = typedArray.getFloat(index, hVar.f6559k);
                        break;
                    case 12:
                        hVar.f6560l = typedArray.getFloat(index, hVar.f6560l);
                        break;
                    default:
                        Integer.toHexString(index);
                        f6568a.get(index);
                        break;
                }
            }
            int i7 = hVar.f6510a;
        }
    }

    public h() {
        this.f6513d = 2;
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
        this.f6556h = hVar.f6556h;
        this.f6557i = hVar.f6557i;
        this.f6558j = hVar.f6558j;
        this.f6559k = hVar.f6559k;
        this.f6560l = Float.NaN;
        this.f6561m = hVar.f6561m;
        this.f6562n = hVar.f6562n;
        this.f6563o = hVar.f6563o;
        this.f6564p = hVar.f6564p;
        this.f6566r = hVar.f6566r;
        this.f6567s = hVar.f6567s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.KeyPosition));
    }
}
