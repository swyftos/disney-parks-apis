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

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f6918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f6919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6920c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6921d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f6922e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<c> f6923f = new SparseArray<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0084b> f6925b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f6927d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f6926c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.State_android_id) {
                    this.f6924a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6924a);
                } else if (index == f.State_constraints) {
                    this.f6926c = typedArrayObtainStyledAttributes.getResourceId(index, this.f6926c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6926c);
                    context.getResources().getResourceName(this.f6926c);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f6927d = cVar;
                        cVar.o(context, this.f6926c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(C0084b c0084b) {
            this.f6925b.add(c0084b);
        }

        public int b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f6925b.size(); i6++) {
                if (this.f6925b.get(i6).a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    static class C0084b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f6929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f6930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f6931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        c f6933f;

        public C0084b(Context context, XmlPullParser xmlPullParser) {
            this.f6928a = Float.NaN;
            this.f6929b = Float.NaN;
            this.f6930c = Float.NaN;
            this.f6931d = Float.NaN;
            this.f6932e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.Variant_constraints) {
                    this.f6932e = typedArrayObtainStyledAttributes.getResourceId(index, this.f6932e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6932e);
                    context.getResources().getResourceName(this.f6932e);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f6933f = cVar;
                        cVar.o(context, this.f6932e);
                    }
                } else if (index == f.Variant_region_heightLessThan) {
                    this.f6931d = typedArrayObtainStyledAttributes.getDimension(index, this.f6931d);
                } else if (index == f.Variant_region_heightMoreThan) {
                    this.f6929b = typedArrayObtainStyledAttributes.getDimension(index, this.f6929b);
                } else if (index == f.Variant_region_widthLessThan) {
                    this.f6930c = typedArrayObtainStyledAttributes.getDimension(index, this.f6930c);
                } else if (index == f.Variant_region_widthMoreThan) {
                    this.f6928a = typedArrayObtainStyledAttributes.getDimension(index, this.f6928a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f6, float f7) {
            if (!Float.isNaN(this.f6928a) && f6 < this.f6928a) {
                return false;
            }
            if (!Float.isNaN(this.f6929b) && f7 < this.f6929b) {
                return false;
            }
            if (Float.isNaN(this.f6930c) || f6 <= this.f6930c) {
                return Float.isNaN(this.f6931d) || f7 <= this.f6931d;
            }
            return false;
        }
    }

    b(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f6918a = constraintLayout;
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
                                this.f6922e.put(aVar.f6924a, aVar);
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
                this.f6923f.put(identifier, cVar);
                return;
            }
        }
    }

    public void c(d dVar) {
    }

    public void d(int i6, float f6, float f7) {
        int iB;
        int i7 = this.f6920c;
        if (i7 != i6) {
            this.f6920c = i6;
            a aVar = this.f6922e.get(i6);
            int iB2 = aVar.b(f6, f7);
            c cVar = iB2 == -1 ? aVar.f6927d : aVar.f6925b.get(iB2).f6933f;
            if (iB2 != -1) {
                int i8 = aVar.f6925b.get(iB2).f6932e;
            }
            if (cVar == null) {
                return;
            }
            this.f6921d = iB2;
            cVar.i(this.f6918a);
            return;
        }
        a aVarValueAt = i6 == -1 ? this.f6922e.valueAt(0) : this.f6922e.get(i7);
        int i9 = this.f6921d;
        if ((i9 == -1 || !aVarValueAt.f6925b.get(i9).a(f6, f7)) && this.f6921d != (iB = aVarValueAt.b(f6, f7))) {
            c cVar2 = iB == -1 ? this.f6919b : aVarValueAt.f6925b.get(iB).f6933f;
            if (iB != -1) {
                int i10 = aVarValueAt.f6925b.get(iB).f6932e;
            }
            if (cVar2 == null) {
                return;
            }
            this.f6921d = iB;
            cVar2.i(this.f6918a);
        }
    }
}
