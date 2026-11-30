package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class k extends d {
    HashMap<String, Method> A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6589g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f6590h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f6596n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6597o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6598p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6599q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6600r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6601s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6602t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6603u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6604v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f6605w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6606x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    RectF f6607y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    RectF f6608z;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6609a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6609a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.KeyTrigger_framePosition, 8);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_onCross, 4);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_onNegativeCross, 1);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_onPositiveCross, 2);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_motionTarget, 7);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_triggerId, 6);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_triggerSlack, 5);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_motion_triggerOnCollision, 9);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_motion_postLayoutCollision, 10);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_triggerReceiver, 11);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_viewTransitionOnCross, 12);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_viewTransitionOnNegativeCross, 13);
            f6609a.append(androidx.constraintlayout.widget.f.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6609a.get(index)) {
                    case 1:
                        kVar.f6592j = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f6593k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Integer.toHexString(index);
                        f6609a.get(index);
                        break;
                    case 4:
                        kVar.f6590h = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f6597o = typedArray.getFloat(index, kVar.f6597o);
                        break;
                    case 6:
                        kVar.f6594l = typedArray.getResourceId(index, kVar.f6594l);
                        break;
                    case 7:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, kVar.f6511b);
                            kVar.f6511b = resourceId;
                            if (resourceId == -1) {
                                kVar.f6512c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f6512c = typedArray.getString(index);
                        } else {
                            kVar.f6511b = typedArray.getResourceId(index, kVar.f6511b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f6510a);
                        kVar.f6510a = integer;
                        kVar.f6601s = (integer + 0.5f) / 100.0f;
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        kVar.f6595m = typedArray.getResourceId(index, kVar.f6595m);
                        break;
                    case 10:
                        kVar.f6603u = typedArray.getBoolean(index, kVar.f6603u);
                        break;
                    case 11:
                        kVar.f6591i = typedArray.getResourceId(index, kVar.f6591i);
                        break;
                    case 12:
                        kVar.f6606x = typedArray.getResourceId(index, kVar.f6606x);
                        break;
                    case 13:
                        kVar.f6604v = typedArray.getResourceId(index, kVar.f6604v);
                        break;
                    case 14:
                        kVar.f6605w = typedArray.getResourceId(index, kVar.f6605w);
                        break;
                }
            }
        }
    }

    public k() {
        int i6 = d.f6509f;
        this.f6591i = i6;
        this.f6592j = null;
        this.f6593k = null;
        this.f6594l = i6;
        this.f6595m = i6;
        this.f6596n = null;
        this.f6597o = 0.1f;
        this.f6598p = true;
        this.f6599q = true;
        this.f6600r = true;
        this.f6601s = Float.NaN;
        this.f6603u = false;
        this.f6604v = i6;
        this.f6605w = i6;
        this.f6606x = i6;
        this.f6607y = new RectF();
        this.f6608z = new RectF();
        this.A = new HashMap<>();
        this.f6513d = 5;
        this.f6514e = new HashMap<>();
    }

    private void v(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            w(str, view);
            return;
        }
        if (this.A.containsKey(str)) {
            method = this.A.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.A.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.A.put(str, null);
                view.getClass();
                androidx.constraintlayout.motion.widget.a.d(view);
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            view.getClass();
            androidx.constraintlayout.motion.widget.a.d(view);
        }
    }

    private void w(String str, View view) {
        boolean z5 = str.length() == 1;
        if (!z5) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f6514e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z5 || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = this.f6514e.get(str2);
                if (aVar != null) {
                    aVar.a(view);
                }
            }
        }
    }

    private void x(RectF rectF, View view, boolean z5) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z5) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, g4.d> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new k().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        k kVar = (k) dVar;
        this.f6589g = kVar.f6589g;
        this.f6590h = kVar.f6590h;
        this.f6591i = kVar.f6591i;
        this.f6592j = kVar.f6592j;
        this.f6593k = kVar.f6593k;
        this.f6594l = kVar.f6594l;
        this.f6595m = kVar.f6595m;
        this.f6596n = kVar.f6596n;
        this.f6597o = kVar.f6597o;
        this.f6598p = kVar.f6598p;
        this.f6599q = kVar.f6599q;
        this.f6600r = kVar.f6600r;
        this.f6601s = kVar.f6601s;
        this.f6602t = kVar.f6602t;
        this.f6603u = kVar.f6603u;
        this.f6607y = kVar.f6607y;
        this.f6608z = kVar.f6608z;
        this.A = kVar.A;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.KeyTrigger), context);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    public void u(float f6, View view) {
        boolean z5;
        boolean z6;
        boolean z7;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean z8;
        boolean z9 = true;
        boolean z10 = false;
        if (this.f6595m != d.f6509f) {
            if (this.f6596n == null) {
                this.f6596n = ((ViewGroup) view.getParent()).findViewById(this.f6595m);
            }
            x(this.f6607y, this.f6596n, this.f6603u);
            x(this.f6608z, view, this.f6603u);
            if (this.f6607y.intersect(this.f6608z)) {
                if (this.f6598p) {
                    this.f6598p = false;
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (this.f6600r) {
                    this.f6600r = false;
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f6599q = true;
            } else {
                if (this.f6598p) {
                    z5 = false;
                } else {
                    this.f6598p = true;
                    z5 = true;
                }
                if (this.f6599q) {
                    this.f6599q = false;
                    z8 = true;
                } else {
                    z8 = false;
                }
                this.f6600r = true;
                z10 = z8;
                z7 = false;
            }
        } else {
            if (this.f6598p) {
                float f11 = this.f6601s;
                if ((f6 - f11) * (this.f6602t - f11) < 0.0f) {
                    this.f6598p = false;
                    z5 = true;
                }
                if (this.f6599q) {
                    f9 = this.f6601s;
                    f10 = f6 - f9;
                    if ((this.f6602t - f9) * f10 >= 0.0f && f10 < 0.0f) {
                        this.f6599q = false;
                        z6 = true;
                    }
                    if (this.f6600r) {
                        f7 = this.f6601s;
                        f8 = f6 - f7;
                        if ((this.f6602t - f7) * f8 < 0.0f || f8 <= 0.0f) {
                            z9 = false;
                        } else {
                            this.f6600r = false;
                        }
                        z7 = z9;
                    } else {
                        if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                            this.f6600r = true;
                        }
                        z7 = false;
                    }
                    z10 = z6;
                } else if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                    this.f6599q = true;
                }
                z6 = false;
                if (this.f6600r) {
                    f7 = this.f6601s;
                    f8 = f6 - f7;
                    if ((this.f6602t - f7) * f8 < 0.0f) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    z7 = z9;
                } else {
                    if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                        this.f6600r = true;
                    }
                    z7 = false;
                }
                z10 = z6;
            } else if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                this.f6598p = true;
            }
            z5 = false;
            if (this.f6599q) {
                f9 = this.f6601s;
                f10 = f6 - f9;
                if ((this.f6602t - f9) * f10 >= 0.0f) {
                }
                if (this.f6600r) {
                    f7 = this.f6601s;
                    f8 = f6 - f7;
                    if ((this.f6602t - f7) * f8 < 0.0f) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    z7 = z9;
                } else {
                    if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                        this.f6600r = true;
                    }
                    z7 = false;
                }
                z10 = z6;
            } else if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                this.f6599q = true;
            }
            z6 = false;
            if (this.f6600r) {
                f7 = this.f6601s;
                f8 = f6 - f7;
                if ((this.f6602t - f7) * f8 < 0.0f) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                z7 = z9;
            } else {
                if (Math.abs(f6 - this.f6601s) > this.f6597o) {
                    this.f6600r = true;
                }
                z7 = false;
            }
            z10 = z6;
        }
        this.f6602t = f6;
        if (z10 || z5 || z7) {
            ((MotionLayout) view.getParent()).L(this.f6594l, z7, f6);
        }
        View viewFindViewById = this.f6591i == d.f6509f ? view : ((MotionLayout) view.getParent()).findViewById(this.f6591i);
        if (z10) {
            String str = this.f6592j;
            if (str != null) {
                v(str, viewFindViewById);
            }
            if (this.f6604v != d.f6509f) {
                ((MotionLayout) view.getParent()).l0(this.f6604v, viewFindViewById);
            }
        }
        if (z7) {
            String str2 = this.f6593k;
            if (str2 != null) {
                v(str2, viewFindViewById);
            }
            if (this.f6605w != d.f6509f) {
                ((MotionLayout) view.getParent()).l0(this.f6605w, viewFindViewById);
            }
        }
        if (z5) {
            String str3 = this.f6590h;
            if (str3 != null) {
                v(str3, viewFindViewById);
            }
            if (this.f6606x != d.f6509f) {
                ((MotionLayout) view.getParent()).l0(this.f6606x, viewFindViewById);
            }
        }
    }
}
