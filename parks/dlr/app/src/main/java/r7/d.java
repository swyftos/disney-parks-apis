package r7;

import com.google.common.collect.v0;
import e6.w;
import h6.b1;
import h6.t;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class d {
    private static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : a) {
            if (str.contains(str2 + "=\"1\"")) {
                return true;
            }
        }
        return false;
    }

    public static c b(String str) throws IOException {
        try {
            return c(str);
        } catch (w | NumberFormatException | XmlPullParserException unused) {
            t.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static c c(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!b1.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw w.a("Couldn't find xmp metadata", null);
        }
        v0<c.a> v0VarY = v0.y();
        long jF = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (b1.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!e(xmlPullParserNewPullParser)) {
                    return null;
                }
                jF = f(xmlPullParserNewPullParser);
                v0VarY = d(xmlPullParserNewPullParser);
            } else if (b1.f(xmlPullParserNewPullParser, "Container:Directory")) {
                v0VarY = g(xmlPullParserNewPullParser, "Container", "Item");
            } else if (b1.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                v0VarY = g(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!b1.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (v0VarY.isEmpty()) {
            return null;
        }
        return new c(jF, v0VarY);
    }

    private static v0<c.a> d(XmlPullParser xmlPullParser) {
        for (String str : c) {
            String strA = b1.a(xmlPullParser, str);
            if (strA != null) {
                return v0.A(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return v0.y();
    }

    private static boolean e(XmlPullParser xmlPullParser) {
        for (String str : a) {
            String strA = b1.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long f(XmlPullParser xmlPullParser) {
        for (String str : b) {
            String strA = b1.a(xmlPullParser, str);
            if (strA != null) {
                long j = Long.parseLong(strA);
                if (j == -1) {
                    return -9223372036854775807L;
                }
                return j;
            }
        }
        return -9223372036854775807L;
    }

    private static v0<c.a> g(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        v0.a aVarM = v0.m();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (b1.f(xmlPullParser, str3)) {
                String strA = b1.a(xmlPullParser, str2 + ":Mime");
                String strA2 = b1.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = b1.a(xmlPullParser, str2 + ":Length");
                String strA4 = b1.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return v0.y();
                }
                aVarM.i(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!b1.d(xmlPullParser, str4));
        return aVarM.m();
    }
}
