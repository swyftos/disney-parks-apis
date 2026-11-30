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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7228a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7229b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7230c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<a> f7231d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<c> f7232e = new SparseArray<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f7234b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7236d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f7235c = -1;
            this.f7236d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.O9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.P9) {
                    this.f7233a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7233a);
                } else if (index == f.Q9) {
                    this.f7235c = typedArrayObtainStyledAttributes.getResourceId(index, this.f7235c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7235c);
                    context.getResources().getResourceName(this.f7235c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f7236d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f7234b.add(bVar);
        }

        public int b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f7234b.size(); i6++) {
                if (this.f7234b.get(i6).a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f7237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f7239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f7240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f7242f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f7237a = Float.NaN;
            this.f7238b = Float.NaN;
            this.f7239c = Float.NaN;
            this.f7240d = Float.NaN;
            this.f7241e = -1;
            this.f7242f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.ya);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.f7225za) {
                    this.f7241e = typedArrayObtainStyledAttributes.getResourceId(index, this.f7241e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7241e);
                    context.getResources().getResourceName(this.f7241e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f7242f = true;
                    }
                } else if (index == f.Aa) {
                    this.f7240d = typedArrayObtainStyledAttributes.getDimension(index, this.f7240d);
                } else if (index == f.Ba) {
                    this.f7238b = typedArrayObtainStyledAttributes.getDimension(index, this.f7238b);
                } else if (index == f.Ca) {
                    this.f7239c = typedArrayObtainStyledAttributes.getDimension(index, this.f7239c);
                } else if (index == f.Da) {
                    this.f7237a = typedArrayObtainStyledAttributes.getDimension(index, this.f7237a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f6, float f7) {
            if (!Float.isNaN(this.f7237a) && f6 < this.f7237a) {
                return false;
            }
            if (!Float.isNaN(this.f7238b) && f7 < this.f7238b) {
                return false;
            }
            if (Float.isNaN(this.f7239c) || f6 <= this.f7239c) {
                return Float.isNaN(this.f7240d) || f7 <= this.f7240d;
            }
            return false;
        }
    }

    public h(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.T9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == f.U9) {
                this.f7228a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7228a);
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
                                this.f7231d.put(aVar.f7233a, aVar);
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
        a aVar = this.f7231d.get(i7);
        if (aVar == null) {
            return i7;
        }
        if (f6 != -1.0f && f7 != -1.0f) {
            b bVar = null;
            for (b bVar2 : aVar.f7234b) {
                if (bVar2.a(f6, f7)) {
                    if (i6 != bVar2.f7241e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f7241e : aVar.f7235c;
        }
        if (aVar.f7235c != i6) {
            Iterator<b> it = aVar.f7234b.iterator();
            while (it.hasNext()) {
                if (i6 == it.next().f7241e) {
                }
            }
            return aVar.f7235c;
        }
        return i6;
    }

    public int c(int i6, int i7, int i8) {
        return d(-1, i6, i7, i8);
    }

    public int d(int i6, int i7, float f6, float f7) {
        int iB;
        if (i6 != i7) {
            a aVar = this.f7231d.get(i7);
            if (aVar == null) {
                return -1;
            }
            int iB2 = aVar.b(f6, f7);
            return iB2 == -1 ? aVar.f7235c : aVar.f7234b.get(iB2).f7241e;
        }
        a aVarValueAt = i7 == -1 ? this.f7231d.valueAt(0) : this.f7231d.get(this.f7229b);
        if (aVarValueAt == null) {
            return -1;
        }
        if ((this.f7230c == -1 || !aVarValueAt.f7234b.get(i6).a(f6, f7)) && i6 != (iB = aVarValueAt.b(f6, f7))) {
            return iB == -1 ? aVarValueAt.f7235c : aVarValueAt.f7234b.get(iB).f7241e;
        }
        return i6;
    }
}
