package m7;

import com.google.common.collect.j0;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import x5.w;
import z5.e1;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        } catch (XmlPullParserException | w | NumberFormatException unused) {
            v.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static c c(String str) throws XmlPullParserException, w, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!e1.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw w.a("Couldn't find xmp metadata", (Throwable) null);
        }
        j0<c.a> j0VarW = j0.w();
        long jF = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (e1.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!e(xmlPullParserNewPullParser)) {
                    return null;
                }
                jF = f(xmlPullParserNewPullParser);
                j0VarW = d(xmlPullParserNewPullParser);
            } else if (e1.f(xmlPullParserNewPullParser, "Container:Directory")) {
                j0VarW = g(xmlPullParserNewPullParser, "Container", "Item");
            } else if (e1.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                j0VarW = g(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!e1.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (j0VarW.isEmpty()) {
            return null;
        }
        return new c(jF, j0VarW);
    }

    private static j0<c.a> d(XmlPullParser xmlPullParser) {
        for (String str : c) {
            String strA = e1.a(xmlPullParser, str);
            if (strA != null) {
                return j0.z(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return j0.w();
    }

    private static boolean e(XmlPullParser xmlPullParser) {
        for (String str : a) {
            String strA = e1.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long f(XmlPullParser xmlPullParser) {
        for (String str : b) {
            String strA = e1.a(xmlPullParser, str);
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

    private static j0<c.a> g(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        j0.a aVarM = j0.m();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, str3)) {
                String strA = e1.a(xmlPullParser, str2 + ":Mime");
                String strA2 = e1.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = e1.a(xmlPullParser, str2 + ":Length");
                String strA4 = e1.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return j0.w();
                }
                aVarM.i(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!e1.d(xmlPullParser, str4));
        return aVarM.m();
    }
}
