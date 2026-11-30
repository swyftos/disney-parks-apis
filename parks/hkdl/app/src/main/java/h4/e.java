package h4;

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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e {

    public interface a {
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c[] f16666a;

        public b(c[] cVarArr) {
            this.f16666a = cVarArr;
        }

        public c[] a() {
            return this.f16666a;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f16669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f16670d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f16671e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f16672f;

        public c(String str, int i6, boolean z6, String str2, int i7, int i8) {
            this.f16667a = str;
            this.f16668b = i6;
            this.f16669c = z6;
            this.f16670d = str2;
            this.f16671e = i7;
            this.f16672f = i8;
        }

        public int a() {
            return this.f16672f;
        }

        public int b() {
            return this.f16671e;
        }

        public String c() {
            return this.f16670d;
        }

        public int d() {
            return this.f16668b;
        }

        public boolean e() {
            return this.f16669c;
        }
    }

    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<q4.e> f16673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f16676d;

        public d(List<q4.e> list, int i6, int i7, String str) {
            this.f16673a = list;
            this.f16675c = i6;
            this.f16674b = i7;
            this.f16676d = str;
        }

        public int a() {
            return this.f16675c;
        }

        public List<q4.e> b() {
            return this.f16673a;
        }

        public String c() {
            return this.f16676d;
        }

        public int d() {
            return this.f16674b;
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

    private static q4.e d(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List<List<byte[]>> list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), e4.f.B);
        try {
            String string = typedArrayObtainAttributes.getString(e4.f.C);
            String string2 = typedArrayObtainAttributes.getString(e4.f.D);
            String string3 = typedArrayObtainAttributes.getString(e4.f.E);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                h(xmlPullParser);
            }
            q4.e eVar = new q4.e(str, str2, string, list, string2, string3);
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
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), e4.f.f12154h);
        String string = typedArrayObtainAttributes.getString(e4.f.f12155i);
        String string2 = typedArrayObtainAttributes.getString(e4.f.f12160n);
        String string3 = typedArrayObtainAttributes.getString(e4.f.f12161o);
        String string4 = typedArrayObtainAttributes.getString(e4.f.f12157k);
        int resourceId = typedArrayObtainAttributes.getResourceId(e4.f.f12156j, 0);
        int integer = typedArrayObtainAttributes.getInteger(e4.f.f12158l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(e4.f.f12159m, 500);
        String string5 = typedArrayObtainAttributes.getString(e4.f.f12162p);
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
        arrayList2.add(new q4.e(string, string2, string3, listC, null, null));
        if (string4 != null) {
            arrayList2.add(new q4.e(string, string2, string4, listC, null, null));
        }
        return new d(arrayList2, integer, integer2, string5);
    }

    private static c g(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), e4.f.f12163q);
        int i6 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(e4.f.f12172z) ? e4.f.f12172z : e4.f.f12165s, 400);
        boolean z6 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(e4.f.f12170x) ? e4.f.f12170x : e4.f.f12166t, 0);
        int i7 = typedArrayObtainAttributes.hasValue(e4.f.A) ? e4.f.A : e4.f.f12167u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(e4.f.f12171y) ? e4.f.f12171y : e4.f.f12168v);
        int i8 = typedArrayObtainAttributes.getInt(i7, 0);
        int i9 = typedArrayObtainAttributes.hasValue(e4.f.f12169w) ? e4.f.f12169w : e4.f.f12164r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i9, 0);
        String string2 = typedArrayObtainAttributes.getString(i9);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            h(xmlPullParser);
        }
        return new c(string2, i6, z6, string, i8, resourceId);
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
