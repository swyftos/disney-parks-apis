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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6760a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f6764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f6765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.constraintlayout.widget.c.a f6766g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6770k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Context f6774o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6761b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6762c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6763d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6767h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6768i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6771l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f6772m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6773n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6775p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6776q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6777r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6778s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6779t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6780u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6781v = -1;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c4.c f6782a;

        a(s sVar, c4.c cVar) {
            this.f6782a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6782a.a(f6);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m f6786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6787e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6788f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        t f6790h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f6791i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f6793k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f6794l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f6795m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f6797o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        c4.d f6789g = new c4.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f6792j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f6796n = new Rect();

        b(t tVar, m mVar, int i6, int i7, int i8, Interpolator interpolator, int i9, int i10) {
            this.f6797o = false;
            this.f6790h = tVar;
            this.f6786d = mVar;
            this.f6787e = i6;
            this.f6788f = i7;
            long jNanoTime = System.nanoTime();
            this.f6785c = jNanoTime;
            this.f6795m = jNanoTime;
            this.f6790h.b(this);
            this.f6791i = interpolator;
            this.f6783a = i9;
            this.f6784b = i10;
            if (i8 == 3) {
                this.f6797o = true;
            }
            this.f6794l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            a();
        }

        void a() {
            if (this.f6792j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j6 = jNanoTime - this.f6795m;
            this.f6795m = jNanoTime;
            float f6 = this.f6793k + (((float) (j6 * 1.0E-6d)) * this.f6794l);
            this.f6793k = f6;
            if (f6 >= 1.0f) {
                this.f6793k = 1.0f;
            }
            Interpolator interpolator = this.f6791i;
            float interpolation = interpolator == null ? this.f6793k : interpolator.getInterpolation(this.f6793k);
            m mVar = this.f6786d;
            boolean zU = mVar.u(mVar.f6643b, interpolation, jNanoTime, this.f6789g);
            if (this.f6793k >= 1.0f) {
                if (this.f6783a != -1) {
                    this.f6786d.s().setTag(this.f6783a, Long.valueOf(System.nanoTime()));
                }
                if (this.f6784b != -1) {
                    this.f6786d.s().setTag(this.f6784b, null);
                }
                if (!this.f6797o) {
                    this.f6790h.f(this);
                }
            }
            if (this.f6793k < 1.0f || zU) {
                this.f6790h.d();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j6 = jNanoTime - this.f6795m;
            this.f6795m = jNanoTime;
            float f6 = this.f6793k - (((float) (j6 * 1.0E-6d)) * this.f6794l);
            this.f6793k = f6;
            if (f6 < 0.0f) {
                this.f6793k = 0.0f;
            }
            Interpolator interpolator = this.f6791i;
            float interpolation = interpolator == null ? this.f6793k : interpolator.getInterpolation(this.f6793k);
            m mVar = this.f6786d;
            boolean zU = mVar.u(mVar.f6643b, interpolation, jNanoTime, this.f6789g);
            if (this.f6793k <= 0.0f) {
                if (this.f6783a != -1) {
                    this.f6786d.s().setTag(this.f6783a, Long.valueOf(System.nanoTime()));
                }
                if (this.f6784b != -1) {
                    this.f6786d.s().setTag(this.f6784b, null);
                }
                this.f6790h.f(this);
            }
            if (this.f6793k > 0.0f || zU) {
                this.f6790h.d();
            }
        }

        public void d(int i6, float f6, float f7) {
            if (i6 == 1) {
                if (this.f6792j) {
                    return;
                }
                e(true);
            } else {
                if (i6 != 2) {
                    return;
                }
                this.f6786d.s().getHitRect(this.f6796n);
                if (this.f6796n.contains((int) f6, (int) f7) || this.f6792j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z5) {
            int i6;
            this.f6792j = z5;
            if (z5 && (i6 = this.f6788f) != -1) {
                this.f6794l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            }
            this.f6790h.d();
            this.f6795m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: IOException -> 0x009a, XmlPullParserException -> 0x009f, TryCatch #2 {IOException -> 0x009a, XmlPullParserException -> 0x009f, blocks: (B:3:0x0026, B:11:0x0036, B:33:0x0095, B:14:0x0041, B:15:0x0049, B:32:0x008f, B:17:0x004d, B:22:0x005e, B:20:0x0056, B:23:0x0066, B:25:0x006c, B:26:0x0070, B:28:0x0078, B:29:0x0080, B:31:0x0088), top: B:40:0x0026 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    s(Context context, XmlPullParser xmlPullParser) {
        this.f6774o = context;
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
                                this.f6766g = androidx.constraintlayout.widget.c.m(context, xmlPullParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f6765f = new g(context, xmlPullParser);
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
                                androidx.constraintlayout.widget.a.i(context, xmlPullParser, this.f6766g.f6956g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                androidx.constraintlayout.widget.a.i(context, xmlPullParser, this.f6766g.f6956g);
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
        if (sVar.f6775p != -1) {
            for (View view : viewArr) {
                view.setTag(sVar.f6775p, Long.valueOf(System.nanoTime()));
            }
        }
        if (sVar.f6776q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(sVar.f6776q, null);
            }
        }
    }

    private void k(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.Ha);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.Ia) {
                this.f6760a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6760a);
            } else if (index == androidx.constraintlayout.widget.f.Qa) {
                if (MotionLayout.R0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f6769j);
                    this.f6769j = resourceId;
                    if (resourceId == -1) {
                        this.f6770k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f6770k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f6769j = typedArrayObtainStyledAttributes.getResourceId(index, this.f6769j);
                }
            } else if (index == androidx.constraintlayout.widget.f.Ra) {
                this.f6761b = typedArrayObtainStyledAttributes.getInt(index, this.f6761b);
            } else if (index == androidx.constraintlayout.widget.f.Ua) {
                this.f6762c = typedArrayObtainStyledAttributes.getBoolean(index, this.f6762c);
            } else if (index == androidx.constraintlayout.widget.f.Sa) {
                this.f6763d = typedArrayObtainStyledAttributes.getInt(index, this.f6763d);
            } else if (index == androidx.constraintlayout.widget.f.Ma) {
                this.f6767h = typedArrayObtainStyledAttributes.getInt(index, this.f6767h);
            } else if (index == androidx.constraintlayout.widget.f.Va) {
                this.f6768i = typedArrayObtainStyledAttributes.getInt(index, this.f6768i);
            } else if (index == androidx.constraintlayout.widget.f.Wa) {
                this.f6764e = typedArrayObtainStyledAttributes.getInt(index, this.f6764e);
            } else if (index == androidx.constraintlayout.widget.f.Pa) {
                int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f6773n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f6771l = -2;
                    }
                } else if (i7 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f6772m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f6771l = -1;
                    } else {
                        this.f6773n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f6771l = -2;
                    }
                } else {
                    this.f6771l = typedArrayObtainStyledAttributes.getInteger(index, this.f6771l);
                }
            } else if (index == androidx.constraintlayout.widget.f.Ta) {
                this.f6775p = typedArrayObtainStyledAttributes.getResourceId(index, this.f6775p);
            } else if (index == androidx.constraintlayout.widget.f.La) {
                this.f6776q = typedArrayObtainStyledAttributes.getResourceId(index, this.f6776q);
            } else if (index == androidx.constraintlayout.widget.f.Oa) {
                this.f6777r = typedArrayObtainStyledAttributes.getResourceId(index, this.f6777r);
            } else if (index == androidx.constraintlayout.widget.f.Na) {
                this.f6778s = typedArrayObtainStyledAttributes.getResourceId(index, this.f6778s);
            } else if (index == androidx.constraintlayout.widget.f.Ka) {
                this.f6780u = typedArrayObtainStyledAttributes.getResourceId(index, this.f6780u);
            } else if (index == androidx.constraintlayout.widget.f.Ja) {
                this.f6779t = typedArrayObtainStyledAttributes.getInteger(index, this.f6779t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m(p.b bVar, View view) {
        int i6 = this.f6767h;
        if (i6 != -1) {
            bVar.E(i6);
        }
        bVar.G(this.f6763d);
        bVar.F(this.f6771l, this.f6772m, this.f6773n);
        int id = view.getId();
        g gVar = this.f6765f;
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
        this.f6765f.a(mVar);
        mVar.F(motionLayout.getWidth(), motionLayout.getHeight(), this.f6767h, System.nanoTime());
        new b(tVar, mVar, this.f6767h, this.f6768i, this.f6761b, f(motionLayout.getContext()), this.f6775p, this.f6776q);
    }

    void c(t tVar, MotionLayout motionLayout, int i6, androidx.constraintlayout.widget.c cVar, final View... viewArr) {
        if (this.f6762c) {
            return;
        }
        int i7 = this.f6764e;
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
                        androidx.constraintlayout.widget.c.a aVar = this.f6766g;
                        if (aVar != null) {
                            aVar.d(aVarB);
                            aVarB.f6956g.putAll(this.f6766g.f6956g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.q(cVar);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.c.a aVarB2 = cVar2.B(view2.getId());
            androidx.constraintlayout.widget.c.a aVar2 = this.f6766g;
            if (aVar2 != null) {
                aVar2.d(aVarB2);
                aVarB2.f6956g.putAll(this.f6766g.f6956g);
            }
        }
        motionLayout.k0(i6, cVar2);
        motionLayout.k0(androidx.constraintlayout.widget.e.f7050b, cVar);
        motionLayout.setState(androidx.constraintlayout.widget.e.f7050b, -1, -1);
        p.b bVar = new p.b(-1, motionLayout.f6420a, androidx.constraintlayout.widget.e.f7050b, i6);
        for (View view3 : viewArr) {
            m(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.e0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f6758a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i6 = this.f6777r;
        boolean z5 = i6 == -1 || view.getTag(i6) != null;
        int i7 = this.f6778s;
        return z5 && (i7 == -1 || view.getTag(i7) == null);
    }

    int e() {
        return this.f6760a;
    }

    Interpolator f(Context context) {
        int i6 = this.f6771l;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f6773n);
        }
        if (i6 == -1) {
            return new a(this, c4.c.c(this.f6772m));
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
        return this.f6779t;
    }

    public int h() {
        return this.f6780u;
    }

    public int i() {
        return this.f6761b;
    }

    boolean j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f6769j == -1 && this.f6770k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f6769j) {
            return true;
        }
        return this.f6770k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f6852c0) != null && str.matches(this.f6770k);
    }

    boolean l(int i6) {
        int i7 = this.f6761b;
        if (i7 == 1) {
            return i6 == 0;
        }
        if (i7 == 2) {
            return i6 == 1;
        }
        return i7 == 3 && i6 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f6774o, this.f6760a) + ")";
    }
}
