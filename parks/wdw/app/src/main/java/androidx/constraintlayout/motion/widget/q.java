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

/* JADX INFO: loaded from: classes.dex */
class q {
    private static final float[][] G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6743r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6744s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final MotionLayout f6745t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6726a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6727b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6728c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6729d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6730e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6731f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6732g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6733h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f6734i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f6735j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6736k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f6737l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6738m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6739n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6740o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f6741p = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f6742q = new int[2];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6746u = 4.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6747v = 1.2f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6748w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6749x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6750y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6751z = 10.0f;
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
        this.f6745t = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.OnSwipe_touchAnchorId) {
                this.f6729d = typedArray.getResourceId(index, this.f6729d);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_touchAnchorSide) {
                int i7 = typedArray.getInt(index, this.f6726a);
                this.f6726a = i7;
                float[] fArr = G[i7];
                this.f6733h = fArr[0];
                this.f6732g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_dragDirection) {
                int i8 = typedArray.getInt(index, this.f6727b);
                this.f6727b = i8;
                float[][] fArr2 = H;
                if (i8 < fArr2.length) {
                    float[] fArr3 = fArr2[i8];
                    this.f6738m = fArr3[0];
                    this.f6739n = fArr3[1];
                } else {
                    this.f6739n = Float.NaN;
                    this.f6738m = Float.NaN;
                    this.f6737l = true;
                }
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_maxVelocity) {
                this.f6746u = typedArray.getFloat(index, this.f6746u);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_maxAcceleration) {
                this.f6747v = typedArray.getFloat(index, this.f6747v);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_moveWhenScrollAtTop) {
                this.f6748w = typedArray.getBoolean(index, this.f6748w);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_dragScale) {
                this.f6749x = typedArray.getFloat(index, this.f6749x);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_dragThreshold) {
                this.f6751z = typedArray.getFloat(index, this.f6751z);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_touchRegionId) {
                this.f6730e = typedArray.getResourceId(index, this.f6730e);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_onTouchUp) {
                this.f6728c = typedArray.getInt(index, this.f6728c);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_nestedScrollFlags) {
                this.f6750y = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_limitBoundsTo) {
                this.f6731f = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_rotationCenterId) {
                this.f6736k = typedArray.getResourceId(index, this.f6736k);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_springDamping) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_springMass) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_springStiffness) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_springStopThreshold) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_springBoundary) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == androidx.constraintlayout.widget.f.OnSwipe_autoCompleteMode) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.OnSwipe);
        b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    float a(float f6, float f7) {
        return (f6 * this.f6738m) + (f7 * this.f6739n);
    }

    public int d() {
        return this.F;
    }

    public int e() {
        return this.f6750y;
    }

    RectF f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i6 = this.f6731f;
        if (i6 == -1 || (viewFindViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    float g() {
        return this.f6747v;
    }

    public float h() {
        return this.f6746u;
    }

    boolean i() {
        return this.f6748w;
    }

    float j(float f6, float f7) {
        this.f6745t.M(this.f6729d, this.f6745t.getProgress(), this.f6733h, this.f6732g, this.f6741p);
        float f8 = this.f6738m;
        if (f8 != 0.0f) {
            float[] fArr = this.f6741p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f6 * f8) / fArr[0];
        }
        float[] fArr2 = this.f6741p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f7 * this.f6739n) / fArr2[1];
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
        int i6 = this.f6730e;
        if (i6 == -1 || (viewFindViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int q() {
        return this.f6730e;
    }

    boolean r() {
        return this.f6740o;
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
        if (this.f6737l) {
            t(motionEvent, hVar, i6, pVar);
            return;
        }
        hVar.d(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6743r = motionEvent.getRawX();
            this.f6744s = motionEvent.getRawY();
            this.f6740o = false;
            return;
        }
        if (action == 1) {
            this.f6740o = false;
            hVar.f(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
            float fG = hVar.g();
            float fE = hVar.e();
            float progress = this.f6745t.getProgress();
            int i8 = this.f6729d;
            if (i8 != -1) {
                this.f6745t.M(i8, progress, this.f6733h, this.f6732g, this.f6741p);
                c6 = 0;
            } else {
                float fMin = Math.min(this.f6745t.getWidth(), this.f6745t.getHeight());
                float[] fArr = this.f6741p;
                fArr[1] = this.f6739n * fMin;
                c6 = 0;
                fArr[0] = fMin * this.f6738m;
            }
            float f7 = this.f6738m;
            float[] fArr2 = this.f6741p;
            float fAbs = f7 != 0.0f ? fG / fArr2[c6] : fE / fArr2[1];
            float f8 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f8 == 0.0f || f8 == 1.0f || (i7 = this.f6728c) == 3) {
                if (0.0f >= f8 || 1.0f <= f8) {
                    this.f6745t.setState(MotionLayout.l.FINISHED);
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
            if (this.f6728c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f9 = 0.0f;
            }
            this.f6745t.c0(this.f6728c, f9, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f6745t.setState(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f6744s;
        float rawX = motionEvent.getRawX() - this.f6743r;
        if (Math.abs((this.f6738m * rawX) + (this.f6739n * rawY)) > this.f6751z || this.f6740o) {
            float progress2 = this.f6745t.getProgress();
            if (!this.f6740o) {
                this.f6740o = true;
                this.f6745t.setProgress(progress2);
            }
            int i9 = this.f6729d;
            if (i9 != -1) {
                c7 = 1;
                c8 = 0;
                f6 = progress2;
                this.f6745t.M(i9, f6, this.f6733h, this.f6732g, this.f6741p);
            } else {
                c7 = 1;
                f6 = progress2;
                c8 = 0;
                float fMin2 = Math.min(this.f6745t.getWidth(), this.f6745t.getHeight());
                float[] fArr3 = this.f6741p;
                fArr3[1] = this.f6739n * fMin2;
                fArr3[0] = fMin2 * this.f6738m;
            }
            float f10 = this.f6738m;
            float[] fArr4 = this.f6741p;
            if (Math.abs(((f10 * fArr4[c8]) + (this.f6739n * fArr4[c7])) * this.f6749x) < 0.01d) {
                float[] fArr5 = this.f6741p;
                fArr5[c8] = 0.01f;
                fArr5[c7] = 0.01f;
            }
            float fMax = Math.max(Math.min(f6 + (this.f6738m != 0.0f ? rawX / this.f6741p[c8] : rawY / this.f6741p[c7]), 1.0f), 0.0f);
            if (this.f6728c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f6728c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f6745t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f6745t.G(progress3 == 0.0f ? c7 : c8);
                }
                this.f6745t.setProgress(fMax);
                hVar.f(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
                this.f6745t.f6417d = this.f6738m != 0.0f ? hVar.g() / this.f6741p[c8] : hVar.e() / this.f6741p[c7];
            } else {
                this.f6745t.f6417d = 0.0f;
            }
            this.f6743r = motionEvent.getRawX();
            this.f6744s = motionEvent.getRawY();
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
            this.f6743r = motionEvent.getRawX();
            this.f6744s = motionEvent.getRawY();
            this.f6740o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f6745t.getWidth() / 2.0f;
            float height = this.f6745t.getHeight() / 2.0f;
            int i9 = this.f6736k;
            if (i9 != -1) {
                View viewFindViewById = this.f6745t.findViewById(i9);
                this.f6745t.getLocationOnScreen(this.f6742q);
                float left2 = this.f6742q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.f6742q[1];
                width = left2;
            } else {
                int i10 = this.f6729d;
                if (i10 != -1) {
                    View viewFindViewById2 = this.f6745t.findViewById(this.f6745t.O(i10).h());
                    if (viewFindViewById2 != null) {
                        this.f6745t.getLocationOnScreen(this.f6742q);
                        width = this.f6742q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.f6742q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.f6744s - height, this.f6743r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f6740o) {
                float progress = this.f6745t.getProgress();
                if (!this.f6740o) {
                    this.f6740o = true;
                    this.f6745t.setProgress(progress);
                }
                int i11 = this.f6729d;
                if (i11 != -1) {
                    f8 = progress;
                    this.f6745t.M(i11, f8, this.f6733h, this.f6732g, this.f6741p);
                    float[] fArr = this.f6741p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    f8 = progress;
                    this.f6741p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(f8 + ((fAtan2 * this.f6749x) / this.f6741p[1]), 1.0f), 0.0f);
                float progress2 = this.f6745t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.f6745t.G(progress2 == 0.0f);
                    }
                    this.f6745t.setProgress(fMax);
                    hVar.f(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
                    float fG = hVar.g();
                    double dE = hVar.e();
                    double d6 = fG;
                    this.f6745t.f6417d = (float) Math.toDegrees((float) ((Math.hypot(dE, d6) * Math.sin(Math.atan2(dE, d6) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f6745t.f6417d = 0.0f;
                }
                this.f6743r = motionEvent.getRawX();
                this.f6744s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f6740o = false;
        hVar.f(16);
        float fG2 = hVar.g();
        float fE = hVar.e();
        float progress3 = this.f6745t.getProgress();
        float width2 = this.f6745t.getWidth() / 2.0f;
        float height2 = this.f6745t.getHeight() / 2.0f;
        int i12 = this.f6736k;
        if (i12 == -1) {
            int i13 = this.f6729d;
            if (i13 != -1) {
                View viewFindViewById3 = this.f6745t.findViewById(this.f6745t.O(i13).h());
                this.f6745t.getLocationOnScreen(this.f6742q);
                left = this.f6742q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f6 = this.f6742q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i7 = this.f6729d;
            if (i7 != -1) {
                this.f6745t.M(i7, progress3, this.f6733h, this.f6732g, this.f6741p);
                float[] fArr2 = this.f6741p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.f6741p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fE + rawY2, fG2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f7 = progress3;
            } else {
                f7 = (((degrees * 3.0f) * this.f6749x) / this.f6741p[1]) + progress3;
            }
            if (f7 != 0.0f || f7 == 1.0f || (i8 = this.f6728c) == 3) {
                if (0.0f < f7 || 1.0f <= f7) {
                    this.f6745t.setState(MotionLayout.l.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.f6749x) / this.f6741p[1];
            float f9 = ((double) f7) < 0.5d ? 0.0f : 1.0f;
            if (i8 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f9 = 1.0f;
            }
            if (this.f6728c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f9 = 0.0f;
            }
            this.f6745t.c0(this.f6728c, f9, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.f6745t.setState(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.f6745t.findViewById(i12);
        this.f6745t.getLocationOnScreen(this.f6742q);
        left = this.f6742q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f6 = this.f6742q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        float f10 = left;
        height2 = ((top + bottom) / 2.0f) + f6;
        width2 = f10;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i7 = this.f6729d;
        if (i7 != -1) {
            this.f6745t.M(i7, progress3, this.f6733h, this.f6732g, this.f6741p);
            float[] fArr3 = this.f6741p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.f6741p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fE + rawY3, fG2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f7 = (((degrees * 3.0f) * this.f6749x) / this.f6741p[1]) + progress3;
        } else {
            f7 = progress3;
        }
        if (f7 != 0.0f) {
        }
        if (0.0f < f7) {
        }
        this.f6745t.setState(MotionLayout.l.FINISHED);
    }

    public String toString() {
        if (Float.isNaN(this.f6738m)) {
            return "rotation";
        }
        return this.f6738m + " , " + this.f6739n;
    }

    void u(float f6, float f7) {
        float progress = this.f6745t.getProgress();
        if (!this.f6740o) {
            this.f6740o = true;
            this.f6745t.setProgress(progress);
        }
        this.f6745t.M(this.f6729d, progress, this.f6733h, this.f6732g, this.f6741p);
        float f8 = this.f6738m;
        float[] fArr = this.f6741p;
        if (Math.abs((f8 * fArr[0]) + (this.f6739n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f6741p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f9 = this.f6738m;
        float fMax = Math.max(Math.min(progress + (f9 != 0.0f ? (f6 * f9) / this.f6741p[0] : (f7 * this.f6739n) / this.f6741p[1]), 1.0f), 0.0f);
        if (fMax != this.f6745t.getProgress()) {
            this.f6745t.setProgress(fMax);
        }
    }

    void v(float f6, float f7) {
        this.f6740o = false;
        float progress = this.f6745t.getProgress();
        this.f6745t.M(this.f6729d, progress, this.f6733h, this.f6732g, this.f6741p);
        float f8 = this.f6738m;
        float[] fArr = this.f6741p;
        float f9 = f8 != 0.0f ? (f6 * f8) / fArr[0] : (f7 * this.f6739n) / fArr[1];
        if (!Float.isNaN(f9)) {
            progress += f9 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z5 = progress != 1.0f;
            int i6 = this.f6728c;
            if ((i6 != 3) && z5) {
                this.f6745t.c0(i6, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f9);
            }
        }
    }

    void w(float f6, float f7) {
        this.f6743r = f6;
        this.f6744s = f7;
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
        float[] fArr5 = G[this.f6726a];
        this.f6733h = fArr5[0];
        this.f6732g = fArr5[1];
        int i6 = this.f6727b;
        float[][] fArr6 = H;
        if (i6 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i6];
        this.f6738m = fArr7[0];
        this.f6739n = fArr7[1];
    }

    void y(float f6, float f7) {
        this.f6743r = f6;
        this.f6744s = f7;
        this.f6740o = false;
    }

    void z() {
        View viewFindViewById;
        int i6 = this.f6729d;
        if (i6 != -1) {
            viewFindViewById = this.f6745t.findViewById(i6);
            if (viewFindViewById == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f6745t.getContext(), this.f6729d);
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
