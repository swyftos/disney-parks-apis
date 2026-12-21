package p147l1;

import M0.H;
import M0.m;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: XmpMotionPhotoDescriptionParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f47351a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f47352b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f47353c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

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
        AbstractC5173t<c.a> abstractC5173tB = AbstractC5173t.B();
        long jE = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (H.e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                abstractC5173tB = c(xmlPullParserNewPullParser);
            } else if (H.e(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC5173tB = f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (H.e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC5173tB = f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!H.c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC5173tB.isEmpty()) {
            return null;
        }
        return new c(jE, abstractC5173tB);
    }

    private static AbstractC5173t<c.a> c(XmlPullParser xmlPullParser) {
        for (String str : f47353c) {
            String strA = H.a(xmlPullParser, str);
            if (strA != null) {
                return AbstractC5173t.D(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return AbstractC5173t.B();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : f47351a) {
            String strA = H.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) {
        for (String str : f47352b) {
            String strA = H.a(xmlPullParser, str);
            if (strA != null) {
                long j10 = Long.parseLong(strA);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    private static AbstractC5173t<c.a> f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC5173t.a aVarS = AbstractC5173t.s();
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
                    return AbstractC5173t.B();
                }
                aVarS.a(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!H.c(xmlPullParser, str4));
        return aVarS.k();
    }
}
