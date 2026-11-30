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
import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f6689a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MotionEvent f6702n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MotionLayout.h f6705q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final t f6707s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f6708t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    float f6709u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.h f6690b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f6691c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6692d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<b> f6693e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f6694f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<b> f6695g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArray<androidx.constraintlayout.widget.c> f6696h = new SparseArray<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, Integer> f6697i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseIntArray f6698j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6699k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6700l = 400;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6701m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6703o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6704p = false;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c4.c f6710a;

        a(p pVar, c4.c cVar) {
            this.f6710a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6710a.a(f6);
        }
    }

    p(Context context, MotionLayout motionLayout, int i6) {
        this.f6689a = motionLayout;
        this.f6707s = new t(motionLayout);
        J(context, i6);
        this.f6696h.put(androidx.constraintlayout.widget.e.f7049a, new androidx.constraintlayout.widget.c());
        this.f6697i.put("motion_base", Integer.valueOf(androidx.constraintlayout.widget.e.f7049a));
    }

    private boolean H(int i6) {
        int i7 = this.f6698j.get(i6);
        int size = this.f6698j.size();
        while (i7 > 0) {
            if (i7 == i6) {
                return true;
            }
            int i8 = size - 1;
            if (size < 0) {
                return true;
            }
            i7 = this.f6698j.get(i7);
            size = i8;
        }
        return false;
    }

    private boolean I() {
        return this.f6705q != null;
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
                    if (this.f6699k) {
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
                                    bVar.f6721k.add(gVar);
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
                                this.f6707s.a(new s(context, xml));
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList<b> arrayList = this.f6693e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f6691c == null && !bVar.f6712b) {
                                    this.f6691c = bVar;
                                    if (bVar.f6722l != null) {
                                        this.f6691c.f6722l.x(this.f6706r);
                                    }
                                }
                                if (bVar.f6712b) {
                                    if (bVar.f6713c == -1) {
                                        this.f6694f = bVar;
                                    } else {
                                        this.f6695g.add(bVar);
                                    }
                                    this.f6693e.remove(bVar);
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
                                    bVar.f6722l = new q(context, this.f6689a, xml);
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
                                this.f6690b = new androidx.constraintlayout.widget.h(context, xml);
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
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    private int K(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.X(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iQ = -1;
        int iQ2 = -1;
        for (int i6 = 0; i6 < attributeCount; i6++) {
            String attributeName = xmlPullParser.getAttributeName(i6);
            String attributeValue = xmlPullParser.getAttributeValue(i6);
            if (this.f6699k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iQ2 = q(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        cVar.f6946d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                cVar.f6946d = 4;
                                break;
                            case "left":
                                cVar.f6946d = 2;
                                break;
                            case "none":
                                cVar.f6946d = 0;
                                break;
                            case "right":
                                cVar.f6946d = 1;
                                break;
                            case "x_right":
                                cVar.f6946d = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iQ = q(context, attributeValue);
                    this.f6697i.put(Z(attributeValue), Integer.valueOf(iQ));
                    cVar.f6944b = androidx.constraintlayout.motion.widget.a.c(context, iQ);
                    break;
            }
        }
        if (iQ != -1) {
            if (this.f6689a.f6455x != 0) {
                cVar.b0(true);
            }
            cVar.J(context, xmlPullParser);
            if (iQ2 != -1) {
                this.f6698j.put(iQ, iQ2);
            }
            this.f6696h.put(iQ, cVar);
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
        } catch (IOException e6) {
            e6.printStackTrace();
            return -1;
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    private void M(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.Xa);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.Ya) {
                L(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void N(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.d9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.e9) {
                int i7 = typedArrayObtainStyledAttributes.getInt(index, this.f6700l);
                this.f6700l = i7;
                if (i7 < 8) {
                    this.f6700l = 8;
                }
            } else if (index == androidx.constraintlayout.widget.f.f9) {
                this.f6701m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void R(int i6, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.c cVar = this.f6696h.get(i6);
        cVar.f6945c = cVar.f6944b;
        int i7 = this.f6698j.get(i6);
        if (i7 > 0) {
            R(i7, motionLayout);
            androidx.constraintlayout.widget.c cVar2 = this.f6696h.get(i7);
            if (cVar2 == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f6689a.getContext(), i7);
                return;
            }
            cVar.f6945c += "/" + cVar2.f6945c;
            cVar.R(cVar2);
        } else {
            cVar.f6945c += "  layout";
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
            if (this.f6699k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    private int x(int i6) {
        int iC;
        androidx.constraintlayout.widget.h hVar = this.f6690b;
        return (hVar == null || (iC = hVar.c(i6, -1, -1)) == -1) ? i6 : iC;
    }

    float A() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.m();
    }

    float B() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.n();
    }

    float C() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.o();
    }

    public float D() {
        b bVar = this.f6691c;
        if (bVar != null) {
            return bVar.f6719i;
        }
        return 0.0f;
    }

    int E() {
        b bVar = this.f6691c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f6714d;
    }

    public b F(int i6) {
        for (b bVar : this.f6693e) {
            if (bVar.f6711a == i6) {
                return bVar;
            }
        }
        return null;
    }

    public List<b> G(int i6) {
        int iX = x(i6);
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f6693e) {
            if (bVar.f6714d == iX || bVar.f6713c == iX) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    void O(float f6, float f7) {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return;
        }
        this.f6691c.f6722l.u(f6, f7);
    }

    void P(float f6, float f7) {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return;
        }
        this.f6691c.f6722l.v(f6, f7);
    }

    void Q(MotionEvent motionEvent, int i6, MotionLayout motionLayout) {
        MotionLayout.h hVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f6705q == null) {
            this.f6705q = this.f6689a.U();
        }
        this.f6705q.d(motionEvent);
        if (i6 != -1) {
            int action = motionEvent.getAction();
            boolean z5 = false;
            if (action == 0) {
                this.f6708t = motionEvent.getRawX();
                this.f6709u = motionEvent.getRawY();
                this.f6702n = motionEvent;
                this.f6703o = false;
                if (this.f6691c.f6722l != null) {
                    RectF rectFF = this.f6691c.f6722l.f(this.f6689a, rectF);
                    if (rectFF != null && !rectFF.contains(this.f6702n.getX(), this.f6702n.getY())) {
                        this.f6702n = null;
                        this.f6703o = true;
                        return;
                    }
                    RectF rectFP = this.f6691c.f6722l.p(this.f6689a, rectF);
                    if (rectFP == null || rectFP.contains(this.f6702n.getX(), this.f6702n.getY())) {
                        this.f6704p = false;
                    } else {
                        this.f6704p = true;
                    }
                    this.f6691c.f6722l.w(this.f6708t, this.f6709u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f6703o) {
                float rawY = motionEvent.getRawY() - this.f6709u;
                float rawX = motionEvent.getRawX() - this.f6708t;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f6702n) == null) {
                    return;
                }
                b bVarH = h(i6, rawX, rawY, motionEvent2);
                if (bVarH != null) {
                    motionLayout.setTransition(bVarH);
                    RectF rectFP2 = this.f6691c.f6722l.p(this.f6689a, rectF);
                    if (rectFP2 != null && !rectFP2.contains(this.f6702n.getX(), this.f6702n.getY())) {
                        z5 = true;
                    }
                    this.f6704p = z5;
                    this.f6691c.f6722l.y(this.f6708t, this.f6709u);
                }
            }
        }
        if (this.f6703o) {
            return;
        }
        b bVar = this.f6691c;
        if (bVar != null && bVar.f6722l != null && !this.f6704p) {
            this.f6691c.f6722l.s(motionEvent, this.f6705q, i6, this);
        }
        this.f6708t = motionEvent.getRawX();
        this.f6709u = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (hVar = this.f6705q) == null) {
            return;
        }
        hVar.c();
        this.f6705q = null;
        int i7 = motionLayout.f6425f;
        if (i7 != -1) {
            g(motionLayout, i7);
        }
    }

    void S(MotionLayout motionLayout) {
        for (int i6 = 0; i6 < this.f6696h.size(); i6++) {
            int iKeyAt = this.f6696h.keyAt(i6);
            if (H(iKeyAt)) {
                return;
            }
            R(iKeyAt, motionLayout);
        }
    }

    public void T(int i6, androidx.constraintlayout.widget.c cVar) {
        this.f6696h.put(i6, cVar);
    }

    public void U(int i6) {
        b bVar = this.f6691c;
        if (bVar != null) {
            bVar.E(i6);
        } else {
            this.f6700l = i6;
        }
    }

    public void V(boolean z5) {
        this.f6706r = z5;
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return;
        }
        this.f6691c.f6722l.x(this.f6706r);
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
        androidx.constraintlayout.widget.h hVar = this.f6690b;
        if (hVar != null) {
            iC = hVar.c(i6, -1, -1);
            if (iC == -1) {
                iC = i6;
            }
            iC2 = this.f6690b.c(i7, -1, -1);
            if (iC2 == -1) {
            }
            bVar = this.f6691c;
            if (bVar == null && bVar.f6713c == i7 && this.f6691c.f6714d == i6) {
                return;
            }
            it = this.f6693e.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar2 = this.f6694f;
                    for (b bVar4 : this.f6695g) {
                        if (bVar4.f6713c == i7) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f6714d = iC;
                    bVar3.f6713c = iC2;
                    if (iC != -1) {
                        this.f6693e.add(bVar3);
                    }
                    this.f6691c = bVar3;
                    return;
                }
                next = it.next();
                if ((next.f6713c != iC2 && next.f6714d == iC) || (next.f6713c == i7 && next.f6714d == i6)) {
                    break;
                }
            }
            this.f6691c = next;
            if (next != null || next.f6722l == null) {
            }
            this.f6691c.f6722l.x(this.f6706r);
            return;
        }
        iC = i6;
        iC2 = i7;
        bVar = this.f6691c;
        if (bVar == null) {
        }
        it = this.f6693e.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar2 = this.f6694f;
                while (r3.hasNext()) {
                    if (bVar4.f6713c == i7) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f6714d = iC;
                bVar3.f6713c = iC2;
                if (iC != -1) {
                    this.f6693e.add(bVar3);
                }
                this.f6691c = bVar3;
                return;
            }
            next = it.next();
            if (next.f6713c != iC2) {
            }
        }
        this.f6691c = next;
        if (next != null) {
        }
    }

    public void X(b bVar) {
        this.f6691c = bVar;
        if (bVar == null || bVar.f6722l == null) {
            return;
        }
        this.f6691c.f6722l.x(this.f6706r);
    }

    void Y() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return;
        }
        this.f6691c.f6722l.z();
    }

    boolean a0() {
        Iterator<b> it = this.f6693e.iterator();
        while (it.hasNext()) {
            if (it.next().f6722l != null) {
                return true;
            }
        }
        b bVar = this.f6691c;
        return (bVar == null || bVar.f6722l == null) ? false : true;
    }

    public void b0(int i6, View... viewArr) {
        this.f6707s.h(i6, viewArr);
    }

    public void f(MotionLayout motionLayout, int i6) {
        for (b bVar : this.f6693e) {
            if (bVar.f6723m.size() > 0) {
                Iterator it = bVar.f6723m.iterator();
                while (it.hasNext()) {
                    ((b.a) it.next()).c(motionLayout);
                }
            }
        }
        for (b bVar2 : this.f6695g) {
            if (bVar2.f6723m.size() > 0) {
                Iterator it2 = bVar2.f6723m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).c(motionLayout);
                }
            }
        }
        for (b bVar3 : this.f6693e) {
            if (bVar3.f6723m.size() > 0) {
                Iterator it3 = bVar3.f6723m.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).a(motionLayout, i6, bVar3);
                }
            }
        }
        for (b bVar4 : this.f6695g) {
            if (bVar4.f6723m.size() > 0) {
                Iterator it4 = bVar4.f6723m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).a(motionLayout, i6, bVar4);
                }
            }
        }
    }

    boolean g(MotionLayout motionLayout, int i6) {
        b bVar;
        if (I() || this.f6692d) {
            return false;
        }
        for (b bVar2 : this.f6693e) {
            if (bVar2.f6724n != 0 && ((bVar = this.f6691c) != bVar2 || !bVar.D(2))) {
                if (i6 == bVar2.f6714d && (bVar2.f6724n == 4 || bVar2.f6724n == 2)) {
                    MotionLayout.l lVar = MotionLayout.l.FINISHED;
                    motionLayout.setState(lVar);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f6724n == 4) {
                        motionLayout.d0();
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.H(true);
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                        motionLayout.setState(lVar);
                        motionLayout.V();
                    }
                    return true;
                }
                if (i6 == bVar2.f6713c && (bVar2.f6724n == 3 || bVar2.f6724n == 1)) {
                    MotionLayout.l lVar2 = MotionLayout.l.FINISHED;
                    motionLayout.setState(lVar2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f6724n == 3) {
                        motionLayout.f0();
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.H(true);
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                        motionLayout.setState(lVar2);
                        motionLayout.V();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b h(int i6, float f6, float f7, MotionEvent motionEvent) {
        if (i6 == -1) {
            return this.f6691c;
        }
        List<b> listG = G(i6);
        RectF rectF = new RectF();
        float f8 = 0.0f;
        b bVar = null;
        for (b bVar2 : listG) {
            if (!bVar2.f6725o && bVar2.f6722l != null) {
                bVar2.f6722l.x(this.f6706r);
                RectF rectFP = bVar2.f6722l.p(this.f6689a, rectF);
                if (rectFP == null || motionEvent == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFF = bVar2.f6722l.f(this.f6689a, rectF);
                    if (rectFF == null || motionEvent == null || rectFF.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fA = bVar2.f6722l.a(f6, f7);
                        if (bVar2.f6722l.f6743l && motionEvent != null) {
                            float x5 = motionEvent.getX() - bVar2.f6722l.f6740i;
                            float y5 = motionEvent.getY() - bVar2.f6722l.f6741j;
                            fA = ((float) (Math.atan2(f7 + y5, f6 + x5) - Math.atan2(x5, y5))) * 10.0f;
                        }
                        float f9 = fA * (bVar2.f6713c == i6 ? -1.0f : 1.1f);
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
        b bVar = this.f6691c;
        if (bVar != null) {
            return bVar.f6726p;
        }
        return -1;
    }

    int j() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0;
        }
        return this.f6691c.f6722l.d();
    }

    androidx.constraintlayout.widget.c k(int i6) {
        return l(i6, -1, -1);
    }

    androidx.constraintlayout.widget.c l(int i6, int i7, int i8) {
        int iC;
        if (this.f6699k) {
            System.out.println("id " + i6);
            System.out.println("size " + this.f6696h.size());
        }
        androidx.constraintlayout.widget.h hVar = this.f6690b;
        if (hVar != null && (iC = hVar.c(i6, i7, i8)) != -1) {
            i6 = iC;
        }
        if (this.f6696h.get(i6) != null) {
            return this.f6696h.get(i6);
        }
        androidx.constraintlayout.motion.widget.a.c(this.f6689a.getContext(), i6);
        SparseArray<androidx.constraintlayout.widget.c> sparseArray = this.f6696h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] m() {
        int size = this.f6696h.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = this.f6696h.keyAt(i6);
        }
        return iArr;
    }

    public ArrayList<b> n() {
        return this.f6693e;
    }

    public int o() {
        b bVar = this.f6691c;
        return bVar != null ? bVar.f6718h : this.f6700l;
    }

    int p() {
        b bVar = this.f6691c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f6713c;
    }

    public Interpolator r() {
        int i6 = this.f6691c.f6715e;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(this.f6689a.getContext(), this.f6691c.f6717g);
        }
        if (i6 == -1) {
            return new a(this, c4.c.c(this.f6691c.f6716f));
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
        b bVar = this.f6691c;
        if (bVar != null) {
            Iterator it = bVar.f6721k.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(mVar);
            }
        } else {
            b bVar2 = this.f6694f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f6721k.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).b(mVar);
                }
            }
        }
    }

    float t() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.g();
    }

    float u() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.h();
    }

    boolean v() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return false;
        }
        return this.f6691c.f6722l.i();
    }

    float w(float f6, float f7) {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.j(f6, f7);
    }

    int y() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0;
        }
        return this.f6691c.f6722l.k();
    }

    float z() {
        b bVar = this.f6691c;
        if (bVar == null || bVar.f6722l == null) {
            return 0.0f;
        }
        return this.f6691c.f6722l.l();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f6716f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f6717g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f6718h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f6719i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final p f6720j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<g> f6721k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private q f6722l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ArrayList<a> f6723m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f6724n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f6725o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f6726p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6727q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6728r;

        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f6729a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6730b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6731c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f6730b = -1;
                this.f6731c = 17;
                this.f6729a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.h9);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i6 = 0; i6 < indexCount; i6++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i6);
                    if (index == androidx.constraintlayout.widget.f.j9) {
                        this.f6730b = typedArrayObtainStyledAttributes.getResourceId(index, this.f6730b);
                    } else if (index == androidx.constraintlayout.widget.f.i9) {
                        this.f6731c = typedArrayObtainStyledAttributes.getInt(index, this.f6731c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void a(MotionLayout motionLayout, int i6, b bVar) {
                boolean z5;
                View viewFindViewById;
                int i7 = this.f6730b;
                View view = motionLayout;
                if (i7 != -1) {
                    viewFindViewById = motionLayout.findViewById(i7);
                }
                if (view == null) {
                    view = viewFindViewById;
                    return;
                }
                int i8 = bVar.f6714d;
                int i9 = bVar.f6713c;
                if (i8 == -1) {
                    view = viewFindViewById;
                    view.setOnClickListener(this);
                    return;
                }
                int i10 = this.f6731c;
                boolean z6 = false;
                if ((i10 & 1) == 0 || i6 != i8) {
                    view = viewFindViewById;
                    z5 = false;
                } else {
                    z5 = true;
                }
                boolean z7 = ((i10 & 1) != 0 && i6 == i8) | z5 | ((i10 & 256) != 0 && i6 == i8) | ((i10 & 16) != 0 && i6 == i9);
                if ((i10 & NotificationCompat.FLAG_BUBBLE) != 0 && i6 == i9) {
                    z6 = true;
                }
                if (z7 || z6) {
                    view.setOnClickListener(this);
                }
            }

            boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f6729a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i6 = bVar2.f6713c;
                int i7 = this.f6729a.f6714d;
                if (i7 == -1) {
                    return motionLayout.f6425f != i6;
                }
                int i8 = motionLayout.f6425f;
                return i8 == i7 || i8 == i6;
            }

            public void c(MotionLayout motionLayout) {
                View viewFindViewById;
                int i6 = this.f6730b;
                if (i6 == -1 || (viewFindViewById = motionLayout.findViewById(i6)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f6729a.f6720j.f6689a;
                if (motionLayout.T()) {
                    if (this.f6729a.f6714d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.g0(this.f6729a.f6713c);
                            return;
                        }
                        b bVar = new b(this.f6729a.f6720j, this.f6729a);
                        bVar.f6714d = currentState;
                        bVar.f6713c = this.f6729a.f6713c;
                        motionLayout.setTransition(bVar);
                        motionLayout.d0();
                        return;
                    }
                    b bVar2 = this.f6729a.f6720j.f6691c;
                    int i6 = this.f6731c;
                    boolean z5 = false;
                    boolean z6 = ((i6 & 1) == 0 && (i6 & 256) == 0) ? false : true;
                    boolean z7 = ((i6 & 16) == 0 && (i6 & NotificationCompat.FLAG_BUBBLE) == 0) ? false : true;
                    if (z6 && z7) {
                        b bVar3 = this.f6729a.f6720j.f6691c;
                        b bVar4 = this.f6729a;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z7 = false;
                            z5 = z6;
                        }
                    } else {
                        z5 = z6;
                    }
                    if (b(bVar2, motionLayout)) {
                        if (z5 && (this.f6731c & 1) != 0) {
                            motionLayout.setTransition(this.f6729a);
                            motionLayout.d0();
                            return;
                        }
                        if (z7 && (this.f6731c & 16) != 0) {
                            motionLayout.setTransition(this.f6729a);
                            motionLayout.f0();
                        } else if (z5 && (this.f6731c & 256) != 0) {
                            motionLayout.setTransition(this.f6729a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z7 || (this.f6731c & NotificationCompat.FLAG_BUBBLE) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f6729a);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        b(p pVar, b bVar) {
            this.f6711a = -1;
            this.f6712b = false;
            this.f6713c = -1;
            this.f6714d = -1;
            this.f6715e = 0;
            this.f6716f = null;
            this.f6717g = -1;
            this.f6718h = 400;
            this.f6719i = 0.0f;
            this.f6721k = new ArrayList<>();
            this.f6722l = null;
            this.f6723m = new ArrayList<>();
            this.f6724n = 0;
            this.f6725o = false;
            this.f6726p = -1;
            this.f6727q = 0;
            this.f6728r = 0;
            this.f6720j = pVar;
            this.f6718h = pVar.f6700l;
            if (bVar != null) {
                this.f6726p = bVar.f6726p;
                this.f6715e = bVar.f6715e;
                this.f6716f = bVar.f6716f;
                this.f6717g = bVar.f6717g;
                this.f6718h = bVar.f6718h;
                this.f6721k = bVar.f6721k;
                this.f6719i = bVar.f6719i;
                this.f6727q = bVar.f6727q;
            }
        }

        private void v(p pVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                if (index == androidx.constraintlayout.widget.f.pa) {
                    this.f6713c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6713c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        cVar.I(context, this.f6713c);
                        pVar.f6696h.append(this.f6713c, cVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f6713c = pVar.L(context, this.f6713c);
                    }
                } else if (index == androidx.constraintlayout.widget.f.qa) {
                    this.f6714d = typedArray.getResourceId(index, this.f6714d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f6714d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        cVar2.I(context, this.f6714d);
                        pVar.f6696h.append(this.f6714d, cVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f6714d = pVar.L(context, this.f6714d);
                    }
                } else if (index == androidx.constraintlayout.widget.f.ta) {
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f6717g = resourceId;
                        if (resourceId != -1) {
                            this.f6715e = -2;
                        }
                    } else if (i7 == 3) {
                        String string = typedArray.getString(index);
                        this.f6716f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f6717g = typedArray.getResourceId(index, -1);
                                this.f6715e = -2;
                            } else {
                                this.f6715e = -1;
                            }
                        }
                    } else {
                        this.f6715e = typedArray.getInteger(index, this.f6715e);
                    }
                } else if (index == androidx.constraintlayout.widget.f.ra) {
                    int i8 = typedArray.getInt(index, this.f6718h);
                    this.f6718h = i8;
                    if (i8 < 8) {
                        this.f6718h = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.f.va) {
                    this.f6719i = typedArray.getFloat(index, this.f6719i);
                } else if (index == androidx.constraintlayout.widget.f.oa) {
                    this.f6724n = typedArray.getInteger(index, this.f6724n);
                } else if (index == androidx.constraintlayout.widget.f.na) {
                    this.f6711a = typedArray.getResourceId(index, this.f6711a);
                } else if (index == androidx.constraintlayout.widget.f.wa) {
                    this.f6725o = typedArray.getBoolean(index, this.f6725o);
                } else if (index == androidx.constraintlayout.widget.f.ua) {
                    this.f6726p = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.f.sa) {
                    this.f6727q = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.f.xa) {
                    this.f6728r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f6714d == -1) {
                this.f6712b = true;
            }
        }

        private void w(p pVar, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.ma);
            v(pVar, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f6714d;
        }

        public q B() {
            return this.f6722l;
        }

        public boolean C() {
            return !this.f6725o;
        }

        public boolean D(int i6) {
            return (this.f6728r & i6) != 0;
        }

        public void E(int i6) {
            this.f6718h = Math.max(i6, 8);
        }

        public void F(int i6, String str, int i7) {
            this.f6715e = i6;
            this.f6716f = str;
            this.f6717g = i7;
        }

        public void G(int i6) {
            this.f6726p = i6;
        }

        public void t(g gVar) {
            this.f6721k.add(gVar);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.f6723m.add(new a(context, this, xmlPullParser));
        }

        public int x() {
            return this.f6724n;
        }

        public int y() {
            return this.f6713c;
        }

        public int z() {
            return this.f6727q;
        }

        public b(int i6, p pVar, int i7, int i8) {
            this.f6711a = -1;
            this.f6712b = false;
            this.f6713c = -1;
            this.f6714d = -1;
            this.f6715e = 0;
            this.f6716f = null;
            this.f6717g = -1;
            this.f6718h = 400;
            this.f6719i = 0.0f;
            this.f6721k = new ArrayList<>();
            this.f6722l = null;
            this.f6723m = new ArrayList<>();
            this.f6724n = 0;
            this.f6725o = false;
            this.f6726p = -1;
            this.f6727q = 0;
            this.f6728r = 0;
            this.f6711a = i6;
            this.f6720j = pVar;
            this.f6714d = i7;
            this.f6713c = i8;
            this.f6718h = pVar.f6700l;
            this.f6727q = pVar.f6701m;
        }

        b(p pVar, Context context, XmlPullParser xmlPullParser) {
            this.f6711a = -1;
            this.f6712b = false;
            this.f6713c = -1;
            this.f6714d = -1;
            this.f6715e = 0;
            this.f6716f = null;
            this.f6717g = -1;
            this.f6718h = 400;
            this.f6719i = 0.0f;
            this.f6721k = new ArrayList<>();
            this.f6722l = null;
            this.f6723m = new ArrayList<>();
            this.f6724n = 0;
            this.f6725o = false;
            this.f6726p = -1;
            this.f6727q = 0;
            this.f6728r = 0;
            this.f6718h = pVar.f6700l;
            this.f6727q = pVar.f6701m;
            this.f6720j = pVar;
            w(pVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
