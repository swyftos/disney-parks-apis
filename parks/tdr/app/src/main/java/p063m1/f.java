package p063m1;

import N0.H;
import N0.m;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import v5.t;

/* JADX INFO: compiled from: XmpMotionPhotoDescriptionParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f18229a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f18230b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f18231c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) throws IOException {
        try {
            return b(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            m.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static c b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!H.e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a("Couldn't find xmp metadata", null);
        }
        t<c.a> tVarZ = t.z();
        long jE = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (H.e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                tVarZ = c(xmlPullParserNewPullParser);
            } else if (H.e(xmlPullParserNewPullParser, "Container:Directory")) {
                tVarZ = f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (H.e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                tVarZ = f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!H.c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (tVarZ.isEmpty()) {
            return null;
        }
        return new c(jE, tVarZ);
    }

    private static t<c.a> c(XmlPullParser xmlPullParser) {
        for (String str : f18231c) {
            String strA = H.a(xmlPullParser, str);
            if (strA != null) {
                return t.D(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return t.z();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : f18229a) {
            String strA = H.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) {
        for (String str : f18230b) {
            String strA = H.a(xmlPullParser, str);
            if (strA != null) {
                long j5 = Long.parseLong(strA);
                if (j5 == -1) {
                    return -9223372036854775807L;
                }
                return j5;
            }
        }
        return -9223372036854775807L;
    }

    private static t<c.a> f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        t.a aVarS = t.s();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (H.e(xmlPullParser, str3)) {
                String strA = H.a(xmlPullParser, str2 + ":Mime");
                String strA2 = H.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = H.a(xmlPullParser, str2 + ":Length");
                String strA4 = H.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return t.z();
                }
                aVarS.h(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!H.c(xmlPullParser, str4));
        return aVarS.k();
    }
}
