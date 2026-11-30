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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f6819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f6820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6821c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6822d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f6823e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<c> f6824f = new SparseArray<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0088b> f6826b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f6828d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f6827c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.B9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.C9) {
                    this.f6825a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6825a);
                } else if (index == f.D9) {
                    this.f6827c = typedArrayObtainStyledAttributes.getResourceId(index, this.f6827c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6827c);
                    context.getResources().getResourceName(this.f6827c);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f6828d = cVar;
                        cVar.o(context, this.f6827c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(C0088b c0088b) {
            this.f6826b.add(c0088b);
        }

        public int b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f6826b.size(); i6++) {
                if (this.f6826b.get(i6).a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    static class C0088b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f6830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f6831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f6832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6833e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        c f6834f;

        public C0088b(Context context, XmlPullParser xmlPullParser) {
            this.f6829a = Float.NaN;
            this.f6830b = Float.NaN;
            this.f6831c = Float.NaN;
            this.f6832d = Float.NaN;
            this.f6833e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.la);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.ma) {
                    this.f6833e = typedArrayObtainStyledAttributes.getResourceId(index, this.f6833e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6833e);
                    context.getResources().getResourceName(this.f6833e);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f6834f = cVar;
                        cVar.o(context, this.f6833e);
                    }
                } else if (index == f.na) {
                    this.f6832d = typedArrayObtainStyledAttributes.getDimension(index, this.f6832d);
                } else if (index == f.oa) {
                    this.f6830b = typedArrayObtainStyledAttributes.getDimension(index, this.f6830b);
                } else if (index == f.pa) {
                    this.f6831c = typedArrayObtainStyledAttributes.getDimension(index, this.f6831c);
                } else if (index == f.qa) {
                    this.f6829a = typedArrayObtainStyledAttributes.getDimension(index, this.f6829a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f6, float f7) {
            if (!Float.isNaN(this.f6829a) && f6 < this.f6829a) {
                return false;
            }
            if (!Float.isNaN(this.f6830b) && f7 < this.f6830b) {
                return false;
            }
            if (Float.isNaN(this.f6831c) || f6 <= this.f6831c) {
                return Float.isNaN(this.f6832d) || f7 <= this.f6832d;
            }
            return false;
        }
    }

    b(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f6819a = constraintLayout;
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
                                this.f6823e.put(aVar.f6825a, aVar);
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
                                C0088b c0088b = new C0088b(context, xml);
                                if (aVar != null) {
                                    aVar.a(c0088b);
                                }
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
                this.f6824f.put(identifier, cVar);
                return;
            }
        }
    }

    public void c(d dVar) {
    }

    public void d(int i6, float f6, float f7) {
        int iB;
        int i7 = this.f6821c;
        if (i7 != i6) {
            this.f6821c = i6;
            a aVar = this.f6823e.get(i6);
            int iB2 = aVar.b(f6, f7);
            c cVar = iB2 == -1 ? aVar.f6828d : aVar.f6826b.get(iB2).f6834f;
            if (iB2 != -1) {
                int i8 = aVar.f6826b.get(iB2).f6833e;
            }
            if (cVar == null) {
                return;
            }
            this.f6822d = iB2;
            cVar.i(this.f6819a);
            return;
        }
        a aVarValueAt = i6 == -1 ? this.f6823e.valueAt(0) : this.f6823e.get(i7);
        int i9 = this.f6822d;
        if ((i9 == -1 || !aVarValueAt.f6826b.get(i9).a(f6, f7)) && this.f6822d != (iB = aVarValueAt.b(f6, f7))) {
            c cVar2 = iB == -1 ? this.f6820b : aVarValueAt.f6826b.get(iB).f6834f;
            if (iB != -1) {
                int i10 = aVarValueAt.f6826b.get(iB).f6833e;
            }
            if (cVar2 == null) {
                return;
            }
            this.f6822d = iB;
            cVar2.i(this.f6819a);
        }
    }
}
