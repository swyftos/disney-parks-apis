package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f6609a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MotionEvent f6622n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MotionLayout.h f6625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final t f6627s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f6628t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    float f6629u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.h f6610b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f6611c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6612d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<b> f6613e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f6614f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<b> f6615g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArray<androidx.constraintlayout.widget.c> f6616h = new SparseArray<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, Integer> f6617i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseIntArray f6618j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6619k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6620l = 400;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6621m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6623o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6624p = false;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y3.c f6630a;

        a(p pVar, y3.c cVar) {
            this.f6630a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6630a.a(f6);
        }
    }

    p(Context context, MotionLayout motionLayout, int i6) {
        this.f6609a = motionLayout;
        this.f6627s = new t(motionLayout);
        J(context, i6);
        this.f6616h.put(androidx.constraintlayout.widget.e.f6944a, new androidx.constraintlayout.widget.c());
        this.f6617i.put("motion_base", Integer.valueOf(androidx.constraintlayout.widget.e.f6944a));
    }

    private boolean H(int i6) {
        int i7 = this.f6618j.get(i6);
        int size = this.f6618j.size();
        while (i7 > 0) {
            if (i7 == i6) {
                return true;
            }
            int i8 = size - 1;
            if (size < 0) {
                return true;
            }
            i7 = this.f6618j.get(i7);
            size = i8;
        }
        return false;
    }

    private boolean I() {
        return this.f6625q != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void J(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            b bVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.f6619k) {
                        System.out.println("parsing = " + name);
                    }
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                K(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                g gVar = new g(context, xml);
                                if (bVar != null) {
                                    bVar.f6641k.add(gVar);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                M(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                this.f6627s.a(new s(context, xml));
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList<b> arrayList = this.f6613e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f6611c == null && !bVar.f6632b) {
                                    this.f6611c = bVar;
                                    if (bVar.f6642l != null) {
                                        this.f6611c.f6642l.x(this.f6626r);
                                    }
                                }
                                if (bVar.f6632b) {
                                    if (bVar.f6633c == -1) {
                                        this.f6614f = bVar;
                                    } else {
                                        this.f6615g.add(bVar);
                                    }
                                    this.f6613e.remove(bVar);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && bVar != null) {
                                bVar.u(context, xml);
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (bVar == null) {
                                    context.getResources().getResourceEntryName(i6);
                                    xml.getLineNumber();
                                }
                                if (bVar != null) {
                                    bVar.f6642l = new q(context, this.f6609a, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                N(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.f6610b = new androidx.constraintlayout.widget.h(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                M(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    private int K(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.W(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iQ = -1;
        int iQ2 = -1;
        for (int i6 = 0; i6 < attributeCount; i6++) {
            String attributeName = xmlPullParser.getAttributeName(i6);
            String attributeValue = xmlPullParser.getAttributeValue(i6);
            if (this.f6619k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iQ2 = q(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        cVar.f6841d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                cVar.f6841d = 4;
                                break;
                            case "left":
                                cVar.f6841d = 2;
                                break;
                            case "none":
                                cVar.f6841d = 0;
                                break;
                            case "right":
                                cVar.f6841d = 1;
                                break;
                            case "x_right":
                                cVar.f6841d = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iQ = q(context, attributeValue);
                    this.f6617i.put(Z(attributeValue), Integer.valueOf(iQ));
                    cVar.f6839b = androidx.constraintlayout.motion.widget.a.c(context, iQ);
                    break;
            }
        }
        if (iQ != -1) {
            if (this.f6609a.f6378x != 0) {
                cVar.X(true);
            }
            cVar.J(context, xmlPullParser);
            if (iQ2 != -1) {
                this.f6618j.put(iQ, iQ2);
            }
            this.f6616h.put(iQ, cVar);
        }
        return iQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int L(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return K(context, xml);
                }
            }
            return -1;
        } catch (IOException e7) {
            e7.printStackTrace();
            return -1;
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
            return -1;
        }
    }

    private void M(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.Ka);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.La) {
                L(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void N(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.Q8);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.R8) {
                int i7 = typedArrayObtainStyledAttributes.getInt(index, this.f6620l);
                this.f6620l = i7;
                if (i7 < 8) {
                    this.f6620l = 8;
                }
            } else if (index == androidx.constraintlayout.widget.f.S8) {
                this.f6621m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void R(int i6, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.c cVar = this.f6616h.get(i6);
        cVar.f6840c = cVar.f6839b;
        int i7 = this.f6618j.get(i6);
        if (i7 > 0) {
            R(i7, motionLayout);
            androidx.constraintlayout.widget.c cVar2 = this.f6616h.get(i7);
            if (cVar2 == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f6609a.getContext(), i7);
                return;
            }
            cVar.f6840c += "/" + cVar2.f6840c;
            cVar.R(cVar2);
        } else {
            cVar.f6840c += "  layout";
            cVar.Q(motionLayout);
        }
        cVar.h(cVar);
    }

    public static String Z(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    private int q(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f6619k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    private int x(int i6) {
        int iC;
        androidx.constraintlayout.widget.h hVar = this.f6610b;
        return (hVar == null || (iC = hVar.c(i6, -1, -1)) == -1) ? i6 : iC;
    }

    float A() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.m();
    }

    float B() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.n();
    }

    float C() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.o();
    }

    public float D() {
        b bVar = this.f6611c;
        if (bVar != null) {
            return bVar.f6639i;
        }
        return 0.0f;
    }

    int E() {
        b bVar = this.f6611c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f6634d;
    }

    public b F(int i6) {
        for (b bVar : this.f6613e) {
            if (bVar.f6631a == i6) {
                return bVar;
            }
        }
        return null;
    }

    public List<b> G(int i6) {
        int iX = x(i6);
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f6613e) {
            if (bVar.f6634d == iX || bVar.f6633c == iX) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    void O(float f6, float f7) {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return;
        }
        this.f6611c.f6642l.u(f6, f7);
    }

    void P(float f6, float f7) {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return;
        }
        this.f6611c.f6642l.v(f6, f7);
    }

    void Q(MotionEvent motionEvent, int i6, MotionLayout motionLayout) {
        MotionLayout.h hVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f6625q == null) {
            this.f6625q = this.f6609a.a0();
        }
        this.f6625q.b(motionEvent);
        if (i6 != -1) {
            int action = motionEvent.getAction();
            boolean z6 = false;
            if (action == 0) {
                this.f6628t = motionEvent.getRawX();
                this.f6629u = motionEvent.getRawY();
                this.f6622n = motionEvent;
                this.f6623o = false;
                if (this.f6611c.f6642l != null) {
                    RectF rectFF = this.f6611c.f6642l.f(this.f6609a, rectF);
                    if (rectFF != null && !rectFF.contains(this.f6622n.getX(), this.f6622n.getY())) {
                        this.f6622n = null;
                        this.f6623o = true;
                        return;
                    }
                    RectF rectFP = this.f6611c.f6642l.p(this.f6609a, rectF);
                    if (rectFP == null || rectFP.contains(this.f6622n.getX(), this.f6622n.getY())) {
                        this.f6624p = false;
                    } else {
                        this.f6624p = true;
                    }
                    this.f6611c.f6642l.w(this.f6628t, this.f6629u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f6623o) {
                float rawY = motionEvent.getRawY() - this.f6629u;
                float rawX = motionEvent.getRawX() - this.f6628t;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f6622n) == null) {
                    return;
                }
                b bVarH = h(i6, rawX, rawY, motionEvent2);
                if (bVarH != null) {
                    motionLayout.setTransition(bVarH);
                    RectF rectFP2 = this.f6611c.f6642l.p(this.f6609a, rectF);
                    if (rectFP2 != null && !rectFP2.contains(this.f6622n.getX(), this.f6622n.getY())) {
                        z6 = true;
                    }
                    this.f6624p = z6;
                    this.f6611c.f6642l.y(this.f6628t, this.f6629u);
                }
            }
        }
        if (this.f6623o) {
            return;
        }
        b bVar = this.f6611c;
        if (bVar != null && bVar.f6642l != null && !this.f6624p) {
            this.f6611c.f6642l.s(motionEvent, this.f6625q, i6, this);
        }
        this.f6628t = motionEvent.getRawX();
        this.f6629u = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (hVar = this.f6625q) == null) {
            return;
        }
        hVar.a();
        this.f6625q = null;
        int i7 = motionLayout.f6351f;
        if (i7 != -1) {
            g(motionLayout, i7);
        }
    }

    void S(MotionLayout motionLayout) {
        for (int i6 = 0; i6 < this.f6616h.size(); i6++) {
            int iKeyAt = this.f6616h.keyAt(i6);
            if (H(iKeyAt)) {
                return;
            }
            R(iKeyAt, motionLayout);
        }
    }

    public void T(int i6, androidx.constraintlayout.widget.c cVar) {
        this.f6616h.put(i6, cVar);
    }

    public void U(int i6) {
        b bVar = this.f6611c;
        if (bVar != null) {
            bVar.E(i6);
        } else {
            this.f6620l = i6;
        }
    }

    public void V(boolean z6) {
        this.f6626r = z6;
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return;
        }
        this.f6611c.f6642l.x(this.f6626r);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    void W(int i6, int i7) {
        int iC;
        int iC2;
        b bVar;
        Iterator<b> it;
        b bVar2;
        b bVar3;
        b next;
        androidx.constraintlayout.widget.h hVar = this.f6610b;
        if (hVar != null) {
            iC = hVar.c(i6, -1, -1);
            if (iC == -1) {
                iC = i6;
            }
            iC2 = this.f6610b.c(i7, -1, -1);
            if (iC2 == -1) {
            }
            bVar = this.f6611c;
            if (bVar == null && bVar.f6633c == i7 && this.f6611c.f6634d == i6) {
                return;
            }
            it = this.f6613e.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar2 = this.f6614f;
                    for (b bVar4 : this.f6615g) {
                        if (bVar4.f6633c == i7) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f6634d = iC;
                    bVar3.f6633c = iC2;
                    if (iC != -1) {
                        this.f6613e.add(bVar3);
                    }
                    this.f6611c = bVar3;
                    return;
                }
                next = it.next();
                if ((next.f6633c != iC2 && next.f6634d == iC) || (next.f6633c == i7 && next.f6634d == i6)) {
                    break;
                }
            }
            this.f6611c = next;
            if (next != null || next.f6642l == null) {
            }
            this.f6611c.f6642l.x(this.f6626r);
            return;
        }
        iC = i6;
        iC2 = i7;
        bVar = this.f6611c;
        if (bVar == null) {
        }
        it = this.f6613e.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar2 = this.f6614f;
                while (r3.hasNext()) {
                    if (bVar4.f6633c == i7) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f6634d = iC;
                bVar3.f6633c = iC2;
                if (iC != -1) {
                    this.f6613e.add(bVar3);
                }
                this.f6611c = bVar3;
                return;
            }
            next = it.next();
            if (next.f6633c != iC2) {
            }
        }
        this.f6611c = next;
        if (next != null) {
        }
    }

    public void X(b bVar) {
        this.f6611c = bVar;
        if (bVar == null || bVar.f6642l == null) {
            return;
        }
        this.f6611c.f6642l.x(this.f6626r);
    }

    void Y() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return;
        }
        this.f6611c.f6642l.z();
    }

    boolean a0() {
        Iterator<b> it = this.f6613e.iterator();
        while (it.hasNext()) {
            if (it.next().f6642l != null) {
                return true;
            }
        }
        b bVar = this.f6611c;
        return (bVar == null || bVar.f6642l == null) ? false : true;
    }

    public void b0(int i6, View... viewArr) {
        this.f6627s.h(i6, viewArr);
    }

    public void f(MotionLayout motionLayout, int i6) {
        for (b bVar : this.f6613e) {
            if (bVar.f6643m.size() > 0) {
                Iterator it = bVar.f6643m.iterator();
                while (it.hasNext()) {
                    ((b.a) it.next()).c(motionLayout);
                }
            }
        }
        for (b bVar2 : this.f6615g) {
            if (bVar2.f6643m.size() > 0) {
                Iterator it2 = bVar2.f6643m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).c(motionLayout);
                }
            }
        }
        for (b bVar3 : this.f6613e) {
            if (bVar3.f6643m.size() > 0) {
                Iterator it3 = bVar3.f6643m.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).a(motionLayout, i6, bVar3);
                }
            }
        }
        for (b bVar4 : this.f6615g) {
            if (bVar4.f6643m.size() > 0) {
                Iterator it4 = bVar4.f6643m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).a(motionLayout, i6, bVar4);
                }
            }
        }
    }

    boolean g(MotionLayout motionLayout, int i6) {
        b bVar;
        if (I() || this.f6612d) {
            return false;
        }
        for (b bVar2 : this.f6613e) {
            if (bVar2.f6644n != 0 && ((bVar = this.f6611c) != bVar2 || !bVar.D(2))) {
                if (i6 == bVar2.f6634d && (bVar2.f6644n == 4 || bVar2.f6644n == 2)) {
                    MotionLayout.l lVar = MotionLayout.l.FINISHED;
                    motionLayout.setState(lVar);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f6644n == 4) {
                        motionLayout.j0();
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.O(true);
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                        motionLayout.setState(lVar);
                        motionLayout.b0();
                    }
                    return true;
                }
                if (i6 == bVar2.f6633c && (bVar2.f6644n == 3 || bVar2.f6644n == 1)) {
                    MotionLayout.l lVar2 = MotionLayout.l.FINISHED;
                    motionLayout.setState(lVar2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f6644n == 3) {
                        motionLayout.l0();
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.O(true);
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                        motionLayout.setState(lVar2);
                        motionLayout.b0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b h(int i6, float f6, float f7, MotionEvent motionEvent) {
        if (i6 == -1) {
            return this.f6611c;
        }
        List<b> listG = G(i6);
        RectF rectF = new RectF();
        float f8 = 0.0f;
        b bVar = null;
        for (b bVar2 : listG) {
            if (!bVar2.f6645o && bVar2.f6642l != null) {
                bVar2.f6642l.x(this.f6626r);
                RectF rectFP = bVar2.f6642l.p(this.f6609a, rectF);
                if (rectFP == null || motionEvent == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFF = bVar2.f6642l.f(this.f6609a, rectF);
                    if (rectFF == null || motionEvent == null || rectFF.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fA = bVar2.f6642l.a(f6, f7);
                        if (bVar2.f6642l.f6663l && motionEvent != null) {
                            float x6 = motionEvent.getX() - bVar2.f6642l.f6660i;
                            float y6 = motionEvent.getY() - bVar2.f6642l.f6661j;
                            fA = ((float) (Math.atan2(f7 + y6, f6 + x6) - Math.atan2(x6, y6))) * 10.0f;
                        }
                        float f9 = fA * (bVar2.f6633c == i6 ? -1.0f : 1.1f);
                        if (f9 > f8) {
                            bVar = bVar2;
                            f8 = f9;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public int i() {
        b bVar = this.f6611c;
        if (bVar != null) {
            return bVar.f6646p;
        }
        return -1;
    }

    int j() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0;
        }
        return this.f6611c.f6642l.d();
    }

    androidx.constraintlayout.widget.c k(int i6) {
        return l(i6, -1, -1);
    }

    androidx.constraintlayout.widget.c l(int i6, int i7, int i8) {
        int iC;
        if (this.f6619k) {
            System.out.println("id " + i6);
            System.out.println("size " + this.f6616h.size());
        }
        androidx.constraintlayout.widget.h hVar = this.f6610b;
        if (hVar != null && (iC = hVar.c(i6, i7, i8)) != -1) {
            i6 = iC;
        }
        if (this.f6616h.get(i6) != null) {
            return this.f6616h.get(i6);
        }
        androidx.constraintlayout.motion.widget.a.c(this.f6609a.getContext(), i6);
        SparseArray<androidx.constraintlayout.widget.c> sparseArray = this.f6616h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] m() {
        int size = this.f6616h.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = this.f6616h.keyAt(i6);
        }
        return iArr;
    }

    public ArrayList<b> n() {
        return this.f6613e;
    }

    public int o() {
        b bVar = this.f6611c;
        return bVar != null ? bVar.f6638h : this.f6620l;
    }

    int p() {
        b bVar = this.f6611c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f6633c;
    }

    public Interpolator r() {
        int i6 = this.f6611c.f6635e;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(this.f6609a.getContext(), this.f6611c.f6637g);
        }
        if (i6 == -1) {
            return new a(this, y3.c.c(this.f6611c.f6636f));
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

    public void s(m mVar) {
        b bVar = this.f6611c;
        if (bVar != null) {
            Iterator it = bVar.f6641k.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(mVar);
            }
        } else {
            b bVar2 = this.f6614f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f6641k.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).b(mVar);
                }
            }
        }
    }

    float t() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.g();
    }

    float u() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.h();
    }

    boolean v() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return false;
        }
        return this.f6611c.f6642l.i();
    }

    float w(float f6, float f7) {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.j(f6, f7);
    }

    int y() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0;
        }
        return this.f6611c.f6642l.k();
    }

    float z() {
        b bVar = this.f6611c;
        if (bVar == null || bVar.f6642l == null) {
            return 0.0f;
        }
        return this.f6611c.f6642l.l();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f6636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f6637g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f6638h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f6639i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final p f6640j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<g> f6641k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private q f6642l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ArrayList<a> f6643m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f6644n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f6645o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f6646p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6647q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6648r;

        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f6649a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6650b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6651c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f6650b = -1;
                this.f6651c = 17;
                this.f6649a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.U8);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i6 = 0; i6 < indexCount; i6++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i6);
                    if (index == androidx.constraintlayout.widget.f.W8) {
                        this.f6650b = typedArrayObtainStyledAttributes.getResourceId(index, this.f6650b);
                    } else if (index == androidx.constraintlayout.widget.f.V8) {
                        this.f6651c = typedArrayObtainStyledAttributes.getInt(index, this.f6651c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void a(MotionLayout motionLayout, int i6, b bVar) {
                boolean z6;
                View viewFindViewById;
                int i7 = this.f6650b;
                View view = motionLayout;
                if (i7 != -1) {
                    viewFindViewById = motionLayout.findViewById(i7);
                }
                if (view == null) {
                    view = viewFindViewById;
                    return;
                }
                int i8 = bVar.f6634d;
                int i9 = bVar.f6633c;
                if (i8 == -1) {
                    view = viewFindViewById;
                    view.setOnClickListener(this);
                    return;
                }
                int i10 = this.f6651c;
                boolean z7 = false;
                if ((i10 & 1) == 0 || i6 != i8) {
                    view = viewFindViewById;
                    z6 = false;
                } else {
                    z6 = true;
                }
                boolean z8 = ((i10 & 1) != 0 && i6 == i8) | z6 | ((i10 & 256) != 0 && i6 == i8) | ((i10 & 16) != 0 && i6 == i9);
                if ((i10 & 4096) != 0 && i6 == i9) {
                    z7 = true;
                }
                if (z8 || z7) {
                    view.setOnClickListener(this);
                }
            }

            boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f6649a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i6 = bVar2.f6633c;
                int i7 = this.f6649a.f6634d;
                if (i7 == -1) {
                    return motionLayout.f6351f != i6;
                }
                int i8 = motionLayout.f6351f;
                return i8 == i7 || i8 == i6;
            }

            public void c(MotionLayout motionLayout) {
                View viewFindViewById;
                int i6 = this.f6650b;
                if (i6 == -1 || (viewFindViewById = motionLayout.findViewById(i6)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f6649a.f6640j.f6609a;
                if (motionLayout.Z()) {
                    if (this.f6649a.f6634d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m0(this.f6649a.f6633c);
                            return;
                        }
                        b bVar = new b(this.f6649a.f6640j, this.f6649a);
                        bVar.f6634d = currentState;
                        bVar.f6633c = this.f6649a.f6633c;
                        motionLayout.setTransition(bVar);
                        motionLayout.j0();
                        return;
                    }
                    b bVar2 = this.f6649a.f6640j.f6611c;
                    int i6 = this.f6651c;
                    boolean z6 = false;
                    boolean z7 = ((i6 & 1) == 0 && (i6 & 256) == 0) ? false : true;
                    boolean z8 = ((i6 & 16) == 0 && (i6 & 4096) == 0) ? false : true;
                    if (z7 && z8) {
                        b bVar3 = this.f6649a.f6640j.f6611c;
                        b bVar4 = this.f6649a;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z8 = false;
                            z6 = z7;
                        }
                    } else {
                        z6 = z7;
                    }
                    if (b(bVar2, motionLayout)) {
                        if (z6 && (this.f6651c & 1) != 0) {
                            motionLayout.setTransition(this.f6649a);
                            motionLayout.j0();
                            return;
                        }
                        if (z8 && (this.f6651c & 16) != 0) {
                            motionLayout.setTransition(this.f6649a);
                            motionLayout.l0();
                        } else if (z6 && (this.f6651c & 256) != 0) {
                            motionLayout.setTransition(this.f6649a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z8 || (this.f6651c & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f6649a);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        b(p pVar, b bVar) {
            this.f6631a = -1;
            this.f6632b = false;
            this.f6633c = -1;
            this.f6634d = -1;
            this.f6635e = 0;
            this.f6636f = null;
            this.f6637g = -1;
            this.f6638h = 400;
            this.f6639i = 0.0f;
            this.f6641k = new ArrayList<>();
            this.f6642l = null;
            this.f6643m = new ArrayList<>();
            this.f6644n = 0;
            this.f6645o = false;
            this.f6646p = -1;
            this.f6647q = 0;
            this.f6648r = 0;
            this.f6640j = pVar;
            this.f6638h = pVar.f6620l;
            if (bVar != null) {
                this.f6646p = bVar.f6646p;
                this.f6635e = bVar.f6635e;
                this.f6636f = bVar.f6636f;
                this.f6637g = bVar.f6637g;
                this.f6638h = bVar.f6638h;
                this.f6641k = bVar.f6641k;
                this.f6639i = bVar.f6639i;
                this.f6647q = bVar.f6647q;
            }
        }

        private void v(p pVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                if (index == androidx.constraintlayout.widget.f.ca) {
                    this.f6633c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6633c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        cVar.I(context, this.f6633c);
                        pVar.f6616h.append(this.f6633c, cVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f6633c = pVar.L(context, this.f6633c);
                    }
                } else if (index == androidx.constraintlayout.widget.f.da) {
                    this.f6634d = typedArray.getResourceId(index, this.f6634d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f6634d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        cVar2.I(context, this.f6634d);
                        pVar.f6616h.append(this.f6634d, cVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f6634d = pVar.L(context, this.f6634d);
                    }
                } else if (index == androidx.constraintlayout.widget.f.ga) {
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f6637g = resourceId;
                        if (resourceId != -1) {
                            this.f6635e = -2;
                        }
                    } else if (i7 == 3) {
                        String string = typedArray.getString(index);
                        this.f6636f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f6637g = typedArray.getResourceId(index, -1);
                                this.f6635e = -2;
                            } else {
                                this.f6635e = -1;
                            }
                        }
                    } else {
                        this.f6635e = typedArray.getInteger(index, this.f6635e);
                    }
                } else if (index == androidx.constraintlayout.widget.f.ea) {
                    int i8 = typedArray.getInt(index, this.f6638h);
                    this.f6638h = i8;
                    if (i8 < 8) {
                        this.f6638h = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.f.ia) {
                    this.f6639i = typedArray.getFloat(index, this.f6639i);
                } else if (index == androidx.constraintlayout.widget.f.ba) {
                    this.f6644n = typedArray.getInteger(index, this.f6644n);
                } else if (index == androidx.constraintlayout.widget.f.aa) {
                    this.f6631a = typedArray.getResourceId(index, this.f6631a);
                } else if (index == androidx.constraintlayout.widget.f.ja) {
                    this.f6645o = typedArray.getBoolean(index, this.f6645o);
                } else if (index == androidx.constraintlayout.widget.f.ha) {
                    this.f6646p = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.f.fa) {
                    this.f6647q = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.f.ka) {
                    this.f6648r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f6634d == -1) {
                this.f6632b = true;
            }
        }

        private void w(p pVar, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.Z9);
            v(pVar, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f6634d;
        }

        public q B() {
            return this.f6642l;
        }

        public boolean C() {
            return !this.f6645o;
        }

        public boolean D(int i6) {
            return (this.f6648r & i6) != 0;
        }

        public void E(int i6) {
            this.f6638h = Math.max(i6, 8);
        }

        public void F(int i6, String str, int i7) {
            this.f6635e = i6;
            this.f6636f = str;
            this.f6637g = i7;
        }

        public void G(int i6) {
            this.f6646p = i6;
        }

        public void t(g gVar) {
            this.f6641k.add(gVar);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.f6643m.add(new a(context, this, xmlPullParser));
        }

        public int x() {
            return this.f6644n;
        }

        public int y() {
            return this.f6633c;
        }

        public int z() {
            return this.f6647q;
        }

        public b(int i6, p pVar, int i7, int i8) {
            this.f6631a = -1;
            this.f6632b = false;
            this.f6633c = -1;
            this.f6634d = -1;
            this.f6635e = 0;
            this.f6636f = null;
            this.f6637g = -1;
            this.f6638h = 400;
            this.f6639i = 0.0f;
            this.f6641k = new ArrayList<>();
            this.f6642l = null;
            this.f6643m = new ArrayList<>();
            this.f6644n = 0;
            this.f6645o = false;
            this.f6646p = -1;
            this.f6647q = 0;
            this.f6648r = 0;
            this.f6631a = i6;
            this.f6640j = pVar;
            this.f6634d = i7;
            this.f6633c = i8;
            this.f6638h = pVar.f6620l;
            this.f6647q = pVar.f6621m;
        }

        b(p pVar, Context context, XmlPullParser xmlPullParser) {
            this.f6631a = -1;
            this.f6632b = false;
            this.f6633c = -1;
            this.f6634d = -1;
            this.f6635e = 0;
            this.f6636f = null;
            this.f6637g = -1;
            this.f6638h = 400;
            this.f6639i = 0.0f;
            this.f6641k = new ArrayList<>();
            this.f6642l = null;
            this.f6643m = new ArrayList<>();
            this.f6644n = 0;
            this.f6645o = false;
            this.f6646p = -1;
            this.f6647q = 0;
            this.f6648r = 0;
            this.f6638h = pVar.f6620l;
            this.f6647q = pVar.f6621m;
            this.f6640j = pVar;
            w(pVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
