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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7135a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7136b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7137c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<a> f7138d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<c> f7139e = new SparseArray<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f7141b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7143d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f7142c = -1;
            this.f7143d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.B9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.C9) {
                    this.f7140a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7140a);
                } else if (index == f.D9) {
                    this.f7142c = typedArrayObtainStyledAttributes.getResourceId(index, this.f7142c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7142c);
                    context.getResources().getResourceName(this.f7142c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f7143d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f7141b.add(bVar);
        }

        public int b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f7141b.size(); i6++) {
                if (this.f7141b.get(i6).a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f7144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f7146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f7147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f7149f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f7144a = Float.NaN;
            this.f7145b = Float.NaN;
            this.f7146c = Float.NaN;
            this.f7147d = Float.NaN;
            this.f7148e = -1;
            this.f7149f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.la);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.ma) {
                    this.f7148e = typedArrayObtainStyledAttributes.getResourceId(index, this.f7148e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7148e);
                    context.getResources().getResourceName(this.f7148e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f7149f = true;
                    }
                } else if (index == f.na) {
                    this.f7147d = typedArrayObtainStyledAttributes.getDimension(index, this.f7147d);
                } else if (index == f.oa) {
                    this.f7145b = typedArrayObtainStyledAttributes.getDimension(index, this.f7145b);
                } else if (index == f.pa) {
                    this.f7146c = typedArrayObtainStyledAttributes.getDimension(index, this.f7146c);
                } else if (index == f.qa) {
                    this.f7144a = typedArrayObtainStyledAttributes.getDimension(index, this.f7144a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f6, float f7) {
            if (!Float.isNaN(this.f7144a) && f6 < this.f7144a) {
                return false;
            }
            if (!Float.isNaN(this.f7145b) && f7 < this.f7145b) {
                return false;
            }
            if (Float.isNaN(this.f7146c) || f6 <= this.f7146c) {
                return Float.isNaN(this.f7147d) || f7 <= this.f7147d;
            }
            return false;
        }
    }

    public h(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.G9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == f.H9) {
                this.f7135a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7135a);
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
                                this.f7138d.put(aVar.f7140a, aVar);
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
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    public int a(int i6, int i7, float f6, float f7) {
        a aVar = this.f7138d.get(i7);
        if (aVar == null) {
            return i7;
        }
        if (f6 != -1.0f && f7 != -1.0f) {
            b bVar = null;
            for (b bVar2 : aVar.f7141b) {
                if (bVar2.a(f6, f7)) {
                    if (i6 != bVar2.f7148e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f7148e : aVar.f7142c;
        }
        if (aVar.f7142c != i6) {
            Iterator<b> it = aVar.f7141b.iterator();
            while (it.hasNext()) {
                if (i6 == it.next().f7148e) {
                }
            }
            return aVar.f7142c;
        }
        return i6;
    }

    public int c(int i6, int i7, int i8) {
        return d(-1, i6, i7, i8);
    }

    public int d(int i6, int i7, float f6, float f7) {
        int iB;
        if (i6 != i7) {
            a aVar = this.f7138d.get(i7);
            if (aVar == null) {
                return -1;
            }
            int iB2 = aVar.b(f6, f7);
            return iB2 == -1 ? aVar.f7142c : aVar.f7141b.get(iB2).f7148e;
        }
        a aVarValueAt = i7 == -1 ? this.f7138d.valueAt(0) : this.f7138d.get(this.f7136b);
        if (aVarValueAt == null) {
            return -1;
        }
        if ((this.f7137c == -1 || !aVarValueAt.f7141b.get(i6).a(f6, f7)) && i6 != (iB = aVarValueAt.b(f6, f7))) {
            return iB == -1 ? aVarValueAt.f7142c : aVarValueAt.f7141b.get(iB).f7148e;
        }
        return i6;
    }
}
