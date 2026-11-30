package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.location.LocationClient;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k extends d {
    HashMap<String, Method> A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6515g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f6516h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f6522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6526r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6527s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6528t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f6531w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6532x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    RectF f6533y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    RectF f6534z;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6535a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6535a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.P6, 8);
            f6535a.append(androidx.constraintlayout.widget.f.T6, 4);
            f6535a.append(androidx.constraintlayout.widget.f.U6, 1);
            f6535a.append(androidx.constraintlayout.widget.f.V6, 2);
            f6535a.append(androidx.constraintlayout.widget.f.Q6, 7);
            f6535a.append(androidx.constraintlayout.widget.f.W6, 6);
            f6535a.append(androidx.constraintlayout.widget.f.Y6, 5);
            f6535a.append(androidx.constraintlayout.widget.f.S6, 9);
            f6535a.append(androidx.constraintlayout.widget.f.R6, 10);
            f6535a.append(androidx.constraintlayout.widget.f.X6, 11);
            f6535a.append(androidx.constraintlayout.widget.f.Z6, 12);
            f6535a.append(androidx.constraintlayout.widget.f.a7, 13);
            f6535a.append(androidx.constraintlayout.widget.f.b7, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6535a.get(index)) {
                    case 1:
                        kVar.f6518j = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f6519k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Integer.toHexString(index);
                        f6535a.get(index);
                        break;
                    case 4:
                        kVar.f6516h = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f6523o = typedArray.getFloat(index, kVar.f6523o);
                        break;
                    case 6:
                        kVar.f6520l = typedArray.getResourceId(index, kVar.f6520l);
                        break;
                    case 7:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, kVar.f6437b);
                            kVar.f6437b = resourceId;
                            if (resourceId == -1) {
                                kVar.f6438c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f6438c = typedArray.getString(index);
                        } else {
                            kVar.f6437b = typedArray.getResourceId(index, kVar.f6437b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f6436a);
                        kVar.f6436a = integer;
                        kVar.f6527s = (integer + 0.5f) / 100.0f;
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        kVar.f6521m = typedArray.getResourceId(index, kVar.f6521m);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        kVar.f6529u = typedArray.getBoolean(index, kVar.f6529u);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                        kVar.f6517i = typedArray.getResourceId(index, kVar.f6517i);
                        break;
                    case 12:
                        kVar.f6532x = typedArray.getResourceId(index, kVar.f6532x);
                        break;
                    case 13:
                        kVar.f6530v = typedArray.getResourceId(index, kVar.f6530v);
                        break;
                    case 14:
                        kVar.f6531w = typedArray.getResourceId(index, kVar.f6531w);
                        break;
                }
            }
        }
    }

    public k() {
        int i6 = d.f6435f;
        this.f6517i = i6;
        this.f6518j = null;
        this.f6519k = null;
        this.f6520l = i6;
        this.f6521m = i6;
        this.f6522n = null;
        this.f6523o = 0.1f;
        this.f6524p = true;
        this.f6525q = true;
        this.f6526r = true;
        this.f6527s = Float.NaN;
        this.f6529u = false;
        this.f6530v = i6;
        this.f6531w = i6;
        this.f6532x = i6;
        this.f6533y = new RectF();
        this.f6534z = new RectF();
        this.A = new HashMap<>();
        this.f6439d = 5;
        this.f6440e = new HashMap<>();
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
        boolean z6 = str.length() == 1;
        if (!z6) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f6440e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z6 || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = this.f6440e.get(str2);
                if (aVar != null) {
                    aVar.a(view);
                }
            }
        }
    }

    private void x(RectF rectF, View view, boolean z6) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z6) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, c4.d> map) {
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
        this.f6515g = kVar.f6515g;
        this.f6516h = kVar.f6516h;
        this.f6517i = kVar.f6517i;
        this.f6518j = kVar.f6518j;
        this.f6519k = kVar.f6519k;
        this.f6520l = kVar.f6520l;
        this.f6521m = kVar.f6521m;
        this.f6522n = kVar.f6522n;
        this.f6523o = kVar.f6523o;
        this.f6524p = kVar.f6524p;
        this.f6525q = kVar.f6525q;
        this.f6526r = kVar.f6526r;
        this.f6527s = kVar.f6527s;
        this.f6528t = kVar.f6528t;
        this.f6529u = kVar.f6529u;
        this.f6533y = kVar.f6533y;
        this.f6534z = kVar.f6534z;
        this.A = kVar.A;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.O6), context);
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
        boolean z6;
        boolean z7;
        boolean z8;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean z9;
        boolean z10 = true;
        boolean z11 = false;
        if (this.f6521m != d.f6435f) {
            if (this.f6522n == null) {
                this.f6522n = ((ViewGroup) view.getParent()).findViewById(this.f6521m);
            }
            x(this.f6533y, this.f6522n, this.f6529u);
            x(this.f6534z, view, this.f6529u);
            if (this.f6533y.intersect(this.f6534z)) {
                if (this.f6524p) {
                    this.f6524p = false;
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (this.f6526r) {
                    this.f6526r = false;
                    z8 = true;
                } else {
                    z8 = false;
                }
                this.f6525q = true;
            } else {
                if (this.f6524p) {
                    z6 = false;
                } else {
                    this.f6524p = true;
                    z6 = true;
                }
                if (this.f6525q) {
                    this.f6525q = false;
                    z9 = true;
                } else {
                    z9 = false;
                }
                this.f6526r = true;
                z11 = z9;
                z8 = false;
            }
        } else {
            if (this.f6524p) {
                float f11 = this.f6527s;
                if ((f6 - f11) * (this.f6528t - f11) < 0.0f) {
                    this.f6524p = false;
                    z6 = true;
                }
                if (this.f6525q) {
                    f9 = this.f6527s;
                    f10 = f6 - f9;
                    if ((this.f6528t - f9) * f10 >= 0.0f && f10 < 0.0f) {
                        this.f6525q = false;
                        z7 = true;
                    }
                    if (this.f6526r) {
                        f7 = this.f6527s;
                        f8 = f6 - f7;
                        if ((this.f6528t - f7) * f8 < 0.0f || f8 <= 0.0f) {
                            z10 = false;
                        } else {
                            this.f6526r = false;
                        }
                        z8 = z10;
                    } else {
                        if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                            this.f6526r = true;
                        }
                        z8 = false;
                    }
                    z11 = z7;
                } else if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                    this.f6525q = true;
                }
                z7 = false;
                if (this.f6526r) {
                    f7 = this.f6527s;
                    f8 = f6 - f7;
                    if ((this.f6528t - f7) * f8 < 0.0f) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    z8 = z10;
                } else {
                    if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                        this.f6526r = true;
                    }
                    z8 = false;
                }
                z11 = z7;
            } else if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                this.f6524p = true;
            }
            z6 = false;
            if (this.f6525q) {
                f9 = this.f6527s;
                f10 = f6 - f9;
                if ((this.f6528t - f9) * f10 >= 0.0f) {
                }
                if (this.f6526r) {
                    f7 = this.f6527s;
                    f8 = f6 - f7;
                    if ((this.f6528t - f7) * f8 < 0.0f) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    z8 = z10;
                } else {
                    if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                        this.f6526r = true;
                    }
                    z8 = false;
                }
                z11 = z7;
            } else if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                this.f6525q = true;
            }
            z7 = false;
            if (this.f6526r) {
                f7 = this.f6527s;
                f8 = f6 - f7;
                if ((this.f6528t - f7) * f8 < 0.0f) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                z8 = z10;
            } else {
                if (Math.abs(f6 - this.f6527s) > this.f6523o) {
                    this.f6526r = true;
                }
                z8 = false;
            }
            z11 = z7;
        }
        this.f6528t = f6;
        if (z11 || z6 || z8) {
            ((MotionLayout) view.getParent()).S(this.f6520l, z8, f6);
        }
        View viewFindViewById = this.f6517i == d.f6435f ? view : ((MotionLayout) view.getParent()).findViewById(this.f6517i);
        if (z11) {
            String str = this.f6518j;
            if (str != null) {
                v(str, viewFindViewById);
            }
            if (this.f6530v != d.f6435f) {
                ((MotionLayout) view.getParent()).r0(this.f6530v, viewFindViewById);
            }
        }
        if (z8) {
            String str2 = this.f6519k;
            if (str2 != null) {
                v(str2, viewFindViewById);
            }
            if (this.f6531w != d.f6435f) {
                ((MotionLayout) view.getParent()).r0(this.f6531w, viewFindViewById);
            }
        }
        if (z6) {
            String str3 = this.f6516h;
            if (str3 != null) {
                v(str3, viewFindViewById);
            }
            if (this.f6532x != d.f6435f) {
                ((MotionLayout) view.getParent()).r0(this.f6532x, viewFindViewById);
            }
        }
    }
}
