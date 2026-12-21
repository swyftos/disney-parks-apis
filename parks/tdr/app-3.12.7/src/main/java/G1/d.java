package G1;

import A1.i;
import A1.k;
import A1.r;
import M0.C1466a;
import M0.C1470e;
import M0.G;
import M0.H;
import M0.InterfaceC1472g;
import M0.m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f2262b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2263c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f2264d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f2265e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f2266f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f2267g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f2268h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f2269i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f2270a;

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f2271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f2273c;

        a(float f10, int i10, int i11) {
            this.f2271a = f10;
            this.f2272b = i10;
            this.f2273c = i11;
        }
    }

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2275b;

        b(int i10, int i11) {
            this.f2274a = i10;
            this.f2275b = i11;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f2270a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    private static g a(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean g(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals(Guest.DATA) || str.equals("information");
    }

    private static Layout.Alignment h(String str) {
        String strE = p254t5.b.e(str);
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

    private static int i(XmlPullParser xmlPullParser, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i10;
        }
        Matcher matcher = f2268h.matcher(attributeValue);
        if (!matcher.matches()) {
            m.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
        boolean z10 = true;
        try {
            int i11 = Integer.parseInt((String) C1466a.e(matcher.group(1)));
            int i12 = Integer.parseInt((String) C1466a.e(matcher.group(2)));
            if (i11 == 0 || i12 == 0) {
                z10 = false;
            }
            C1466a.b(z10, "Invalid cell resolution " + i11 + " " + i12);
            return i12;
        } catch (NumberFormatException unused) {
            m.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
    }

    private static void j(String str, g gVar) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrA1 = G.a1(str, "\\s+");
        if (strArrA1.length == 1) {
            matcher = f2264d.matcher(str);
        } else {
            if (strArrA1.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrA1.length + ".");
            }
            matcher = f2264d.matcher(strArrA1[1]);
            m.h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) C1466a.e(matcher.group(3));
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
        gVar.y(Float.parseFloat((String) C1466a.e(matcher.group(1))));
    }

    private static a k(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrA1 = G.a1(attributeValue2, " ");
            C1466a.b(strArrA1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f10 = Integer.parseInt(strArrA1[0]) / Integer.parseInt(strArrA1[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f2269i;
        int i11 = aVar.f2272b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aVar.f2273c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new a(i10 * f10, i11, i12);
    }

    private static Map<String, g> l(XmlPullParser xmlPullParser, Map<String, g> map, int i10, b bVar, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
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
                e eVarO = o(xmlPullParser, i10, bVar);
                if (eVarO != null) {
                    map2.put(eVarO.f2276a, eVarO);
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
        long j10 = -9223372036854775807L;
        long jS = -9223372036854775807L;
        long jS2 = -9223372036854775807L;
        long jS3 = -9223372036854775807L;
        String str = "";
        int i10 = 0;
        String strSubstring = null;
        while (i10 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            long j11 = j10;
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i10++;
                    j10 = j11;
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
            i10++;
            j10 = j11;
        }
        long j12 = j10;
        if (cVar != null) {
            long j13 = cVar.f2252d;
            if (j13 != j12) {
                if (jS != j12) {
                    jS += j13;
                }
                if (jS2 != j12) {
                    jS2 += j13;
                }
            }
        }
        long j14 = jS;
        if (jS2 == j12) {
            if (jS3 != j12) {
                jS2 = j14 + jS3;
            } else if (cVar != null) {
                long j15 = cVar.f2253e;
                if (j15 != j12) {
                    jS2 = j15;
                }
            }
        }
        return c.c(xmlPullParser.getName(), j14, jS2, gVarQ, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    private static e o(XmlPullParser xmlPullParser, int i10, b bVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i11;
        int i12;
        byte b10 = 0;
        int i13 = 1;
        String strA = H.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = H.a(xmlPullParser, "origin");
        if (strA2 == null) {
            m.h("TtmlParser", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f2266f;
        Matcher matcher = pattern.matcher(strA2);
        Pattern pattern2 = f2267g;
        Matcher matcher2 = pattern2.matcher(strA2);
        if (matcher.matches()) {
            try {
                f10 = Float.parseFloat((String) C1466a.e(matcher.group(1))) / 100.0f;
                f11 = Float.parseFloat((String) C1466a.e(matcher.group(2))) / 100.0f;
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
                int i14 = Integer.parseInt((String) C1466a.e(matcher2.group(1)));
                int i15 = Integer.parseInt((String) C1466a.e(matcher2.group(2)));
                float f14 = i14 / bVar.f2274a;
                float f15 = i15 / bVar.f2275b;
                f10 = f14;
                f11 = f15;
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
                f12 = Float.parseFloat((String) C1466a.e(matcher3.group(1))) / 100.0f;
                f13 = Float.parseFloat((String) C1466a.e(matcher3.group(2))) / 100.0f;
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
                int i16 = Integer.parseInt((String) C1466a.e(matcher4.group(1)));
                int i17 = Integer.parseInt((String) C1466a.e(matcher4.group(2)));
                float f16 = i16 / bVar.f2274a;
                f13 = i17 / bVar.f2275b;
                f12 = f16;
            } catch (NumberFormatException unused4) {
                m.h("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        }
        float f17 = f13;
        String strA4 = H.a(xmlPullParser, "displayAlign");
        if (strA4 != null) {
            String strE = p254t5.b.e(strA4);
            strE.getClass();
            if (strE.equals("center")) {
                f11 += f17 / 2.0f;
                i11 = 1;
            } else if (strE.equals("after")) {
                f11 += f17;
                i11 = 2;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        float f18 = f11;
        float f19 = 1.0f / i10;
        String strA5 = H.a(xmlPullParser, "writingMode");
        if (strA5 != null) {
            String strE2 = p254t5.b.e(strA5);
            strE2.getClass();
            switch (strE2.hashCode()) {
                case 3694:
                    if (!strE2.equals("tb")) {
                        b10 = -1;
                    }
                    break;
                case 3553396:
                    b10 = !strE2.equals("tblr") ? (byte) -1 : (byte) 1;
                    break;
                case 3553576:
                    b10 = !strE2.equals("tbrl") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    i12 = 2;
                    break;
                default:
                    i13 = Integer.MIN_VALUE;
                case 2:
                    i12 = i13;
                    break;
            }
        } else {
            i13 = Integer.MIN_VALUE;
            i12 = i13;
        }
        return new e(strA, f10, f18, 0, i11, f12, f17, 1, f19, i12);
    }

    private static float p(String str) {
        Matcher matcher = f2265e.matcher(str);
        if (!matcher.matches()) {
            m.h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C1466a.e(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            m.i("TtmlParser", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    private static g q(XmlPullParser xmlPullParser, g gVar) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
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
                    String strE = p254t5.b.e(attributeValue);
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
                    String strE2 = p254t5.b.e(attributeValue);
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
                        gVar.w(C1470e.c(attributeValue));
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
                    String strE3 = p254t5.b.e(attributeValue);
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
                    gVar = a(gVar).J(G1.b.a(attributeValue));
                    break;
                case "rubyPosition":
                    String strE4 = p254t5.b.e(attributeValue);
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
                        gVar.u(C1470e.c(attributeValue));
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
        double d10;
        double d11;
        byte b10 = 4;
        Matcher matcher = f2262b.matcher(str);
        if (matcher.matches()) {
            double d12 = (Long.parseLong((String) C1466a.e(matcher.group(1))) * 3600) + (Long.parseLong((String) C1466a.e(matcher.group(2))) * 60) + Long.parseLong((String) C1466a.e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d13 = d12 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d14 = d13 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.f2271a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d14 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.f2272b)) / ((double) aVar.f2271a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f2263c.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        double d15 = Double.parseDouble((String) C1466a.e(matcher2.group(1)));
        String str2 = (String) C1466a.e(matcher2.group(2));
        str2.getClass();
        switch (str2.hashCode()) {
            case 102:
                b10 = !str2.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b10 = !str2.equals("h") ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b10 = !str2.equals("m") ? (byte) -1 : (byte) 2;
                break;
            case 116:
                b10 = !str2.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                d10 = aVar.f2271a;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 1:
                d11 = 3600.0d;
                break;
            case 2:
                d11 = 60.0d;
                break;
            case 3:
                d10 = aVar.f2273c;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 4:
                d10 = 1000.0d;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            default:
                return (long) (d15 * 1000000.0d);
        }
        d15 *= d11;
        return (long) (d15 * 1000000.0d);
    }

    private static b t(XmlPullParser xmlPullParser) {
        String strA = H.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f2267g.matcher(strA);
        if (!matcher.matches()) {
            m.h("TtmlParser", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) C1466a.e(matcher.group(1))), Integer.parseInt((String) C1466a.e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            m.h("TtmlParser", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<A1.e> interfaceC1472g) {
        i.c(e(bArr, i10, i11), bVar, interfaceC1472g);
    }

    @Override // A1.r
    public k e(byte[] bArr, int i10, int i11) {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f2270a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            h hVar = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = 0;
            int i13 = 15;
            a aVarK = f2269i;
            b bVarT = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarK = k(xmlPullParserNewPullParser);
                            i13 = i(xmlPullParserNewPullParser, 15);
                            bVarT = t(xmlPullParserNewPullParser);
                        }
                        a aVar = aVarK;
                        b bVar = bVarT;
                        int i14 = i13;
                        if (g(name)) {
                            if ("head".equals(name)) {
                                l(xmlPullParserNewPullParser, map, i14, bVar, map2, map3);
                            } else {
                                try {
                                    c cVarN = n(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarN);
                                    if (cVar != null) {
                                        cVar.a(cVarN);
                                    }
                                } catch (SubtitleDecoderException e10) {
                                    m.i("TtmlParser", "Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            i13 = i14;
                            bVarT = bVar;
                            aVarK = aVar;
                        } else {
                            m.f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i12++;
                        i13 = i14;
                        bVarT = bVar;
                        aVarK = aVar;
                    } else if (eventType == 4) {
                        ((c) C1466a.e(cVar)).a(c.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((c) C1466a.e((c) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (k) C1466a.e(hVar);
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }

    @Override // A1.r
    public int f() {
        return 1;
    }
}
