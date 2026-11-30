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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6680a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f6684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f6685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.constraintlayout.widget.c.a f6686g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6690k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Context f6694o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6681b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6682c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6683d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6687h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6688i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6691l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f6692m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6693n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6695p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6696q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6697r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6698s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6699t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6700u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6701v = -1;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y3.c f6702a;

        a(s sVar, y3.c cVar) {
            this.f6702a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6702a.a(f6);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m f6706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6707e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6708f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        t f6710h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f6711i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f6713k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f6714l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f6715m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f6717o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        y3.d f6709g = new y3.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f6712j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f6716n = new Rect();

        b(t tVar, m mVar, int i6, int i7, int i8, Interpolator interpolator, int i9, int i10) {
            this.f6717o = false;
            this.f6710h = tVar;
            this.f6706d = mVar;
            this.f6707e = i6;
            this.f6708f = i7;
            long jNanoTime = System.nanoTime();
            this.f6705c = jNanoTime;
            this.f6715m = jNanoTime;
            this.f6710h.b(this);
            this.f6711i = interpolator;
            this.f6703a = i9;
            this.f6704b = i10;
            if (i8 == 3) {
                this.f6717o = true;
            }
            this.f6714l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            a();
        }

        void a() {
            if (this.f6712j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j6 = jNanoTime - this.f6715m;
            this.f6715m = jNanoTime;
            float f6 = this.f6713k + (((float) (j6 * 1.0E-6d)) * this.f6714l);
            this.f6713k = f6;
            if (f6 >= 1.0f) {
                this.f6713k = 1.0f;
            }
            Interpolator interpolator = this.f6711i;
            float interpolation = interpolator == null ? this.f6713k : interpolator.getInterpolation(this.f6713k);
            m mVar = this.f6706d;
            boolean zU = mVar.u(mVar.f6563b, interpolation, jNanoTime, this.f6709g);
            if (this.f6713k >= 1.0f) {
                if (this.f6703a != -1) {
                    this.f6706d.s().setTag(this.f6703a, Long.valueOf(System.nanoTime()));
                }
                if (this.f6704b != -1) {
                    this.f6706d.s().setTag(this.f6704b, null);
                }
                if (!this.f6717o) {
                    this.f6710h.f(this);
                }
            }
            if (this.f6713k < 1.0f || zU) {
                this.f6710h.d();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j6 = jNanoTime - this.f6715m;
            this.f6715m = jNanoTime;
            float f6 = this.f6713k - (((float) (j6 * 1.0E-6d)) * this.f6714l);
            this.f6713k = f6;
            if (f6 < 0.0f) {
                this.f6713k = 0.0f;
            }
            Interpolator interpolator = this.f6711i;
            float interpolation = interpolator == null ? this.f6713k : interpolator.getInterpolation(this.f6713k);
            m mVar = this.f6706d;
            boolean zU = mVar.u(mVar.f6563b, interpolation, jNanoTime, this.f6709g);
            if (this.f6713k <= 0.0f) {
                if (this.f6703a != -1) {
                    this.f6706d.s().setTag(this.f6703a, Long.valueOf(System.nanoTime()));
                }
                if (this.f6704b != -1) {
                    this.f6706d.s().setTag(this.f6704b, null);
                }
                this.f6710h.f(this);
            }
            if (this.f6713k > 0.0f || zU) {
                this.f6710h.d();
            }
        }

        public void d(int i6, float f6, float f7) {
            if (i6 == 1) {
                if (this.f6712j) {
                    return;
                }
                e(true);
            } else {
                if (i6 != 2) {
                    return;
                }
                this.f6706d.s().getHitRect(this.f6716n);
                if (this.f6716n.contains((int) f6, (int) f7) || this.f6712j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z6) {
            int i6;
            this.f6712j = z6;
            if (z6 && (i6 = this.f6708f) != -1) {
                this.f6714l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            }
            this.f6710h.d();
            this.f6715m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: IOException -> 0x009a, XmlPullParserException -> 0x009f, TryCatch #2 {IOException -> 0x009a, XmlPullParserException -> 0x009f, blocks: (B:3:0x0026, B:11:0x0036, B:33:0x0095, B:14:0x0041, B:15:0x0049, B:32:0x008f, B:17:0x004d, B:22:0x005e, B:20:0x0056, B:23:0x0066, B:25:0x006c, B:26:0x0070, B:28:0x0078, B:29:0x0080, B:31:0x0088), top: B:40:0x0026 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    s(Context context, XmlPullParser xmlPullParser) {
        this.f6694o = context;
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
                                this.f6686g = androidx.constraintlayout.widget.c.m(context, xmlPullParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f6685f = new g(context, xmlPullParser);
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
                                androidx.constraintlayout.widget.a.i(context, xmlPullParser, this.f6686g.f6851g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                androidx.constraintlayout.widget.a.i(context, xmlPullParser, this.f6686g.f6851g);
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
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    public static /* synthetic */ void a(s sVar, View[] viewArr) {
        if (sVar.f6695p != -1) {
            for (View view : viewArr) {
                view.setTag(sVar.f6695p, Long.valueOf(System.nanoTime()));
            }
        }
        if (sVar.f6696q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(sVar.f6696q, null);
            }
        }
    }

    private void k(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.ua);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.va) {
                this.f6680a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6680a);
            } else if (index == androidx.constraintlayout.widget.f.Da) {
                if (MotionLayout.R0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f6689j);
                    this.f6689j = resourceId;
                    if (resourceId == -1) {
                        this.f6690k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f6690k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f6689j = typedArrayObtainStyledAttributes.getResourceId(index, this.f6689j);
                }
            } else if (index == androidx.constraintlayout.widget.f.Ea) {
                this.f6681b = typedArrayObtainStyledAttributes.getInt(index, this.f6681b);
            } else if (index == androidx.constraintlayout.widget.f.Ha) {
                this.f6682c = typedArrayObtainStyledAttributes.getBoolean(index, this.f6682c);
            } else if (index == androidx.constraintlayout.widget.f.Fa) {
                this.f6683d = typedArrayObtainStyledAttributes.getInt(index, this.f6683d);
            } else if (index == androidx.constraintlayout.widget.f.za) {
                this.f6687h = typedArrayObtainStyledAttributes.getInt(index, this.f6687h);
            } else if (index == androidx.constraintlayout.widget.f.Ia) {
                this.f6688i = typedArrayObtainStyledAttributes.getInt(index, this.f6688i);
            } else if (index == androidx.constraintlayout.widget.f.Ja) {
                this.f6684e = typedArrayObtainStyledAttributes.getInt(index, this.f6684e);
            } else if (index == androidx.constraintlayout.widget.f.Ca) {
                int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f6693n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f6691l = -2;
                    }
                } else if (i7 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f6692m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f6691l = -1;
                    } else {
                        this.f6693n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f6691l = -2;
                    }
                } else {
                    this.f6691l = typedArrayObtainStyledAttributes.getInteger(index, this.f6691l);
                }
            } else if (index == androidx.constraintlayout.widget.f.Ga) {
                this.f6695p = typedArrayObtainStyledAttributes.getResourceId(index, this.f6695p);
            } else if (index == androidx.constraintlayout.widget.f.ya) {
                this.f6696q = typedArrayObtainStyledAttributes.getResourceId(index, this.f6696q);
            } else if (index == androidx.constraintlayout.widget.f.Ba) {
                this.f6697r = typedArrayObtainStyledAttributes.getResourceId(index, this.f6697r);
            } else if (index == androidx.constraintlayout.widget.f.Aa) {
                this.f6698s = typedArrayObtainStyledAttributes.getResourceId(index, this.f6698s);
            } else if (index == androidx.constraintlayout.widget.f.xa) {
                this.f6700u = typedArrayObtainStyledAttributes.getResourceId(index, this.f6700u);
            } else if (index == androidx.constraintlayout.widget.f.wa) {
                this.f6699t = typedArrayObtainStyledAttributes.getInteger(index, this.f6699t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m(p.b bVar, View view) {
        int i6 = this.f6687h;
        if (i6 != -1) {
            bVar.E(i6);
        }
        bVar.G(this.f6683d);
        bVar.F(this.f6691l, this.f6692m, this.f6693n);
        int id = view.getId();
        g gVar = this.f6685f;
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
        this.f6685f.a(mVar);
        mVar.F(motionLayout.getWidth(), motionLayout.getHeight(), this.f6687h, System.nanoTime());
        new b(tVar, mVar, this.f6687h, this.f6688i, this.f6681b, f(motionLayout.getContext()), this.f6695p, this.f6696q);
    }

    void c(t tVar, MotionLayout motionLayout, int i6, androidx.constraintlayout.widget.c cVar, final View... viewArr) {
        if (this.f6682c) {
            return;
        }
        int i7 = this.f6684e;
        if (i7 == 2) {
            b(tVar, motionLayout, viewArr[0]);
            return;
        }
        if (i7 == 1) {
            for (int i8 : motionLayout.getConstraintSetIds()) {
                if (i8 != i6) {
                    androidx.constraintlayout.widget.c cVarU = motionLayout.U(i8);
                    for (View view : viewArr) {
                        androidx.constraintlayout.widget.c.a aVarB = cVarU.B(view.getId());
                        androidx.constraintlayout.widget.c.a aVar = this.f6686g;
                        if (aVar != null) {
                            aVar.d(aVarB);
                            aVarB.f6851g.putAll(this.f6686g.f6851g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.q(cVar);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.c.a aVarB2 = cVar2.B(view2.getId());
            androidx.constraintlayout.widget.c.a aVar2 = this.f6686g;
            if (aVar2 != null) {
                aVar2.d(aVarB2);
                aVarB2.f6851g.putAll(this.f6686g.f6851g);
            }
        }
        motionLayout.q0(i6, cVar2);
        motionLayout.q0(androidx.constraintlayout.widget.e.f6945b, cVar);
        motionLayout.setState(androidx.constraintlayout.widget.e.f6945b, -1, -1);
        p.b bVar = new p.b(-1, motionLayout.f6341a, androidx.constraintlayout.widget.e.f6945b, i6);
        for (View view3 : viewArr) {
            m(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.k0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f6678a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i6 = this.f6697r;
        boolean z6 = i6 == -1 || view.getTag(i6) != null;
        int i7 = this.f6698s;
        return z6 && (i7 == -1 || view.getTag(i7) == null);
    }

    int e() {
        return this.f6680a;
    }

    Interpolator f(Context context) {
        int i6 = this.f6691l;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f6693n);
        }
        if (i6 == -1) {
            return new a(this, y3.c.c(this.f6692m));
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
        return this.f6699t;
    }

    public int h() {
        return this.f6700u;
    }

    public int i() {
        return this.f6681b;
    }

    boolean j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f6689j == -1 && this.f6690k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f6689j) {
            return true;
        }
        return this.f6690k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f6747c0) != null && str.matches(this.f6690k);
    }

    boolean l(int i6) {
        int i7 = this.f6681b;
        if (i7 == 1) {
            return i6 == 0;
        }
        if (i7 == 2) {
            return i6 == 1;
        }
        return i7 == 3 && i6 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f6694o, this.f6680a) + ")";
    }
}
