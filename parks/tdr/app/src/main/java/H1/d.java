package H1;

import B1.i;
import B1.k;
import B1.r;
import N0.C0574a;
import N0.C0578e;
import N0.G;
import N0.H;
import N0.InterfaceC0580g;
import N0.m;
import android.text.Layout;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.disney.id.android.Guest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: TtmlParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f1198b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f1199c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f1200d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f1201e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f1202f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f1203g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f1204h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f1205i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f1206a;

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f1207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f1209c;

        a(float f5, int i5, int i6) {
            this.f1207a = f5;
            this.f1208b = i5;
            this.f1209c = i6;
        }
    }

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1211b;

        b(int i5, int i6) {
            this.f1210a = i5;
            this.f1211b = i6;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f1206a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e5) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e5);
        }
    }

    private static g a(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals(Guest.DATA) || str.equals("information");
    }

    private static Layout.Alignment h(String str) {
        String strE = u5.b.e(str);
        strE.getClass();
        switch (strE) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static int i(XmlPullParser xmlPullParser, int i5) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i5;
        }
        Matcher matcher = f1204h.matcher(attributeValue);
        if (!matcher.matches()) {
            m.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i5;
        }
        boolean z4 = true;
        try {
            int i6 = Integer.parseInt((String) C0574a.e(matcher.group(1)));
            int i7 = Integer.parseInt((String) C0574a.e(matcher.group(2)));
            if (i6 == 0 || i7 == 0) {
                z4 = false;
            }
            C0574a.b(z4, "Invalid cell resolution " + i6 + " " + i7);
            return i7;
        } catch (NumberFormatException unused) {
            m.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i5;
        }
    }

    private static void j(String str, g gVar) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrA1 = G.a1(str, "\\s+");
        if (strArrA1.length == 1) {
            matcher = f1200d.matcher(str);
        } else {
            if (strArrA1.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrA1.length + ".");
            }
            matcher = f1200d.matcher(strArrA1[1]);
            m.h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) C0574a.e(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                gVar.z(3);
                break;
            case "em":
                gVar.z(2);
                break;
            case "px":
                gVar.z(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        gVar.y(Float.parseFloat((String) C0574a.e(matcher.group(1))));
    }

    private static a k(XmlPullParser xmlPullParser) {
        float f5;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i5 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrA1 = G.a1(attributeValue2, " ");
            C0574a.b(strArrA1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f5 = Integer.parseInt(strArrA1[0]) / Integer.parseInt(strArrA1[1]);
        } else {
            f5 = 1.0f;
        }
        a aVar = f1205i;
        int i6 = aVar.f1208b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i6 = Integer.parseInt(attributeValue3);
        }
        int i7 = aVar.f1209c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i7 = Integer.parseInt(attributeValue4);
        }
        return new a(i5 * f5, i6, i7);
    }

    private static Map<String, g> l(XmlPullParser xmlPullParser, Map<String, g> map, int i5, b bVar, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (H.e(xmlPullParser, "style")) {
                String strA = H.a(xmlPullParser, "style");
                g gVarQ = q(xmlPullParser, new g());
                if (strA != null) {
                    for (String str : r(strA)) {
                        gVarQ.a(map.get(str));
                    }
                }
                String strG = gVarQ.g();
                if (strG != null) {
                    map.put(strG, gVarQ);
                }
            } else if (H.e(xmlPullParser, "region")) {
                e eVarO = o(xmlPullParser, i5, bVar);
                if (eVarO != null) {
                    map2.put(eVarO.f1212a, eVarO);
                }
            } else if (H.e(xmlPullParser, "metadata")) {
                m(xmlPullParser, map3);
            }
        } while (!H.c(xmlPullParser, "head"));
        return map;
    }

    private static void m(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (H.e(xmlPullParser, "image") && (strA = H.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!H.c(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0035  */
    private static c n(XmlPullParser xmlPullParser, c cVar, Map<String, e> map, a aVar) throws SubtitleDecoderException {
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        g gVarQ = q(xmlPullParser, null);
        long j5 = -9223372036854775807L;
        long jS = -9223372036854775807L;
        long jS2 = -9223372036854775807L;
        long jS3 = -9223372036854775807L;
        String str = "";
        int i5 = 0;
        String strSubstring = null;
        while (i5 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i5);
            long j6 = j5;
            String attributeValue = xmlPullParser.getAttributeValue(i5);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i5++;
                    j5 = j6;
                    break;
                case "dur":
                    jS3 = s(attributeValue, aVar);
                    break;
                case "end":
                    jS2 = s(attributeValue, aVar);
                    break;
                case "begin":
                    jS = s(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrR = r(attributeValue);
                    if (strArrR.length > 0) {
                        strArr = strArrR;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i5++;
            j5 = j6;
        }
        long j7 = j5;
        if (cVar != null) {
            long j8 = cVar.f1188d;
            if (j8 != j7) {
                if (jS != j7) {
                    jS += j8;
                }
                if (jS2 != j7) {
                    jS2 += j8;
                }
            }
        }
        long j9 = jS;
        if (jS2 == j7) {
            if (jS3 != j7) {
                jS2 = j9 + jS3;
            } else if (cVar != null) {
                long j10 = cVar.f1189e;
                if (j10 != j7) {
                    jS2 = j10;
                }
            }
        }
        return c.c(xmlPullParser.getName(), j9, jS2, gVarQ, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    private static e o(XmlPullParser xmlPullParser, int i5, b bVar) {
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        int i7;
        byte b5 = 0;
        int i8 = 1;
        String strA = H.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = H.a(xmlPullParser, "origin");
        if (strA2 == null) {
            m.h("TtmlParser", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f1202f;
        Matcher matcher = pattern.matcher(strA2);
        Pattern pattern2 = f1203g;
        Matcher matcher2 = pattern2.matcher(strA2);
        if (matcher.matches()) {
            try {
                f5 = Float.parseFloat((String) C0574a.e(matcher.group(1))) / 100.0f;
                f6 = Float.parseFloat((String) C0574a.e(matcher.group(2))) / 100.0f;
            } catch (NumberFormatException unused) {
                m.h("TtmlParser", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                m.h("TtmlParser", "Ignoring region with unsupported origin: " + strA2);
                return null;
            }
            if (bVar == null) {
                m.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i9 = Integer.parseInt((String) C0574a.e(matcher2.group(1)));
                int i10 = Integer.parseInt((String) C0574a.e(matcher2.group(2)));
                float f9 = i9 / bVar.f1210a;
                float f10 = i10 / bVar.f1211b;
                f5 = f9;
                f6 = f10;
            } catch (NumberFormatException unused2) {
                m.h("TtmlParser", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        }
        String strA3 = H.a(xmlPullParser, "extent");
        if (strA3 == null) {
            m.h("TtmlParser", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strA3);
        Matcher matcher4 = pattern2.matcher(strA3);
        if (matcher3.matches()) {
            try {
                f7 = Float.parseFloat((String) C0574a.e(matcher3.group(1))) / 100.0f;
                f8 = Float.parseFloat((String) C0574a.e(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                m.h("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                m.h("TtmlParser", "Ignoring region with unsupported extent: " + strA2);
                return null;
            }
            if (bVar == null) {
                m.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i11 = Integer.parseInt((String) C0574a.e(matcher4.group(1)));
                int i12 = Integer.parseInt((String) C0574a.e(matcher4.group(2)));
                float f11 = i11 / bVar.f1210a;
                f8 = i12 / bVar.f1211b;
                f7 = f11;
            } catch (NumberFormatException unused4) {
                m.h("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        }
        float f12 = f8;
        String strA4 = H.a(xmlPullParser, "displayAlign");
        if (strA4 != null) {
            String strE = u5.b.e(strA4);
            strE.getClass();
            if (strE.equals("center")) {
                f6 += f12 / 2.0f;
                i6 = 1;
            } else if (strE.equals("after")) {
                f6 += f12;
                i6 = 2;
            } else {
                i6 = 0;
            }
        } else {
            i6 = 0;
        }
        float f13 = f6;
        float f14 = 1.0f / i5;
        String strA5 = H.a(xmlPullParser, "writingMode");
        if (strA5 != null) {
            String strE2 = u5.b.e(strA5);
            strE2.getClass();
            switch (strE2.hashCode()) {
                case 3694:
                    if (!strE2.equals("tb")) {
                        b5 = -1;
                    }
                    break;
                case 3553396:
                    b5 = !strE2.equals("tblr") ? (byte) -1 : (byte) 1;
                    break;
                case 3553576:
                    b5 = !strE2.equals("tbrl") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b5 = -1;
                    break;
            }
            switch (b5) {
                case 0:
                case 1:
                    i7 = 2;
                    break;
                default:
                    i8 = Integer.MIN_VALUE;
                case 2:
                    i7 = i8;
                    break;
            }
        } else {
            i8 = Integer.MIN_VALUE;
            i7 = i8;
        }
        return new e(strA, f5, f13, 0, i6, f7, f12, 1, f14, i7);
    }

    private static float p(String str) {
        Matcher matcher = f1201e.matcher(str);
        if (!matcher.matches()) {
            m.h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C0574a.e(matcher.group(1)))));
        } catch (NumberFormatException e5) {
            m.i("TtmlParser", "Failed to parse shear: " + str, e5);
            return Float.MAX_VALUE;
        }
    }

    private static g q(XmlPullParser xmlPullParser, g gVar) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i5 = 0; i5 < attributeCount; i5++) {
            String attributeValue = xmlPullParser.getAttributeValue(i5);
            String attributeName = xmlPullParser.getAttributeName(i5);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    gVar = a(gVar).B("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    gVar = a(gVar).x(attributeValue);
                    break;
                case "textAlign":
                    gVar = a(gVar).H(h(attributeValue));
                    break;
                case "textDecoration":
                    String strE = u5.b.e(attributeValue);
                    strE.getClass();
                    switch (strE) {
                        case "nounderline":
                            gVar = a(gVar).K(false);
                            break;
                        case "underline":
                            gVar = a(gVar).K(true);
                            break;
                        case "nolinethrough":
                            gVar = a(gVar).C(false);
                            break;
                        case "linethrough":
                            gVar = a(gVar).C(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    gVar = a(gVar).v("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        gVar = a(gVar).A(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strE2 = u5.b.e(attributeValue);
                    strE2.getClass();
                    switch (strE2) {
                        case "baseContainer":
                        case "base":
                            gVar = a(gVar).F(2);
                            break;
                        case "container":
                            gVar = a(gVar).F(1);
                            break;
                        case "delimiter":
                            gVar = a(gVar).F(4);
                            break;
                        case "textContainer":
                        case "text":
                            gVar = a(gVar).F(3);
                            break;
                    }
                    break;
                case "color":
                    gVar = a(gVar);
                    try {
                        gVar.w(C0578e.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        m.h("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    gVar = a(gVar).G(p(attributeValue));
                    break;
                case "textCombine":
                    String strE3 = u5.b.e(attributeValue);
                    strE3.getClass();
                    if (!strE3.equals("all")) {
                        if (strE3.equals("none")) {
                            gVar = a(gVar).I(false);
                        }
                        break;
                    } else {
                        gVar = a(gVar).I(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        gVar = a(gVar);
                        j(attributeValue, gVar);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        m.h("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    gVar = a(gVar).J(H1.b.a(attributeValue));
                    break;
                case "rubyPosition":
                    String strE4 = u5.b.e(attributeValue);
                    strE4.getClass();
                    if (!strE4.equals("before")) {
                        if (strE4.equals("after")) {
                            gVar = a(gVar).E(2);
                        }
                        break;
                    } else {
                        gVar = a(gVar).E(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    gVar = a(gVar);
                    try {
                        gVar.u(C0578e.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        m.h("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    gVar = a(gVar).D(h(attributeValue));
                    break;
            }
        }
        return gVar;
    }

    private static String[] r(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : G.a1(strTrim, "\\s+");
    }

    private static long s(String str, a aVar) throws SubtitleDecoderException {
        double d5;
        double d6;
        byte b5 = 4;
        Matcher matcher = f1198b.matcher(str);
        if (matcher.matches()) {
            double d7 = (Long.parseLong((String) C0574a.e(matcher.group(1))) * 3600) + (Long.parseLong((String) C0574a.e(matcher.group(2))) * 60) + Long.parseLong((String) C0574a.e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d8 = d7 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d9 = d8 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.f1207a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d9 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.f1208b)) / ((double) aVar.f1207a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f1199c.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        double d10 = Double.parseDouble((String) C0574a.e(matcher2.group(1)));
        String str2 = (String) C0574a.e(matcher2.group(2));
        str2.getClass();
        switch (str2.hashCode()) {
            case 102:
                b5 = !str2.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b5 = !str2.equals("h") ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b5 = !str2.equals("m") ? (byte) -1 : (byte) 2;
                break;
            case 116:
                b5 = !str2.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b5 = -1;
                }
                break;
            default:
                b5 = -1;
                break;
        }
        switch (b5) {
            case 0:
                d5 = aVar.f1207a;
                d10 /= d5;
                return (long) (d10 * 1000000.0d);
            case 1:
                d6 = 3600.0d;
                break;
            case 2:
                d6 = 60.0d;
                break;
            case 3:
                d5 = aVar.f1209c;
                d10 /= d5;
                return (long) (d10 * 1000000.0d);
            case 4:
                d5 = 1000.0d;
                d10 /= d5;
                return (long) (d10 * 1000000.0d);
            default:
                return (long) (d10 * 1000000.0d);
        }
        d10 *= d6;
        return (long) (d10 * 1000000.0d);
    }

    private static b t(XmlPullParser xmlPullParser) {
        String strA = H.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f1203g.matcher(strA);
        if (!matcher.matches()) {
            m.h("TtmlParser", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) C0574a.e(matcher.group(1))), Integer.parseInt((String) C0574a.e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            m.h("TtmlParser", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    @Override // B1.r
    public k e(byte[] bArr, int i5, int i6) {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f1206a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            h hVar = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i5, i6), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i7 = 0;
            int i8 = 15;
            a aVarK = f1205i;
            b bVarT = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i7 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarK = k(xmlPullParserNewPullParser);
                            i8 = i(xmlPullParserNewPullParser, 15);
                            bVarT = t(xmlPullParserNewPullParser);
                        }
                        a aVar = aVarK;
                        b bVar = bVarT;
                        int i9 = i8;
                        if (b(name)) {
                            if ("head".equals(name)) {
                                l(xmlPullParserNewPullParser, map, i9, bVar, map2, map3);
                            } else {
                                try {
                                    c cVarN = n(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarN);
                                    if (cVar != null) {
                                        cVar.a(cVarN);
                                    }
                                } catch (SubtitleDecoderException e5) {
                                    m.i("TtmlParser", "Suppressing parser error", e5);
                                    i7++;
                                }
                            }
                            i8 = i9;
                            bVarT = bVar;
                            aVarK = aVar;
                        } else {
                            m.f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i7++;
                        i8 = i9;
                        bVarT = bVar;
                        aVarK = aVar;
                    } else if (eventType == 4) {
                        ((c) C0574a.e(cVar)).a(c.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((c) C0574a.e((c) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i7++;
                } else if (eventType == 3) {
                    i7--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (k) C0574a.e(hVar);
        } catch (IOException e6) {
            throw new IllegalStateException("Unexpected error when reading input.", e6);
        } catch (XmlPullParserException e7) {
            throw new IllegalStateException("Unable to decode source", e7);
        }
    }

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<B1.e> interfaceC0580g) {
        i.c(e(bArr, i5, i6), bVar, interfaceC0580g);
    }

    @Override // B1.r
    public int g() {
        return 1;
    }
}
