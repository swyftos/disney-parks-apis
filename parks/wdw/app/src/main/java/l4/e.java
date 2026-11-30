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

/* JADX INFO: loaded from: classes.dex */
public class e {

    public interface a {
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c[] f17452a;

        public b(c[] cVarArr) {
            this.f17452a = cVarArr;
        }

        public c[] a() {
            return this.f17452a;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f17455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f17456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f17457e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f17458f;

        public c(String str, int i6, boolean z5, String str2, int i7, int i8) {
            this.f17453a = str;
            this.f17454b = i6;
            this.f17455c = z5;
            this.f17456d = str2;
            this.f17457e = i7;
            this.f17458f = i8;
        }

        public int a() {
            return this.f17458f;
        }

        public int b() {
            return this.f17457e;
        }

        public String c() {
            return this.f17456d;
        }

        public int d() {
            return this.f17454b;
        }

        public boolean e() {
            return this.f17455c;
        }
    }

    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<u4.e> f17459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f17462d;

        public d(List<u4.e> list, int i6, int i7, String str) {
            this.f17459a = list;
            this.f17461c = i6;
            this.f17460b = i7;
            this.f17462d = str;
        }

        public int a() {
            return this.f17461c;
        }

        public List<u4.e> b() {
            return this.f17459a;
        }

        public String c() {
            return this.f17462d;
        }

        public int d() {
            return this.f17460b;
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
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), i4.i.FontFamilyProviderFallback);
        try {
            String string = typedArrayObtainAttributes.getString(i4.i.FontFamilyProviderFallback_fontProviderQuery);
            String string2 = typedArrayObtainAttributes.getString(i4.i.FontFamilyProviderFallback_fontProviderSystemFontFamily);
            String string3 = typedArrayObtainAttributes.getString(i4.i.FontFamilyProviderFallback_fontVariationSettings);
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
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), i4.i.FontFamily);
        String string = typedArrayObtainAttributes.getString(i4.i.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(i4.i.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(i4.i.FontFamily_fontProviderQuery);
        String string4 = typedArrayObtainAttributes.getString(i4.i.FontFamily_fontProviderFallbackQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(i4.i.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(i4.i.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(i4.i.FontFamily_fontProviderFetchTimeout, 500);
        String string5 = typedArrayObtainAttributes.getString(i4.i.FontFamily_fontProviderSystemFontFamily);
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
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), i4.i.FontFamilyFont);
        int i6 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(i4.i.FontFamilyFont_fontWeight) ? i4.i.FontFamilyFont_fontWeight : i4.i.FontFamilyFont_android_fontWeight, 400);
        boolean z5 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(i4.i.FontFamilyFont_fontStyle) ? i4.i.FontFamilyFont_fontStyle : i4.i.FontFamilyFont_android_fontStyle, 0);
        int i7 = typedArrayObtainAttributes.hasValue(i4.i.FontFamilyFont_ttcIndex) ? i4.i.FontFamilyFont_ttcIndex : i4.i.FontFamilyFont_android_ttcIndex;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(i4.i.FontFamilyFont_fontVariationSettings) ? i4.i.FontFamilyFont_fontVariationSettings : i4.i.FontFamilyFont_android_fontVariationSettings);
        int i8 = typedArrayObtainAttributes.getInt(i7, 0);
        int i9 = typedArrayObtainAttributes.hasValue(i4.i.FontFamilyFont_font) ? i4.i.FontFamilyFont_font : i4.i.FontFamilyFont_android_font;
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
