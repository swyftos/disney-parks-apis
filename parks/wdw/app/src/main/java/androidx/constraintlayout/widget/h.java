package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7045a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7046b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7047c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<a> f7048d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<c> f7049e = new SparseArray<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f7051b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7053d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f7052c = -1;
            this.f7053d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.State_android_id) {
                    this.f7050a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7050a);
                } else if (index == f.State_constraints) {
                    this.f7052c = typedArrayObtainStyledAttributes.getResourceId(index, this.f7052c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7052c);
                    context.getResources().getResourceName(this.f7052c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f7053d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f7051b.add(bVar);
        }

        public int b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f7051b.size(); i6++) {
                if (this.f7051b.get(i6).a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f7054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f7056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f7057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f7059f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f7054a = Float.NaN;
            this.f7055b = Float.NaN;
            this.f7056c = Float.NaN;
            this.f7057d = Float.NaN;
            this.f7058e = -1;
            this.f7059f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.Variant_constraints) {
                    this.f7058e = typedArrayObtainStyledAttributes.getResourceId(index, this.f7058e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7058e);
                    context.getResources().getResourceName(this.f7058e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f7059f = true;
                    }
                } else if (index == f.Variant_region_heightLessThan) {
                    this.f7057d = typedArrayObtainStyledAttributes.getDimension(index, this.f7057d);
                } else if (index == f.Variant_region_heightMoreThan) {
                    this.f7055b = typedArrayObtainStyledAttributes.getDimension(index, this.f7055b);
                } else if (index == f.Variant_region_widthLessThan) {
                    this.f7056c = typedArrayObtainStyledAttributes.getDimension(index, this.f7056c);
                } else if (index == f.Variant_region_widthMoreThan) {
                    this.f7054a = typedArrayObtainStyledAttributes.getDimension(index, this.f7054a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f6, float f7) {
            if (!Float.isNaN(this.f7054a) && f6 < this.f7054a) {
                return false;
            }
            if (!Float.isNaN(this.f7055b) && f7 < this.f7055b) {
                return false;
            }
            if (Float.isNaN(this.f7056c) || f6 <= this.f7056c) {
                return Float.isNaN(this.f7057d) || f7 <= this.f7057d;
            }
            return false;
        }
    }

    public h(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == f.StateSet_defaultState) {
                this.f7045a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7045a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xmlPullParser);
                                this.f7048d.put(aVar.f7050a, aVar);
                            }
                            break;
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xmlPullParser);
                                if (aVar != null) {
                                    aVar.a(bVar);
                                }
                            }
                            break;
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlPullParser.getName())) {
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

    public int a(int i6, int i7, float f6, float f7) {
        a aVar = this.f7048d.get(i7);
        if (aVar == null) {
            return i7;
        }
        if (f6 != -1.0f && f7 != -1.0f) {
            b bVar = null;
            for (b bVar2 : aVar.f7051b) {
                if (bVar2.a(f6, f7)) {
                    if (i6 != bVar2.f7058e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f7058e : aVar.f7052c;
        }
        if (aVar.f7052c != i6) {
            Iterator<b> it = aVar.f7051b.iterator();
            while (it.hasNext()) {
                if (i6 == it.next().f7058e) {
                }
            }
            return aVar.f7052c;
        }
        return i6;
    }

    public int c(int i6, int i7, int i8) {
        return d(-1, i6, i7, i8);
    }

    public int d(int i6, int i7, float f6, float f7) {
        int iB;
        if (i6 != i7) {
            a aVar = this.f7048d.get(i7);
            if (aVar == null) {
                return -1;
            }
            int iB2 = aVar.b(f6, f7);
            return iB2 == -1 ? aVar.f7052c : aVar.f7051b.get(iB2).f7058e;
        }
        a aVarValueAt = i7 == -1 ? this.f7048d.valueAt(0) : this.f7048d.get(this.f7046b);
        if (aVarValueAt == null) {
            return -1;
        }
        if ((this.f7047c == -1 || !aVarValueAt.f7051b.get(i6).a(f6, f7)) && i6 != (iB = aVarValueAt.b(f6, f7))) {
            return iB == -1 ? aVarValueAt.f7052c : aVarValueAt.f7051b.get(iB).f7058e;
        }
        return i6;
    }
}
