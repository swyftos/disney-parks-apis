package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class q {
    private static final float[][] G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6749r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6750s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final MotionLayout f6751t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6732a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6733b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6734c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6735d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6736e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6737f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6738g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6739h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f6740i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f6741j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6742k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f6743l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6744m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6745n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6746o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f6747p = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f6748q = new int[2];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6752u = 4.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6753v = 1.2f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6754w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6755x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6756y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6757z = 10.0f;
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
        public void onScrollChange(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9) {
        }
    }

    q(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f6751t = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.B9) {
                this.f6735d = typedArray.getResourceId(index, this.f6735d);
            } else if (index == androidx.constraintlayout.widget.f.C9) {
                int i7 = typedArray.getInt(index, this.f6732a);
                this.f6732a = i7;
                float[] fArr = G[i7];
                this.f6739h = fArr[0];
                this.f6738g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.f.m9) {
                int i8 = typedArray.getInt(index, this.f6733b);
                this.f6733b = i8;
                float[][] fArr2 = H;
                if (i8 < fArr2.length) {
                    float[] fArr3 = fArr2[i8];
                    this.f6744m = fArr3[0];
                    this.f6745n = fArr3[1];
                } else {
                    this.f6745n = Float.NaN;
                    this.f6744m = Float.NaN;
                    this.f6743l = true;
                }
            } else if (index == androidx.constraintlayout.widget.f.r9) {
                this.f6752u = typedArray.getFloat(index, this.f6752u);
            } else if (index == androidx.constraintlayout.widget.f.q9) {
                this.f6753v = typedArray.getFloat(index, this.f6753v);
            } else if (index == androidx.constraintlayout.widget.f.s9) {
                this.f6754w = typedArray.getBoolean(index, this.f6754w);
            } else if (index == androidx.constraintlayout.widget.f.n9) {
                this.f6755x = typedArray.getFloat(index, this.f6755x);
            } else if (index == androidx.constraintlayout.widget.f.o9) {
                this.f6757z = typedArray.getFloat(index, this.f6757z);
            } else if (index == androidx.constraintlayout.widget.f.D9) {
                this.f6736e = typedArray.getResourceId(index, this.f6736e);
            } else if (index == androidx.constraintlayout.widget.f.u9) {
                this.f6734c = typedArray.getInt(index, this.f6734c);
            } else if (index == androidx.constraintlayout.widget.f.t9) {
                this.f6756y = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.f.p9) {
                this.f6737f = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.f.v9) {
                this.f6742k = typedArray.getResourceId(index, this.f6742k);
            } else if (index == androidx.constraintlayout.widget.f.x9) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.f.y9) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.f.z9) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == androidx.constraintlayout.widget.f.A9) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == androidx.constraintlayout.widget.f.w9) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == androidx.constraintlayout.widget.f.l9) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.k9);
        b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    float a(float f6, float f7) {
        return (f6 * this.f6744m) + (f7 * this.f6745n);
    }

    public int d() {
        return this.F;
    }

    public int e() {
        return this.f6756y;
    }

    RectF f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i6 = this.f6737f;
        if (i6 == -1 || (viewFindViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    float g() {
        return this.f6753v;
    }

    public float h() {
        return this.f6752u;
    }

    boolean i() {
        return this.f6754w;
    }

    float j(float f6, float f7) {
        this.f6751t.M(this.f6735d, this.f6751t.getProgress(), this.f6739h, this.f6738g, this.f6747p);
        float f8 = this.f6744m;
        if (f8 != 0.0f) {
            float[] fArr = this.f6747p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f6 * f8) / fArr[0];
        }
        float[] fArr2 = this.f6747p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f7 * this.f6745n) / fArr2[1];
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
        int i6 = this.f6736e;
        if (i6 == -1 || (viewFindViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int q() {
        return this.f6736e;
    }

    boolean r() {
        return this.f6746o;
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
        char c6;
        int i7;
        char c7;
        float f6;
        char c8;
        if (this.f6743l) {
            t(motionEvent, hVar, i6, pVar);
            return;
        }
        hVar.d(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6749r = motionEvent.getRawX();
            this.f6750s = motionEvent.getRawY();
            this.f6746o = false;
            return;
        }
        if (action == 1) {
            this.f6746o = false;
            hVar.f(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
            float fG = hVar.g();
            float fE = hVar.e();
            float progress = this.f6751t.getProgress();
            int i8 = this.f6735d;
            if (i8 != -1) {
                this.f6751t.M(i8, progress, this.f6739h, this.f6738g, this.f6747p);
                c6 = 0;
            } else {
                float fMin = Math.min(this.f6751t.getWidth(), this.f6751t.getHeight());
                float[] fArr = this.f6747p;
                fArr[1] = this.f6745n * fMin;
                c6 = 0;
                fArr[0] = fMin * this.f6744m;
            }
            float f7 = this.f6744m;
            float[] fArr2 = this.f6747p;
            float fAbs = f7 != 0.0f ? fG / fArr2[c6] : fE / fArr2[1];
            float f8 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f8 == 0.0f || f8 == 1.0f || (i7 = this.f6734c) == 3) {
                if (0.0f >= f8 || 1.0f <= f8) {
                    this.f6751t.setState(MotionLayout.l.FINISHED);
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
            if (this.f6734c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f9 = 0.0f;
            }
            this.f6751t.c0(this.f6734c, f9, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f6751t.setState(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f6750s;
        float rawX = motionEvent.getRawX() - this.f6749r;
        if (Math.abs((this.f6744m * rawX) + (this.f6745n * rawY)) > this.f6757z || this.f6746o) {
            float progress2 = this.f6751t.getProgress();
            if (!this.f6746o) {
                this.f6746o = true;
                this.f6751t.setProgress(progress2);
            }
            int i9 = this.f6735d;
            if (i9 != -1) {
                c7 = 1;
                c8 = 0;
                f6 = progress2;
                this.f6751t.M(i9, f6, this.f6739h, this.f6738g, this.f6747p);
            } else {
                c7 = 1;
                f6 = progress2;
                c8 = 0;
                float fMin2 = Math.min(this.f6751t.getWidth(), this.f6751t.getHeight());
                float[] fArr3 = this.f6747p;
                fArr3[1] = this.f6745n * fMin2;
                fArr3[0] = fMin2 * this.f6744m;
            }
            float f10 = this.f6744m;
            float[] fArr4 = this.f6747p;
            if (Math.abs(((f10 * fArr4[c8]) + (this.f6745n * fArr4[c7])) * this.f6755x) < 0.01d) {
                float[] fArr5 = this.f6747p;
                fArr5[c8] = 0.01f;
                fArr5[c7] = 0.01f;
            }
            float fMax = Math.max(Math.min(f6 + (this.f6744m != 0.0f ? rawX / this.f6747p[c8] : rawY / this.f6747p[c7]), 1.0f), 0.0f);
            if (this.f6734c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f6734c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f6751t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f6751t.G(progress3 == 0.0f ? c7 : c8);
                }
                this.f6751t.setProgress(fMax);
                hVar.f(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
                this.f6751t.f6423d = this.f6744m != 0.0f ? hVar.g() / this.f6747p[c8] : hVar.e() / this.f6747p[c7];
            } else {
                this.f6751t.f6423d = 0.0f;
            }
            this.f6749r = motionEvent.getRawX();
            this.f6750s = motionEvent.getRawY();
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
        hVar.d(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6749r = motionEvent.getRawX();
            this.f6750s = motionEvent.getRawY();
            this.f6746o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f6751t.getWidth() / 2.0f;
            float height = this.f6751t.getHeight() / 2.0f;
            int i9 = this.f6742k;
            if (i9 != -1) {
                View viewFindViewById = this.f6751t.findViewById(i9);
                this.f6751t.getLocationOnScreen(this.f6748q);
                float left2 = this.f6748q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.f6748q[1];
                width = left2;
            } else {
                int i10 = this.f6735d;
                if (i10 != -1) {
                    View viewFindViewById2 = this.f6751t.findViewById(this.f6751t.P(i10).h());
                    if (viewFindViewById2 != null) {
                        this.f6751t.getLocationOnScreen(this.f6748q);
                        width = this.f6748q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.f6748q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.f6750s - height, this.f6749r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f6746o) {
                float progress = this.f6751t.getProgress();
                if (!this.f6746o) {
                    this.f6746o = true;
                    this.f6751t.setProgress(progress);
                }
                int i11 = this.f6735d;
                if (i11 != -1) {
                    f8 = progress;
                    this.f6751t.M(i11, f8, this.f6739h, this.f6738g, this.f6747p);
                    float[] fArr = this.f6747p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    f8 = progress;
                    this.f6747p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(f8 + ((fAtan2 * this.f6755x) / this.f6747p[1]), 1.0f), 0.0f);
                float progress2 = this.f6751t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.f6751t.G(progress2 == 0.0f);
                    }
                    this.f6751t.setProgress(fMax);
                    hVar.f(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
                    float fG = hVar.g();
                    double dE = hVar.e();
                    double d6 = fG;
                    this.f6751t.f6423d = (float) Math.toDegrees((float) ((Math.hypot(dE, d6) * Math.sin(Math.atan2(dE, d6) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f6751t.f6423d = 0.0f;
                }
                this.f6749r = motionEvent.getRawX();
                this.f6750s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f6746o = false;
        hVar.f(16);
        float fG2 = hVar.g();
        float fE = hVar.e();
        float progress3 = this.f6751t.getProgress();
        float width2 = this.f6751t.getWidth() / 2.0f;
        float height2 = this.f6751t.getHeight() / 2.0f;
        int i12 = this.f6742k;
        if (i12 == -1) {
            int i13 = this.f6735d;
            if (i13 != -1) {
                View viewFindViewById3 = this.f6751t.findViewById(this.f6751t.P(i13).h());
                this.f6751t.getLocationOnScreen(this.f6748q);
                left = this.f6748q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f6 = this.f6748q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i7 = this.f6735d;
            if (i7 != -1) {
                this.f6751t.M(i7, progress3, this.f6739h, this.f6738g, this.f6747p);
                float[] fArr2 = this.f6747p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.f6747p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fE + rawY2, fG2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f7 = progress3;
            } else {
                f7 = (((degrees * 3.0f) * this.f6755x) / this.f6747p[1]) + progress3;
            }
            if (f7 != 0.0f || f7 == 1.0f || (i8 = this.f6734c) == 3) {
                if (0.0f < f7 || 1.0f <= f7) {
                    this.f6751t.setState(MotionLayout.l.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.f6755x) / this.f6747p[1];
            float f9 = ((double) f7) < 0.5d ? 0.0f : 1.0f;
            if (i8 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f9 = 1.0f;
            }
            if (this.f6734c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f9 = 0.0f;
            }
            this.f6751t.c0(this.f6734c, f9, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.f6751t.setState(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.f6751t.findViewById(i12);
        this.f6751t.getLocationOnScreen(this.f6748q);
        left = this.f6748q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f6 = this.f6748q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        float f10 = left;
        height2 = ((top + bottom) / 2.0f) + f6;
        width2 = f10;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i7 = this.f6735d;
        if (i7 != -1) {
            this.f6751t.M(i7, progress3, this.f6739h, this.f6738g, this.f6747p);
            float[] fArr3 = this.f6747p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.f6747p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fE + rawY3, fG2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f7 = (((degrees * 3.0f) * this.f6755x) / this.f6747p[1]) + progress3;
        } else {
            f7 = progress3;
        }
        if (f7 != 0.0f) {
        }
        if (0.0f < f7) {
        }
        this.f6751t.setState(MotionLayout.l.FINISHED);
    }

    public String toString() {
        if (Float.isNaN(this.f6744m)) {
            return "rotation";
        }
        return this.f6744m + " , " + this.f6745n;
    }

    void u(float f6, float f7) {
        float progress = this.f6751t.getProgress();
        if (!this.f6746o) {
            this.f6746o = true;
            this.f6751t.setProgress(progress);
        }
        this.f6751t.M(this.f6735d, progress, this.f6739h, this.f6738g, this.f6747p);
        float f8 = this.f6744m;
        float[] fArr = this.f6747p;
        if (Math.abs((f8 * fArr[0]) + (this.f6745n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f6747p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f9 = this.f6744m;
        float fMax = Math.max(Math.min(progress + (f9 != 0.0f ? (f6 * f9) / this.f6747p[0] : (f7 * this.f6745n) / this.f6747p[1]), 1.0f), 0.0f);
        if (fMax != this.f6751t.getProgress()) {
            this.f6751t.setProgress(fMax);
        }
    }

    void v(float f6, float f7) {
        this.f6746o = false;
        float progress = this.f6751t.getProgress();
        this.f6751t.M(this.f6735d, progress, this.f6739h, this.f6738g, this.f6747p);
        float f8 = this.f6744m;
        float[] fArr = this.f6747p;
        float f9 = f8 != 0.0f ? (f6 * f8) / fArr[0] : (f7 * this.f6745n) / fArr[1];
        if (!Float.isNaN(f9)) {
            progress += f9 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z5 = progress != 1.0f;
            int i6 = this.f6734c;
            if ((i6 != 3) && z5) {
                this.f6751t.c0(i6, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f9);
            }
        }
    }

    void w(float f6, float f7) {
        this.f6749r = f6;
        this.f6750s = f7;
    }

    public void x(boolean z5) {
        if (z5) {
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
        float[] fArr5 = G[this.f6732a];
        this.f6739h = fArr5[0];
        this.f6738g = fArr5[1];
        int i6 = this.f6733b;
        float[][] fArr6 = H;
        if (i6 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i6];
        this.f6744m = fArr7[0];
        this.f6745n = fArr7[1];
    }

    void y(float f6, float f7) {
        this.f6749r = f6;
        this.f6750s = f7;
        this.f6746o = false;
    }

    void z() {
        View viewFindViewById;
        int i6 = this.f6735d;
        if (i6 != -1) {
            viewFindViewById = this.f6751t.findViewById(i6);
            if (viewFindViewById == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f6751t.getContext(), this.f6735d);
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
