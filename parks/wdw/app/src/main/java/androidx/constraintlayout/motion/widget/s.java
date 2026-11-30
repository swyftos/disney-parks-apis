package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6754a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f6758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f6759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.constraintlayout.widget.c.a f6760g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6764k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Context f6768o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6755b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6756c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6757d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6761h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6762i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6765l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f6766m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6767n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6769p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6770q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6771r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6772s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6773t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6774u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6775v = -1;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c4.c f6776a;

        a(s sVar, c4.c cVar) {
            this.f6776a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6776a.a(f6);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m f6780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6782f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        t f6784h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f6785i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f6787k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f6788l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f6789m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f6791o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        c4.d f6783g = new c4.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f6786j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f6790n = new Rect();

        b(t tVar, m mVar, int i6, int i7, int i8, Interpolator interpolator, int i9, int i10) {
            this.f6791o = false;
            this.f6784h = tVar;
            this.f6780d = mVar;
            this.f6781e = i6;
            this.f6782f = i7;
            long jNanoTime = System.nanoTime();
            this.f6779c = jNanoTime;
            this.f6789m = jNanoTime;
            this.f6784h.b(this);
            this.f6785i = interpolator;
            this.f6777a = i9;
            this.f6778b = i10;
            if (i8 == 3) {
                this.f6791o = true;
            }
            this.f6788l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            a();
        }

        void a() {
            if (this.f6786j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j6 = jNanoTime - this.f6789m;
            this.f6789m = jNanoTime;
            float f6 = this.f6787k + (((float) (j6 * 1.0E-6d)) * this.f6788l);
            this.f6787k = f6;
            if (f6 >= 1.0f) {
                this.f6787k = 1.0f;
            }
            Interpolator interpolator = this.f6785i;
            float interpolation = interpolator == null ? this.f6787k : interpolator.getInterpolation(this.f6787k);
            m mVar = this.f6780d;
            boolean zU = mVar.u(mVar.f6637b, interpolation, jNanoTime, this.f6783g);
            if (this.f6787k >= 1.0f) {
                if (this.f6777a != -1) {
                    this.f6780d.s().setTag(this.f6777a, Long.valueOf(System.nanoTime()));
                }
                if (this.f6778b != -1) {
                    this.f6780d.s().setTag(this.f6778b, null);
                }
                if (!this.f6791o) {
                    this.f6784h.f(this);
                }
            }
            if (this.f6787k < 1.0f || zU) {
                this.f6784h.d();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j6 = jNanoTime - this.f6789m;
            this.f6789m = jNanoTime;
            float f6 = this.f6787k - (((float) (j6 * 1.0E-6d)) * this.f6788l);
            this.f6787k = f6;
            if (f6 < 0.0f) {
                this.f6787k = 0.0f;
            }
            Interpolator interpolator = this.f6785i;
            float interpolation = interpolator == null ? this.f6787k : interpolator.getInterpolation(this.f6787k);
            m mVar = this.f6780d;
            boolean zU = mVar.u(mVar.f6637b, interpolation, jNanoTime, this.f6783g);
            if (this.f6787k <= 0.0f) {
                if (this.f6777a != -1) {
                    this.f6780d.s().setTag(this.f6777a, Long.valueOf(System.nanoTime()));
                }
                if (this.f6778b != -1) {
                    this.f6780d.s().setTag(this.f6778b, null);
                }
                this.f6784h.f(this);
            }
            if (this.f6787k > 0.0f || zU) {
                this.f6784h.d();
            }
        }

        public void d(int i6, float f6, float f7) {
            if (i6 == 1) {
                if (this.f6786j) {
                    return;
                }
                e(true);
            } else {
                if (i6 != 2) {
                    return;
                }
                this.f6780d.s().getHitRect(this.f6790n);
                if (this.f6790n.contains((int) f6, (int) f7) || this.f6786j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z5) {
            int i6;
            this.f6786j = z5;
            if (z5 && (i6 = this.f6782f) != -1) {
                this.f6788l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            }
            this.f6784h.d();
            this.f6789m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: IOException -> 0x009a, XmlPullParserException -> 0x009f, TryCatch #2 {IOException -> 0x009a, XmlPullParserException -> 0x009f, blocks: (B:3:0x0026, B:11:0x0036, B:33:0x0095, B:14:0x0041, B:15:0x0049, B:32:0x008f, B:17:0x004d, B:22:0x005e, B:20:0x0056, B:23:0x0066, B:25:0x006c, B:26:0x0070, B:28:0x0078, B:29:0x0080, B:31:0x0088), top: B:40:0x0026 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    s(Context context, XmlPullParser xmlPullParser) {
        this.f6768o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f6760g = androidx.constraintlayout.widget.c.m(context, xmlPullParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f6759f = new g(context, xmlPullParser);
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                k(context, xmlPullParser);
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                androidx.constraintlayout.widget.a.i(context, xmlPullParser, this.f6760g.f6950g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                androidx.constraintlayout.widget.a.i(context, xmlPullParser, this.f6760g.f6950g);
                            }
                            break;
                        default:
                            androidx.constraintlayout.motion.widget.a.a();
                            xmlPullParser.getLineNumber();
                            break;
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    public static /* synthetic */ void a(s sVar, View[] viewArr) {
        if (sVar.f6769p != -1) {
            for (View view : viewArr) {
                view.setTag(sVar.f6769p, Long.valueOf(System.nanoTime()));
            }
        }
        if (sVar.f6770q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(sVar.f6770q, null);
            }
        }
    }

    private void k(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.ViewTransition_android_id) {
                this.f6754a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6754a);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_motionTarget) {
                if (MotionLayout.R0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f6763j);
                    this.f6763j = resourceId;
                    if (resourceId == -1) {
                        this.f6764k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f6764k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f6763j = typedArrayObtainStyledAttributes.getResourceId(index, this.f6763j);
                }
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_onStateTransition) {
                this.f6755b = typedArrayObtainStyledAttributes.getInt(index, this.f6755b);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_transitionDisable) {
                this.f6756c = typedArrayObtainStyledAttributes.getBoolean(index, this.f6756c);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_pathMotionArc) {
                this.f6757d = typedArrayObtainStyledAttributes.getInt(index, this.f6757d);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_duration) {
                this.f6761h = typedArrayObtainStyledAttributes.getInt(index, this.f6761h);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_upDuration) {
                this.f6762i = typedArrayObtainStyledAttributes.getInt(index, this.f6762i);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_viewTransitionMode) {
                this.f6758e = typedArrayObtainStyledAttributes.getInt(index, this.f6758e);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_motionInterpolator) {
                int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f6767n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f6765l = -2;
                    }
                } else if (i7 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f6766m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f6765l = -1;
                    } else {
                        this.f6767n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f6765l = -2;
                    }
                } else {
                    this.f6765l = typedArrayObtainStyledAttributes.getInteger(index, this.f6765l);
                }
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_setsTag) {
                this.f6769p = typedArrayObtainStyledAttributes.getResourceId(index, this.f6769p);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_clearsTag) {
                this.f6770q = typedArrayObtainStyledAttributes.getResourceId(index, this.f6770q);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_ifTagSet) {
                this.f6771r = typedArrayObtainStyledAttributes.getResourceId(index, this.f6771r);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_ifTagNotSet) {
                this.f6772s = typedArrayObtainStyledAttributes.getResourceId(index, this.f6772s);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_SharedValueId) {
                this.f6774u = typedArrayObtainStyledAttributes.getResourceId(index, this.f6774u);
            } else if (index == androidx.constraintlayout.widget.f.ViewTransition_SharedValue) {
                this.f6773t = typedArrayObtainStyledAttributes.getInteger(index, this.f6773t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m(p.b bVar, View view) {
        int i6 = this.f6761h;
        if (i6 != -1) {
            bVar.E(i6);
        }
        bVar.G(this.f6757d);
        bVar.F(this.f6765l, this.f6766m, this.f6767n);
        int id = view.getId();
        g gVar = this.f6759f;
        if (gVar != null) {
            ArrayList<d> arrayListD = gVar.d(-1);
            g gVar2 = new g();
            Iterator<d> it = arrayListD.iterator();
            while (it.hasNext()) {
                gVar2.c(it.next().clone().h(id));
            }
            bVar.t(gVar2);
        }
    }

    void b(t tVar, MotionLayout motionLayout, View view) {
        m mVar = new m(view);
        mVar.y(view);
        this.f6759f.a(mVar);
        mVar.F(motionLayout.getWidth(), motionLayout.getHeight(), this.f6761h, System.nanoTime());
        new b(tVar, mVar, this.f6761h, this.f6762i, this.f6755b, f(motionLayout.getContext()), this.f6769p, this.f6770q);
    }

    void c(t tVar, MotionLayout motionLayout, int i6, androidx.constraintlayout.widget.c cVar, final View... viewArr) {
        if (this.f6756c) {
            return;
        }
        int i7 = this.f6758e;
        if (i7 == 2) {
            b(tVar, motionLayout, viewArr[0]);
            return;
        }
        if (i7 == 1) {
            for (int i8 : motionLayout.getConstraintSetIds()) {
                if (i8 != i6) {
                    androidx.constraintlayout.widget.c cVarN = motionLayout.N(i8);
                    for (View view : viewArr) {
                        androidx.constraintlayout.widget.c.a aVarB = cVarN.B(view.getId());
                        androidx.constraintlayout.widget.c.a aVar = this.f6760g;
                        if (aVar != null) {
                            aVar.d(aVarB);
                            aVarB.f6950g.putAll(this.f6760g.f6950g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.q(cVar);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.c.a aVarB2 = cVar2.B(view2.getId());
            androidx.constraintlayout.widget.c.a aVar2 = this.f6760g;
            if (aVar2 != null) {
                aVar2.d(aVarB2);
                aVarB2.f6950g.putAll(this.f6760g.f6950g);
            }
        }
        motionLayout.k0(i6, cVar2);
        motionLayout.k0(androidx.constraintlayout.widget.e.view_transition, cVar);
        motionLayout.setState(androidx.constraintlayout.widget.e.view_transition, -1, -1);
        p.b bVar = new p.b(-1, motionLayout.f6414a, androidx.constraintlayout.widget.e.view_transition, i6);
        for (View view3 : viewArr) {
            m(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.e0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f6752a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i6 = this.f6771r;
        boolean z5 = i6 == -1 || view.getTag(i6) != null;
        int i7 = this.f6772s;
        return z5 && (i7 == -1 || view.getTag(i7) == null);
    }

    int e() {
        return this.f6754a;
    }

    Interpolator f(Context context) {
        int i6 = this.f6765l;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f6767n);
        }
        if (i6 == -1) {
            return new a(this, c4.c.c(this.f6766m));
        }
        if (i6 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i6 == 1) {
            return new AccelerateInterpolator();
        }
        if (i6 == 2) {
            return new DecelerateInterpolator();
        }
        if (i6 == 4) {
            return new BounceInterpolator();
        }
        if (i6 == 5) {
            return new OvershootInterpolator();
        }
        if (i6 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f6773t;
    }

    public int h() {
        return this.f6774u;
    }

    public int i() {
        return this.f6755b;
    }

    boolean j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f6763j == -1 && this.f6764k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f6763j) {
            return true;
        }
        return this.f6764k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f6846c0) != null && str.matches(this.f6764k);
    }

    boolean l(int i6) {
        int i7 = this.f6755b;
        if (i7 == 1) {
            return i6 == 0;
        }
        if (i7 == 2) {
            return i6 == 1;
        }
        return i7 == 3 && i6 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f6768o, this.f6754a) + ")";
    }
}
