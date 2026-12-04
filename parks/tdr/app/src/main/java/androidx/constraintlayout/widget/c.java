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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f8132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f8133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8134c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8135d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f8136e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<d> f8137f = new SparseArray<>();

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f8139b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f8141d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f8140c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.State_android_id) {
                    this.f8138a = typedArrayObtainStyledAttributes.getResourceId(index, this.f8138a);
                } else if (index == R$styleable.State_constraints) {
                    this.f8140c = typedArrayObtainStyledAttributes.getResourceId(index, this.f8140c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f8140c);
                    context.getResources().getResourceName(this.f8140c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f8141d = dVar;
                        dVar.f(context, this.f8140c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f8139b.add(bVar);
        }

        public int b(float f5, float f6) {
            for (int i5 = 0; i5 < this.f8139b.size(); i5++) {
                if (this.f8139b.get(i5).a(f5, f6)) {
                    return i5;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f8142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f8145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8146e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f8147f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f8142a = Float.NaN;
            this.f8143b = Float.NaN;
            this.f8144c = Float.NaN;
            this.f8145d = Float.NaN;
            this.f8146e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.Variant_constraints) {
                    this.f8146e = typedArrayObtainStyledAttributes.getResourceId(index, this.f8146e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f8146e);
                    context.getResources().getResourceName(this.f8146e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f8147f = dVar;
                        dVar.f(context, this.f8146e);
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f8145d = typedArrayObtainStyledAttributes.getDimension(index, this.f8145d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f8143b = typedArrayObtainStyledAttributes.getDimension(index, this.f8143b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f8144c = typedArrayObtainStyledAttributes.getDimension(index, this.f8144c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f8142a = typedArrayObtainStyledAttributes.getDimension(index, this.f8142a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f5, float f6) {
            if (!Float.isNaN(this.f8142a) && f5 < this.f8142a) {
                return false;
            }
            if (!Float.isNaN(this.f8143b) && f6 < this.f8143b) {
                return false;
            }
            if (Float.isNaN(this.f8144c) || f5 <= this.f8144c) {
                return Float.isNaN(this.f8145d) || f6 <= this.f8145d;
            }
            return false;
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i5) {
        this.f8132a = constraintLayout;
        a(context, i5);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(Context context, int i5) {
        XmlResourceParser xml = context.getResources().getXml(i5);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                byte b5 = 1;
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
                                b5 = -1;
                            } else {
                                b5 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b5 = -1;
                            } else {
                                b5 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b5 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b5 = -1;
                            } else {
                                b5 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b5 = -1;
                            } else {
                                b5 = 3;
                            }
                            break;
                        default:
                            b5 = -1;
                            break;
                    }
                    if (b5 == 2) {
                        aVar = new a(context, xml);
                        this.f8136e.put(aVar.f8138a, aVar);
                    } else if (b5 == 3) {
                        b bVar = new b(context, xml);
                        if (aVar != null) {
                            aVar.a(bVar);
                        }
                    } else if (b5 == 4) {
                        b(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i5 = 0; i5 < attributeCount; i5++) {
            String attributeName = xmlPullParser.getAttributeName(i5);
            String attributeValue = xmlPullParser.getAttributeValue(i5);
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
                this.f8137f.put(identifier, dVar);
                return;
            }
        }
    }

    public void d(int i5, float f5, float f6) {
        int iB;
        int i6 = this.f8134c;
        if (i6 == i5) {
            a aVarValueAt = i5 == -1 ? this.f8136e.valueAt(0) : this.f8136e.get(i6);
            int i7 = this.f8135d;
            if ((i7 == -1 || !aVarValueAt.f8139b.get(i7).a(f5, f6)) && this.f8135d != (iB = aVarValueAt.b(f5, f6))) {
                d dVar = iB == -1 ? this.f8133b : aVarValueAt.f8139b.get(iB).f8147f;
                if (iB != -1) {
                    int i8 = aVarValueAt.f8139b.get(iB).f8146e;
                }
                if (dVar == null) {
                    return;
                }
                this.f8135d = iB;
                dVar.c(this.f8132a);
                return;
            }
            return;
        }
        this.f8134c = i5;
        a aVar = this.f8136e.get(i5);
        int iB2 = aVar.b(f5, f6);
        d dVar2 = iB2 == -1 ? aVar.f8141d : aVar.f8139b.get(iB2).f8147f;
        if (iB2 != -1) {
            int i9 = aVar.f8139b.get(iB2).f8146e;
        }
        if (dVar2 != null) {
            this.f8135d = iB2;
            dVar2.c(this.f8132a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i5 + ", dim =" + f5 + ", " + f6);
    }

    public void c(f fVar) {
    }
}
