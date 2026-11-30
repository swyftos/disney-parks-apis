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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class k extends d {
    HashMap<String, Method> A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6595g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f6596h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f6602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6604p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6605q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6606r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6607s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6608t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6609u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6610v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f6611w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6612x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    RectF f6613y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    RectF f6614z;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f6615a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6615a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.f.c7, 8);
            f6615a.append(androidx.constraintlayout.widget.f.g7, 4);
            f6615a.append(androidx.constraintlayout.widget.f.h7, 1);
            f6615a.append(androidx.constraintlayout.widget.f.i7, 2);
            f6615a.append(androidx.constraintlayout.widget.f.d7, 7);
            f6615a.append(androidx.constraintlayout.widget.f.j7, 6);
            f6615a.append(androidx.constraintlayout.widget.f.l7, 5);
            f6615a.append(androidx.constraintlayout.widget.f.f7, 9);
            f6615a.append(androidx.constraintlayout.widget.f.e7, 10);
            f6615a.append(androidx.constraintlayout.widget.f.k7, 11);
            f6615a.append(androidx.constraintlayout.widget.f.m7, 12);
            f6615a.append(androidx.constraintlayout.widget.f.n7, 13);
            f6615a.append(androidx.constraintlayout.widget.f.o7, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f6615a.get(index)) {
                    case 1:
                        kVar.f6598j = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f6599k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Integer.toHexString(index);
                        f6615a.get(index);
                        break;
                    case 4:
                        kVar.f6596h = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f6603o = typedArray.getFloat(index, kVar.f6603o);
                        break;
                    case 6:
                        kVar.f6600l = typedArray.getResourceId(index, kVar.f6600l);
                        break;
                    case 7:
                        if (MotionLayout.R0) {
                            int resourceId = typedArray.getResourceId(index, kVar.f6517b);
                            kVar.f6517b = resourceId;
                            if (resourceId == -1) {
                                kVar.f6518c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f6518c = typedArray.getString(index);
                        } else {
                            kVar.f6517b = typedArray.getResourceId(index, kVar.f6517b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f6516a);
                        kVar.f6516a = integer;
                        kVar.f6607s = (integer + 0.5f) / 100.0f;
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        kVar.f6601m = typedArray.getResourceId(index, kVar.f6601m);
                        break;
                    case 10:
                        kVar.f6609u = typedArray.getBoolean(index, kVar.f6609u);
                        break;
                    case 11:
                        kVar.f6597i = typedArray.getResourceId(index, kVar.f6597i);
                        break;
                    case 12:
                        kVar.f6612x = typedArray.getResourceId(index, kVar.f6612x);
                        break;
                    case 13:
                        kVar.f6610v = typedArray.getResourceId(index, kVar.f6610v);
                        break;
                    case 14:
                        kVar.f6611w = typedArray.getResourceId(index, kVar.f6611w);
                        break;
                }
            }
        }
    }

    public k() {
        int i6 = d.f6515f;
        this.f6597i = i6;
        this.f6598j = null;
        this.f6599k = null;
        this.f6600l = i6;
        this.f6601m = i6;
        this.f6602n = null;
        this.f6603o = 0.1f;
        this.f6604p = true;
        this.f6605q = true;
        this.f6606r = true;
        this.f6607s = Float.NaN;
        this.f6609u = false;
        this.f6610v = i6;
        this.f6611w = i6;
        this.f6612x = i6;
        this.f6613y = new RectF();
        this.f6614z = new RectF();
        this.A = new HashMap<>();
        this.f6519d = 5;
        this.f6520e = new HashMap<>();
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
        for (String str2 : this.f6520e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z5 || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = this.f6520e.get(str2);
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
        this.f6595g = kVar.f6595g;
        this.f6596h = kVar.f6596h;
        this.f6597i = kVar.f6597i;
        this.f6598j = kVar.f6598j;
        this.f6599k = kVar.f6599k;
        this.f6600l = kVar.f6600l;
        this.f6601m = kVar.f6601m;
        this.f6602n = kVar.f6602n;
        this.f6603o = kVar.f6603o;
        this.f6604p = kVar.f6604p;
        this.f6605q = kVar.f6605q;
        this.f6606r = kVar.f6606r;
        this.f6607s = kVar.f6607s;
        this.f6608t = kVar.f6608t;
        this.f6609u = kVar.f6609u;
        this.f6613y = kVar.f6613y;
        this.f6614z = kVar.f6614z;
        this.A = kVar.A;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.b7), context);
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
        if (this.f6601m != d.f6515f) {
            if (this.f6602n == null) {
                this.f6602n = ((ViewGroup) view.getParent()).findViewById(this.f6601m);
            }
            x(this.f6613y, this.f6602n, this.f6609u);
            x(this.f6614z, view, this.f6609u);
            if (this.f6613y.intersect(this.f6614z)) {
                if (this.f6604p) {
                    this.f6604p = false;
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (this.f6606r) {
                    this.f6606r = false;
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f6605q = true;
            } else {
                if (this.f6604p) {
                    z5 = false;
                } else {
                    this.f6604p = true;
                    z5 = true;
                }
                if (this.f6605q) {
                    this.f6605q = false;
                    z8 = true;
                } else {
                    z8 = false;
                }
                this.f6606r = true;
                z10 = z8;
                z7 = false;
            }
        } else {
            if (this.f6604p) {
                float f11 = this.f6607s;
                if ((f6 - f11) * (this.f6608t - f11) < 0.0f) {
                    this.f6604p = false;
                    z5 = true;
                }
                if (this.f6605q) {
                    f9 = this.f6607s;
                    f10 = f6 - f9;
                    if ((this.f6608t - f9) * f10 >= 0.0f && f10 < 0.0f) {
                        this.f6605q = false;
                        z6 = true;
                    }
                    if (this.f6606r) {
                        f7 = this.f6607s;
                        f8 = f6 - f7;
                        if ((this.f6608t - f7) * f8 < 0.0f || f8 <= 0.0f) {
                            z9 = false;
                        } else {
                            this.f6606r = false;
                        }
                        z7 = z9;
                    } else {
                        if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                            this.f6606r = true;
                        }
                        z7 = false;
                    }
                    z10 = z6;
                } else if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                    this.f6605q = true;
                }
                z6 = false;
                if (this.f6606r) {
                    f7 = this.f6607s;
                    f8 = f6 - f7;
                    if ((this.f6608t - f7) * f8 < 0.0f) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    z7 = z9;
                } else {
                    if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                        this.f6606r = true;
                    }
                    z7 = false;
                }
                z10 = z6;
            } else if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                this.f6604p = true;
            }
            z5 = false;
            if (this.f6605q) {
                f9 = this.f6607s;
                f10 = f6 - f9;
                if ((this.f6608t - f9) * f10 >= 0.0f) {
                }
                if (this.f6606r) {
                    f7 = this.f6607s;
                    f8 = f6 - f7;
                    if ((this.f6608t - f7) * f8 < 0.0f) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    z7 = z9;
                } else {
                    if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                        this.f6606r = true;
                    }
                    z7 = false;
                }
                z10 = z6;
            } else if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                this.f6605q = true;
            }
            z6 = false;
            if (this.f6606r) {
                f7 = this.f6607s;
                f8 = f6 - f7;
                if ((this.f6608t - f7) * f8 < 0.0f) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                z7 = z9;
            } else {
                if (Math.abs(f6 - this.f6607s) > this.f6603o) {
                    this.f6606r = true;
                }
                z7 = false;
            }
            z10 = z6;
        }
        this.f6608t = f6;
        if (z10 || z5 || z7) {
            ((MotionLayout) view.getParent()).L(this.f6600l, z7, f6);
        }
        View viewFindViewById = this.f6597i == d.f6515f ? view : ((MotionLayout) view.getParent()).findViewById(this.f6597i);
        if (z10) {
            String str = this.f6598j;
            if (str != null) {
                v(str, viewFindViewById);
            }
            if (this.f6610v != d.f6515f) {
                ((MotionLayout) view.getParent()).l0(this.f6610v, viewFindViewById);
            }
        }
        if (z7) {
            String str2 = this.f6599k;
            if (str2 != null) {
                v(str2, viewFindViewById);
            }
            if (this.f6611w != d.f6515f) {
                ((MotionLayout) view.getParent()).l0(this.f6611w, viewFindViewById);
            }
        }
        if (z5) {
            String str3 = this.f6596h;
            if (str3 != null) {
                v(str3, viewFindViewById);
            }
            if (this.f6612x != d.f6515f) {
                ((MotionLayout) view.getParent()).l0(this.f6612x, viewFindViewById);
            }
        }
    }
}
