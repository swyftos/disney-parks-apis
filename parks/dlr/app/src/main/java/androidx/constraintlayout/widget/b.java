package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f6924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f6925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6926c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6927d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f6928e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<c> f6929f = new SparseArray<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0084b> f6931b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f6933d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f6932c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.O9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.P9) {
                    this.f6930a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6930a);
                } else if (index == f.Q9) {
                    this.f6932c = typedArrayObtainStyledAttributes.getResourceId(index, this.f6932c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6932c);
                    context.getResources().getResourceName(this.f6932c);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f6933d = cVar;
                        cVar.o(context, this.f6932c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(C0084b c0084b) {
            this.f6931b.add(c0084b);
        }

        public int b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f6931b.size(); i6++) {
                if (this.f6931b.get(i6).a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    static class C0084b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f6935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f6936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f6937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        c f6939f;

        public C0084b(Context context, XmlPullParser xmlPullParser) {
            this.f6934a = Float.NaN;
            this.f6935b = Float.NaN;
            this.f6936c = Float.NaN;
            this.f6937d = Float.NaN;
            this.f6938e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.ya);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.f7225za) {
                    this.f6938e = typedArrayObtainStyledAttributes.getResourceId(index, this.f6938e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6938e);
                    context.getResources().getResourceName(this.f6938e);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f6939f = cVar;
                        cVar.o(context, this.f6938e);
                    }
                } else if (index == f.Aa) {
                    this.f6937d = typedArrayObtainStyledAttributes.getDimension(index, this.f6937d);
                } else if (index == f.Ba) {
                    this.f6935b = typedArrayObtainStyledAttributes.getDimension(index, this.f6935b);
                } else if (index == f.Ca) {
                    this.f6936c = typedArrayObtainStyledAttributes.getDimension(index, this.f6936c);
                } else if (index == f.Da) {
                    this.f6934a = typedArrayObtainStyledAttributes.getDimension(index, this.f6934a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f6, float f7) {
            if (!Float.isNaN(this.f6934a) && f6 < this.f6934a) {
                return false;
            }
            if (!Float.isNaN(this.f6935b) && f7 < this.f6935b) {
                return false;
            }
            if (Float.isNaN(this.f6936c) || f6 <= this.f6936c) {
                return Float.isNaN(this.f6937d) || f7 <= this.f6937d;
            }
            return false;
        }
    }

    b(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f6924a = constraintLayout;
        a(context, i6);
    }

    private void a(Context context, int i6) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xml);
                                this.f6928e.put(aVar.f6930a, aVar);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                C0084b c0084b = new C0084b(context, xml);
                                if (aVar != null) {
                                    aVar.a(c0084b);
                                }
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

    private void b(Context context, XmlPullParser xmlPullParser) {
        c cVar = new c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i6 = 0; i6 < attributeCount; i6++) {
            String attributeName = xmlPullParser.getAttributeName(i6);
            String attributeValue = xmlPullParser.getAttributeValue(i6);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                cVar.J(context, xmlPullParser);
                this.f6929f.put(identifier, cVar);
                return;
            }
        }
    }

    public void c(d dVar) {
    }

    public void d(int i6, float f6, float f7) {
        int iB;
        int i7 = this.f6926c;
        if (i7 != i6) {
            this.f6926c = i6;
            a aVar = this.f6928e.get(i6);
            int iB2 = aVar.b(f6, f7);
            c cVar = iB2 == -1 ? aVar.f6933d : aVar.f6931b.get(iB2).f6939f;
            if (iB2 != -1) {
                int i8 = aVar.f6931b.get(iB2).f6938e;
            }
            if (cVar == null) {
                return;
            }
            this.f6927d = iB2;
            cVar.i(this.f6924a);
            return;
        }
        a aVarValueAt = i6 == -1 ? this.f6928e.valueAt(0) : this.f6928e.get(i7);
        int i9 = this.f6927d;
        if ((i9 == -1 || !aVarValueAt.f6931b.get(i9).a(f6, f7)) && this.f6927d != (iB = aVarValueAt.b(f6, f7))) {
            c cVar2 = iB == -1 ? this.f6925b : aVarValueAt.f6931b.get(iB).f6939f;
            if (iB != -1) {
                int i10 = aVarValueAt.f6931b.get(iB).f6938e;
            }
            if (cVar2 == null) {
                return;
            }
            this.f6927d = iB;
            cVar2.i(this.f6924a);
        }
    }
}
