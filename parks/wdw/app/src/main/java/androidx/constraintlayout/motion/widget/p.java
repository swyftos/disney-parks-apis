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

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f6683a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MotionEvent f6696n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MotionLayout.h f6699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final t f6701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f6702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    float f6703u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.h f6684b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f6685c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6686d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<b> f6687e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f6688f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<b> f6689g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArray<androidx.constraintlayout.widget.c> f6690h = new SparseArray<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, Integer> f6691i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseIntArray f6692j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6693k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6694l = 400;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6695m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6697o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6698p = false;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c4.c f6704a;

        a(p pVar, c4.c cVar) {
            this.f6704a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6704a.a(f6);
        }
    }

    p(Context context, MotionLayout motionLayout, int i6) {
        this.f6683a = motionLayout;
        this.f6701s = new t(motionLayout);
        J(context, i6);
        this.f6690h.put(androidx.constraintlayout.widget.e.motion_base, new androidx.constraintlayout.widget.c());
        this.f6691i.put("motion_base", Integer.valueOf(androidx.constraintlayout.widget.e.motion_base));
    }

    private boolean H(int i6) {
        int i7 = this.f6692j.get(i6);
        int size = this.f6692j.size();
        while (i7 > 0) {
            if (i7 == i6) {
                return true;
            }
            int i8 = size - 1;
            if (size < 0) {
                return true;
            }
            i7 = this.f6692j.get(i7);
            size = i8;
        }
        return false;
    }

    private boolean I() {
        return this.f6699q != null;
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
                    if (this.f6693k) {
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
                                    bVar.f6715k.add(gVar);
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
                                this.f6701s.a(new s(context, xml));
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList<b> arrayList = this.f6687e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f6685c == null && !bVar.f6706b) {
                                    this.f6685c = bVar;
                                    if (bVar.f6716l != null) {
                                        this.f6685c.f6716l.x(this.f6700r);
                                    }
                                }
                                if (bVar.f6706b) {
                                    if (bVar.f6707c == -1) {
                                        this.f6688f = bVar;
                                    } else {
                                        this.f6689g.add(bVar);
                                    }
                                    this.f6687e.remove(bVar);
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
                                    bVar.f6716l = new q(context, this.f6683a, xml);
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
                                this.f6684b = new androidx.constraintlayout.widget.h(context, xml);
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
            if (this.f6693k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iQ2 = q(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        cVar.f6940d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                cVar.f6940d = 4;
                                break;
                            case "left":
                                cVar.f6940d = 2;
                                break;
                            case "none":
                                cVar.f6940d = 0;
                                break;
                            case "right":
                                cVar.f6940d = 1;
                                break;
                            case "x_right":
                                cVar.f6940d = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iQ = q(context, attributeValue);
                    this.f6691i.put(Z(attributeValue), Integer.valueOf(iQ));
                    cVar.f6938b = androidx.constraintlayout.motion.widget.a.c(context, iQ);
                    break;
            }
        }
        if (iQ != -1) {
            if (this.f6683a.f6449x != 0) {
                cVar.b0(true);
            }
            cVar.J(context, xmlPullParser);
            if (iQ2 != -1) {
                this.f6692j.put(iQ, iQ2);
            }
            this.f6690h.put(iQ, cVar);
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.include_constraintSet) {
                L(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void N(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == androidx.constraintlayout.widget.f.MotionScene_defaultDuration) {
                int i7 = typedArrayObtainStyledAttributes.getInt(index, this.f6694l);
                this.f6694l = i7;
                if (i7 < 8) {
                    this.f6694l = 8;
                }
            } else if (index == androidx.constraintlayout.widget.f.MotionScene_layoutDuringTransition) {
                this.f6695m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void R(int i6, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.c cVar = this.f6690h.get(i6);
        cVar.f6939c = cVar.f6938b;
        int i7 = this.f6692j.get(i6);
        if (i7 > 0) {
            R(i7, motionLayout);
            androidx.constraintlayout.widget.c cVar2 = this.f6690h.get(i7);
            if (cVar2 == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f6683a.getContext(), i7);
                return;
            }
            cVar.f6939c += "/" + cVar2.f6939c;
            cVar.R(cVar2);
        } else {
            cVar.f6939c += "  layout";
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
            if (this.f6693k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    private int x(int i6) {
        int iC;
        androidx.constraintlayout.widget.h hVar = this.f6684b;
        return (hVar == null || (iC = hVar.c(i6, -1, -1)) == -1) ? i6 : iC;
    }

    float A() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.m();
    }

    float B() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.n();
    }

    float C() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.o();
    }

    public float D() {
        b bVar = this.f6685c;
        if (bVar != null) {
            return bVar.f6713i;
        }
        return 0.0f;
    }

    int E() {
        b bVar = this.f6685c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f6708d;
    }

    public b F(int i6) {
        for (b bVar : this.f6687e) {
            if (bVar.f6705a == i6) {
                return bVar;
            }
        }
        return null;
    }

    public List<b> G(int i6) {
        int iX = x(i6);
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f6687e) {
            if (bVar.f6708d == iX || bVar.f6707c == iX) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    void O(float f6, float f7) {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return;
        }
        this.f6685c.f6716l.u(f6, f7);
    }

    void P(float f6, float f7) {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return;
        }
        this.f6685c.f6716l.v(f6, f7);
    }

    void Q(MotionEvent motionEvent, int i6, MotionLayout motionLayout) {
        MotionLayout.h hVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f6699q == null) {
            this.f6699q = this.f6683a.T();
        }
        this.f6699q.d(motionEvent);
        if (i6 != -1) {
            int action = motionEvent.getAction();
            boolean z5 = false;
            if (action == 0) {
                this.f6702t = motionEvent.getRawX();
                this.f6703u = motionEvent.getRawY();
                this.f6696n = motionEvent;
                this.f6697o = false;
                if (this.f6685c.f6716l != null) {
                    RectF rectFF = this.f6685c.f6716l.f(this.f6683a, rectF);
                    if (rectFF != null && !rectFF.contains(this.f6696n.getX(), this.f6696n.getY())) {
                        this.f6696n = null;
                        this.f6697o = true;
                        return;
                    }
                    RectF rectFP = this.f6685c.f6716l.p(this.f6683a, rectF);
                    if (rectFP == null || rectFP.contains(this.f6696n.getX(), this.f6696n.getY())) {
                        this.f6698p = false;
                    } else {
                        this.f6698p = true;
                    }
                    this.f6685c.f6716l.w(this.f6702t, this.f6703u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f6697o) {
                float rawY = motionEvent.getRawY() - this.f6703u;
                float rawX = motionEvent.getRawX() - this.f6702t;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f6696n) == null) {
                    return;
                }
                b bVarH = h(i6, rawX, rawY, motionEvent2);
                if (bVarH != null) {
                    motionLayout.setTransition(bVarH);
                    RectF rectFP2 = this.f6685c.f6716l.p(this.f6683a, rectF);
                    if (rectFP2 != null && !rectFP2.contains(this.f6696n.getX(), this.f6696n.getY())) {
                        z5 = true;
                    }
                    this.f6698p = z5;
                    this.f6685c.f6716l.y(this.f6702t, this.f6703u);
                }
            }
        }
        if (this.f6697o) {
            return;
        }
        b bVar = this.f6685c;
        if (bVar != null && bVar.f6716l != null && !this.f6698p) {
            this.f6685c.f6716l.s(motionEvent, this.f6699q, i6, this);
        }
        this.f6702t = motionEvent.getRawX();
        this.f6703u = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (hVar = this.f6699q) == null) {
            return;
        }
        hVar.c();
        this.f6699q = null;
        int i7 = motionLayout.f6419f;
        if (i7 != -1) {
            g(motionLayout, i7);
        }
    }

    void S(MotionLayout motionLayout) {
        for (int i6 = 0; i6 < this.f6690h.size(); i6++) {
            int iKeyAt = this.f6690h.keyAt(i6);
            if (H(iKeyAt)) {
                return;
            }
            R(iKeyAt, motionLayout);
        }
    }

    public void T(int i6, androidx.constraintlayout.widget.c cVar) {
        this.f6690h.put(i6, cVar);
    }

    public void U(int i6) {
        b bVar = this.f6685c;
        if (bVar != null) {
            bVar.E(i6);
        } else {
            this.f6694l = i6;
        }
    }

    public void V(boolean z5) {
        this.f6700r = z5;
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return;
        }
        this.f6685c.f6716l.x(this.f6700r);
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
        androidx.constraintlayout.widget.h hVar = this.f6684b;
        if (hVar != null) {
            iC = hVar.c(i6, -1, -1);
            if (iC == -1) {
                iC = i6;
            }
            iC2 = this.f6684b.c(i7, -1, -1);
            if (iC2 == -1) {
            }
            bVar = this.f6685c;
            if (bVar == null && bVar.f6707c == i7 && this.f6685c.f6708d == i6) {
                return;
            }
            it = this.f6687e.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar2 = this.f6688f;
                    for (b bVar4 : this.f6689g) {
                        if (bVar4.f6707c == i7) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f6708d = iC;
                    bVar3.f6707c = iC2;
                    if (iC != -1) {
                        this.f6687e.add(bVar3);
                    }
                    this.f6685c = bVar3;
                    return;
                }
                next = it.next();
                if ((next.f6707c != iC2 && next.f6708d == iC) || (next.f6707c == i7 && next.f6708d == i6)) {
                    break;
                }
            }
            this.f6685c = next;
            if (next != null || next.f6716l == null) {
            }
            this.f6685c.f6716l.x(this.f6700r);
            return;
        }
        iC = i6;
        iC2 = i7;
        bVar = this.f6685c;
        if (bVar == null) {
        }
        it = this.f6687e.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar2 = this.f6688f;
                while (r3.hasNext()) {
                    if (bVar4.f6707c == i7) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f6708d = iC;
                bVar3.f6707c = iC2;
                if (iC != -1) {
                    this.f6687e.add(bVar3);
                }
                this.f6685c = bVar3;
                return;
            }
            next = it.next();
            if (next.f6707c != iC2) {
            }
        }
        this.f6685c = next;
        if (next != null) {
        }
    }

    public void X(b bVar) {
        this.f6685c = bVar;
        if (bVar == null || bVar.f6716l == null) {
            return;
        }
        this.f6685c.f6716l.x(this.f6700r);
    }

    void Y() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return;
        }
        this.f6685c.f6716l.z();
    }

    boolean a0() {
        Iterator<b> it = this.f6687e.iterator();
        while (it.hasNext()) {
            if (it.next().f6716l != null) {
                return true;
            }
        }
        b bVar = this.f6685c;
        return (bVar == null || bVar.f6716l == null) ? false : true;
    }

    public void b0(int i6, View... viewArr) {
        this.f6701s.h(i6, viewArr);
    }

    public void f(MotionLayout motionLayout, int i6) {
        for (b bVar : this.f6687e) {
            if (bVar.f6717m.size() > 0) {
                Iterator it = bVar.f6717m.iterator();
                while (it.hasNext()) {
                    ((b.a) it.next()).c(motionLayout);
                }
            }
        }
        for (b bVar2 : this.f6689g) {
            if (bVar2.f6717m.size() > 0) {
                Iterator it2 = bVar2.f6717m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).c(motionLayout);
                }
            }
        }
        for (b bVar3 : this.f6687e) {
            if (bVar3.f6717m.size() > 0) {
                Iterator it3 = bVar3.f6717m.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).a(motionLayout, i6, bVar3);
                }
            }
        }
        for (b bVar4 : this.f6689g) {
            if (bVar4.f6717m.size() > 0) {
                Iterator it4 = bVar4.f6717m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).a(motionLayout, i6, bVar4);
                }
            }
        }
    }

    boolean g(MotionLayout motionLayout, int i6) {
        b bVar;
        if (I() || this.f6686d) {
            return false;
        }
        for (b bVar2 : this.f6687e) {
            if (bVar2.f6718n != 0 && ((bVar = this.f6685c) != bVar2 || !bVar.D(2))) {
                if (i6 == bVar2.f6708d && (bVar2.f6718n == 4 || bVar2.f6718n == 2)) {
                    MotionLayout.l lVar = MotionLayout.l.FINISHED;
                    motionLayout.setState(lVar);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f6718n == 4) {
                        motionLayout.d0();
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.H(true);
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                        motionLayout.setState(lVar);
                        motionLayout.U();
                    }
                    return true;
                }
                if (i6 == bVar2.f6707c && (bVar2.f6718n == 3 || bVar2.f6718n == 1)) {
                    MotionLayout.l lVar2 = MotionLayout.l.FINISHED;
                    motionLayout.setState(lVar2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f6718n == 3) {
                        motionLayout.f0();
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.H(true);
                        motionLayout.setState(MotionLayout.l.SETUP);
                        motionLayout.setState(MotionLayout.l.MOVING);
                        motionLayout.setState(lVar2);
                        motionLayout.U();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b h(int i6, float f6, float f7, MotionEvent motionEvent) {
        if (i6 == -1) {
            return this.f6685c;
        }
        List<b> listG = G(i6);
        RectF rectF = new RectF();
        float f8 = 0.0f;
        b bVar = null;
        for (b bVar2 : listG) {
            if (!bVar2.f6719o && bVar2.f6716l != null) {
                bVar2.f6716l.x(this.f6700r);
                RectF rectFP = bVar2.f6716l.p(this.f6683a, rectF);
                if (rectFP == null || motionEvent == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFF = bVar2.f6716l.f(this.f6683a, rectF);
                    if (rectFF == null || motionEvent == null || rectFF.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fA = bVar2.f6716l.a(f6, f7);
                        if (bVar2.f6716l.f6737l && motionEvent != null) {
                            float x5 = motionEvent.getX() - bVar2.f6716l.f6734i;
                            float y5 = motionEvent.getY() - bVar2.f6716l.f6735j;
                            fA = ((float) (Math.atan2(f7 + y5, f6 + x5) - Math.atan2(x5, y5))) * 10.0f;
                        }
                        float f9 = fA * (bVar2.f6707c == i6 ? -1.0f : 1.1f);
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
        b bVar = this.f6685c;
        if (bVar != null) {
            return bVar.f6720p;
        }
        return -1;
    }

    int j() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0;
        }
        return this.f6685c.f6716l.d();
    }

    androidx.constraintlayout.widget.c k(int i6) {
        return l(i6, -1, -1);
    }

    androidx.constraintlayout.widget.c l(int i6, int i7, int i8) {
        int iC;
        if (this.f6693k) {
            System.out.println("id " + i6);
            System.out.println("size " + this.f6690h.size());
        }
        androidx.constraintlayout.widget.h hVar = this.f6684b;
        if (hVar != null && (iC = hVar.c(i6, i7, i8)) != -1) {
            i6 = iC;
        }
        if (this.f6690h.get(i6) != null) {
            return this.f6690h.get(i6);
        }
        androidx.constraintlayout.motion.widget.a.c(this.f6683a.getContext(), i6);
        SparseArray<androidx.constraintlayout.widget.c> sparseArray = this.f6690h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] m() {
        int size = this.f6690h.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = this.f6690h.keyAt(i6);
        }
        return iArr;
    }

    public ArrayList<b> n() {
        return this.f6687e;
    }

    public int o() {
        b bVar = this.f6685c;
        return bVar != null ? bVar.f6712h : this.f6694l;
    }

    int p() {
        b bVar = this.f6685c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f6707c;
    }

    public Interpolator r() {
        int i6 = this.f6685c.f6709e;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(this.f6683a.getContext(), this.f6685c.f6711g);
        }
        if (i6 == -1) {
            return new a(this, c4.c.c(this.f6685c.f6710f));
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
        b bVar = this.f6685c;
        if (bVar != null) {
            Iterator it = bVar.f6715k.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(mVar);
            }
        } else {
            b bVar2 = this.f6688f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f6715k.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).b(mVar);
                }
            }
        }
    }

    float t() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.g();
    }

    float u() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.h();
    }

    boolean v() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return false;
        }
        return this.f6685c.f6716l.i();
    }

    float w(float f6, float f7) {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.j(f6, f7);
    }

    int y() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0;
        }
        return this.f6685c.f6716l.k();
    }

    float z() {
        b bVar = this.f6685c;
        if (bVar == null || bVar.f6716l == null) {
            return 0.0f;
        }
        return this.f6685c.f6716l.l();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f6710f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f6711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f6712h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f6713i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final p f6714j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<g> f6715k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private q f6716l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ArrayList<a> f6717m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f6718n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f6719o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f6720p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6721q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6722r;

        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f6723a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6724b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6725c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f6724b = -1;
                this.f6725c = 17;
                this.f6723a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.f.OnClick);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i6 = 0; i6 < indexCount; i6++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i6);
                    if (index == androidx.constraintlayout.widget.f.OnClick_targetId) {
                        this.f6724b = typedArrayObtainStyledAttributes.getResourceId(index, this.f6724b);
                    } else if (index == androidx.constraintlayout.widget.f.OnClick_clickAction) {
                        this.f6725c = typedArrayObtainStyledAttributes.getInt(index, this.f6725c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void a(MotionLayout motionLayout, int i6, b bVar) {
                boolean z5;
                View viewFindViewById;
                int i7 = this.f6724b;
                View view = motionLayout;
                if (i7 != -1) {
                    viewFindViewById = motionLayout.findViewById(i7);
                }
                if (view == null) {
                    view = viewFindViewById;
                    return;
                }
                int i8 = bVar.f6708d;
                int i9 = bVar.f6707c;
                if (i8 == -1) {
                    view = viewFindViewById;
                    view.setOnClickListener(this);
                    return;
                }
                int i10 = this.f6725c;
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
                b bVar2 = this.f6723a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i6 = bVar2.f6707c;
                int i7 = this.f6723a.f6708d;
                if (i7 == -1) {
                    return motionLayout.f6419f != i6;
                }
                int i8 = motionLayout.f6419f;
                return i8 == i7 || i8 == i6;
            }

            public void c(MotionLayout motionLayout) {
                View viewFindViewById;
                int i6 = this.f6724b;
                if (i6 == -1 || (viewFindViewById = motionLayout.findViewById(i6)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f6723a.f6714j.f6683a;
                if (motionLayout.S()) {
                    if (this.f6723a.f6708d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.g0(this.f6723a.f6707c);
                            return;
                        }
                        b bVar = new b(this.f6723a.f6714j, this.f6723a);
                        bVar.f6708d = currentState;
                        bVar.f6707c = this.f6723a.f6707c;
                        motionLayout.setTransition(bVar);
                        motionLayout.d0();
                        return;
                    }
                    b bVar2 = this.f6723a.f6714j.f6685c;
                    int i6 = this.f6725c;
                    boolean z5 = false;
                    boolean z6 = ((i6 & 1) == 0 && (i6 & 256) == 0) ? false : true;
                    boolean z7 = ((i6 & 16) == 0 && (i6 & NotificationCompat.FLAG_BUBBLE) == 0) ? false : true;
                    if (z6 && z7) {
                        b bVar3 = this.f6723a.f6714j.f6685c;
                        b bVar4 = this.f6723a;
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
                        if (z5 && (this.f6725c & 1) != 0) {
                            motionLayout.setTransition(this.f6723a);
                            motionLayout.d0();
                            return;
                        }
                        if (z7 && (this.f6725c & 16) != 0) {
                            motionLayout.setTransition(this.f6723a);
                            motionLayout.f0();
                        } else if (z5 && (this.f6725c & 256) != 0) {
                            motionLayout.setTransition(this.f6723a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z7 || (this.f6725c & NotificationCompat.FLAG_BUBBLE) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f6723a);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        b(p pVar, b bVar) {
            this.f6705a = -1;
            this.f6706b = false;
            this.f6707c = -1;
            this.f6708d = -1;
            this.f6709e = 0;
            this.f6710f = null;
            this.f6711g = -1;
            this.f6712h = 400;
            this.f6713i = 0.0f;
            this.f6715k = new ArrayList<>();
            this.f6716l = null;
            this.f6717m = new ArrayList<>();
            this.f6718n = 0;
            this.f6719o = false;
            this.f6720p = -1;
            this.f6721q = 0;
            this.f6722r = 0;
            this.f6714j = pVar;
            this.f6712h = pVar.f6694l;
            if (bVar != null) {
                this.f6720p = bVar.f6720p;
                this.f6709e = bVar.f6709e;
                this.f6710f = bVar.f6710f;
                this.f6711g = bVar.f6711g;
                this.f6712h = bVar.f6712h;
                this.f6715k = bVar.f6715k;
                this.f6713i = bVar.f6713i;
                this.f6721q = bVar.f6721q;
            }
        }

        private void v(p pVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                if (index == androidx.constraintlayout.widget.f.Transition_constraintSetEnd) {
                    this.f6707c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6707c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        cVar.I(context, this.f6707c);
                        pVar.f6690h.append(this.f6707c, cVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f6707c = pVar.L(context, this.f6707c);
                    }
                } else if (index == androidx.constraintlayout.widget.f.Transition_constraintSetStart) {
                    this.f6708d = typedArray.getResourceId(index, this.f6708d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f6708d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        cVar2.I(context, this.f6708d);
                        pVar.f6690h.append(this.f6708d, cVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f6708d = pVar.L(context, this.f6708d);
                    }
                } else if (index == androidx.constraintlayout.widget.f.Transition_motionInterpolator) {
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f6711g = resourceId;
                        if (resourceId != -1) {
                            this.f6709e = -2;
                        }
                    } else if (i7 == 3) {
                        String string = typedArray.getString(index);
                        this.f6710f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f6711g = typedArray.getResourceId(index, -1);
                                this.f6709e = -2;
                            } else {
                                this.f6709e = -1;
                            }
                        }
                    } else {
                        this.f6709e = typedArray.getInteger(index, this.f6709e);
                    }
                } else if (index == androidx.constraintlayout.widget.f.Transition_duration) {
                    int i8 = typedArray.getInt(index, this.f6712h);
                    this.f6712h = i8;
                    if (i8 < 8) {
                        this.f6712h = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.f.Transition_staggered) {
                    this.f6713i = typedArray.getFloat(index, this.f6713i);
                } else if (index == androidx.constraintlayout.widget.f.Transition_autoTransition) {
                    this.f6718n = typedArray.getInteger(index, this.f6718n);
                } else if (index == androidx.constraintlayout.widget.f.Transition_android_id) {
                    this.f6705a = typedArray.getResourceId(index, this.f6705a);
                } else if (index == androidx.constraintlayout.widget.f.Transition_transitionDisable) {
                    this.f6719o = typedArray.getBoolean(index, this.f6719o);
                } else if (index == androidx.constraintlayout.widget.f.Transition_pathMotionArc) {
                    this.f6720p = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.f.Transition_layoutDuringTransition) {
                    this.f6721q = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.f.Transition_transitionFlags) {
                    this.f6722r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f6708d == -1) {
                this.f6706b = true;
            }
        }

        private void w(p pVar, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.Transition);
            v(pVar, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f6708d;
        }

        public q B() {
            return this.f6716l;
        }

        public boolean C() {
            return !this.f6719o;
        }

        public boolean D(int i6) {
            return (this.f6722r & i6) != 0;
        }

        public void E(int i6) {
            this.f6712h = Math.max(i6, 8);
        }

        public void F(int i6, String str, int i7) {
            this.f6709e = i6;
            this.f6710f = str;
            this.f6711g = i7;
        }

        public void G(int i6) {
            this.f6720p = i6;
        }

        public void t(g gVar) {
            this.f6715k.add(gVar);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.f6717m.add(new a(context, this, xmlPullParser));
        }

        public int x() {
            return this.f6718n;
        }

        public int y() {
            return this.f6707c;
        }

        public int z() {
            return this.f6721q;
        }

        public b(int i6, p pVar, int i7, int i8) {
            this.f6705a = -1;
            this.f6706b = false;
            this.f6707c = -1;
            this.f6708d = -1;
            this.f6709e = 0;
            this.f6710f = null;
            this.f6711g = -1;
            this.f6712h = 400;
            this.f6713i = 0.0f;
            this.f6715k = new ArrayList<>();
            this.f6716l = null;
            this.f6717m = new ArrayList<>();
            this.f6718n = 0;
            this.f6719o = false;
            this.f6720p = -1;
            this.f6721q = 0;
            this.f6722r = 0;
            this.f6705a = i6;
            this.f6714j = pVar;
            this.f6708d = i7;
            this.f6707c = i8;
            this.f6712h = pVar.f6694l;
            this.f6721q = pVar.f6695m;
        }

        b(p pVar, Context context, XmlPullParser xmlPullParser) {
            this.f6705a = -1;
            this.f6706b = false;
            this.f6707c = -1;
            this.f6708d = -1;
            this.f6709e = 0;
            this.f6710f = null;
            this.f6711g = -1;
            this.f6712h = 400;
            this.f6713i = 0.0f;
            this.f6715k = new ArrayList<>();
            this.f6716l = null;
            this.f6717m = new ArrayList<>();
            this.f6718n = 0;
            this.f6719o = false;
            this.f6720p = -1;
            this.f6721q = 0;
            this.f6722r = 0;
            this.f6712h = pVar.f6694l;
            this.f6721q = pVar.f6695m;
            this.f6714j = pVar;
            w(pVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
