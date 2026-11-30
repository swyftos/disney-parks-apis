package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class q {
    private static final float[][] G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6670s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final MotionLayout f6671t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6652a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6653b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6654c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6655d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6656e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6657f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6658g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6659h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f6660i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f6661j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6662k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f6663l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6664m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6665n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6666o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f6667p = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f6668q = new int[2];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6672u = 4.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6673v = 1.2f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6674w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6675x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6676y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6677z = 10.0f;
    private float A = 10.0f;
    private float B = 1.0f;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private int E = 0;
    private int F = 0;

    class a implements View.OnTouchListener {
        a(q qVar) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    class b implements NestedScrollView.d {
        b(q qVar) {
        }

        @Override // androidx.core.widget.NestedScrollView.d
        public void a(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9) {
        }
    }

    q(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f6671t = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.o9) {
                this.f6655d = typedArray.getResourceId(index, this.f6655d);
            } else if (index == androidx.constraintlayout.widget.f.p9) {
                int i7 = typedArray.getInt(index, this.f6652a);
                this.f6652a = i7;
                float[] fArr = G[i7];
                this.f6659h = fArr[0];
                this.f6658g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.f.Z8) {
                int i8 = typedArray.getInt(index, this.f6653b);
                this.f6653b = i8;
                float[][] fArr2 = H;
                if (i8 < fArr2.length) {
                    float[] fArr3 = fArr2[i8];
                    this.f6664m = fArr3[0];
                    this.f6665n = fArr3[1];
                } else {
                    this.f6665n = Float.NaN;
                    this.f6664m = Float.NaN;
                    this.f6663l = true;
                }
            } else if (index == androidx.constraintlayout.widget.f.e9) {
                this.f6672u = typedArray.getFloat(index, this.f6672u);
            } else if (index == androidx.constraintlayout.widget.f.d9) {
                this.f6673v = typedArray.getFloat(index, this.f6673v);
            } else if (index == androidx.constraintlayout.widget.f.f9) {
                this.f6674w = typedArray.getBoolean(index, this.f6674w);
            } else if (index == androidx.constraintlayout.widget.f.a9) {
                this.f6675x = typedArray.getFloat(index, this.f6675x);
            } else if (index == androidx.constraintlayout.widget.f.b9) {
                this.f6677z = typedArray.getFloat(index, this.f6677z);
            } else if (index == androidx.constraintlayout.widget.f.q9) {
                this.f6656e = typedArray.getResourceId(index, this.f6656e);
            } else if (index == androidx.constraintlayout.widget.f.h9) {
                this.f6654c = typedArray.getInt(index, this.f6654c);
            } else if (index == androidx.constraintlayout.widget.f.g9) {
                this.f6676y = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.f.c9) {
                this.f6657f = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.f.i9) {
                this.f6662k = typedArray.getResourceId(index, this.f6662k);
            } else if (index == androidx.constraintlayout.widget.f.k9) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.f.l9) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.f.m9) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == androidx.constraintlayout.widget.f.n9) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == androidx.constraintlayout.widget.f.j9) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == androidx.constraintlayout.widget.f.Y8) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.X8);
        b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    float a(float f6, float f7) {
        return (f6 * this.f6664m) + (f7 * this.f6665n);
    }

    public int d() {
        return this.F;
    }

    public int e() {
        return this.f6676y;
    }

    RectF f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i6 = this.f6657f;
        if (i6 == -1 || (viewFindViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    float g() {
        return this.f6673v;
    }

    public float h() {
        return this.f6672u;
    }

    boolean i() {
        return this.f6674w;
    }

    float j(float f6, float f7) {
        this.f6671t.T(this.f6655d, this.f6671t.getProgress(), this.f6659h, this.f6658g, this.f6667p);
        float f8 = this.f6664m;
        if (f8 != 0.0f) {
            float[] fArr = this.f6667p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f6 * f8) / fArr[0];
        }
        float[] fArr2 = this.f6667p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f7 * this.f6665n) / fArr2[1];
    }

    public int k() {
        return this.E;
    }

    public float l() {
        return this.A;
    }

    public float m() {
        return this.B;
    }

    public float n() {
        return this.C;
    }

    public float o() {
        return this.D;
    }

    RectF p(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i6 = this.f6656e;
        if (i6 == -1 || (viewFindViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int q() {
        return this.f6656e;
    }

    boolean r() {
        return this.f6666o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void s(MotionEvent motionEvent, MotionLayout.h hVar, int i6, p pVar) {
        char c7;
        int i7;
        char c8;
        float f6;
        char c9;
        if (this.f6663l) {
            t(motionEvent, hVar, i6, pVar);
            return;
        }
        hVar.b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6669r = motionEvent.getRawX();
            this.f6670s = motionEvent.getRawY();
            this.f6666o = false;
            return;
        }
        if (action == 1) {
            this.f6666o = false;
            hVar.d(1000);
            float fE = hVar.e();
            float fC = hVar.c();
            float progress = this.f6671t.getProgress();
            int i8 = this.f6655d;
            if (i8 != -1) {
                this.f6671t.T(i8, progress, this.f6659h, this.f6658g, this.f6667p);
                c7 = 0;
            } else {
                float fMin = Math.min(this.f6671t.getWidth(), this.f6671t.getHeight());
                float[] fArr = this.f6667p;
                fArr[1] = this.f6665n * fMin;
                c7 = 0;
                fArr[0] = fMin * this.f6664m;
            }
            float f7 = this.f6664m;
            float[] fArr2 = this.f6667p;
            float fAbs = f7 != 0.0f ? fE / fArr2[c7] : fC / fArr2[1];
            float f8 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f8 == 0.0f || f8 == 1.0f || (i7 = this.f6654c) == 3) {
                if (0.0f >= f8 || 1.0f <= f8) {
                    this.f6671t.setState(MotionLayout.l.FINISHED);
                    return;
                }
                return;
            }
            float f9 = ((double) f8) < 0.5d ? 0.0f : 1.0f;
            if (i7 == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f9 = 1.0f;
            }
            if (this.f6654c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f9 = 0.0f;
            }
            this.f6671t.i0(this.f6654c, f9, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f6671t.setState(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f6670s;
        float rawX = motionEvent.getRawX() - this.f6669r;
        if (Math.abs((this.f6664m * rawX) + (this.f6665n * rawY)) > this.f6677z || this.f6666o) {
            float progress2 = this.f6671t.getProgress();
            if (!this.f6666o) {
                this.f6666o = true;
                this.f6671t.setProgress(progress2);
            }
            int i9 = this.f6655d;
            if (i9 != -1) {
                c8 = 1;
                c9 = 0;
                f6 = progress2;
                this.f6671t.T(i9, f6, this.f6659h, this.f6658g, this.f6667p);
            } else {
                c8 = 1;
                f6 = progress2;
                c9 = 0;
                float fMin2 = Math.min(this.f6671t.getWidth(), this.f6671t.getHeight());
                float[] fArr3 = this.f6667p;
                fArr3[1] = this.f6665n * fMin2;
                fArr3[0] = fMin2 * this.f6664m;
            }
            float f10 = this.f6664m;
            float[] fArr4 = this.f6667p;
            if (Math.abs(((f10 * fArr4[c9]) + (this.f6665n * fArr4[c8])) * this.f6675x) < 0.01d) {
                float[] fArr5 = this.f6667p;
                fArr5[c9] = 0.01f;
                fArr5[c8] = 0.01f;
            }
            float fMax = Math.max(Math.min(f6 + (this.f6664m != 0.0f ? rawX / this.f6667p[c9] : rawY / this.f6667p[c8]), 1.0f), 0.0f);
            if (this.f6654c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f6654c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f6671t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f6671t.N(progress3 == 0.0f ? c8 : c9);
                }
                this.f6671t.setProgress(fMax);
                hVar.d(1000);
                this.f6671t.f6347d = this.f6664m != 0.0f ? hVar.e() / this.f6667p[c9] : hVar.c() / this.f6667p[c8];
            } else {
                this.f6671t.f6347d = 0.0f;
            }
            this.f6669r = motionEvent.getRawX();
            this.f6670s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x026f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0289  */
    /* JADX WARN: Code duplicated, block: B:63:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b4  */
    void t(MotionEvent motionEvent, MotionLayout.h hVar, int i6, p pVar) {
        float left;
        float f6;
        int top;
        int bottom;
        int i7;
        float degrees;
        float f7;
        int i8;
        float f8;
        hVar.b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6669r = motionEvent.getRawX();
            this.f6670s = motionEvent.getRawY();
            this.f6666o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f6671t.getWidth() / 2.0f;
            float height = this.f6671t.getHeight() / 2.0f;
            int i9 = this.f6662k;
            if (i9 != -1) {
                View viewFindViewById = this.f6671t.findViewById(i9);
                this.f6671t.getLocationOnScreen(this.f6668q);
                float left2 = this.f6668q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.f6668q[1];
                width = left2;
            } else {
                int i10 = this.f6655d;
                if (i10 != -1) {
                    View viewFindViewById2 = this.f6671t.findViewById(this.f6671t.V(i10).h());
                    if (viewFindViewById2 != null) {
                        this.f6671t.getLocationOnScreen(this.f6668q);
                        width = this.f6668q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.f6668q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.f6670s - height, this.f6669r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f6666o) {
                float progress = this.f6671t.getProgress();
                if (!this.f6666o) {
                    this.f6666o = true;
                    this.f6671t.setProgress(progress);
                }
                int i11 = this.f6655d;
                if (i11 != -1) {
                    f8 = progress;
                    this.f6671t.T(i11, f8, this.f6659h, this.f6658g, this.f6667p);
                    float[] fArr = this.f6667p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    f8 = progress;
                    this.f6667p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(f8 + ((fAtan2 * this.f6675x) / this.f6667p[1]), 1.0f), 0.0f);
                float progress2 = this.f6671t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.f6671t.N(progress2 == 0.0f);
                    }
                    this.f6671t.setProgress(fMax);
                    hVar.d(1000);
                    float fE = hVar.e();
                    double dC = hVar.c();
                    double d7 = fE;
                    this.f6671t.f6347d = (float) Math.toDegrees((float) ((Math.hypot(dC, d7) * Math.sin(Math.atan2(dC, d7) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f6671t.f6347d = 0.0f;
                }
                this.f6669r = motionEvent.getRawX();
                this.f6670s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f6666o = false;
        hVar.d(16);
        float fE2 = hVar.e();
        float fC = hVar.c();
        float progress3 = this.f6671t.getProgress();
        float width2 = this.f6671t.getWidth() / 2.0f;
        float height2 = this.f6671t.getHeight() / 2.0f;
        int i12 = this.f6662k;
        if (i12 == -1) {
            int i13 = this.f6655d;
            if (i13 != -1) {
                View viewFindViewById3 = this.f6671t.findViewById(this.f6671t.V(i13).h());
                this.f6671t.getLocationOnScreen(this.f6668q);
                left = this.f6668q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f6 = this.f6668q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i7 = this.f6655d;
            if (i7 != -1) {
                this.f6671t.T(i7, progress3, this.f6659h, this.f6658g, this.f6667p);
                float[] fArr2 = this.f6667p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.f6667p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fC + rawY2, fE2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f7 = progress3;
            } else {
                f7 = (((degrees * 3.0f) * this.f6675x) / this.f6667p[1]) + progress3;
            }
            if (f7 != 0.0f || f7 == 1.0f || (i8 = this.f6654c) == 3) {
                if (0.0f < f7 || 1.0f <= f7) {
                    this.f6671t.setState(MotionLayout.l.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.f6675x) / this.f6667p[1];
            float f9 = ((double) f7) < 0.5d ? 0.0f : 1.0f;
            if (i8 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f9 = 1.0f;
            }
            if (this.f6654c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f9 = 0.0f;
            }
            this.f6671t.i0(this.f6654c, f9, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.f6671t.setState(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.f6671t.findViewById(i12);
        this.f6671t.getLocationOnScreen(this.f6668q);
        left = this.f6668q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f6 = this.f6668q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        float f10 = left;
        height2 = ((top + bottom) / 2.0f) + f6;
        width2 = f10;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i7 = this.f6655d;
        if (i7 != -1) {
            this.f6671t.T(i7, progress3, this.f6659h, this.f6658g, this.f6667p);
            float[] fArr3 = this.f6667p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.f6667p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fC + rawY3, fE2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f7 = (((degrees * 3.0f) * this.f6675x) / this.f6667p[1]) + progress3;
        } else {
            f7 = progress3;
        }
        if (f7 != 0.0f) {
        }
        if (0.0f < f7) {
        }
        this.f6671t.setState(MotionLayout.l.FINISHED);
    }

    public String toString() {
        if (Float.isNaN(this.f6664m)) {
            return "rotation";
        }
        return this.f6664m + " , " + this.f6665n;
    }

    void u(float f6, float f7) {
        float progress = this.f6671t.getProgress();
        if (!this.f6666o) {
            this.f6666o = true;
            this.f6671t.setProgress(progress);
        }
        this.f6671t.T(this.f6655d, progress, this.f6659h, this.f6658g, this.f6667p);
        float f8 = this.f6664m;
        float[] fArr = this.f6667p;
        if (Math.abs((f8 * fArr[0]) + (this.f6665n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f6667p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f9 = this.f6664m;
        float fMax = Math.max(Math.min(progress + (f9 != 0.0f ? (f6 * f9) / this.f6667p[0] : (f7 * this.f6665n) / this.f6667p[1]), 1.0f), 0.0f);
        if (fMax != this.f6671t.getProgress()) {
            this.f6671t.setProgress(fMax);
        }
    }

    void v(float f6, float f7) {
        this.f6666o = false;
        float progress = this.f6671t.getProgress();
        this.f6671t.T(this.f6655d, progress, this.f6659h, this.f6658g, this.f6667p);
        float f8 = this.f6664m;
        float[] fArr = this.f6667p;
        float f9 = f8 != 0.0f ? (f6 * f8) / fArr[0] : (f7 * this.f6665n) / fArr[1];
        if (!Float.isNaN(f9)) {
            progress += f9 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z6 = progress != 1.0f;
            int i6 = this.f6654c;
            if ((i6 != 3) && z6) {
                this.f6671t.i0(i6, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f9);
            }
        }
    }

    void w(float f6, float f7) {
        this.f6669r = f6;
        this.f6670s = f7;
    }

    public void x(boolean z6) {
        if (z6) {
            float[][] fArr = H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = G[this.f6652a];
        this.f6659h = fArr5[0];
        this.f6658g = fArr5[1];
        int i6 = this.f6653b;
        float[][] fArr6 = H;
        if (i6 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i6];
        this.f6664m = fArr7[0];
        this.f6665n = fArr7[1];
    }

    void y(float f6, float f7) {
        this.f6669r = f6;
        this.f6670s = f7;
        this.f6666o = false;
    }

    void z() {
        View viewFindViewById;
        int i6 = this.f6655d;
        if (i6 != -1) {
            viewFindViewById = this.f6671t.findViewById(i6);
            if (viewFindViewById == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f6671t.getContext(), this.f6655d);
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a(this));
            nestedScrollView.setOnScrollChangeListener(new b(this));
        }
    }
}
