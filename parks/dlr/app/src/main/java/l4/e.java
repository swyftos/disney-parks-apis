package l4;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.p000activity.l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class e {

    public interface a {
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c[] f18098a;

        public b(c[] cVarArr) {
            this.f18098a = cVarArr;
        }

        public c[] a() {
            return this.f18098a;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f18101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f18103e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18104f;

        public c(String str, int i6, boolean z5, String str2, int i7, int i8) {
            this.f18099a = str;
            this.f18100b = i6;
            this.f18101c = z5;
            this.f18102d = str2;
            this.f18103e = i7;
            this.f18104f = i8;
        }

        public int a() {
            return this.f18104f;
        }

        public int b() {
            return this.f18103e;
        }

        public String c() {
            return this.f18102d;
        }

        public int d() {
            return this.f18100b;
        }

        public boolean e() {
            return this.f18101c;
        }
    }

    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<u4.e> f18105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18108d;

        public d(List<u4.e> list, int i6, int i7, String str) {
            this.f18105a = list;
            this.f18107c = i6;
            this.f18106b = i7;
            this.f18108d = str;
        }

        public int a() {
            return this.f18107c;
        }

        public List<u4.e> b() {
            return this.f18105a;
        }

        public String c() {
            return this.f18108d;
        }

        public int d() {
            return this.f18106b;
        }
    }

    private static int a(TypedArray typedArray, int i6) {
        return typedArray.getType(i6);
    }

    public static a b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return e(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i6) {
        if (i6 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i7 = 0; i7 < typedArrayObtainTypedArray.length(); i7++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        arrayList.add(i(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(i(resources.getStringArray(i6)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static u4.e d(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List<List<byte[]>> list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), i4.i.B);
        try {
            String string = typedArrayObtainAttributes.getString(i4.i.C);
            String string2 = typedArrayObtainAttributes.getString(i4.i.D);
            String string3 = typedArrayObtainAttributes.getString(i4.i.E);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                h(xmlPullParser);
            }
            u4.e eVar = new u4.e(str, str2, string, list, string2, string3);
            l0.a(typedArrayObtainAttributes);
            return eVar;
        } catch (Throwable th) {
            if (typedArrayObtainAttributes == null) {
                throw th;
            }
            try {
                l0.a(typedArrayObtainAttributes);
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static a e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return f(xmlPullParser, resources);
        }
        h(xmlPullParser);
        return null;
    }

    private static a f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), i4.i.f16190h);
        String string = typedArrayObtainAttributes.getString(i4.i.f16191i);
        String string2 = typedArrayObtainAttributes.getString(i4.i.f16196n);
        String string3 = typedArrayObtainAttributes.getString(i4.i.f16197o);
        String string4 = typedArrayObtainAttributes.getString(i4.i.f16193k);
        int resourceId = typedArrayObtainAttributes.getResourceId(i4.i.f16192j, 0);
        int integer = typedArrayObtainAttributes.getInteger(i4.i.f16194l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(i4.i.f16195m, 500);
        String string5 = typedArrayObtainAttributes.getString(i4.i.f16198p);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(g(xmlPullParser, resources));
                    } else {
                        h(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new b((c[]) arrayList.toArray(new c[0]));
        }
        List<List<byte[]>> listC = c(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("fallback")) {
                    arrayList2.add(d(xmlPullParser, resources, string, string2, listC));
                } else {
                    h(xmlPullParser);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new d(arrayList2, integer, integer2, string5);
        }
        if (string3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList2.add(new u4.e(string, string2, string3, listC, null, null));
        if (string4 != null) {
            arrayList2.add(new u4.e(string, string2, string4, listC, null, null));
        }
        return new d(arrayList2, integer, integer2, string5);
    }

    private static c g(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), i4.i.f16199q);
        int i6 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(i4.i.f16208z) ? i4.i.f16208z : i4.i.f16201s, 400);
        boolean z5 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(i4.i.f16206x) ? i4.i.f16206x : i4.i.f16202t, 0);
        int i7 = typedArrayObtainAttributes.hasValue(i4.i.A) ? i4.i.A : i4.i.f16203u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(i4.i.f16207y) ? i4.i.f16207y : i4.i.f16204v);
        int i8 = typedArrayObtainAttributes.getInt(i7, 0);
        int i9 = typedArrayObtainAttributes.hasValue(i4.i.f16205w) ? i4.i.f16205w : i4.i.f16200r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i9, 0);
        String string2 = typedArrayObtainAttributes.getString(i9);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            h(xmlPullParser);
        }
        return new c(string2, i6, z5, string, i8, resourceId);
    }

    private static void h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i6++;
            } else if (next == 3) {
                i6--;
            }
        }
    }

    private static List<byte[]> i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
