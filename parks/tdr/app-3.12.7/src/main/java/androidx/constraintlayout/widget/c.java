package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintLayoutStates.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f17484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f17485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f17486c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17487d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f17488e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<d> f17489f = new SparseArray<>();

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f17491b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f17492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f17493d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f17492c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.State_android_id) {
                    this.f17490a = typedArrayObtainStyledAttributes.getResourceId(index, this.f17490a);
                } else if (index == R$styleable.State_constraints) {
                    this.f17492c = typedArrayObtainStyledAttributes.getResourceId(index, this.f17492c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f17492c);
                    context.getResources().getResourceName(this.f17492c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f17493d = dVar;
                        dVar.f(context, this.f17492c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f17491b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f17491b.size(); i10++) {
                if (this.f17491b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f17494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f17495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f17496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f17497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f17498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f17499f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f17494a = Float.NaN;
            this.f17495b = Float.NaN;
            this.f17496c = Float.NaN;
            this.f17497d = Float.NaN;
            this.f17498e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.Variant_constraints) {
                    this.f17498e = typedArrayObtainStyledAttributes.getResourceId(index, this.f17498e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f17498e);
                    context.getResources().getResourceName(this.f17498e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f17499f = dVar;
                        dVar.f(context, this.f17498e);
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f17497d = typedArrayObtainStyledAttributes.getDimension(index, this.f17497d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f17495b = typedArrayObtainStyledAttributes.getDimension(index, this.f17495b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f17496c = typedArrayObtainStyledAttributes.getDimension(index, this.f17496c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f17494a = typedArrayObtainStyledAttributes.getDimension(index, this.f17494a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f17494a) && f10 < this.f17494a) {
                return false;
            }
            if (!Float.isNaN(this.f17495b) && f11 < this.f17495b) {
                return false;
            }
            if (Float.isNaN(this.f17496c) || f10 <= this.f17496c) {
                return Float.isNaN(this.f17497d) || f11 <= this.f17497d;
            }
            return false;
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f17484a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        aVar = new a(context, xml);
                        this.f17488e.put(aVar.f17490a, aVar);
                    } else if (b10 == 3) {
                        b bVar = new b(context, xml);
                        if (aVar != null) {
                            aVar.a(bVar);
                        }
                    } else if (b10 == 4) {
                        b(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.p(context, xmlPullParser);
                this.f17489f.put(identifier, dVar);
                return;
            }
        }
    }

    public void d(int i10, float f10, float f11) {
        int iB;
        int i11 = this.f17486c;
        if (i11 == i10) {
            a aVarValueAt = i10 == -1 ? this.f17488e.valueAt(0) : this.f17488e.get(i11);
            int i12 = this.f17487d;
            if ((i12 == -1 || !aVarValueAt.f17491b.get(i12).a(f10, f11)) && this.f17487d != (iB = aVarValueAt.b(f10, f11))) {
                d dVar = iB == -1 ? this.f17485b : aVarValueAt.f17491b.get(iB).f17499f;
                if (iB != -1) {
                    int i13 = aVarValueAt.f17491b.get(iB).f17498e;
                }
                if (dVar == null) {
                    return;
                }
                this.f17487d = iB;
                dVar.c(this.f17484a);
                return;
            }
            return;
        }
        this.f17486c = i10;
        a aVar = this.f17488e.get(i10);
        int iB2 = aVar.b(f10, f11);
        d dVar2 = iB2 == -1 ? aVar.f17493d : aVar.f17491b.get(iB2).f17499f;
        if (iB2 != -1) {
            int i14 = aVar.f17491b.get(iB2).f17498e;
        }
        if (dVar2 != null) {
            this.f17487d = iB2;
            dVar2.c(this.f17484a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
    }

    public void c(f fVar) {
    }
}
